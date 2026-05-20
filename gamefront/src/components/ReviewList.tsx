import { Box, Paper, Typography } from "@mui/material";
import { Page } from "../models/Page"
import type { Review } from "../models/Review"
import ReviewComponent from "./ReviewComponent";
import { Link } from "react-router";
import type { Game } from "../models/Game";

type Props = {
  game: Game | undefined,
  reviews: Page<Review> | undefined,
  setReviews: (e: Page<Review>) => void;
  size: number,
  title: string,
  handleError: (e: any) => void,
};
export default function ReviewList({ game, reviews, setReviews, size, title, handleError }: Props) {
  function deleteReview(review: Review) {
    if (reviews == undefined)
      return;
    const index = reviews?.content.indexOf(review, 0);
    if (index != undefined && index > -1) {
      reviews.content.splice(index, 1);
    }
    const newTotal = Math.max(0, reviews.totalElements - 1);
    setReviews(new Page<Review>(reviews.content, reviews.size, Math.max(0, reviews?.totalElements - 1), Math.ceil(newTotal / reviews?.size), reviews?.content.length === 0 ? true : reviews?.last));
  }

  return (
    <Box sx={{ mt: "auto" }}>
      {reviews?.content.length != 0 &&
        <Paper elevation={2} sx={{ backgroundColor: 'inherit', color: 'inherit' }}>
          <Typography variant="h6" sx={{ textAlign: 'start', mb: 1 }}>
            {title}
          </Typography>

          {reviews != undefined && reviews.content.map((review) => {
            return <ReviewComponent key={review.id} review={review} handleError={handleError} deleteReview={deleteReview} />
          })}

          {reviews?.totalElements != undefined && reviews.totalElements > size &&
            <Link to={"/reviews/" + game?.id}> Show More</Link>}
        </Paper>
      }
    </Box>
  )
}
