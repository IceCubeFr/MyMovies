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
  <div class="wrapper">
    <button popovertarget="popover-1" style="anchor-name:--anchor-1">
      <div class="avatar avatar-online cursor-pointer">
        <div class="w-18 rounded-full">
          <img src="https://img.daisyui.com/images/profile/demo/yellingcat@192.webp" alt="profile" />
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
