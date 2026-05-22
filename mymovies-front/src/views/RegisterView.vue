<script setup>
import {ref} from "vue";
import NotifyComponent from "@/components/NotifyComponent.vue";
import router from "@/router/index.js";
import {createAccount} from "@/services/createAccount.js";

const username = ref("");
const password = ref("");
const passwordConfirm = ref("");

const error = ref("");

const register = async () => {
  error.value = "";
  const res = await createAccount(username.value, password.value);
  if(res.ok) {
    error.value = "Compte créé avec succès ! Vous pouvez vous connecter";
    setTimeout(() => router.push("/login"), 5000);
  } else if (res.status === 409) {
    error.value = "Utilisateur déjà existant"
  } else {
    error.value = "Erreur interne. Réessayez plus tard."
  }
}

const formValid = () => {
  return username.value.length > 0 && password.value.length > 0 && password.value === passwordConfirm.value;
}
</script>

<template>
  <div class="register-view flex items-center justify-center align-middle">
    <form class="form" @submit.prevent="register">
      <fieldset class="fieldset bg-base-200 rounded-lg w-xs sm:w-xl md:w-4xl border p-4">
        <legend class="fieldset-legend text-2xl p-4">Créer un compte</legend>

        <NotifyComponent :error="error" />

        <label class="label" for="username">Nom d'utilisateur</label>
        <input v-model="username" type="text" id="username" class="input w-xs sm:w-xl md:w-4xl" placeholder="Patrick" autoComplete="off" />

        <label class="label" for="password">Mot de Passe</label>
        <input v-model="password" type="password" id="password" class="input w-xs sm:w-xl md:w-4xl" placeholder="****" autoComplete="off" />

        <label class="label" for="password-confirm">Confirmer le mot de passe</label>
        <input v-model="passwordConfirm" type="password" id="password-confirm" class="input w-xs sm:w-xl md:w-4xl" placeholder="****" autoComplete="off" />

        <input type="submit" class="btn w-xs sm:w-xl md:w-4xl btn-primary mt-10" :disabled="!formValid()" value="Créer un compte" />
      </fieldset>
    </form>
  </div>
</template>

<style scoped>

</style>
