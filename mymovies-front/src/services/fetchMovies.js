import {fetchSession} from "@/services/fetchSession.js";

export async function fetchmovies() {
  const username = localStorage.getItem('username');
  const password = localStorage.getItem('password');
  await fetchSession();
  return await fetch("http://localhost:8080/browse", {
    headers : {
      "Authorization" : `Basic ${btoa(username + ':' + password)}`
    }
  });
}
