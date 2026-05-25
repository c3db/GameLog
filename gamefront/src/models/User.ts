export class User {
  id: number;
  username: string;
  steamid: string;
  roles: string[];

  constructor(id: number, username: string, steamid: string, roles: string[]) {
    this.id = id;
    this.username = username;
    this.steamid = steamid;
    this.roles = roles;
  }
}
