import { Box, MenuItem, Select, Typography, type SelectChangeEvent } from "@mui/material";
import type { GameLog } from "../models/GameLog";
import { Colors } from "../Colors.tsx";
import { GameDiaryStatus, GameDiaryStatusLabels, GameStatus, GameStatusLabels, type GameStatusTypes } from "../models/GameStatusTypes.tsx";
import { useState } from "react";

type Props = {
  gameLog: GameLog,
  diary: boolean,
  handleChange: (e: SelectChangeEvent<GameStatusTypes>) => void,
}
export default function GameLogSelect({ gameLog, diary, handleChange }: Props) {
  const initialStatus = diary ? GameStatus.PLAYED : GameStatus.NOT_PLAYED;
  const [status, setStatus] = useState<GameStatusTypes>(initialStatus);
  return (
    <Select
      value={gameLog?.gameStatus ?? status}
      onChange={handleChange}
      sx={{ color: 'white', width: '100%' }}
      renderValue={(selected) => (
        <Box sx={{ width: '100%' }}>
          <Typography sx={{ whiteSpace: 'normal', width: '100%' }}> {diary ? GameDiaryStatusLabels[selected] : GameStatusLabels[selected]} </Typography>
        </Box>
      )}>
      {(Object.keys(diary ? GameDiaryStatus : GameStatus) as Array<GameStatusTypes>).map((statusType) => (
        <MenuItem
          sx={{
            backgroundColor: Colors.background,
            color: 'white',
            '&&.Mui-selected': {
              backgroundColor: Colors.selectedBg,
              color: 'white',
            },
            ':hover': {
              backgroundColor: Colors.selectedBg,
              color: 'white',
            },
          }}
          key={statusType}
          value={statusType}>
          {diary ? GameDiaryStatusLabels[statusType] : GameStatusLabels[statusType]}
        </MenuItem>
      ))}
    </Select>
  )
}
