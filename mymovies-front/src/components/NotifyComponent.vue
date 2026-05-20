<script setup>
import {ref, watch} from "vue";

const props = defineProps({
  error: String,
  type: String,
  time: Number
});

const timeout = ref();
const errorMessage = ref("");
const errorType = ref("");

watch(() => props.error, () => {
  clearTimeout(timeout.value);
  errorMessage.value = props.error;
  errorType.value = props.type;
  timeout.value = setTimeout(() => errorMessage.value = "", props.time);
});
</script>

<template>
<div :class="'notify-container alert alert-' + errorType" v-if="errorMessage !== ''">{{ errorMessage }}</div>
</template>

<style scoped>
.notify-container {
  position: absolute;
  bottom: 1%;
  right: 1%;
}
</style>
