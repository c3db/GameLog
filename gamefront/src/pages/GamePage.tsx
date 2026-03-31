import Grid from "@mui/material/Grid";
import Box from "@mui/material/Box";
import Paper from "@mui/material/Paper";
import { useEffect, useState } from "react";
import { useParams } from "react-router";
import type { Game } from "../models/Game";
import type { Cover } from "../models/Cover";
import ApiClient from "../api/ApiClient";
import { Stack, Typography } from "@mui/material";

const GamePage = () => {
  const slug = useParams();
  const token = localStorage.getItem("authKey");
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const url = "https://images.igdb.com/igdb/image/upload/t_cover_big/";
  const [game, setGame] = useState<Game>();
  const [cover, setCover] = useState<Cover>();

  const getData = async () => {
    try {
      const game = await apiClient.apiGet<Game>("/api/games/slug", slug.slug ?? null, null);
      setGame(game);
      const cover = await apiClient.apiGet<Cover>("/api/covers", game.cover, null);
      setCover(cover);
    } catch (error) {

    }
  }

  function getReleaseDate(): Date {
    if (!game?.first_release_date) {
      return new Date();
    }
    return new Date(game.first_release_date * 1000);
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
        paddingLeft: 25,
      }}>
      <Paper elevation={0}>
        <img src={`${url}${cover?.image_id}.webp`}
          style={{ display: 'block' }} />
      </Paper>
      <Stack alignItems={"start"}>
        <Typography variant="h2" width={'50vw'} textAlign={"start"}>
          {game?.name ?? "Game not found"}
        </Typography>
        <Typography variant="body1">
          {getReleaseDate().getFullYear().toString()}
        </Typography>
      </Stack>
    </Grid >
  )
}

export default GamePage;
