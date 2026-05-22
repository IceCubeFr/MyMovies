<script setup>

import router from "../router/index.js";
import {fetchSession} from "@/services/fetchSession.js";
import {movies} from "@/services/browseMovies.js";
import {onMounted, ref, watch} from "vue";
import MovieListComponent from "@/components/MovieListComponent.vue";
import {browseTopYearMovies} from "@/services/browseTopYearMovies.js";

const username = localStorage.getItem("username");
const topYearMovies = ref([]);

const year = ref(2026);

watch(() => year.value, async () => {
  const res = await browseTopYearMovies(year.value);
  if(res.ok && year.value >= 1800) {
    topYearMovies.value = await res.json();
  }
})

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
    <MovieListComponent
      :movies="movies"
      :canMarkAsWatched="true"
      title="Vos Recommandations"
    />
    <div class="m-10 w-350 max-w-full border border-primary rounded-3xl p-10">
      <h1 class="text-4xl p-6">Choisir l'année de filtrage</h1>
      <form @submit.prevent class="pl-6">
        <label for="yearFilter" class="label">
          Choisissez l'année de filtrage
        </label><br>
        <input
          id="yearFilter"
          v-model="year"
          type="number"
          min="1800"
          :max="new Date().getFullYear()"
          class="input "
        />
      </form>
    </div>
    <MovieListComponent
      :movies="topYearMovies"
      :canMarkAsWatched="false"
      :title="`Meilleurs films de ${year}`"
    />
  </div>
</template>

<style scoped>

</style>
