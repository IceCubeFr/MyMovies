export async function fetchLogin(username, password) {
  return await fetch("http://localhost:8080/account/login", {
    headers : {
      "Authorization" : `Basic ${btoa(username + ':' + password)}`
    }
  });
}
