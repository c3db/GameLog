import { Box, Dialog, DialogContent, DialogTitle, Paper, Stack, type SelectChangeEvent } from "@mui/material"
import type { Cover } from "../models/Cover"
import type { GameLog } from "../models/GameLog"
import type { GameStatus } from "../models/GameStatusTypes"
import MenuProps from "@mui/material/Menu";
import GameLogSelect from "./GameLogSelect";
import GameRating from "./GameRating";

type Props = {
  gameLog: GameLog,
  cover: Cover | undefined,
  open: boolean,
  handleClose: () => void,
  coverURL: string,
  handleChange: (e: SelectChangeEvent<GameStatus>) => void,
  menuProps: Partial<typeof MenuProps>,
  handleRatingChange: (e: number | null) => void,
}
export default function GameLogDialog({ gameLog, cover, coverURL, open, handleClose, handleChange, menuProps, handleRatingChange }: Props) {
  return (
    <Dialog open={open} onClose={handleClose}>
      <DialogTitle>Log</DialogTitle>
      <DialogContent>
        <Stack direction={"row"} spacing={2}>
          <Paper elevation={0} sx={{ backgroundColor: 'inherit' }}>
            <img src={`${coverURL}${cover?.image_id}.webp`}
              style={{ display: 'block' }} />
          </Paper>
          <Stack direction={"column"} spacing={2}>
            <Box
              sx={{ display: 'flex', width: '100%' }}>
              <GameLogSelect gameLog={gameLog} handleChange={handleChange} menuProps={menuProps} />
            </Box>
            <Box sx={{ display: 'flex', alignItems: 'center' }}>
              <GameRating gameLog={gameLog} handleChange={handleRatingChange} />
            </Box>
          </Stack>
        </Stack>
      </DialogContent>
    </Dialog>
  )
}
