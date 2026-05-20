import Grid from "@mui/material/Grid";
import Box from "@mui/material/Box";
import Paper from "@mui/material/Paper";
import { useEffect, useState } from "react";
import { useParams } from "react-router";
import type { Game } from "../models/Game";
import type { Cover } from "../models/Cover";
import type { Platform } from "../models/Platform";
import ApiClient from "../api/ApiClient";
import GameLogCard from "../components/GameLogCard";
import { Stack } from "@mui/material";
import type { Review } from "../models/Review";
import GameInfo from "../components/GameInfo";
import { Page } from "../models/Page";
import { useAuth } from "../components/Auth";
import { useAlert } from "../AlertProvider";
import ReviewList from "../components/ReviewList";
import ReviewPagination from "../components/ReviewPagination";

const GamePage = () => {
  const slug = useParams();
  const { token } = useAuth();
  const { setAlert } = useAlert();
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const url = "https://images.igdb.com/igdb/image/upload/t_cover_big/";
  const [game, setGame] = useState<Game>();
  const [platformList, setPlatforms] = useState<Platform[]>();
  const [cover, setCover] = useState<Cover>();
  const [reviews, setReviews] = useState<Page<Review>>();
  const [userReview, setUserReview] = useState<Page<Review>>();
  const size = 10;
  const userReviewSize = 1;
  const [page, setPage] = useState(0);

  const getData = async () => {
    try {
      const game = await apiClient.apiGet<Game>("/api/games/slug", slug.slug ?? null, null);
      setGame(game);
      const coverPromise = apiClient.apiGet<Cover>("/api/covers", game.cover, null);
      const reviewsPromise = apiClient.apiGet<Page<Review>>("/api/games/" + game.id + "/reviews", null, new URLSearchParams({ "sort": "date,desc", "size": size.toString(), "page": page.toString() }));
      const userReviewPromise = apiClient.apiGet<Page<Review>>("/api/reviews/game", game.id.toString(), new URLSearchParams({ "sort": "date,desc", "size": userReviewSize.toString(), "page": '0' }));

      const platformListPromise = game.platforms.map((p: any) =>
        apiClient.apiGet<Platform>("/api/platforms", p.toString(), null)
      );

      const [cover, platformList, reviewsData, userReview] = await Promise.all([
        coverPromise,
        Promise.all(platformListPromise),
        reviewsPromise,
        userReviewPromise
      ])

      setCover(cover);
      setPlatforms(platformList);
      setReviews(reviewsData);
      setUserReview(userReview);
    } catch (error) {
      handleError(error);
    }
  }

  function handleError(error: any) {
    let errorMessage: string = "";
    if (error instanceof Error) {
      errorMessage = error.message;
    }
    setAlert(errorMessage, 3000, "error");
  }




  function handleSaveAlert() {
    setAlert("Saved!", 3000, 'success')
  }

  useEffect(() => {
    getData();
  }, [slug])

  return (
    <Box
      sx={{
        display: 'flex',
        justifyContent: 'center',
        alignItems: 'center',
        position: 'relative',
        mt: 5
      }}>
      <Grid
        container
        spacing={5}
        sx={{
          alignItems: "stretch",
          justifyContent: "center",
          paddingLeft: 5,
          mt: 5
        }}>

        <Paper elevation={0} sx={{ backgroundColor: 'inherit' }}>
          <img src={`${url}${cover?.image_id}.webp`}
            style={{ display: 'block' }} />
        </Paper>

        <Stack direction={"row"}>
          <GameInfo game={game} platformList={platformList} />

          <Box sx={{ width: '300px', height: '400px', display: 'flex' }}>
            <GameLogCard key={game?.id} game={game} cover={cover} handleSaveAlert={handleSaveAlert} handleError={handleError} />
          </Box>
        </Stack>
        <Stack spacing={5}>
          <ReviewList game={game} reviews={reviews} setReviews={setReviews} title="Recent Reviews" size={size} handleError={handleError} />

          <ReviewPagination game={game} reviews={userReview} title="Your Reviews" setReviews={setUserReview} size={userReviewSize} handleError={handleError} />
        </Stack>
      </Grid >
    </Box >
  )
}

export default GamePage;
