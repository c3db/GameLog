export const GameStatusTypes = {
  NOT_PLAYED: "NOT_PLAYED",
  PLAYED: "PLAYED",
  CURRENTLY_PLAYING: "CURRENTLY_PLAYING",
  DNF: "DNF",
  BACKLOG: "BACKLOG"
} as const;

export type GameStatus = typeof GameStatusTypes[keyof typeof GameStatusTypes]

export const GameStatusLabels: Record<GameStatus, string> = {
  NOT_PLAYED: "Not played",
  PLAYED: "Played",
  CURRENTLY_PLAYING: "Playing now",
  DNF: "Did not finish",
  BACKLOG: "Backlog"
}
