export class Response<T> {
  response: T;

  constructor(response: T) {
    this.response = response;
  }
}
