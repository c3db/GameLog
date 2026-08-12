export class PopularGame {
  game_id: number;
  popularity_type: number;
  value: number;

  constructor(gameId: number, popularityType: number, value: number) {
    this.game_id = gameId;
    this.popularity_type = popularityType;
    this.value = value;
  }
}
