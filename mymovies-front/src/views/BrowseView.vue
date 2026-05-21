<script setup>

import router from "../router/index.js";
import {fetchSession} from "@/services/fetchSession.js";
import {movies} from "@/services/browseMovies.js";
import {onMounted, ref} from "vue";
import MovieListComponent from "@/components/MovieListComponent.vue";
import {browseTopYearMovies} from "@/services/browseTopYearMovies.js";

const username = localStorage.getItem("username");
const topYearMovies = ref([]);

const year = ref(2026);

onMounted(async () => {
  if(!await fetchSession()){
    await router.push("/login");
  }

  const res = await browseTopYearMovies(year.value);
  if(res.ok) {
    topYearMovies.value = await res.json();
  }
})
</script>

<template>
  <div class="container w-full max-w-full h-full flex flex-col items-center">
    <h1 class="text-2xl mt-6 underline decoration-primary">Bonjour {{ username }} !</h1>
    <MovieListComponent :movies="movies" title="Vos Recommandations" />
    <MovieListComponent :movies="topYearMovies" title="Meilleurs films de 2026" />
  </div>
</template>

<style scoped>

</style>
