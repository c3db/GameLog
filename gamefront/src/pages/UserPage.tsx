import { Avatar, Box, Grid, Stack, Typography } from "@mui/material"
import { useParams } from "react-router";
import ApiClient from "../api/ApiClient";
import { useEffect, useState } from "react";
import type { User } from "../models/User";
import type { Page } from "../models/Page";
import type { GameLog } from "../models/GameLog";
import type { Game } from "../models/Game";
import GameCardList from "../components/GameCardList";
import { useAuth } from "../components/Auth";

const UserPage = () => {
  const username = useParams().username;
  const { token } = useAuth();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [user, setUser] = useState<User>();
  const [recentGames, setRecentGames] = useState<Game[]>();

  const getData = async () => {
    try {
      const user = await apiClient.apiGet<User>("/api/users", null, new URLSearchParams({ "username": username ?? '' }));
      setUser(user);
      const recentlyPlayed = await apiClient.apiGet<Page<GameLog>>("/api/users/" + user.id + "/recentlyPlayed", null, new URLSearchParams({ "size": '5', "offset": "0", "sort": "date", }));

      let recentGamesPromises: Promise<Game>[] = [];
      recentlyPlayed.content.map((gameLog: GameLog) => {
        recentGamesPromises.push(apiClient.apiGet<Game>("/api/games", gameLog.gameId.toString(), null));
      })

      const [games] = await Promise.all([
        Promise.all(recentGamesPromises)
      ]);

      setRecentGames(games);
    } catch (error) {
      console.log(error);
    }
  }

  useEffect(() => {
    getData();
  }, [])

  return (
    <Box>
      <Grid
        container
        spacing={5}
        sx={{
          alignItems: 'stretch',
          justifyContent: 'center',
          paddingLeft: 5,
          mt: 5
        }}>
        <Avatar sx={{ width: 100, height: 100 }} />
        <Typography variant="h5">
          {username}
        </Typography>

        <Stack direction={"row"}>
          {recentGames != undefined && recentGames.length > 0 &&
            <GameCardList games={recentGames} handleError={() => { }} title="Recently Played" link={null} />}
        </Stack>
      </Grid>
    </Box >
  )
}

export default UserPage;
