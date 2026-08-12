export const SortBy = {
  date: 'date',
  rating: 'rating',
} as const;

export type SortByType = typeof SortBy[keyof typeof SortBy]

export const Order = {
  asc: 'asc',
  desc: 'desc',
}

export type OrderType = typeof Order[keyof typeof Order]
