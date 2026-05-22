import {fetchSession} from "@/services/fetchSession.js";
import {API_URL} from "@/config.js";

export async function fetchKeyWords(query) {
  const username = localStorage.getItem('username');
  const password = localStorage.getItem('password');
  await fetchSession();
  return await fetch(API_URL + "/browse/keyword/search?q=" + (query ? query : ""), {
    headers : {
      "Authorization" : `Basic ${btoa(username + ':' + password)}`
    }
  });
}
