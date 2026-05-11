import Grid from "@mui/material/Grid";
import Box from "@mui/material/Box";
import Paper from "@mui/material/Paper";
import { useEffect, useState } from "react";
import { Link, useParams } from "react-router";
import type { Game } from "../models/Game";
import type { Cover } from "../models/Cover";
import type { Platform } from "../models/Platform";
import ApiClient from "../api/ApiClient";
import GameLogCard from "../components/GameLogCard";
import { Alert, Button, Pagination, Stack, Typography } from "@mui/material";
import type { Review } from "../models/Review";
import GameInfo from "../components/GameInfo";
import ReviewComponent from "../components/ReviewComponent";
import type { Page } from "../models/Page";
import TopBar from "../components/TopBar";

const GamePage = () => {
  const slug = useParams();
  const token = localStorage.getItem("authKey");
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const url = "https://images.igdb.com/igdb/image/upload/t_cover_big/";
  const [game, setGame] = useState<Game>();
  const [platformList, setPlatforms] = useState<Platform[]>();
  const [cover, setCover] = useState<Cover>();
  const [alertSaved, setSaved] = useState(false);
  const [alertError, setAlert] = useState(false);
  const [errorMessage, setMessage] = useState("");
  const [reviews, setReviews] = useState<Page<Review>>();
  const [userReview, setUserReview] = useState<Page<Review>>();
  const size = 10;
  const userReviewSize = 1;
  const [page, setPage] = useState(0);
  const [userPage, setUserPage] = useState(0);

  const getData = async () => {
    try {
      const game = await apiClient.apiGet<Game>("/api/games/slug", slug.slug ?? null, null);
      setGame(game);
      const coverPromise = apiClient.apiGet<Cover>("/api/covers", game.cover, null);
      const reviewsPromise = apiClient.apiGet<Page<Review>>("/api/games/" + game.id + "/reviews", null, new URLSearchParams({ "sort": "date,desc", "size": size.toString(), "page": page.toString() }));
      const userReviewPromise = apiClient.apiGet<Page<Review>>("/api/reviews/game", game.id.toString(), new URLSearchParams({ "sort": "date,desc", "size": userReviewSize.toString(), "page": userPage.toString() }));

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
    setMessage(errorMessage);
    setAlert(true);
    setTimeout(() => setAlert(false), 3000);
  }

  const handleChangePage = async (event: React.ChangeEvent<unknown>, value: number) => {
    setUserPage(value - 1);
    const userReview = await apiClient.apiGet<Page<Review>>("/api/reviews/game", game?.id.toString() ?? '', new URLSearchParams({ "sort": "date,desc", "size": userReviewSize.toString(), "page": (value - 1).toString() }));
    setUserReview(userReview);
  }

  useEffect(() => {
    getData();
  }, [slug])

  return (
    <Box>
      <TopBar />
      <Box
        sx={{
          display: 'flex',
          justifyContent: 'center',
          alignItems: 'center',
          position: 'relative',
          mt: 5
        }}>
        <Box
          sx={{ position: 'fixed', top: 16, left: '50%', transform: 'translateX(-50%)' }}>
          {alertError && <Alert severity="error">{errorMessage}</Alert>}
          {alertSaved && <Alert severity="success">{"Saved"}</Alert>}
        </Box>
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
              <GameLogCard key={game?.id} game={game} cover={cover} handleSaveAlert={setSaved} handleError={handleError} />
            </Box>
          </Stack>
          <Stack spacing={5}>
            <Box sx={{ mt: "auto" }}>
              {reviews?.content.length != 0 &&
                <Paper elevation={2} sx={{ backgroundColor: 'inherit', color: 'inherit' }}>
                  <Typography variant="h6" sx={{ textAlign: 'start', mb: 1 }}>
                    Reviews
                  </Typography>

                  {reviews != undefined && reviews.content.map((review) => {
                    return <ReviewComponent key={review.id} review={review} handleError={handleError} />
                  })}

                  {reviews?.totalElements != undefined && reviews.totalElements > size &&
                    <Link to={"/reviews/" + game?.id}> Show More</Link>}
                </Paper>
              }
            </Box>

            <Box sx={{ mt: "auto" }}>
              {userReview?.content.length != 0 &&
                <Paper elevation={2} sx={{ backgroundColor: 'inherit', color: 'inherit' }}>
                  <Typography variant="h6" sx={{ textAlign: 'start' }}>
                    Your Reviews
                  </Typography>

                  <ReviewComponent review={userReview?.content.at(0)} handleError={handleError} />

                  <Box sx={{ display: 'flex', justifyContent: 'center' }}>
                    <Pagination count={userReview?.totalPages} page={userPage + 1} color="primary" sx={{ color: 'white' }}
                      onChange={(handleChangePage)} />
                  </Box>
                </Paper>
              }
            </Box>
          </Stack>
        </Grid >
      </Box >
    </Box>
  )
}

export default GamePage;
