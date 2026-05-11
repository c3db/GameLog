import { Avatar, Box, Paper, Rating, Stack, Typography } from "@mui/material";
import type { Review } from "../models/Review";
import { Colors } from "../Colors";
import ApiClient from "../api/ApiClient";
import type { User } from "../models/User";
import { useEffect, useState } from "react";

type Props = {
  review: Review | undefined,
  handleError: (e: any) => void;
}
export default function ReviewComponent({ review, handleError }: Props) {
  const token = localStorage.getItem("authKey");
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [user, setUser] = useState<User>();
  const [rating, setRating] = useState(review?.rating ?? 0);

  const getData = async () => {
    try {
      if (!review?.userId) {
        return null;
      }
      const userPromise = apiClient.apiGet<User>("/api/users", review?.userId.toString(), null);

      const [userData] = await Promise.all([
        userPromise
      ]);

      setUser(userData);
    } catch (error) {
      handleError(error);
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
          <Avatar />
          <Typography variant="body1" sx={{ width: '40vw', textAlign: 'start', alignSelf: 'center', ml: 1 }}>
            {'Review by ' + (user?.username ?? '')}
          </Typography>
          <Rating value={rating} readOnly />
        </Stack>
        <Box sx={{ ml: 10 }}>
          <Typography variant="body1" sx={{ textAlign: 'start', width: '90%', overflowWrap: 'anywhere' }}>
            {review?.review}
          </Typography>
        </Box>
      </Stack>
    </Paper>
  )
}
