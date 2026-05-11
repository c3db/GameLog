import { useEffect, useState } from "react";
import { useNavigate } from "react-router";
import { jwtDecode, type JwtPayload } from "jwt-decode";
import Box from '@mui/material/Box';
import TopBar from "../components/TopBar";
import ApiClient from "../api/ApiClient";
import { PopularGame } from "../models/PopularGame";
import type { Game } from "../models/Game";

const Home = () => {
  const token = localStorage.getItem("authKey");
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [expirationDate, setExpirationDate] = useState("");
  const [isAdmin, setIsAdmin] = useState(false);
  const [limit, setLimir] = useState(10);
  const [offset, setOffset] = useState(0);
  const [games, setGames] = useState<Game[]>();
  const navigate = useNavigate();

  const getData = async () => {
    try {
      const popularGames = await apiClient.apiGet<PopularGame[]>("/api/games/popular", null, new URLSearchParams({ "limit": limit.toString(), "offset": offset.toString() }));
      let gamePromises: Promise<Game>[] = [];
      popularGames.map((game: PopularGame) => {
        gamePromises.push(apiClient.apiGet<Game>("/api/games", game.game_id.toString(), null));
      })

      const games = await Promise.all(
        gamePromises
      );

      setGames(games);
    } catch (error) {
      console.log(error);
    }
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
    checkLogin();
    getData();
  }, [navigate])



  return (
    <Box>
      <TopBar />
    </Box>
  )
}

export default Home;
