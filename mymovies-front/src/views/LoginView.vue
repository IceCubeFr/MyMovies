<script setup>
import {onMounted, ref} from "vue";
import {fetchLogin} from "@/services/fetchLogin.js";
import router from "@/router/index.js";
import NotifyComponent from "@/components/NotifyComponent.vue";

const username = ref("");
const password = ref("");
const SESSION_TIME = 30 * 60 * 1000;

const error = ref("");
const errorType = ref("");
const errorTime = ref(5000);

const emits = defineEmits(["onLogin"]);

const formValid = () => {
  return username.value.length > 0 && password.value.length > 0;
}

const login = async () => {
  const res = await fetchLogin(username.value, password.value);
  if(res.ok) {
    const account = await res.json();
    localStorage.setItem("username", username.value);
    localStorage.setItem("password", password.value);
    if(account.preferences !== null) {
      localStorage.setItem("genre", account.preferences.genre);
      localStorage.setItem("keywords", JSON.stringify(account.preferences.keyWords));
      localStorage.setItem("people", JSON.stringify(account.preferences.persons));
      localStorage.setItem("showAdult", account.preferences.adultOnly);
    }
    localStorage.setItem("expiration", Date.now() + SESSION_TIME);
    emits("onLogin");
    await router.push("/browse");
  } else {
    error.value = "Nom d'utilisateur ou mot de passe invalide";
    errorType.value = "error";
  }
}

onMounted(async () => {
  const expiration = localStorage.getItem("expiration");
  const storedUsername = localStorage.getItem("username");
  const storedPassword = localStorage.getItem("password");

  if(storedUsername && storedPassword && expiration && expiration > Date.now()) {
    const res = await fetchLogin(storedUsername, storedPassword);
    if(res.ok) {
      await router.push("/browse");
    } else {
      localStorage.removeItem("username");
      localStorage.removeItem("password");
      localStorage.removeItem("expiration");
      localStorage.removeItem("genre");
      localStorage.removeItem("keywords");
      localStorage.removeItem("people");
      localStorage.removeItem("showAdult");
    }
  }
})
</script>

<template>
<div class="login-view flex items-center justify-center">
  <form class="form" @submit.prevent="login()">
    <fieldset class="fieldset bg-base-200 rounded-lg w-xs sm:w-xl md:w-4xl border p-4">
      <legend class="fieldset-legend text-2xl p-4">Connexion</legend>

      <label class="label" for="username">Nom d'utilisateur</label>
      <input type="text" v-model="username" id="username" class="input w-xs sm:w-xl md:w-4xl" placeholder="Patrick" autoComplete="off" />

      <label class="label" for="password">Mot de Passe</label>
      <input type="password" v-model="password" id="password" class="input w-xs sm:w-xl md:w-4xl" placeholder="****" autoComplete="off" />

      <input type="submit" class="btn w-xs sm:w-xl md:w-4xl btn-primary mt-10" :disabled="!formValid()" value="Se connecter" />

      <NotifyComponent :error="error" :type="errorType" :time="errorTime" />
    </fieldset>
  </form>
</div>
</template>

<style scoped>

</style>
