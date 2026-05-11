import { Box, Button, Dialog, DialogContent, DialogTitle, Paper, Stack, TextField, type SelectChangeEvent } from "@mui/material"
import type { Cover } from "../models/Cover"
import { GameLog } from "../models/GameLog"
import MenuProps from "@mui/material/Menu";
import GameLogSelect from "./GameLogSelect";
import GameRating from "./GameRating";
import { Colors } from "../Colors.tsx";
import { useState } from "react";
import { GameStatusTypes, type GameStatus } from "../models/GameStatusTypes.tsx";
import ApiClient from "../api/ApiClient.tsx";
import type { Game } from "../models/Game.tsx";

type Props = {
  game: Game | undefined,
  gameLog: GameLog | undefined,
  cover: Cover | undefined,
  open: boolean,
  handleClose: (e: GameLog) => void,
  coverURL: string,
  menuProps: Partial<typeof MenuProps>,
  handleSaveAlert: (e: boolean) => void;
  handleError: (e: any) => void;
}
export default function GameLogDialog({ game, gameLog, cover, coverURL, open, handleClose, menuProps, handleSaveAlert, handleError }: Props) {
  const token = localStorage.getItem("authKey");
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [date, setDate] = useState(new Date());
  const [gameLogD, setGameLog] = useState(new GameLog(gameLog?.gameStatusType ?? GameStatusTypes.PLAYED, gameLog?.rating ?? 0));
  const [review, setReview] = useState<string>();
  const [disableButton, setDisableButton] = useState(false);

  const handleStatusChange = (gameStatus: SelectChangeEvent<GameStatus>,) => {
    setGameLog(new GameLog(gameStatus.target.value, gameLogD.rating));
  }

  const handleRatingChange = (newValue: number | null) => {
    setGameLog(new GameLog(gameLogD.gameStatusType, newValue ?? 0));
  }

  const handleDiary = async () => {
    setDisableButton(true);
    try {
      if (gameLogD.rating == 0) {
        throw new DOMException("Rating can't be 0");
      }
      const diaryPost = apiClient.apiPost("/api/diaryEntries", JSON.stringify({ gameId: game?.id, gameStatusType: gameLogD.gameStatusType, rating: gameLogD.rating, date: date }));
      const logPost = apiClient.apiPost("/api/gameLogs", JSON.stringify({ gameId: game?.id, gameStatusType: gameLogD.gameStatusType, rating: gameLogD.rating }));

      await Promise.all([
        diaryPost,
        logPost,
      ])

      if (review != null && review.length > 0) {
        const reviewPost = await apiClient.apiPost("/api/reviews", JSON.stringify({ review: review, gameId: game?.id, rating: gameLogD.rating, date }));
      }

      handleClose(gameLogD);
      handleSaveAlert(true);
      setDisableButton(false);
      setTimeout(() => handleSaveAlert(false), 2000);
    } catch (error) {
      handleError(error);
    }
  }

  return (
    <Dialog open={open} onClose={handleClose}>
      <DialogTitle sx={{ backgroundColor: Colors.background, color: 'white' }}>Log</DialogTitle>
      <DialogContent sx={{ backgroundColor: Colors.background }}>
        <Stack direction={"row"} spacing={2} >
          <Paper elevation={0} sx={{ backgroundColor: 'inherit' }}>
            <img src={`${coverURL}${cover?.image_id}.webp`}
              style={{ display: 'block' }} />
          </Paper>
          <Stack direction={"column"} spacing={2}>
            <Box
              sx={{ display: 'flex', width: '100%' }}>
              <GameLogSelect gameLog={gameLogD} handleChange={handleStatusChange} menuProps={menuProps} />
            </Box>
            <Box sx={{ display: 'flex', alignItems: 'center' }}>
              <GameRating gameLog={gameLogD} handleChange={handleRatingChange} />
            </Box>
          </Stack>
          <Button fullWidth variant="contained" onClick={handleDiary} disabled={disableButton}>
            Save
          </Button>
        </Stack>
        <TextField
          variant="standard"
          maxRows={5}
          minRows={5}
          multiline
          onChange={(event: React.ChangeEvent<HTMLInputElement>) => {
            setReview(event.target.value);
          }}
          sx={{
            width: '100%', '& .MuiInputBase-input': {
              color: 'white',
            },
          }} />
      </DialogContent>
    </Dialog>
  )
}
