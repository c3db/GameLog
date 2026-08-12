import { useEffect, useState } from "react";
import ApiClient from "../api/ApiClient";
import type { Game } from "../models/Game";
import { Cover } from "../models/Cover";
import { Card, CardActionArea, CardMedia, Typography } from "@mui/material";
import { Link } from "react-router";
import { useAuth } from "./Auth";

type Props = {
  game: Game | undefined,
  handleError: (e: any) => void,
};
export default function BigGameCard({ game, handleError }: Props) {
  const coverURL = "https://images.igdb.com/igdb/image/upload/t_cover_big/";
  const { token } = useAuth();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [cover, setCover] = useState<Cover>();

  const fetchData = async () => {
    setCover(await Cover.getCover(game, handleError, apiClient));
  }

  useEffect(() => {
    fetchData();
  }, [game]);

  return (
    <Card sx={{ width: 132, height: 250, background: 'inherit', color: 'white' }}>
      <CardActionArea component={Link} to={"/game/" + game?.slug}>
        <CardMedia
          component="img"
          sx={{ width: 132, height: 176 }}
          image={coverURL + cover?.image_id + ".webp"}
        />

        <Typography>
          {game?.name}
        </Typography>
      </CardActionArea>
    </Card >
  )
}
