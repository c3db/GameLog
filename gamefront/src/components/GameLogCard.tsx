import { useEffect, useState } from "react";
import ApiClient from "../api/ApiClient";
import type { Game } from "../models/Game";
import { GameLog } from "../models/GameLog";
import { Box, Button, Card, Typography, type SelectChangeEvent } from "@mui/material";
import { GameStatusTypes } from "../models/GameStatusTypes";
import type { RatingStats } from "../models/RatingStats";
import StarIcon from '@mui/icons-material/Star';
import type { Cover } from "../models/Cover";
import GameLogSelect from "./GameLogSelect";
import GameRating from "./GameRating";
import GameLogDialog from "./GameLogDialog";


const ITEM_HEIGHT = 48;
const ITEM_PADDING_TOP = 8;
const menuProps = {
  PaperProps: {
    sx: {
      maxHeight: ITEM_HEIGHT * 4.5 + ITEM_PADDING_TOP,
      width: 250,
      boxShadow: 'none',
      overflow: 'hidden',
      borderRadius: 1,
    }
  },
};
export default function GameLogCard({ game, cover }: { game: Game | undefined, cover: Cover | undefined }) {
  const token = localStorage.getItem("authKey");
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [gameLog, setGameLog] = useState<GameLog>(new GameLog());
  const [ratingStats, setRatingStats] = useState<RatingStats>();
  const [open, setOpen] = useState(false);
  const coverURL = "https://images.igdb.com/igdb/image/upload/t_cover_small/";

  const getData = async () => {
    if (typeof game === "undefined") {
      return null;
    }
    try {
      const gameLogPromise = apiClient.apiGet<GameLog>("/api/gameLogs", game.id.toString(), null);
      const ratingPromise = apiClient.apiGet<RatingStats>("/api/games/" + game.id + "/ratings", null, null);

      const [gamelogReceived, ratingStats] = await Promise.all([
        gameLogPromise,
        ratingPromise
      ])
      setGameLog(gamelogReceived);
      setRatingStats(ratingStats);
    } catch (error) {

    }
  }

  useEffect(() => {
    getData();
  }, [game])

  const handleChange = (gameStatus: SelectChangeEvent<typeof GameStatusTypes[keyof typeof GameStatusTypes]>) => {
    setGameLog(new GameLog(gameStatus.target.value, gameLog?.rating));
  }

  const handleSave = async () => {
    try {
      if (gameLog.gameStatusType == GameStatusTypes.NOT_PLAYED) {
        gameLog.setRating(0);
        setGameLog(new GameLog(gameLog.gameStatusType, gameLog.rating));
      }
      await apiClient.apiPost<JSON>("/api/gameLogs", JSON.stringify({ gameId: game?.id, gameStatusType: gameLog.gameStatusType, rating: gameLog.rating }));
    } catch (error) {
    }
  }

  const handleRatingChange = (newValue: number | null) => {
    setGameLog(new GameLog(gameLog.gameStatusType, newValue ?? 0));
  }

  const handleOpen = () => {
    setOpen(true);
  }

  const handleClose = () => {
    setOpen(false);
  }

  return (
    <Card sx={{ backgroundColor: 'inherit', height: '100%', width: '100%' }}>
      <Box sx={{ display: 'flex', flexDirection: 'row', width: '100%', height: '20%' }}>
        <Box
          sx={{ display: 'flex', width: '100%' }}>
          <GameLogSelect gameLog={gameLog} handleChange={handleChange} menuProps={menuProps} />
        </Box>
        <Box sx={{ display: 'flex', alignItems: 'center' }}>
          <GameRating gameLog={gameLog} handleChange={handleRatingChange} />
        </Box>
      </Box>
      <Box>
        <Typography sx={{ color: 'white' }}>
          avg {ratingStats?.average} <StarIcon /> from {ratingStats?.count ?? 0} ratings
        </Typography>
      </Box>
      <Button fullWidth variant="contained" onClick={handleSave}>
        Save
      </Button>
      <Button fullWidth variant="contained" onClick={handleOpen}>
        Log
      </Button>
      <GameLogDialog gameLog={gameLog} cover={cover} coverURL={coverURL} open={open} handleClose={handleClose} handleChange={handleChange} menuProps={menuProps} handleRatingChange={handleRatingChange} />
    </Card >
  )
}
