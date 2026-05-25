import Card from "@mui/material/Card";
import Box from '@mui/material/Box';
import CardMedia from '@mui/material/CardMedia';
import type { Game } from "../models/Game";
import { useEffect, useState } from "react";
import { Cover } from "../models/Cover";
import Typography from '@mui/material/Typography';
import CardActionArea from "@mui/material/CardActionArea";
import { Link } from "react-router";
import ApiClient from "../api/ApiClient";
import { useAuth } from "./Auth";
import { Rating } from "@mui/material";

type Props = {
  game: Game | undefined,
  rating: number | undefined,
  handleError: (e: any) => void,
};
export default function GameCard({ game, rating, handleError }: Props) {
  const coverURL = "https://images.igdb.com/igdb/image/upload/t_cover_small/";
  const { token } = useAuth();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [cover, setCover] = useState<Cover>();

  const fetchData = async () => {
    setCover(await Cover.getCover(game, handleError, apiClient));
  }

  useEffect(() => {
    fetchData();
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
        <Box sx={{ display: 'flex', justifyContent: 'space-between' }}>
          <Box sx={{
            lexDirection: 'column', flex: 1,
            minWidth: 0,
          }}>
            <Typography component="div" variant="h5" sx={{
              display: 'flex', align: "left",
              paddingLeft: '5%', color: "white",

            }}>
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
          {rating != undefined &&
            <Rating value={rating} readOnly />}
        </Box>
      </CardActionArea>
    </Card >
  )
}
