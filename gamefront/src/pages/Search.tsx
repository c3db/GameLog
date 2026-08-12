import { useEffect, useState } from "react";
import Box from '@mui/material/Box';
import { Game } from '../models/Game.tsx';
import { useParams } from "react-router";
import { Button, Stack } from "@mui/material";
import ApiClient from "../api/ApiClient.tsx";
import { useAuth } from "../components/Auth.tsx";
import { useAlert } from "../AlertProvider.tsx";
import GameList from "../components/GameList.tsx";

const Search = () => {
  const search = useParams();
  const { token } = useAuth();
  const { setAlert } = useAlert();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [limit, setLimit] = useState(20);
  const [offset, setOffset] = useState(0);
  const [games, setGames] = useState<Game[]>([]);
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
    let errorMessage: string = "";
    if (error instanceof Error) {
      errorMessage = error.message;
    }
    setAlert(errorMessage, 3000, 'error');
  }

  const handleShowMore = async () => {
    setLoading(true);
    const responseGames = await getGames();

    games.push(...responseGames);
    setLoading(false);
  }

  return (
    <Box>
      <GameList games={games} handleError={handleError} gameLogs={undefined} />
      {games.length >= offset && <Button sx={{ color: 'white' }} onClick={handleShowMore} loading={loading}>
        Show More
      </Button>}
    </Box>
  )
}

export default Search
