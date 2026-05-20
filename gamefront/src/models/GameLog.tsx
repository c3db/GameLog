import { GameStatusTypes, type GameStatus } from "./GameStatusTypes";

export class GameLog {
  id: number;
  gameId: number;
  gameStatus: GameStatus;
  rating: number;

  constructor(id?: number, gameId?: number, gameStatus?: GameStatus, rating?: number) {
    if (!id) {
      this.id = -1;
    } else {
      this.id = id;
    }
    if (!gameId) {
      this.gameId = -1;
    } else {
      this.gameId = gameId;
    }
    if (!gameStatus) {
      this.gameStatus = GameStatusTypes.NOT_PLAYED;
    } else {

      this.gameStatus = gameStatus;
    }
    if (!rating) {
      this.rating = 0;
    } else {

      this.rating = rating;
    }
  }

  setGameStatusType(gameStatus: GameStatus) {
    this.gameStatus = gameStatus;
  }

  setRating(rating: number) {
    this.rating = rating;
  }
}
