export const TabEnum = {
  profile: 'profile',
  games: 'games',
  backlog: 'backlog',
} as const;

export type TabType = typeof TabEnum[keyof typeof TabEnum]
