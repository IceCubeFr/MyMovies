import {fetchSession} from "@/services/fetchSession.js";

export async function updateProfile(genre, keyWords, persons, adultOnly) {
  const username = localStorage.getItem('username');
  const password = localStorage.getItem('password');
  await fetchSession();
  console.log(JSON.stringify({
    username,
    password,
    preferences: {
      genre,
      keyWords,
      persons,
      adultOnly
    }
  }))
  return await fetch("http://localhost:8080/account/update", {
    headers : {
      "Authorization" : `Basic ${btoa(username + ':' + password)}`,
      "Content-Type": "application/json"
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
