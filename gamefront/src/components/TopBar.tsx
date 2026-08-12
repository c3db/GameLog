import { AppBar, Avatar, Box, Button, Grid, Menu, MenuItem, Stack, TextField } from "@mui/material";
import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router";
import { Colors } from "../Colors";
import { useAuth } from "./Auth";
import { useAlert } from "../AlertProvider";
import ApiClient from "../api/ApiClient";
import type { SteamUser } from "../models/SteamUser";
import type { SteamPlayers } from "../models/SteamPlayers";
import type { Response } from "../models/Response";
import type { User } from "../models/User";
import MenuIcon from '@mui/icons-material/Menu';
import SteamDialog from "./SteamDialog";

export default function TopBar() {
  const { username } = useAuth();
  const { isAuthenticated } = useAuth();
  const { token } = useAuth();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const { logout } = useAuth();
  const { setAlert } = useAlert();
  const [search, setSearch] = useState("");
  const [anchor, setAnchor] = useState<null | HTMLElement>(null);
  const open = Boolean(anchor);
  const [dialogOpen, setDialogOpen] = useState(false);
  const [steamUser, setSteamUser] = useState<SteamUser>();
  const navigate = useNavigate();

  const handleClick = (event: React.MouseEvent<HTMLButtonElement>) => {
    setAnchor(event.currentTarget);
  };
  const handleLogOut = () => {
    logout();
    setAnchor(null);
  };

  const handleProfile = () => {
    navigate("/user/" + username);
    setAnchor(null);
  }

  const handleSteam = () => {
    setDialogOpen(true);
    setAnchor(null);
  };

  const handleClose = () => {
    setAnchor(null);
    setDialogOpen(false);
  };

  const getData = async () => {
    try {
      const user = await apiClient.apiGet<User>("/api/users", null, new URLSearchParams({ "username": username ?? '' }));
      if (user.steamid != null) {
        const steamResponse = await apiClient.apiGet<Response<SteamPlayers>>("/api/steam/user", user.steamid.toString(), null);
        setSteamUser(steamResponse.response.players.at(0));
      }
    } catch (error) {
    }
  }

  useEffect(() => {
    getData();
  }, [username])

  return (
    <Box sx={{ flexGrow: 1 }}>
      <AppBar position="fixed" sx={{ background: Colors.background }}>
        <Grid container spacing={3} sx={{ justifyContent: 'space-between', alignItems: 'center', ml: 1 }}>
          <Link to={"/"}>
            GameLog
          </Link>

          {isAuthenticated &&
            <Stack direction={'row'} spacing={1} sx={{ alignItems: 'center' }}>
              <TextField placeholder='Search' sx={{ mb: 1, input: { color: 'white' } }} onChange={(e) => {
                setSearch(e.target.value);
              }} onKeyDown={(e) => {
                if (e.key == 'Enter' && search.length != 0) {
                  navigate('/search/' + search.replace(/ /g, '+'));
                }
              }} />
              <Button onClick={() => {
                navigate("/user/" + username);
              }}>
                <Avatar src={steamUser?.avatarfull} />
              </Button>

              <Button
                aria-haspopup="true"
                onClick={handleClick}
              >
                <MenuIcon />
              </Button>
              <Menu
                anchorEl={anchor}
                open={open}
                onClose={handleClose}
              >
                <MenuItem onClick={handleProfile}>Profile</MenuItem>
                <MenuItem onClick={handleSteam}>Steam</MenuItem>
                <MenuItem onClick={handleLogOut}>Logout</MenuItem>
              </Menu>
            </Stack>
          }
        </Grid>
      </AppBar>
      <SteamDialog open={dialogOpen} handleClose={handleClose} />
    </Box >
  )
}
