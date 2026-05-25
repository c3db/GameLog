import { Box, Stack } from "@mui/material"
import type { Game } from "../models/Game"
import GameCard from "./GameCard"
import type { GameLog } from "../models/GameLog"

type Props = {
  games: Game[] | undefined,
  gameLogs: GameLog[] | undefined,
  handleError: (e: any) => void,
}
export default function GameList({ games, gameLogs, handleError }: Props) {
  return (
    <Box>
      <Box
        sx={{
          display: 'flex',
          justifyContent: 'center',
          alignItems: 'center',
          minHeight: '100vh',
        }}>
        <Stack
          direction="column"
          spacing={2}
          sx={{
            width: 700,
            maxWidth: '100%',
            alignSelf: 'center'
          }}>
          {games != undefined && games.map((game) => (
            <Box key={game.id}>
              <GameCard key={game.id} game={game} handleError={handleError} rating={gameLogs?.at(games.indexOf(game))?.rating} />
            </Box>
          ))}
        </Stack>
      </Box >
    </Box>
  )
}
