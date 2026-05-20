import { useEffect, useState } from "react";
import Box from '@mui/material/Box';
import { Game } from '../models/Game.tsx';
import GameCard from "../components/GameCard.tsx";
import { useParams } from "react-router";
import { Alert, Button, Pagination, Stack } from "@mui/material";
import ApiClient from "../api/ApiClient.tsx";
import TopBar from "../components/TopBar.tsx";
import { useAuth } from "../components/Auth.tsx";

const Search = () => {
  const search = useParams();
  const { token } = useAuth();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [limit, setLimit] = useState(20);
  const [offset, setOffset] = useState(0);
  const [games, setGames] = useState<Game[]>([]);
  const [alertError, setAlert] = useState(false);
  const [errorMessage, setMessage] = useState("");
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    handleSearch();
  }, [search.name])

  const getGames = async () => {
    const responseGames = await apiClient.apiGet<Game[]>("/api/games", null, new URLSearchParams({
      name: search.name?.replace("+", " ") ?? "",
      limit: limit.toString(),
      offset: offset.toString(),
    }))

    setOffset(offset + limit);
    return responseGames;
  }

  const handleSearch = async () => {
    try {
      const responseGames = await getGames();

      setGames(responseGames);
    } catch (error) {
      handleError(error);
    }
  }

  function handleError(error: any) {
    console.log(error.message);
    let errorMessage: string = "";
    if (error instanceof Error) {
      errorMessage = error.message;
    }
    setMessage(errorMessage);
    setAlert(true);
    setTimeout(() => setAlert(false), 3000);
  }

  const handleShowMore = async () => {
    setLoading(true);
    const responseGames = await getGames();

    games.push(...responseGames);
    setLoading(false);
  }

  return (
    <Box>
      <TopBar />
      <Box
        sx={{
          display: 'flex',
          justifyContent: 'center',
          alignItems: 'center',
          minHeight: '100vh',
          pt: 8,
          mt: 2
        }}>
        <Box
          sx={{ position: 'fixed', top: 16, left: '50%', transform: 'translateX(-50%)' }}>
          {alertError && <Alert severity="error">{errorMessage}</Alert>}
        </Box>
        <Stack
          direction="column"
          spacing={2}
          sx={{
            width: 700,
            maxWidth: '100%',
            alignSelf: 'center'
          }}>
          {games.map((game) => (
            <GameCard key={game.id} game={game} handleError={handleError} />
          ))}

          {games.length >= offset && <Button sx={{ color: 'white' }} onClick={handleShowMore} loading={loading}>
            Show More
          </Button>}
        </Stack>
      </Box >
    </Box>
  )
}

export default Search
