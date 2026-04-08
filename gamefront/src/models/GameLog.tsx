import { GameStatusTypes, type GameStatus } from "./GameStatusTypes";

export class GameLog {
  gameStatusType: GameStatus;
  rating: number;

  constructor(gameStatus?: GameStatus, rating?: number) {
    if (!gameStatus) {
      this.gameStatusType = GameStatusTypes.NOT_PLAYED;
    } else {

      this.gameStatusType = gameStatus;
    }
    if (!rating) {
      this.rating = 0;
    } else {

      this.rating = rating;
    }
  }

  setGameStatusType(gameStatus: GameStatus) {
    this.gameStatusType = gameStatus;
  }

  setRating(rating: number) {
    this.rating = rating;
  }
}
