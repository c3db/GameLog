import { GameStatus, type GameStatusTypes } from "./GameStatusTypes";

export class GameLog {
  id: number;
  gameId: number;
  gameStatus: GameStatusTypes;
  rating: number;

  constructor(id?: number, gameId?: number, gameStatus?: GameStatusTypes, rating?: number) {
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
      this.gameStatus = GameStatus.NOT_PLAYED;
    } else {

      this.gameStatus = gameStatus;
    }
    if (!rating) {
      this.rating = 0;
    } else {

      this.rating = rating;
    }
  }

  setGameStatusType(gameStatus: GameStatusTypes) {
    this.gameStatus = gameStatus;
  }

  setRating(rating: number) {
    this.rating = rating;
  }
}
