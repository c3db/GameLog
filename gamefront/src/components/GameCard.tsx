import Card from "@mui/material/Card";
import Box from '@mui/material/Box';
import CardMedia from '@mui/material/CardMedia';
import type { Game } from "../models/Game";
import { useEffect, useState } from "react";
import type { Cover } from "../models/Cover";
import Typography from '@mui/material/Typography';
import CardActionArea from "@mui/material/CardActionArea";
import { Link } from "react-router";
import ApiClient from "../api/ApiClient";

export default function GameCard({ game }: { game: Game | undefined }) {
  const coverURL = "https://images.igdb.com/igdb/image/upload/t_cover_small/";
  const token = localStorage.getItem("authKey");
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [cover, setCover] = useState<Cover>();

  const getCover = async () => {
    if (typeof game === "undefined") {
      return null;
    }
    try {
      const data: Cover = await apiClient.apiGet<Cover>("/api/covers", game.cover, null);

      setCover(data);
    } catch (error) {

    }
  }

  useEffect(() => {
    getCover();
  }, [game])

  if (typeof game === "undefined") {
    return (
      <p>No games found.</p>
    )
  }

  function getReleaseYear(): string {
    if (game?.first_release_date) {
      return new Date(game.first_release_date * 1000).getFullYear().toString();
    }
    return "-";
  }

  return (
    <Card sx={{ display: 'flex', backgroundColor: 'inherit' }}>
      <CardMedia
        component="img"
        sx={{ width: 90, height: 120 }}
        image={coverURL + cover?.image_id + ".webp"}
      />
      <CardActionArea component={Link} to={"/game/" + game.slug}>
        <Box sx={{ display: 'flex', flexDirection: 'column' }}>
          <Typography component="div" variant="h5" sx={{ display: 'flex', align: "left", paddingLeft: '5%', color: "white" }}>
            {game.name}
          </Typography>
          <Typography
            variant="subtitle1"
            component="div"
            sx={{ display: 'flex', align: 'left', color: 'grey', paddingLeft: '10%' }}
          >
            {getReleaseYear()}
          </Typography>
        </Box>
      </CardActionArea>
    </Card >
  )
}
