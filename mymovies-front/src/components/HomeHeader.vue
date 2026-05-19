<script setup>

</script>

<template>
  <header class="navbar bg-primary text-primary-content">
    <div class="logo navbar__logo">
      <RouterLink to="/">
        <img src="../assets/logo.png" alt="Logo MyMovies">
      </RouterLink>
    </div>
    <div class="wrapper">
      <nav>
        <RouterLink to="/login" class="btn btn-outline btn-secondary">Se connecter</RouterLink>
        <RouterLink to="/register" class="btn btn-outline btn-secondary">Créer un compte</RouterLink>
      </nav>
    </div>
  </header>
</template>

<style scoped>
header img {
  width: 75px;
  height: 75px;
}

.wrapper nav {
  padding: 1rem;
  display: flex;
  flex-direction: row;
  gap: 1rem;
}
</style>
