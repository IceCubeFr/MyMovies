<script setup>
import {onMounted, ref} from "vue";
import {fetchSession} from "@/services/fetchSession.js";
import HomeHeader from "@/components/HomeHeader.vue";
import LoggedHeader from "@/components/LoggedHeader.vue";

const loggedIn = ref();

const checkLogin = async () => {
  loggedIn.value = await fetchSession();
}

defineExpose({checkLogin});

onMounted(() => checkLogin())
</script>

<template>
  <header class="navbar bg-primary text-primary-content">
    <div class="logo navbar__logo">
      <RouterLink :to="loggedIn ? '/browse' : '/'">
        <img src="../assets/logo.png" alt="Logo MyMovies">
      </RouterLink>
    </div>
    <div class="wrapper">
      <HomeHeader v-if="loggedIn === false" />
      <LoggedHeader @onDisconnect="checkLogin()" v-else-if="loggedIn === true" />
    </div>
  </header>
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
