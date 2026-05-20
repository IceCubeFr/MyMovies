import {fetchSession} from "@/services/fetchSession.js";

export async function markMovieWatched(movieId) {
  const username = localStorage.getItem('username');
  const password = localStorage.getItem('password');
  await fetchSession();
  return await fetch("http://localhost:8080/browse/watched", {
    headers : {
      "Authorization" : `Basic ${btoa(username + ':' + password)}`,
      "Content-Type": "application/json"
    },
    method: "POST",
    body: JSON.stringify({
      movieId
    })
  });
}
