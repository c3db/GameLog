export class SteamUser {
  steamid: string;
  avatarfull: string;

  constructor(steamid: string, avatarfull: string) {
    this.steamid = steamid;
    this.avatarfull = avatarfull;
  }
}
