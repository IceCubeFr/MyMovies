<script setup>
import {ref} from "vue";

const username = ref("");
const password = ref("");
const passwordConfirm = ref("");

const formValid = () => {
  return username.value.length > 0 && password.value.length > 0 && password.value === passwordConfirm.value;
}
</script>

<template>
  <div class="register-view flex items-center justify-center align-middle">
    <form class="form">
      <fieldset class="fieldset bg-base-200 rounded-lg w-xs sm:w-xl md:w-4xl border p-4">
        <legend class="fieldset-legend text-2xl p-4">Créer un compte</legend>

        <label class="label" for="username">Nom d'utilisateur</label>
        <input v-model="username" type="text" id="username" class="input w-xs sm:w-xl md:w-4xl" placeholder="Patrick" autoComplete="off" />

        <label class="label" for="password">Mot de Passe</label>
        <input v-model="password" type="password" id="password" class="input w-xs sm:w-xl md:w-4xl" placeholder="****" autoComplete="off" />

        <label class="label" for="password-confirm">Confirmer le mot de passe</label>
        <input v-model="passwordConfirm" type="password" id="password-confirm" class="input w-xs sm:w-xl md:w-4xl" placeholder="****" autoComplete="off" />

        <input type="submit" class="btn w-xs sm:w-xl md:w-4xl btn-primary mt-10" :disabled="!formValid()" value="Se connecter" />
      </fieldset>
    </form>
  </div>
</template>

<style scoped>

</style>
