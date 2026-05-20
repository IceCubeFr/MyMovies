export async function createAccount(username, password) {
  return await fetch("http://localhost:8080/account/register", {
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
