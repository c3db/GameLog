import type ApiClient from "../api/ApiClient";
import type { Game } from "./Game";

type CoverData = {
  id: number;
  game: number;
  image_id: string;
}

export class Cover {
  id: number;
  game: number;
  image_id: string;

  private constructor(data: CoverData) {
    this.id = data.id;
    this.game = data.game;
    this.image_id = data.image_id;
  }

  static async getCover(game: Game | undefined, handleError: (e: any) => void, apiClient: ApiClient): Promise<Cover | undefined> {
    if (typeof game === "undefined" || game.cover == null) {
      return;
    }
    try {
      const data: CoverData = await apiClient.apiGet<CoverData>("/api/covers", game.cover, null);
      if (!data) return;
      return new Cover(data);
    } catch (error) {
      handleError(error);
    }
  }
}
