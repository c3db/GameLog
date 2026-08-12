class ApiClient {
  url: string;
  token: string | null;

  constructor(url: string, token: string | null) {
    this.url = url;
    this.token = token;
  }

  async apiGet<T>(path: string, pathVariable: string | null, searchParams: URLSearchParams | null): Promise<T> {
    var fetchUrl = this.url + path;
    if (pathVariable) {
      fetchUrl += '/' + pathVariable;
    }
    if (searchParams != null) {
      fetchUrl += "?" + searchParams.toString();
    }
    const response: Response = await fetch(fetchUrl, {
      method: 'GET',
      headers: {
        'Authorization': 'Bearer ' + this.token,
        'Content-Type': 'application/json'
      }
    });

    if (!response.ok) {
      const error = await response.json();
      throw new Error(error.title);
    }

    try {
      let result: T = await response.json();

      return result as T;
    } catch (error) {
      return null as T;
    }
  }

  async apiDelete(path: string, pathVariable: string) {
    const deleteUrl = this.url + path + '/' + pathVariable;

    const response: Response = await fetch(deleteUrl, {
      method: 'DELETE',
      headers: {
        'Authorization': 'Bearer ' + this.token,
        'Content-Type': 'application/json'
      }
    });
    return response;
  }

  async apiPatch(path: string, pathVariable: string, body: BodyInit) {
    if (this.token == null || this.token == undefined) {
      return;
    }
    let headers;
    headers = new Headers({
      'Authorization': 'Bearer ' + this.token,
      'Content-Type': 'application/json',

    })

    const patchUrl = this.url + path + '/' + pathVariable;

    const response: Response = await fetch(patchUrl, {
      method: 'PATCH',
      headers: headers,
      body: body,
    });

    if (!response.ok) {
      const error = await response.json();
      throw new Error(error.title);
    }

    const text = await response.text();

    return JSON.parse(text);
  }

  async apiPost<T>(path: string, body: BodyInit): Promise<T | null> {
    let headers;
    if (this.token) {
      headers = new Headers({
        'Authorization': 'Bearer ' + this.token,
        'Content-Type': 'application/json',

      })
    } else {
      headers = new Headers({
        'Content-Type': 'application/json',
      })
    }

    const response: Response = await fetch(this.url + path, {
      method: 'POST',
      headers: headers,
      body: body,
    });

    if (!response.ok) {
      const error = await response.json();
      throw new Error(error.title);
    }

    const text = await response.text();
    if (!text) {
      return null;
    }

    return JSON.parse(text) as T;
  }
}



export default ApiClient;
