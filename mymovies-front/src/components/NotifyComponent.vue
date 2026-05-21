<script setup>
defineProps({
  error: String,
  type: String
});
</script>

<template>
<div :class="`notify-container alert alert-${type}`" v-if="error !== ''">{{ error }}</div>
</template>

<style scoped>

</style>
