<script setup>
import { ref, onMounted, onUnmounted, computed } from 'vue'
import {browseMovies} from "@/services/browseMovies.js";

const slides = ref([])

const currentIndex = ref(0)
let timer = null
const AUTO_PLAY_INTERVAL = 3000

const nextSlide = () => {

  currentIndex.value = (currentIndex.value + 1) % slides.value.length
}

const prevSlide = () => {
  currentIndex.value = (currentIndex.value - 1 + slides.value.length) % slides.value.length
}

const goToSlide = (index) => {
  currentIndex.value = index
  resetTimer()
}

const startTimer = () => {
  timer = setInterval(nextSlide, AUTO_PLAY_INTERVAL)
}

const stopTimer = () => {
  if (timer) clearInterval(timer)
}

const resetTimer = () => {
  stopTimer()
  startTimer()
}

onMounted(async () => {
  startTimer();
  const movies = await browseMovies();
  if(movies.ok) {
    const body = await movies.json();
    slides.value = [];
    for(const movie of body) {
      slides.value.push({id: movie.id, url: movie.backdropPath, alt: movie.title});
    }
  }
})

onUnmounted(() => {
  stopTimer()
})
</script>

<template>
<div class="container flex flex-col items-center w-full min-w-full min-h-full h-full">
  <div class="home-view card card-border border-primary w-xs sm:w-xl md:w-4xl">
    <div class="card-body rounded-lg">
      <h1 class="card-title font-weight-bold text-xl">Tendances actuelles</h1>
      <div class="relative w-full max-w-4xl mx-auto overflow-hidden rounded-box shadow-lg">
        <div
          class="flex transition-transform duration-1000 ease-in-out"
          :style="{ transform: `translateX(-${currentIndex * 100}%)` }"
        >
          <div
            v-for="slide in slides"
            :key="slide.id"
            class="w-full flex-shrink-0 aspect-[16/9]"
          >
            <img
              :src="slide.url"
              :alt="slide.alt"
              class="w-full h-full object-cover"
            />
          </div>
        </div>
      </div>
      <RouterLink to="/login" class="btn btn-lg btn-secondary btn-outline">Plongez dans l'univers du cinema</RouterLink>
    </div>
  </div>
  <div class="home-view card image-full w-xs sm:w-xl md:w-4xl">
    <figure>
      <img src="https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Ffr.web.img5.acsta.net%2Fpictures%2F15%2F03%2F12%2F16%2F36%2F431214.jpg&f=1&nofb=1&ipt=bb3aceb40677da96096333f972c1e1bca0c463cccebb071cd3364eec251890fa" alt="affiche fast and furious 7">
    </figure>
    <div class="card-body rounded-lg text-accent-content">
      <h1 class="card-title font-weight-bold text-xl">Recommendations basées sur votre profil</h1>
      <p class="card-text">En trois clics, définissez vos préférences et choisissez vos films préférés</p>
      <RouterLink to="/login" class="btn btn-lg btn-secondary btn-outline">Je découvre mon coup de coeur</RouterLink>
    </div>
  </div>
</div>
</template>

<style scoped>
.home-view {
  margin: 1%;
  width: 50%;
}
</style>
