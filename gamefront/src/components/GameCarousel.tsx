import { useState } from "react";
import type { Game } from "../models/Game";

type Props = {
  name: String | undefined;
  games: Game[] | undefined;
}
export default function GameCarousel({ }) {
  const [cards, setCards] = useState<React.ReactElement[]>([]);
  const [offset, setOffset] = useState(0);
  const [direction, setDirection] = useState<"right" | "left" | undefined>("left");
  const noShowCards = 5;

}
