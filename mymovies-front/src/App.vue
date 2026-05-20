<script setup>
import { RouterView } from 'vue-router'
import HeaderComponent from "./components/HeaderComponent.vue";
import {ref} from "vue";

const headerRef = ref();

const checkLogin = () => {
  if(headerRef.value) {
    headerRef.value.checkLogin();
  }
}
</script>

<template>
  <HeaderComponent ref="headerRef" />
  <RouterView @onLogin="checkLogin()" />
</template>

<style scoped>

</style>
