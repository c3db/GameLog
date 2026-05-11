import { AppBar, Box, Grid, Stack, TextField, Typography } from "@mui/material";
import ApiClient from "../api/ApiClient";
import { useState } from "react";
import { useNavigate } from "react-router";
import { Colors } from "../Colors";

export default function TopBar() {
  const token = localStorage.getItem("authKey");
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [search, setSearch] = useState("");
  const navigate = useNavigate();

  return (
    <Box sx={{ flexGrow: 1 }}>
      <AppBar position="fixed" sx={{ background: Colors.background }}>
        <Grid container spacing={3} sx={{ justifyContent: 'space-between' }}>
          <Typography
            variant="h6"
            noWrap
            component="div"
            sx={{ display: { xs: 'none', sm: 'block' } }}
          >
            GameLog
          </Typography>
          <TextField placeholder='Search' sx={{ mb: 1, input: { color: 'white' } }} onChange={(e) => {
            setSearch(e.target.value);
          }} onKeyDown={(e) => {
            if (e.key == 'Enter') {
              navigate('/search/' + search.replace(/ /g, '+'));
            }
          }} />
        </Grid>
      </AppBar>
    </Box >
  )
}
