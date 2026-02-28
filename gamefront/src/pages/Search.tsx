import { useEffect, useState } from "react";
import Box from '@mui/material/Box';
import { Game } from '../models/Game.tsx';
import GameCard from "../components/GameCard.tsx";
import { useParams } from "react-router";
import { Stack } from "@mui/material";

const Search = () => {
  const search = useParams();
  const token = localStorage.getItem("authKey");
  const [limit, setLimit] = useState(10);
  const [offset, setOffset] = useState(0);
  const [games, setGames] = useState<Game[]>([]);

  useEffect(() => {
    handleSearch();
  }, [search.name])

  const handleSearch = async () => {
    try {
      const response: Response = await fetch(`${import.meta.env.VITE_SERVER}/api/games?` + new URLSearchParams({
        name: search.name ?? "",
        limit: limit.toString(),
        offset: offset.toString(),
      }).toString(), {
        method: 'GET',
        headers: {
          'Authorization': 'Bearer ' + token,
          'Content-Type': 'application/json'
        }
      });

      if (!response.ok) {
        const error = await response.json();
        throw new Error(error.error);
      }

      const responseGames = await response.json();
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
        position: 'relative'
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
