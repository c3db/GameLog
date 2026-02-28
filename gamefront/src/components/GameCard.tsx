import Card from "@mui/material/Card";
import Box from '@mui/material/Box';
import CardContent from '@mui/material/CardContent';
import CardMedia from '@mui/material/CardMedia';
import type { Game } from "../models/Game";
import { useEffect, useState } from "react";
import type { Cover } from "../models/Cover";
import Typography from '@mui/material/Typography';
import CardActionArea from "@mui/material/CardActionArea";
import { Link } from "react-router";

export default function GameCard({ game }: { game: Game | undefined }) {
  const search = "https://images.igdb.com/igdb/image/upload/t_cover_small/";
  const [cover, setCover] = useState<Cover>();

  const getCover = async () => {
    const token = localStorage.getItem("authKey");
    if (typeof game === "undefined") {
      return null;
    }
    try {
      const response: Response = await fetch(`${import.meta.env.VITE_SERVER}/api/covers/` + game.cover, {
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

      const data: Cover[] = await response.json();

      setCover(data[0]);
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

  return (
    <Card sx={{ display: 'flex', backgroundColor: 'inherit' }}>
      <CardMedia
        component="img"
        sx={{ width: 90, height: 120 }}
        image={search + cover?.image_id + ".webp"}
      />
      <CardActionArea component={Link} to={"/game/" + game.slug} >
        <Box sx={{ display: 'flex', flexDirection: 'column' }}>
          <Typography component="div" variant="h5" width={700} align="left" paddingLeft={'5%'} color="white">
            {game.name}
          </Typography>
          <Typography
            variant="subtitle1"
            component="div"
            align="left"
            sx={{ color: 'grey', paddingLeft: '10%' }}
          >
            {new Date(game.first_release_date).getFullYear()}
          </Typography>
        </Box>
      </CardActionArea>
    </Card >
  )
}
