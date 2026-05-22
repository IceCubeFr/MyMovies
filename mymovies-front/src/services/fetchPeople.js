import {fetchSession} from "@/services/fetchSession.js";
import {API_URL} from "@/config.js";

export async function fetchPeople(query) {
  const username = localStorage.getItem('username');
  const password = localStorage.getItem('password');
  await fetchSession();
  return await fetch(API_URL + "/browse/person/search?acceptAdults=true&q=" + query, {
    headers : {
      "Authorization" : `Basic ${btoa(username + ':' + password)}`
    }
  });
}
