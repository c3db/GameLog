import { Avatar, Button, Paper, Rating, Stack, Typography } from "@mui/material";
import type { Review } from "../models/Review";
import { Colors } from "../Colors";
import ApiClient from "../api/ApiClient";
import type { User } from "../models/User";
import { useEffect, useState } from "react";
import { useAuth } from "./Auth";
import { useNavigate } from "react-router";
import type { SteamPlayers } from "../models/SteamPlayers";
import type { SteamUser } from "../models/SteamUser";
import type { Response } from "../models/Response";

type Props = {
  review: Review | undefined,
  handleError: (e: any) => void;
  allowEdit: boolean | undefined;
  deleteReview: ((e: Review) => void) | undefined;
}
export default function ReviewComponent({ review, handleError, allowEdit, deleteReview }: Props) {
  const { token } = useAuth();
  const { username } = useAuth();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [user, setUser] = useState<User>();
  const [steamUser, setSteamUser] = useState<SteamUser>();
  const [rating, setRating] = useState(review?.rating ?? 0);
  const navigate = useNavigate();

  const getData = async () => {
    try {
      if (!review?.userId) {
        return null;
      }
      const userPromise = apiClient.apiGet<User>("/api/users", review?.userId.toString(), null);

      const [userData] = await Promise.all([
        userPromise
      ]);

      if (userData.steamid != null) {
        const steamResponse = await apiClient.apiGet<Response<SteamPlayers>>("/api/steam/user", userData.steamid.toString(), null);
        setSteamUser(steamResponse.response.players.at(0));
      }

      setUser(userData);
    } catch (error) {
      handleError(error);
    }
  }

  const handleDelete = async () => {
    if (allowEdit && deleteReview != undefined) {
      try {
        if (review != undefined && review.id != null) {
          await apiClient.apiDelete("/api/reviews", review.id.toString());
          deleteReview(review);
        }
      } catch (error) {
        handleError(error);
      }
    }
  }

  useEffect(() => {
    getData();
    setRating(review?.rating ?? 0);
  }, [review])

  return (

    <Paper elevation={3} sx={{ backgroundColor: Colors.background, color: "white", width: '40vw', mb: 2 }}>
      <Stack>
        <Stack direction={"row"}>
          <Button onClick={() => {
            navigate("/users/" + user?.username);
          }}>
            <Avatar src={steamUser?.avatarfull} />
          </Button>
          <Typography variant="body1" sx={{ width: '40vw', textAlign: 'start', alignSelf: 'center', ml: 1 }}>
            {'Review by ' + (user?.username ?? '')}
          </Typography>
          <Rating value={rating} readOnly />
        </Stack>
        <Stack direction={"row"} sx={{ ml: 10 }}>
          <Typography variant="body1" sx={{ textAlign: 'start', width: '90%', overflowWrap: 'anywhere' }}>
            {review?.review}
          </Typography>
          {username == user?.username && allowEdit &&
            < Button onClick={handleDelete}>
              Delete
            </Button>}
        </Stack>
      </Stack>
    </Paper >
  )
}
