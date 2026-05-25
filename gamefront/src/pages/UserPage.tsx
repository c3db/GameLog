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
import UserTabs from "../components/UserTabs";
import { TabEnum, type TabType } from "../models/TabsEnum";
import { useAlert } from "../AlertProvider";
import type { SteamUser } from "../models/SteamUser";
import type { Response } from "../models/Response";
import type { SteamPlayers } from "../models/SteamPlayers";


const UserPage = () => {
  const name = useParams().username;
  const { token } = useAuth();
  const { setAlert } = useAlert();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [user, setUser] = useState<User>();
  const [steamUser, setSteamUser] = useState<SteamUser>();
  const [gamesLogged, setGamesLogged] = useState<number>(0);
  const [recentGames, setRecentGames] = useState<Game[]>();
  const [steamGames, setSteamGames] = useState<Game[]>();
  const [tab, setTab] = useState<TabType>(TabEnum.profile);
  const size = 7;

  const getData = async () => {
    try {
      const user = await apiClient.apiGet<User>("/api/users", null, new URLSearchParams({ "username": name ?? '' }));
      setUser(user);
      let steamGamesResponse = null;
      if (user.steamid != null) {
        const steamResponse = await apiClient.apiGet<Response<SteamPlayers>>("/api/steam/user", user.steamid.toString(), null);
        setSteamUser(steamResponse.response.players.at(0));
        steamGamesResponse = apiClient.apiGet<Game[]>("/api/steam/recentlyPlayed", null, null);
      }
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

      if (steamGamesResponse != null) {
        const [steamGames] = await Promise.all([
          steamGamesResponse,
        ]);
        setSteamGames(steamGames);
      }
    } catch (error) {
      setAlert(error, 3000, 'error');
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
              <Avatar
                src={steamUser?.avatarfull}
                sx={{ width: 100, height: 100 }} />
              {name}
            </Box>
            <Typography variant="h5">
              {gamesLogged} Games Logged
            </Typography>
          </Stack>

          <Stack direction={"column"} spacing={5} sx={{ justifyContent: 'center' }}>
            <UserTabs username={name ?? ''} value={tab} />

            {steamGames != undefined && steamGames.length > 0 &&
              <GameCardList games={steamGames} handleError={() => { }} title="Recently played on Steam" link={null} />}

            {recentGames != undefined && recentGames.length > 0 &&
              <GameCardList games={recentGames} handleError={() => { }} title="Recently Played" link={null} />}
          </Stack>
        </Stack>
      </Grid>
    </Box >
  )
}

export default UserPage;
