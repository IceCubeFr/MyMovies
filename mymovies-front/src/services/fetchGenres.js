export async function fetchGenres() {
  const username = localStorage.getItem('username');
  const password = localStorage.getItem('password');
  const expiration = localStorage.getItem('expiration');

  return fetch("http://localhost:8080/account/login", {
    headers : {
      "Authorization" : `Basic ${btoa(username + ':' + password)}`
    }
  })
}
