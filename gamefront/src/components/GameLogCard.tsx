import { useEffect, useState } from "react";
import ApiClient from "../api/ApiClient";
import type { Game } from "../models/Game";
import { GameLog } from "../models/GameLog";
import { Box, Button, Card, MenuItem, Rating, Select, Typography, type SelectChangeEvent } from "@mui/material";
import { GameStatusTypes, type GameStatus, GameStatusLabels } from "../models/GameStatusTypes";
import type { RatingStats } from "../models/RatingStats";
import MenuProps from "@mui/material/Menu";
import StarIcon from '@mui/icons-material/Star';

const ITEM_HEIGHT = 48;
const ITEM_PADDING_TOP = 8;
const menuProps: Partial<typeof MenuProps> = {
  PaperProps: {
    style: {
      maxHeight: ITEM_HEIGHT * 4.5 + ITEM_PADDING_TOP,
      width: 250,
      backgroundColor: 'inherit',
      color: 'white',
    },
  },
};

export default function GameLogCard({ game }: { game: Game | undefined }) {
  const token = localStorage.getItem("authKey");
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [gameLog, setGameLog] = useState<GameLog>(new GameLog());
  const [ratingStats, setRatingStats] = useState<RatingStats>();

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

  return (
    <Card sx={{ backgroundColor: 'inherit', height: '100%', width: '100%' }}>
      <Box sx={{ display: 'flex', flexDirection: 'row', width: '100%', height: '20%' }}>
        <Box
          sx={{ display: 'flex', width: '100%' }}>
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
                sx={{ backgroundColor: '#283044' }}
                key={statusType}
                value={statusType}>
                {GameStatusLabels[statusType]}
              </MenuItem>
            ))},
          </Select>
        </Box>
        <Box sx={{ display: 'flex', alignItems: 'center' }}>
          <Rating
            value={gameLog.rating}
            sx={{}}
            onChange={(event, newValue) => {
              handleRatingChange(newValue);
            }}></Rating>
        </Box>
      </Box>
      <Box>
        <Typography sx={{ color: 'white' }}>
          {ratingStats?.average} <StarIcon /> {ratingStats?.count}
        </Typography>
      </Box>
      <Button fullWidth variant="contained" onClick={handleSave}>
        Save
      </Button>
    </Card >
  )
}
