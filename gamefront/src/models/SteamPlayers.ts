import type { SteamUser } from "./SteamUser";

export class SteamPlayers {
  players: SteamUser[];

  constructor(players: SteamUser[]) {
    this.players = players;
  }
}
