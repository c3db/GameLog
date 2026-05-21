import { Avatar, Box, Grid, Paper, Stack, Tabs, Typography } from "@mui/material"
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
  const name = useParams().username;
  const { token } = useAuth();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [user, setUser] = useState<User>();
  const [gamesLogged, setGamesLogged] = useState<number>(0);
  const [recentGames, setRecentGames] = useState<Game[]>();
  const [tab, setTab] = useState<string>('profile');
  const size = 7;

  const getData = async () => {
    try {
      const user = await apiClient.apiGet<User>("/api/users", null, new URLSearchParams({ "username": name ?? '' }));
      setUser(user);
      const recentlyPlayed = await apiClient.apiGet<Page<GameLog>>("/api/users/" + user.id + "/recentlyPlayed", null, new URLSearchParams({ "size": size.toString(), "offset": "0", "sort": "date", }));
      setGamesLogged(recentlyPlayed.totalElements);

      let recentGamesPromises: Promise<Game>[] = [];
      recentlyPlayed.content.map((gameLog: GameLog) => {
        recentGamesPromises.push(apiClient.apiGet<Game>("/api/games", gameLog.gameId.toString(), null));
      })

      const [games] = await Promise.all([
        Promise.all(recentGamesPromises),
      ]);

      setRecentGames(games);
    } catch (error) {
      console.log(error);
    }
  }

  useEffect(() => {
    getData();
  }, [name])

  return (
    <Box>
      <Grid
        container
        spacing={5}
        sx={{
          alignItems: 'flex-start',
          justifyContent: 'center',
        }}>
        <Stack direction={"column"}>
          <Stack direction={"row"} sx={{ width: '60vw', justifyContent: 'space-between', alignItems: 'center' }}>
            <Box sx={{ display: 'flex', alignItems: 'center', gap: 2 }}>
              <Avatar sx={{ width: 100, height: 100 }} />
              {name}
            </Box>
            <Typography variant="h5">
              {gamesLogged} Games Logged
            </Typography>
          </Stack>

          <Stack direction={"column"} sx={{ m: 10 }}>
            <Tabs>
            </Tabs>

            {recentGames != undefined && recentGames.length > 0 &&
              <GameCardList games={recentGames} handleError={() => { }} title="Recently Played" link={null} />}
          </Stack>
        </Stack>
      </Grid>
    </Box >
  )
}

export default UserPage;
