import { Rating } from "@mui/material"
import type { GameLog } from "../models/GameLog"

type Props = {
  gameLog: GameLog | null,
  handleChange: (e: number | null) => void,
}
export default function GameRating({ gameLog, handleChange }: Props) {
  return (
    <Rating
      value={gameLog?.rating}
      onChange={(event, newValue) => {
        handleChange(newValue);
      }}>
    </Rating>
  )
}
