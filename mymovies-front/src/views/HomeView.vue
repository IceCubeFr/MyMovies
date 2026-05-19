<script setup>
import { ref, onMounted, onUnmounted, computed } from 'vue'

const slides = ref([
  { id: 1, url: 'https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fwww.4wearegamers.com%2Fwp-content%2Fuploads%2F2025%2F11%2Fsuper-mario-galaxy-film-1068x601.jpg&f=1&nofb=1&ipt=3c59511071eb875b337e579acf66117b321635881206915d860bbce7b6b97e26', alt: 'Slide 1' },
  { id: 2, url: 'https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Ffr.web.img3.acsta.net%2Fr_1280_720%2Fpictures%2F23%2F02%2F13%2F10%2F46%2F4930349.jpg&f=1&nofb=1&ipt=7220ddeb753f6755f2a368e63e18a47e511ba0539b7947a356ab449a62efa539', alt: 'Slide 2' },
  { id: 3, url: 'https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fwww.bandes-annonces.fr%2Fimages%2Fvideo%2F3458243%2Fplayer%2Fperso-player_preview.jpg%3Fv%3D1758566931&f=1&nofb=1&ipt=45281968f6adaaec329f15d620dc86de4beee10471552a797125ffa72af3e95f', alt: 'Slide 3' },
  { id: 4, url: 'https://external-content.duckduckgo.com/iu/?u=http%3A%2F%2Flestoilesheroiques.fr%2Fwp-content%2Fuploads%2F2013%2F12%2Fthe-amazing-spider-man-2-affiche-poster-film.jpg&f=1&nofb=1&ipt=14593af95ea7248e5af6707c39bbfa6c004767ac8f5fd7c73d870f03a17a5f59', alt: 'Slide 4' },
])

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

onMounted(() => {
  startTimer()
})

onUnmounted(() => {
  stopTimer()
})
</script>

<template>
<div class="home-view card card-border">
  <div class="card-body rounded-lg">
    <div
      class="relative w-full max-w-4xl mx-auto overflow-hidden rounded-box shadow-lg"
      @mouseenter="stopTimer"
      @mouseleave="startTimer"
    >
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
    <RouterLink to="/login" class="btn btn-lg btn-primary btn-outline">Plongez dans l'univers du cinema</RouterLink>
  </div>
</div>
<div class="home-view card image-full">
  <figure>
    <img src="https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Ffr.web.img5.acsta.net%2Fpictures%2F15%2F03%2F12%2F16%2F36%2F431214.jpg&f=1&nofb=1&ipt=bb3aceb40677da96096333f972c1e1bca0c463cccebb071cd3364eec251890fa" alt="affiche fast and furious 7">
  </figure>
  <div class="card-body rounded-lg text-accent-content">
    <h1 class="card-title font-weight-bold text-xl">Recommendations basées sur votre profil</h1>
    <p class="card-text">En trois clics, définissez vos préférences et choisissez vos films préférés</p>
  </div>
</div>
</template>

<style scoped>
.home-view {
  margin: 1%;
}
</style>
