import type { GameLog } from "./GameLog";

export class DiaryEntry {
  gameLog: GameLog;
  date: Date;

  constructor(gameLog: GameLog, date: Date) {
    this.gameLog = gameLog;
    this.date = date;
  }
}
