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
  return (
    <Box sx={{ mt: "auto" }}>
      {reviews?.content.length != 0 &&
        <Paper elevation={2} sx={{ backgroundColor: 'inherit', color: 'inherit' }}>
          <Typography variant="h6" sx={{ textAlign: 'start', mb: 1 }}>
            {title}
          </Typography>

          {reviews != undefined && reviews.content.map((review) => {
            return <ReviewComponent key={review.id} review={review} handleError={handleError} allowEdit={false} />
          })}

          {reviews?.totalElements != undefined && reviews.totalElements > size &&
            <Link to={"/reviews/" + game?.id}> Show More</Link>}
        </Paper>
      }
    </Box>
  )
}
