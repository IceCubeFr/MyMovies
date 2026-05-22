<script setup>
defineProps({
  error: String
});
</script>

<template>
<div :class="`notify-container alert alert-error`" v-if="error !== ''">{{ error }}</div>
</template>

<style scoped>

</style>
