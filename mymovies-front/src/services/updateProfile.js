import {fetchSession} from "@/services/fetchSession.js";
import {API_URL} from "@/config.js";

export async function updateProfile(pref) {
  const username = localStorage.getItem('username');
  const password = localStorage.getItem('password');
  await fetchSession();
  return await fetch(API_URL + "/account/update", {
    headers : {
      "Authorization" : `Basic ${btoa(username + ':' + password)}`,
      "Content-Type": "application/json"
    },
    method: "PUT",
    body: JSON.stringify({
      username,
      password,
      preferences: pref
    })
  });
}
