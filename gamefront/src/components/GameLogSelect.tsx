import { Box, MenuItem, Select, Typography, type SelectChangeEvent } from "@mui/material";
import type { GameLog } from "../models/GameLog";
import { GameStatusLabels, GameStatusTypes, type GameStatus } from "../models/GameStatusTypes";
import MenuProps from "@mui/material/Menu";

type Props = {
  gameLog: GameLog,
  handleChange: (e: SelectChangeEvent<GameStatus>) => void,
  menuProps: Partial<typeof MenuProps>,
}
export default function GameLogSelect({ gameLog, handleChange, menuProps }: Props) {
  return (
    <Select
      value={gameLog?.gameStatusType ?? GameStatusTypes.NOT_PLAYED}
      onChange={handleChange}
      MenuProps={menuProps}
      sx={{ color: 'white', width: '100%' }}
      renderValue={(selected) => (
        <Box sx={{ width: '100%' }}>
          <Typography sx={{ whiteSpace: 'normal', width: '100%' }}> {GameStatusLabels[selected]} </Typography>
        </Box>
      )}>
      {(Object.keys(GameStatusTypes) as Array<GameStatus>).map((statusType) => (
        <MenuItem
          sx={{
            backgroundColor: '#283044',
            color: 'white',
            '&.Mui-selected': {
              backgroundColor: '#74C69D',
              color: '#B7E4C7',
            },
            ':hover': {
              backgroundColor: '#74C69D',
              color: 'white',
            }
          }}
          key={statusType}
          value={statusType}>
          {GameStatusLabels[statusType]}
        </MenuItem>
      ))},
    </Select>
  )
}
