import { useEffect, useState } from "react";
import { useNavigate } from "react-router";
import { jwtDecode, type JwtPayload } from "jwt-decode";
import Box from '@mui/material/Box';
import TopBar from "../components/TopBar";
import ApiClient from "../api/ApiClient";
import { PopularGame } from "../models/PopularGame";
import type { Game } from "../models/Game";
import GameCardList from "../components/GameCardList";
import { Stack } from "@mui/material";
import type { Page } from "../models/Page";
import { useAuth } from "../components/Auth";

const Home = () => {
  const { token } = useAuth();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [isAdmin, setIsAdmin] = useState(false);
  const [limit, setLimit] = useState(10);
  const [offset, setOffset] = useState(0);
  const [games, setGames] = useState<Game[]>();
  const [gamesIGDB, setGamesIGDB] = useState<Game[]>();
  const [errorMessage, setMessage] = useState("");
  const size = '10';
  const navigate = useNavigate();
  const [alert, setAlert] = useState(false);

  const getData = async () => {
    try {
      const popularGamesPromise = apiClient.apiGet<Page<number[]>>("/api/ratings/popularGames", null, new URLSearchParams({ "size": size, "offset": '0' }));
      const popularGamesIGDBPromise = apiClient.apiGet<PopularGame[]>("/api/games/popular", null, new URLSearchParams({ "limit": limit.toString(), "offset": offset.toString() }));

      const [popularGames, popularGamesIGDB] = await Promise.all([
        popularGamesPromise,
        popularGamesIGDBPromise
      ])

      let gamePromises: Promise<Game>[] = [];
      let igdbGamePromises: Promise<Game>[] = [];

      popularGames.content.map((game: number[]) => {
        gamePromises.push(apiClient.apiGet<Game>("/api/games", game[0].toString(), null));
      })
      popularGamesIGDB.map((game: PopularGame) => {
        igdbGamePromises.push(apiClient.apiGet<Game>("/api/games", game.game_id.toString(), null));
      })

      const [games, igdbGames] = await Promise.all([
        Promise.all(gamePromises),
        Promise.all(igdbGamePromises)
      ]);

      console.log(igdbGames);

      setGames(games);
      setGamesIGDB(igdbGames);
    } catch (error) {
      console.log(error);
      handleError(error);
    }
  }

  function handleError(error: any) {
    let errorMessage: string = "";
    if (error instanceof Error) {
      errorMessage = error.message;
    }
    setMessage(errorMessage);
    setAlert(true);
    setTimeout(() => setAlert(false), 3000);
  }

  function checkDate(decodedToken: JwtPayload) {
    if (!decodedToken.exp) {
      navigate("/login");
      localStorage.clear();
      return;
    }

    const expirationDate: Date = new Date(decodedToken.exp * 1000);
    if (expirationDate < new Date()) {
      navigate("/login");
      localStorage.clear();
    }
  }


  function checkLogin() {
    const storedToken = localStorage.getItem("authKey");

    if (!storedToken) {
      navigate("/login");
      localStorage.clear();
      return;
    }

    const decodedToken = jwtDecode(storedToken);
    setIsAdmin(decodedToken.isAdmin ?? false);

    checkDate(decodedToken);
  }

  useEffect(() => {
    getData();
  }, [navigate])



  return (
    <Box>
      <Stack direction={'column'} spacing={3} sx={{ display: 'flex', justifyContent: 'center', alignItems: 'center', flexWrap: 'wrap' }} >
        {games != undefined && games?.length > 0 &&
          <GameCardList games={games} handleError={handleError} title="Popular on GameLog" link={"/popular"} />}

        {gamesIGDB != undefined && gamesIGDB.length > 0 &&
          <GameCardList games={gamesIGDB} handleError={handleError} title="Popular on IGDB" link={null} />}

      </Stack>
    </Box>
  )
}

export default Home;
