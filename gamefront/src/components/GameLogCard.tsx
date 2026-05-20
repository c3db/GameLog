import { useEffect, useState } from "react";
import ApiClient from "../api/ApiClient";
import type { Game } from "../models/Game";
import { GameLog } from "../models/GameLog";
import { Box, Button, Card, Typography, type SelectChangeEvent } from "@mui/material";
import { GameStatusTypes, type GameStatus } from "../models/GameStatusTypes";
import type { RatingStats } from "../models/RatingStats";
import StarIcon from '@mui/icons-material/Star';
import type { Cover } from "../models/Cover";
import GameLogSelect from "./GameLogSelect";
import GameRating from "./GameRating";
import GameLogDialog from "./GameLogDialog";
import { useAuth } from "./Auth";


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

  const handleChange = (gameStatus: GameStatus, rating: number) => {
    setGameLog(new GameLog(gameLog.id, game?.id, gameStatus, rating));
    setSave(true);
  }

  const handleGameStatusChange = (gameStatus: SelectChangeEvent<GameStatus>) => {
    setGameLog(new GameLog(gameLog?.id, game?.id, gameStatus.target.value, gameLog?.rating));
    setSave(true);
  }

  const handleSave = async () => {
    setSave(false);
    try {
      if (gameLog.gameStatus == GameStatusTypes.NOT_PLAYED) {
        apiClient.apiDelete("/api/gameStatuses", gameLog.id.toString());
        setGameLog(new GameLog());
        handleSaveAlert();
      } else {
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
  }

  return (
    <Card sx={{ backgroundColor: 'inherit', height: '100%', width: '100%' }}>
      <Box sx={{ display: 'flex', flexDirection: 'row', width: '100%', height: '20%' }}>
        <Box
          sx={{ display: 'flex', width: '100%' }}>
          <GameLogSelect gameLog={gameLog} handleChange={handleGameStatusChange} menuProps={menuProps} />
        </Box>
        <Box sx={{ display: 'flex', alignItems: 'center' }}>
          <GameRating gameLog={gameLog} handleChange={handleRatingChange} />
        </Box>
      </Box>
      <Box>

        {ratingStats?.average && ratingStats.count && <Typography sx={{ color: 'white' }}>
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
        Review or Add To Diary
      </Button>
      <GameLogDialog game={game} handleChange={handleChange} cover={cover}
        coverURL={coverURL} open={open} handleClose={handleClose} menuProps={menuProps}
        handleSaveAlert={handleSaveAlert} handleError={handleError} />
    </Card >
  )
}
