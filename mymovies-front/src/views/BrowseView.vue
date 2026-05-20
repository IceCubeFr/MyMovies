<script setup>

import router from "../router/index.js";
import {fetchSession} from "@/services/fetchSession.js";

if(!fetchSession()){
  router.push("/login");
}
</script>

<template>
<p>Heyyy</p>
</template>

<style scoped>

</style>
