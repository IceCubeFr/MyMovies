<script setup>
import {browseMovies} from "@/services/browseMovies.js";
import {markMovieWatched} from "@/services/markMovieWatched.js";
import {onMounted, ref} from "vue";

defineProps({
  movies: Array,
  title: String,
  canMarkAsWatched: Boolean
})

const watchLoading = ref(false);
const movieWatchedId = ref();

const markAsWatched = async (movieId) => {
  movieWatchedId.value = movieId;
  watchLoading.value = true;
  await markMovieWatched(movieId);
  await browseMovies();
  watchLoading.value = false;
}

onMounted(async () => {
  await browseMovies();
})
</script>

<template>
  <div class="m-10 w-350 max-w-full border border-primary rounded-3xl p-10">
    <h1 class="text-4xl p-6">{{ title }}</h1>
    <div class="flex flex-wrap gap-5 justify-center">
      <div v-if="movies.length === 0 && !watchLoading">
        <p class="italic">
          Aucun film à afficher correspondant à votre profil.
          Vous pouvez le modifier en cliquant sur l'icône en haut à droite puis profil.
        </p>
      </div>
      <div
        v-else
        v-for="movie in movies"
        :key="movie.id"
        class="card bg-base-100 border border-secondary w-75 h-112 shadow-sm group mb-5">
        <figure>
          <img class="group-hover:hidden rounded-b-2xl" :src="movie.posterPath" alt="cover">
          <img class="hidden group-hover:block" :src="movie.backdropPath" alt="cover">
        </figure>
        <div class="card-body hidden group-hover:block">
          <h1 class="card-title">{{ movie.title }}</h1>
          <p class="card-text line-clamp-5">{{ movie.overview }}</p>
          <div class="card-action align-item-bottom">
            <button
              v-if="canMarkAsWatched"
              class="btn btn-secondary btn-outline absolute bottom-5 left-5 right-5"
              @click="markAsWatched(movie.id)">
              J'ai vu
              <span
                v-if="watchLoading && movieWatchedId === movie.id"
                class="loading loading-ring loading-sm"></span>
            </button>
            <div
              v-else
              class="btn btn-secondary btn-outline absolute bottom-5 left-5 right-5 cursor-default">
              Publication : {{ movie.released }}
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>

</style>
