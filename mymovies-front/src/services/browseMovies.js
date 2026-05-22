import {ref} from "vue";
import {API_URL} from "@/config.js";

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
  const res = await fetch(API_URL + "/browse", {headers : auth});
  movies.value = await res.json();
}
