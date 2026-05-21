import { Box, Button, Dialog, DialogContent, DialogTitle, Paper, Stack, TextField, type SelectChangeEvent } from "@mui/material"
import type { Cover } from "../models/Cover"
import { GameLog } from "../models/GameLog"
import MenuProps from "@mui/material/Menu";
import GameLogSelect from "./GameLogSelect";
import GameRating from "./GameRating";
import { Colors } from "../Colors.tsx";
import { useState } from "react";
import { type GameStatus } from "../models/GameStatusTypes.tsx";
import ApiClient from "../api/ApiClient.tsx";
import type { Game } from "../models/Game.tsx";
import { useAuth } from "./Auth.tsx";
import { Review } from "../models/Review.ts";

type Props = {
  game: Game | undefined,
  handleChange: (a: GameStatus, b: number) => void;
  cover: Cover | undefined,
  open: boolean,
  handleClose: () => void,
  coverURL: string,
  menuProps: Partial<typeof MenuProps>,
  handleSaveAlert: () => void,
  handleError: (e: any) => void,
};
export default function GameLogDialog({ game, handleChange, cover, coverURL, open, handleClose, menuProps, handleSaveAlert, handleError }: Props) {
  const { token } = useAuth();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [newGameLog, setGameLog] = useState(new GameLog());
  const [date, setDate] = useState(new Date());
  const [review, setReview] = useState<string>();
  const [disableButton, setDisableButton] = useState(true);

  const handleStatusChange = (gameStatus: SelectChangeEvent<GameStatus>,) => {
    setGameLog((new GameLog(-1, game?.id, gameStatus.target.value, -1)));
    setDisableButton(false);
  }

  const handleRatingChange = (newValue: number | null) => {
    setGameLog((new GameLog(-1, game?.id, newGameLog.gameStatus, newValue ?? 0)));
    setDisableButton(false);
  }

  const handleDiary = async () => {
    setDisableButton(true);
    try {
      if (newGameLog.rating == 0) {
        throw new DOMException("Rating can't be 0");
      }
      const diaryPost = apiClient.apiPost("/api/diaryEntries", JSON.stringify({ gameId: game?.id, gameStatus: newGameLog.gameStatus, rating: newGameLog.rating, date: date }));
      const logPost = apiClient.apiPost("/api/gameLogs", JSON.stringify({ gameId: game?.id, gameStatus: newGameLog.gameStatus, rating: newGameLog.rating }));

      await Promise.all([
        diaryPost,
        logPost,
      ])

      handleChange(newGameLog.gameStatus, newGameLog.rating);

      if (review != null && review.length > 0) {
        const reviewPost = await apiClient.apiPost("/api/reviews", JSON.stringify({ review: review, gameId: game?.id, rating: newGameLog.rating, date }));
      }

      setDisableButton(false);
      handleClose();
      handleSaveAlert();
      setGameLog(new GameLog());
      setDate(new Date());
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
              <GameLogSelect gameLog={newGameLog} handleChange={handleStatusChange} menuProps={menuProps} />
            </Box>
            <Box sx={{ display: 'flex', alignItems: 'center' }}>
              <GameRating gameLog={newGameLog} handleChange={handleRatingChange} />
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
