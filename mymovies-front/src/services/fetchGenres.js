import {fetchSession} from "@/services/fetchSession.js";

export async function fetchGenres() {
  const username = localStorage.getItem('username');
  const password = localStorage.getItem('password');

  await fetchSession();

  return fetch("http://localhost:8080/browse/genres", {
    headers : {
      "Authorization" : `Basic ${btoa(username + ':' + password)}`
    }
  })
}
