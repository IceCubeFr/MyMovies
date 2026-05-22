import {API_URL} from "@/config.js";

export async function fetchLogin(username, password) {
  return await fetch(API_URL + "/account/login", {
    headers : {
      "Authorization" : `Basic ${btoa(username + ':' + password)}`
    }
  });
}
