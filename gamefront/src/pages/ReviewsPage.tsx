import { useParams } from "react-router";
import ApiClient from "../api/ApiClient";
import { Alert, Box, Button, Stack, Typography } from "@mui/material";
import { useEffect, useState } from "react";
import type { Page } from "../models/Page";
import type { Review } from "../models/Review";
import type { Cover } from "../models/Cover";
import ReviewComponent from "../components/ReviewComponent";
import TopBar from "../components/TopBar";

const ReviewsPage = () => {
  const gameId = useParams();
  const token = localStorage.getItem("authKey");
  const apiClient = new ApiClient(import.meta.env.VITE_SERVER, token ?? "");
  const [reviews, setReviews] = useState<Page<Review>>()
  const [cover, setCover] = useState<Cover>();
  const size = 20;
  const [page, setPage] = useState(0);
  const [alertError, setAlert] = useState(false);
  const [errorMessage, setMessage] = useState("");
  const [loading, setLoading] = useState(false);

  const getData = async () => {
    try {
      const reviewsPromise = apiClient.apiGet<Page<Review>>("/api/games/" + gameId.gameId + "/reviews", null, new URLSearchParams({ "sort": "date,desc", "size": size.toString(), "page": page.toString() }));

      const coverPromise = apiClient.apiGet<Cover>("/api/covers", null, new URLSearchParams({ "gameId": gameId.gameId.toString() }));

      const [reviews, cover] = await Promise.all([
        reviewsPromise,
        coverPromise,
      ])

      setReviews(reviews);
      setCover(cover);
    } catch (error) {
      let errorMessage: string = "";
      if (error instanceof Error) {
        errorMessage = error.message;
      }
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

  function checkPages(): boolean {
    if (reviews == undefined) {
      return false;
    }
    if (reviews.totalElements == undefined && reviews.content == undefined) {
      return false;
    }
    if (reviews.totalElements <= reviews.content.length) {
      return false;
    }
    return true;
  }


  const handleShowMore = async () => {
    setLoading(true);
    const responseReviews = apiClient.apiGet<Page<Review>>("/api/games/" + gameId.gameId + "/reviews", null, new URLSearchParams({ "sort": "date,desc", "size": size.toString(), "page": [page + 1].toString() }));
    setPage(page + 1);

    reviews?.content.push(...(await responseReviews).content);
    setLoading(false);
  }

  useEffect(() => {
    getData();
  }, [gameId])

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
        </Box>
        <Stack sx={{ mt: 5 }}>

          {reviews != undefined && reviews.content.map((review) => {
            return <ReviewComponent key={review.id} review={review} handleError={handleError} />
          })}

          {checkPages() && <Button sx={{ color: 'white' }} onClick={handleShowMore} loading={false}>
            Show More
          </Button>}
        </Stack>
      </Box>
    </Box>
  )
}

export default ReviewsPage;
