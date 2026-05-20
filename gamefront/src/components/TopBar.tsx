import { AppBar, Avatar, Box, Button, Grid, Stack, TextField } from "@mui/material";
import ApiClient from "../api/ApiClient";
import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router";
import { Colors } from "../Colors";
import { useAuth } from "./Auth";

export default function TopBar() {
  const { token } = useAuth();
  const { username } = useAuth();
  const { isAuthenticated } = useAuth();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [search, setSearch] = useState("");
  const navigate = useNavigate();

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
                if (e.key == 'Enter') {
                  navigate('/search/' + search.replace(/ /g, '+'));
                }
              }} />
              <Button onClick={() => {
                navigate("/user/" + username);
              }}>
                <Avatar />
              </Button>
            </Stack>
          }
        </Grid>
      </AppBar>
    </Box >
  )
}
