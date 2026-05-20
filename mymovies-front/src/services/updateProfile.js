import {fetchSession} from "@/services/fetchSession.js";

export async function updateProfile(genre, keyWords, persons, adultOnly) {
  const username = localStorage.getItem('username');
  const password = localStorage.getItem('password');
  await fetchSession();
  return await fetch("http://localhost:8080/account/update", {
    headers : {
      "Authorization" : `Basic ${btoa(username + ':' + password)}`
    },
    method: "PUT",
    body: JSON.stringify({
      username,
      password,
      preferences: {
        genre,
        keyWords,
        persons,
        adultOnly
      }
    })
  });
}
