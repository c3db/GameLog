import { GameStatusTypes } from "./GameStatusTypes";

export class GameLog {
  gameStatus: typeof GameStatusTypes[keyof typeof GameStatusTypes];
  rating: number;

  constructor(gameStatus: typeof GameStatusTypes[keyof typeof GameStatusTypes], rating: number) {
    this.gameStatus = gameStatus;
    this.rating = rating;
  }
}
