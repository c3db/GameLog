import { Dialog, DialogContent, DialogTitle, TextField } from "@mui/material";
import ApiClient from "../api/ApiClient";
import { useAuth } from "./Auth";
import { Colors } from "../Colors";
import { useState } from "react";
import { useAlert } from "../AlertProvider";

type Props = {
  open: boolean,
  handleClose: () => void,
};
export default function SteamDialog({ open, handleClose }: Props) {
  const { token } = useAuth();
  const { setAlert } = useAlert();
  const [steamid, setSteamId] = useState<string>();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");

  const postData = async () => {
    try {
      await apiClient.apiPost<JSON>("/api/steam", JSON.stringify({ "steamid": steamid }));
      handleClose();
      setAlert("Saved!", 3000, 'success');
    } catch (error) {
      setAlert(error, 3000, 'error');
    }
  }

  return (
    <Dialog open={open} onClose={handleClose}>
      <DialogTitle sx={{ backgroundColor: Colors.background, color: 'white' }}>Steam</DialogTitle>
      <DialogContent sx={{ backgroundColor: Colors.background }}>
        <TextField placeholder="Add steamid" sx={{ input: { color: 'white' } }}
          onChange={(e) => {
            setSteamId(e.target.value);
          }} onKeyDown={(e) => {
            if (e.key == 'Enter' && steamid?.length != null) {
              postData();
            }
          }}
        />
      </DialogContent>
    </Dialog>
  )
}
