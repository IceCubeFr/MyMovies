import {ref} from "vue";

export const movies = ref([]);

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
  const res = await fetch("http://localhost:8080/browse", {headers : auth});
  movies.value = await res.json();
}
