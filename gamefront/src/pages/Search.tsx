import { useEffect, useState } from "react";
import Box from '@mui/material/Box';
import { Game } from '../models/Game.tsx';
import GameCard from "../components/GameCard.tsx";
import { useParams } from "react-router";
import { Stack } from "@mui/material";
import ApiClient from "../api/ApiClient.tsx";

const Search = () => {
  const search = useParams();
  const token = localStorage.getItem("authKey");
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [limit, setLimit] = useState(10);
  const [offset, setOffset] = useState(0);
  const [games, setGames] = useState<Game[]>([]);

  useEffect(() => {
    handleSearch();
  }, [search.name])

  const handleSearch = async () => {
    try {
      const responseGames = await apiClient.apiGet<Game[]>("/api/games", null, new URLSearchParams({
        name: search.name ?? "",
        limit: limit.toString(),
        offset: offset.toString(),
      }))

      setGames(responseGames);
    } catch (error) {

    }
  }

  return (
    <Box
      sx={{
        display: 'flex',
        justifyContent: 'center',
        alignItems: 'flex-start',
        height: '100vh',
        width: '100vw',
        position: 'relative',
        paddingTop: '10%'
      }}>
      <Stack
        direction="column"
        spacing={2}
        sx={{
          justifyContent: "flex-start",
          alignItems: "flex-start",
        }}>
        {games.map((game) => (
          <GameCard key={game.id} game={game} />
        ))}
      </Stack>
    </Box >
  )
}

export default Search;
