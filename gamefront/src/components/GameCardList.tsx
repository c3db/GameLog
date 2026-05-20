import { Stack, Typography } from "@mui/material";
import type { Game } from "../models/Game";
import BigGameCard from "./BigGameCard";
import { Link } from "react-router";

type Props = {
  games: Game[] | undefined,
  handleError: (e: any) => void,
  title: string,
  link: string | null,
};
export default function GameCardList({ games, handleError, title, link }: Props) {

  return (
    <Stack direction={"column"}>
      {link == null &&
        <Typography variant="h5" sx={{ textAlign: 'start' }}>
          {title}
        </Typography>}
      {link != null &&
        <Link to={link}>
          {title}
        </Link>
      }
      <Stack direction={'row'} spacing={2} sx={{ flexWrap: 'wrap' }}>
        {games?.map((game) => (
          <BigGameCard game={game} handleError={handleError} />
        ))}
      </Stack>
    </Stack>
  )
}
