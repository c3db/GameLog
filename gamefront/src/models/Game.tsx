export class Game {
  id: number;
  name: string;
  slug: string;
  summary: string;
  cover: string;
  dlcs: number[];
  genres: number[];
  involved_companies: number[];
  platforms: number[];
  similar_games: number[];
  first_release_date: number;

  constructor(id: number, name: string, slug: string, summary: string, cover: string, dlcs: number[], genres: number[], involved_companies: number[], platforms: number[], similar_games: number[], first_release_date: number) {
    this.id = id;
    this.name = name;
    this.slug = slug;
    this.summary = summary;
    this.cover = cover;
    this.dlcs = dlcs;
    this.genres = genres;
    this.involved_companies = involved_companies;
    this.platforms = platforms;
    this.similar_games = similar_games;
    this.first_release_date = first_release_date;
  }
}
