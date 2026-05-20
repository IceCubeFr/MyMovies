<script setup>
import {onMounted, ref} from "vue";

const genres = ref([]);

onMounted(() => {
  genres.value.push("");
})
</script>

<template>
<form>
  <fieldset class="fieldset border-secondary rounded-box w-xs sm:w-xl md:w-2xl">
    <legend class="fieldset-legend p">Modifier votre profil</legend>


  </fieldset>
</form>
</template>

<style scoped>

</style>
