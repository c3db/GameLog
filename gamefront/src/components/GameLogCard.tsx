import { useEffect, useState } from "react";
import ApiClient from "../api/ApiClient";
import type { Game } from "../models/Game";
import { GameLog } from "../models/GameLog";
import { Box, Button, Card, Typography, type SelectChangeEvent } from "@mui/material";
import type { RatingStats } from "../models/RatingStats";
import StarIcon from '@mui/icons-material/Star';
import type { Cover } from "../models/Cover";
import GameLogSelect from "./GameLogSelect";
import GameRating from "./GameRating";
import GameLogDialog from "./GameLogDialog";
import { useAuth } from "./Auth";
import { GameStatus, type GameStatusTypes } from "../models/GameStatusTypes";


const ITEM_HEIGHT = 48;
const ITEM_PADDING_TOP = 8;
const menuProps = {
  Paper: {
    sx: {
      maxHeight: ITEM_HEIGHT * 4.5 + ITEM_PADDING_TOP,
      width: 250,
    }
  },
};
type Props = {
  game: Game | undefined,
  cover: Cover | undefined,
  handleSaveAlert: () => void,
  handleError: (e: any) => void,
}
export default function GameLogCard({ game, cover, handleSaveAlert, handleError }: Props) {
  const { token } = useAuth();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [gameLog, setGameLog] = useState<GameLog>(new GameLog());
  const [ratingStats, setRatingStats] = useState<RatingStats>();
  const [open, setOpen] = useState(false);
  const [save, setSave] = useState(false);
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
      if (gamelogReceived != null) {
        setGameLog(gamelogReceived);
      }
      setRatingStats(ratingStats);
    } catch (error) {
      handleError(error);
    }
  }

  useEffect(() => {
    getData();
  }, [game])

  const handleChange = (gameStatus: GameStatusTypes, rating: number) => {
    setGameLog(new GameLog(gameLog.id, game?.id, gameStatus, rating));
    setSave(true);
  }

  const handleGameStatusChange = (gameStatus: SelectChangeEvent<GameStatusTypes>) => {
    setGameLog(new GameLog(gameLog?.id, game?.id, gameStatus.target.value, gameLog?.rating));
    setSave(true);
  }

  const handleSave = async () => {
    setSave(false);
    try {
      if (gameLog.gameStatus == GameStatus.NOT_PLAYED) {
        apiClient.apiDelete("/api/gameStatuses", gameLog.id.toString());
        setGameLog(new GameLog());
        handleSaveAlert();
      } else {
        if (gameLog.gameStatus == GameStatus.BACKLOG)
          gameLog.rating = 0;
        await apiClient.apiPost<JSON>("/api/gameLogs", JSON.stringify({ gameId: game?.id, gameStatus: gameLog.gameStatus, rating: gameLog.rating }));
        handleSaveAlert();
      }
    } catch (error) {
      handleError(error);
    }
  }

  const handleRatingChange = (newValue: number | null) => {
    setGameLog(new GameLog(gameLog.id, game?.id, gameLog.gameStatus, newValue ?? 0));
    setSave(true);
  }

  const handleOpen = () => {
    setOpen(true);
  }

  const handleClose = () => {
    setOpen(false);
    setSave(false);
  }

  return (
    <Card sx={{ backgroundColor: 'inherit', width: '100%' }}>
      <Box sx={{ display: 'flex', flexDirection: 'row', width: '100%', height: '20%' }}>
        <Box
          sx={{ display: 'flex', width: '100%' }}>
          <GameLogSelect gameLog={gameLog} handleChange={handleGameStatusChange} diary={false} />
        </Box>
        <Box sx={{ display: 'flex', alignItems: 'center' }}>
          <GameRating gameLog={gameLog} handleChange={handleRatingChange} />
        </Box>
      </Box>
      <Box>

        {ratingStats != undefined && ratingStats.count > 0 && <Typography sx={{ color: 'white' }}>
          Average {ratingStats?.average} <StarIcon /> from {ratingStats?.count ?? 0} ratings
        </Typography>}
      </Box>
      {!save && <Button fullWidth variant="outlined">
        Save
      </Button>}
      {save &&
        <Button fullWidth variant="contained" onClick={handleSave}>
          Save
        </Button>
      }
      <Button fullWidth variant="contained" onClick={handleOpen}>
        Log and Review
      </Button>

      <GameLogDialog game={game} handleChange={handleChange} cover={cover}
        coverURL={coverURL} open={open} handleClose={handleClose}
        handleSaveAlert={handleSaveAlert} handleError={handleError} />
    </Card >
  )
}
