import { Box, Pagination, Paper, Typography } from "@mui/material";
import { useEffect, useState } from "react";
import { Page } from "../models/Page";
import { Review } from "../models/Review";
import ApiClient from "../api/ApiClient";
import { useAuth } from "./Auth";
import type { Game } from "../models/Game";
import ReviewComponent from "./ReviewComponent";

type Props = {
  game: Game | undefined,
  reviews: Page<Review> | undefined,
  size: number,
  title: string,
  setReviews: (e: Page<Review>) => void,
  handleError: (e: any) => void,
}
export default function ReviewPagination({ game, reviews, size, title, setReviews, handleError }: Props) {
  const { token } = useAuth();
  const [userPage, setUserPage] = useState(0);
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");

  const handleChangePage = async (event: React.ChangeEvent<unknown> | null, value: number) => {
    setUserPage(value - 1);
    const userReviews = await apiClient.apiGet<Page<Review>>("/api/reviews/game", game?.id.toString() ?? '', new URLSearchParams({ "sort": "date,desc", "size": size.toString(), "page": (value - 1).toString() }));
    setReviews(new Page<Review>(userReviews.content, userReviews.size, userReviews.totalElements, userReviews.totalPages, userReviews.content.length === 0 ? true : userReviews?.last));
  }

  function deleteReview(review: Review) {
    if (reviews == undefined)
      return;
    handleChangePage(null, userPage);
  }

  return (
    <Box sx={{ mt: "auto" }}>
      {reviews?.content.length != 0 &&
        <Paper elevation={2} sx={{ backgroundColor: 'inherit', color: 'inherit' }}>
          <Typography variant="h6" sx={{ textAlign: 'start' }}>
            {title}
          </Typography>

          <ReviewComponent review={reviews?.content.at(0)} handleError={handleError} deleteReview={deleteReview} allowEdit={true} />

          <Box sx={{ display: 'flex', justifyContent: 'center' }}>
            <Pagination count={reviews?.totalPages} page={userPage + 1} color="primary" sx={{ color: 'white' }}
              onChange={(handleChangePage)} />
          </Box>
        </Paper>
      }
    </Box>

  )
}
