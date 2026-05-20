<script setup>
import {fetchSession} from "@/services/fetchSession.js";
import router from "@/router/index.js";
import ProfileFormComponent from "@/components/ProfileFormComponent.vue";

if(!fetchSession()){
  router.push("/login");
}
</script>

<template>
  <div class="container min-w-full max-w-full w-full">
    <div class="card card-border flex flex-col border-primary">
      <h1 class="card-title">Votre profil</h1>
      <ProfileFormComponent class="card-body" />
    </div>
  </div>
</template>

<style scoped>

</style>
