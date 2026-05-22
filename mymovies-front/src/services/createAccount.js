import {API_URL} from "@/config.js";

export async function createAccount(username, password) {
  return await fetch(API_URL + "/account/register", {
    headers : {
      "Content-Type": "application/json"
    },
    method: "POST",
    body: JSON.stringify({
      username,
      password
    })
  });
}
