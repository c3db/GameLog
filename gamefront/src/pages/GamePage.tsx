import Grid from "@mui/material/Grid";
import Box from "@mui/material/Box";
import Paper from "@mui/material/Paper";
import { useEffect, useState } from "react";
import { useParams } from "react-router";
import type { Game } from "../models/Game";
import type { Cover } from "../models/Cover";
import type { Platform } from "../models/Platform";
import ApiClient from "../api/ApiClient";
import GameLogCard from "../components/GameLogCard";
import { Stack, Typography } from "@mui/material";

const GamePage = () => {
  const slug = useParams();
  const token = localStorage.getItem("authKey");
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const url = "https://images.igdb.com/igdb/image/upload/t_cover_big/";
  const [game, setGame] = useState<Game>();
  const [platformList, setPlatforms] = useState<Platform[]>();
  const [cover, setCover] = useState<Cover>();

  const getData = async () => {
    try {
      const game = await apiClient.apiGet<Game>("/api/games/slug", slug.slug ?? null, null);
      setGame(game);
      const coverPromise = apiClient.apiGet<Cover>("/api/covers", game.cover, null);
      const platformListPromise = game.platforms.map((p: any) =>
        apiClient.apiGet<Platform>("/api/platforms", p.toString(), null)
      );

      const [cover, platformList] = await Promise.all([
        coverPromise,
        Promise.all(platformListPromise),])

      setCover(cover);
      setPlatforms(platformList);
    } catch (error) {

    }
  }

  function getReleaseYear(): string {
    if (game?.first_release_date) {
      return new Date(game.first_release_date * 1000).getFullYear().toString();
    }
    return "-";
  }

  function getPlatforms(): string {
    let result = '';
    if (!platformList) {
      return result;
    }
    for (let platform of platformList) {

      result += ' | ' + platform.abbreviation;
    }
    return result;
  }

  useEffect(() => {
    getData();
  }, [slug])

  return (
    <Grid
      container
      spacing={5}
      direction="row"
      sx={{
        alignItems: "center",
        justifyContent: "center",
        paddingLeft: 5,
      }}>
      <Paper elevation={0} sx={{ backgroundColor: 'inherit' }}>
        <img src={`${url}${cover?.image_id}.webp`}
          style={{ display: 'block' }} />
      </Paper>
      <Stack sx={{ alignItems: "flex-start" }}>
        <Typography sx={{ variant: "h2", width: '40vw', textAlign: 'start' }}>
          {game?.name ?? "Game not found"}
        </Typography>
        <Typography variant="body1">
          {getReleaseYear()} {getPlatforms()}
        </Typography>
        <Typography variant="body1" sx={{ width: '40vw', textAlign: 'start', paddingTop: 2 }}>
          {game?.summary}
        </Typography>
      </Stack>
      <Box sx={{ width: '300px', height: '400px', display: 'flex' }}>
        <GameLogCard key={game?.id} game={game} cover={cover}></GameLogCard>
      </Box>
    </Grid >
  )
}

export default GamePage;
