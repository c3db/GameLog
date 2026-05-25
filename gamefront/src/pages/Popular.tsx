import { Box, Button, Pagination, Stack, Typography, type SelectChangeEvent } from "@mui/material";
import { useAuth } from "../components/Auth";
import ApiClient from "../api/ApiClient";
import { useAlert } from "../AlertProvider";
import { useEffect, useState } from "react";
import { Order, SortBy, type OrderType, type SortByType } from "../models/SortBy";
import type { Page } from "../models/Page";
import type { Game } from "../models/Game";
import GameList from "../components/GameList";
import StyledSelect from "../components/StyledSelect";
import { GameLog } from "../models/GameLog";

const Popular = () => {
  const { token } = useAuth();
  const { setAlert } = useAlert();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [games, setGames] = useState<Game[]>();
  const [gameLogs, setGameLogs] = useState<Page<GameLog>>();
  const [sortBy, setSortBy] = useState<SortByType>(SortBy.rating);
  const [order, setOrder] = useState<OrderType>(Order.asc);
  const size = 20;
  const [page, setPage] = useState<number>(0);

  const getGames = async () => {
    try {
      let sort = (sortBy == SortBy.rating ? 'rating.rating,' : 'date,') + order;
      const gameLogs = await apiClient.apiGet<Page<GameLog>>("/api/games/popular", null, new URLSearchParams({ "size": size.toString(), "page": page.toString(), "sort": sort }));
      setGameLogs(gameLogs);

      let gamePromises: Promise<Game>[] = [];
      gameLogs.content.map((game: GameLog) => {
        gamePromises.push(apiClient.apiGet<Game>("/api/games", game.gameId.toString(), null));
      })

      const [games] = await Promise.all([
        Promise.all(gamePromises),
      ]);

      setGames(games);
    } catch (error) {
      setAlert(error, 3000, 'error');
    }
  }

  const handleChangePage = async (event: React.ChangeEvent<unknown> | null, value: number) => {
    setPage(value - 1);
    getGames();
  }


  const handleError = (error: any) => {
    setAlert(error, 3000, 'error');
  }

  function handleChange(type: SelectChangeEvent<SortByType>) {
    setSortBy(type.target.value);
  }


  useEffect(() => {
    getGames();
  }, [sortBy, order, page])

  return (
    <Box sx={{
      display: 'flex',
      flexDirection: 'column',
      alignItems: 'center',
    }}>

      <Stack direction={'row'} sx={{ justifyContent: 'space-between', width: '50vw' }}>
        <Typography variant="h5">Games</Typography>
        <Stack direction={'row'}>
          <StyledSelect sortBy={sortBy} handleChange={handleChange} />
          <Button onClick={() => {
            if (order == Order.asc)
              setOrder(Order.desc);
            else
              setOrder(Order.asc);
          }}>
            {order}
          </Button>
        </Stack>
      </Stack>

      <GameList games={games} handleError={handleError} gameLogs={undefined} />
      <Box sx={{ display: 'flex', justifyContent: 'center', alignItems: 'flex-start' }}>
        <Pagination count={gameLogs?.totalPages} page={page + 1} color="primary" sx={{ color: 'white' }}
          onChange={handleChangePage} />
      </Box>

    </Box>
  )
}

export default Popular;
