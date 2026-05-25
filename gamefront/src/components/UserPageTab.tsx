import { Box, Button, Pagination, Stack, Typography, type SelectChangeEvent } from "@mui/material";
import UserTabs from "./UserTabs";
import StyledSelect from "./StyledSelect";
import GameList from "./GameList";
import type { TabType } from "../models/TabsEnum";
import { Order, SortBy, type OrderType, type SortByType } from "../models/SortBy";
import { useEffect, useState } from "react";
import type { Game } from "../models/Game";
import type { Page } from "../models/Page";
import type { GameLog } from "../models/GameLog";
import { useAuth } from "./Auth";
import ApiClient from "../api/ApiClient";
import type { User } from "../models/User";

type Props = {
  name: string | undefined,
  tab: TabType,
  url: string,
  backlog: boolean,
  handleError: (e: any) => void,
}
export default function UserPageTab({ name, tab, url, backlog, handleError }: Props) {
  const { token } = useAuth();
  const [user, setUser] = useState<User>();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [gameLogs, setGamesLogs] = useState<Page<GameLog>>();
  const [games, setGames] = useState<Game[]>();
  const [sortBy, setSortBy] = useState<SortByType>(SortBy.date);
  const [order, setOrder] = useState<OrderType>(Order.asc);
  const size = 10;
  const [page, setPage] = useState<number>(0);

  function handleChange(type: SelectChangeEvent<SortByType>) {
    setSortBy(type.target.value);
  }

  const getGames = async (userId: number) => {
    let sort = (sortBy == SortBy.rating ? 'rating.rating,' : 'date,') + order;
    const gameLogs = await apiClient.apiGet<Page<GameLog>>("/api/users/" + userId.toString() + url, null, new URLSearchParams({ "size": size.toString(), "page": page.toString(), "sort": sort }));
    setGamesLogs(gameLogs);

    let gamePromises: Promise<Game>[] = [];
    gameLogs.content.map((game: GameLog) => {
      gamePromises.push(apiClient.apiGet<Game>("/api/games", game.gameId.toString(), null));
    })

    const [games] = await Promise.all([
      Promise.all(gamePromises),
    ]);

    setGames(games);
  }

  const getData = async () => {
    try {
      let currentUser;
      if (user == undefined || user.id == undefined) {
        currentUser = await apiClient.apiGet<User>("/api/users", null, new URLSearchParams({ "username": name ?? '' }));
        setUser(currentUser);
      } else {
        currentUser = user;
      }

      getGames(currentUser.id);

    } catch (error) {
      handleError(error);
    }
  }

  const handleChangePage = async (event: React.ChangeEvent<unknown> | null, value: number) => {
    setPage(value - 1);
    getGames(user?.id ?? 0);
  }

  useEffect(() => {
    getData();
  }, [sortBy, order, page, user])

  return (
    <Box sx={{
      display: 'flex',
      flexDirection: 'column',
      alignItems: 'center',
    }}>
      <UserTabs username={name ?? ''} value={tab} />

      <Stack direction={'row'} sx={{ justifyContent: 'space-between', width: '50vw' }}>

        <Typography variant="h5">Games</Typography>
        <Stack direction={'row'}>
          {backlog && SortBy.date}
          {!backlog &&
            <StyledSelect sortBy={sortBy} handleChange={handleChange} />}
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
      <Box sx={{ justifySelf: 'flex-start' }}>
        <GameList games={games} handleError={handleError} gameLogs={backlog ? undefined : gameLogs?.content} />
        <Box sx={{ display: 'flex', justifyContent: 'center', alignItems: 'flex-start' }}>
          <Pagination count={gameLogs?.totalPages} page={page + 1} color="primary" sx={{ color: 'white' }}
            onChange={handleChangePage} />
        </Box>
      </Box>
    </Box >
  )
}
