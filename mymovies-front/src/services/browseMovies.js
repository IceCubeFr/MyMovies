export async function browseMovies() {
  const username = localStorage.getItem('username');
  const password = localStorage.getItem('password');
  let auth;
  if(username && password) {
    const credentials = btoa(username + ':' + password);
    auth = { "Authorization" : `Basic ${credentials}` };
  } else {
    auth = {}
  }
  return await fetch("http://localhost:8080/browse", {headers : auth});
}
