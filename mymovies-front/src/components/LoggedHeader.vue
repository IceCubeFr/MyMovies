<script setup>

import router from "../router/index.js";
import {onMounted, ref} from "vue";

const username = ref("");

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

onMounted(() => {
  username.value = localStorage.getItem("username").charAt(0).toUpperCase();
  console.log(username.value);
})
</script>

<template>
  <div class="wrapper">
    <button popovertarget="popover-1" style="anchor-name:--anchor-1">
      <div class="avatar avatar-online avatar-placeholder cursor-pointer">
        <div class="bg-neutral text-neutral-content w-18 rounded-full">
          <span class="text-xl">{{ username }}</span>
        </div>
      </div>
    </button>
    <ul class="dropdown dropdown-end menu w-52 rounded-box bg-base-100 shadow-sm"
        popover id="popover-1" style="position-anchor:--anchor-1">
      <li><RouterLink to="/profile">Profil</RouterLink></li>
      <li><a @click="disconnect()" class="">Déconnexion</a></li>
    </ul>
  </div>
</template>

<style scoped>
.wrapper nav {
  padding: 1rem;
  display: flex;
  flex-direction: row;
  gap: 1rem;
}
</style>
