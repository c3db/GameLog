import { Box, Stack, Typography } from "@mui/material";
import type { Game } from "../models/Game";
import type { Platform } from "../models/Platform";

type Props = {
  game: Game | undefined,
  platformList: Platform[] | undefined,

}
export default function GameInfo({ game, platformList }: Props) {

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

  return (
    <Stack direction="column" spacing={4} sx={{ alignItems: "flex-start", height: "100%" }}>
      <Box sx={{ alignItems: "flex-start" }}>
        <Typography variant="h2" sx={{ width: '40vw', textAlign: 'start' }}>
          {game?.name ?? "Game not found"}
        </Typography>
        <Typography variant="body1">
          {getReleaseYear()} {getPlatforms()}
        </Typography>
        <Typography variant="body1" sx={{ width: '40vw', textAlign: 'start' }}>
          {game?.summary}
        </Typography>
      </Box>
    </Stack>

  )
}
