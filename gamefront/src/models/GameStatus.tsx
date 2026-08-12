export const GameStatus = {
  NOT_PLAYED: "NOT_PLAYED",
  PLAYED: "PLAYED",
  CURRENTLY_PLAYING: "CURRENTLY_PLAYING",
  DNF: "DNF",
  BACKLOG: "BACKLOG"
} as const;

export type GameStatusTypes = typeof GameStatus[keyof typeof GameStatus]

export const GameStatusLabels: Record<GameStatusTypes, string> = {
  NOT_PLAYED: "Not played",
  PLAYED: "Played",
  CURRENTLY_PLAYING: "Playing now",
  DNF: "Did not finish",
  BACKLOG: "Backlog"
}

export const GameDiaryStatus = {
  PLAYED: "PLAYED",
  CURRENTLY_PLAYING: "CURRENTLY_PLAYING",
  DNF: "DNF",
}

export type GameDiaryStatusTypes = typeof GameDiaryStatus[keyof typeof GameDiaryStatus]

export const GameDiaryStatusLabels: Record<GameDiaryStatusTypes, string> = {
  PLAYED: "Played",
  CURRENTLY_PLAYING: "Playing now",
  DNF: "Did not finish",
}
