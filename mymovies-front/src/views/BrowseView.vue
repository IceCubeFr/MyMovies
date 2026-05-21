<script setup>

import router from "../router/index.js";
import {fetchSession} from "@/services/fetchSession.js";
import {browseMovies, movies} from "@/services/browseMovies.js";
import {onMounted} from "vue";
import {markMovieWatched} from "@/services/markMovieWatched.js";

const username = localStorage.getItem("username");

const markAsWatched = async (movieId) => {
    await markMovieWatched(movieId);
    await browseMovies();
}

onMounted(async () => {
  if(!await fetchSession()){
    await router.push("/login");
  }
  await browseMovies();
})
</script>

<template>
  <div class="container w-full max-w-full h-full flex flex-col items-center">
    <h1 class="text-2xl mt-6 underline decoration-primary">Bonjour {{ username }} !</h1>
    <div class="m-10 w-350 max-w-full border border-primary rounded-3xl p-10">
      <h1 class="text-4xl p-6">Vos recommendations</h1>
      <div class="flex flex-wrap gap-5 justify-center">
        <div v-if="movies.length === 0">
          <p class="italic">Aucun film à afficher correspondant à votre profil. Vous pouvez le modifier en cliquant sur l'icône en haut à droite puis profil.</p>
        </div>
          <div class="card bg-base-100 border border-secondary w-75 h-112 shadow-sm group mb-5" v-for="movie in movies" :key="movie.id">
            <figure>
              <img class="group-hover:hidden rounded-b-2xl" :src="movie.posterPath" alt="cover">
              <img class="hidden group-hover:block" :src="movie.backdropPath" alt="cover">
            </figure>
            <div class="card-body hidden group-hover:block">
              <h1 class="card-title">{{ movie.title }}</h1>
              <p class="card-text line-clamp-5">{{ movie.overview }}</p>
              <div class="card-action align-item-bottom">
                <button class="btn btn-secondary btn-outline absolute bottom-5 left-5 right-5" @click="markAsWatched(movie.id)">J'ai vu</button>
<!--                TODO: Ajouter un loader quand on marque comme vu + quand les films chargent -->
              </div>
            </div>
          </div>
      </div>
    </div>
  </div>
</template>

<style scoped>

</style>
