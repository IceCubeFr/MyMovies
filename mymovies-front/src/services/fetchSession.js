import {fetchLogin} from "@/services/fetchLogin.js";

export async function fetchSession() {
  const username = localStorage.getItem('username');
  const password = localStorage.getItem('password');
  const expiration = localStorage.getItem('expiration');

  if(username && password && expiration && expiration > Date.now()) {
    const res = await fetchLogin(username, password);
    if(res.ok) {
      return true
    } else {
      localStorage.removeItem("username");
      localStorage.removeItem("password");
      localStorage.removeItem("expiration");
    }
  }
  return false;
}
