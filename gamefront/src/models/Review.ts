export class Review {
  id: number = -1;
  review: string;
  gameId: number;
  userId: number = -1;
  rating: number;
  date: Date = new Date();

  constructor(review: string, gameId: number, rating: number, date?: Date, id?: number, userId?: number) {
    if (id) {
      this.id = id;
    }
    if (userId) {
      this.userId = userId;
    }
    if (date) {
      this.date = date;
    }
    this.review = review;
    this.gameId = gameId;
    this.rating = rating;
  }

}
