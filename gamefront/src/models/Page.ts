export class Page<T> {
  content: T[];
  size: number;
  totalElements: number;
  totalPages: number;
  last: boolean;

  constructor(content: T[], size: number, totalElements: number, totalPages: number, last: boolean) {
    this.content = content;
    this.size = size;
    this.totalElements = totalElements;
    this.totalPages = totalPages;
    this.last = last;
  }
}
