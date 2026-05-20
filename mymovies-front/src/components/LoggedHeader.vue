<script setup>

import router from "../router/index.js";

const emits = defineEmits(["onDisconnect"]);

const disconnect = () => {
  localStorage.removeItem("username");
  localStorage.removeItem("password");
  localStorage.removeItem("expiration");
  localStorage.removeItem("genre");
  localStorage.removeItem("keywords");
  localStorage.removeItem("people");
  localStorage.removeItem("showAdult");
  router.push({ path: "/" });
  emits("onDisconnect");
}
</script>

<template>
  <nav>
    <RouterLink to="/profile" class="btn btn-outline btn-secondary">Modifier le profil</RouterLink>
    <button @click="disconnect()" class="btn btn-outline btn-secondary">Se déconnecter</button>
  </nav>
</template>

<style scoped>
header img {
  width: 75px;
  height: 75px;
}

.wrapper nav {
  padding: 1rem;
  display: flex;
  flex-direction: row;
  gap: 1rem;
}
</style>
