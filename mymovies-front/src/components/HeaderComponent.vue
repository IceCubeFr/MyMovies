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
    <div class="logo navbar__logo flex-1">
      <RouterLink :to="loggedIn ? '/browse' : '/'">
        <h1 class="text-2xl font-bold p-2 font-">MyMovies</h1>
<!--        TODO: Ajouter le logo avant le texte -->
      </RouterLink>
    </div>
    <div class="wrapper flex-none">
      <HomeHeader v-if="loggedIn === false" />
      <LoggedHeader @onDisconnect="checkLogin()" v-else-if="loggedIn === true" />
    </div>
  </header>
</template>

<style scoped>

.wrapper nav {
  padding: 1rem;
  display: flex;
  flex-direction: row;
  gap: 1rem;
}
</style>
