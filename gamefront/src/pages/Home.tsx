import { useEffect, useState } from "react";
import { useNavigate } from "react-router";
import { jwtDecode, type JwtPayload } from "jwt-decode";
import Box from '@mui/material/Box';
import TextField from "@mui/material/TextField";

const Home = () => {
  const [token, setToken] = useState("");
  const [expirationDate, setExpirationDate] = useState("");
  const [isAdmin, setIsAdmin] = useState(false);
  const [search, setSearch] = useState("");
  const navigate = useNavigate();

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

  useEffect(() => {
    const storedToken = localStorage.getItem("authKey");

    if (!storedToken) {
      navigate("/login");
      localStorage.clear();
      return;
    }

    const decodedToken = jwtDecode(storedToken);
    setToken(storedToken);
    setIsAdmin(decodedToken.isAdmin ?? false);

    checkDate(decodedToken);

  }, [navigate])



  return (
    <Box
      sx={{
        display: 'flex',
        justifyContent: 'center',
        alignItems: 'center',
        minHeight: '100vh',
        width: '100vw',
        position: 'relative'
      }}>
      <TextField placeholder='Search' sx={{ mb: 1, input: { color: 'white' } }} onChange={(e) => {
        setSearch(e.target.value);
      }} onKeyDown={(e) => {
        if (e.key == 'Enter') {
          navigate('/search/' + search.replace('/ /g', '-'));
        }
      }} />
    </Box>
  )
}

export default Home;
