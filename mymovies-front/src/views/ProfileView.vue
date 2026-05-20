<script setup>
import {fetchSession} from "@/services/fetchSession.js";
import router from "@/router/index.js";
import ProfileFormComponent from "@/components/ProfileFormComponent.vue";
import {onMounted} from "vue";

onMounted(async () => {
  if(!await fetchSession()){
    await router.push("/login");
  }
})
</script>

<template>
  <div class="container min-w-full max-w-full w-full flex align-center justify-center m-5">
    <div class="card card-border flex flex-col border-primary p-5">
      <h1 class="card-title">Votre profil</h1>
      <ProfileFormComponent class="card-body" />
    </div>
  </div>
</template>

<style scoped>

</style>
