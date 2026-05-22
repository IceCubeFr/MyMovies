import {fetchSession} from "@/services/fetchSession.js";
import {API_URL} from "@/config.js";

export async function fetchGenres() {
  const username = localStorage.getItem('username');
  const password = localStorage.getItem('password');

  await fetchSession();

  return fetch(API_URL + "/browse/genres", {
    headers : {
      "Authorization" : `Basic ${btoa(username + ':' + password)}`
    }
  })
}
