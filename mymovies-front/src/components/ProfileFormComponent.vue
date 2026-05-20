<script setup>
import {onMounted, ref, watch} from "vue";
import {fetchGenres} from "@/services/fetchGenres.js";
import {fetchPeople} from "@/services/fetchPeople.js";
import {fetchKeyWords} from "@/services/fetchKeyWords.js";
import router from "@/router/index.js";
import {updateProfile} from "@/services/updateProfile.js";

const genres = ref([]);
const keywords = ref([]);
const people = ref([]);

const selectedGenre = ref();
const selectedPeople = ref([]);
const selectedKeywords = ref([]);
const showAdultContent = ref(false);

const searchPeopleQuery = ref("");
const searchKeywordsQuery = ref("");

const showPeopleDropdown = ref(false);
const showKeywordsDropdown = ref(false);

onMounted(async () => {
  const resGenres = await fetchGenres();
  if(resGenres.ok){
    genres.value = await resGenres.json();
  }
  const resPeople = await fetchPeople();
  if(resPeople.ok){
    people.value = await resPeople.json();
  }

  const resKeywords = await fetchKeyWords();
  if(resKeywords.ok){
    keywords.value = await resKeywords.json();
  }

  const savedGenre = localStorage.getItem("genre");
  if(savedGenre !== null && savedGenre !== undefined){
    selectedGenre.value = savedGenre;
  }

  const savedPeople = localStorage.getItem("people");
  if(savedPeople !== null && savedPeople !== undefined) {
    selectedPeople.value = JSON.parse(savedPeople);
  }

  const savedKeywords = localStorage.getItem("keywords");
  if(savedKeywords !== null && savedKeywords !== undefined){
    selectedKeywords.value = JSON.parse(savedKeywords);
  }

  const savedShowAdult = localStorage.getItem("showAdult");
  if(savedShowAdult !== null && savedShowAdult !== undefined) {
    showAdultContent.value = savedShowAdult;
  }
})

watch(() => searchPeopleQuery.value, async () => {
  const query = (String)(searchPeopleQuery.value).toLowerCase().trim();
  const res = await fetchPeople(query);
  const peopleRes = await res.json();
  people.value = peopleRes.filter((item) => !selectedPeople.value.includes(item));
})

watch(() => searchKeywordsQuery.value, async () => {
  const query = (String)(searchKeywordsQuery.value).toLowerCase().trim();
  const res = await fetchKeyWords(query);
  const keyRes = await res.json();
  keywords.value = keyRes.filter((item) => !selectedKeywords.value.includes(item));
})

const selectPerson = (person) => {
  selectedPeople.value.push(person);
  searchPeopleQuery.value = "";
  showPeopleDropdown.value = false;
};

const removePerson = (personId) => {
  selectedPeople.value = selectedPeople.value.filter(p => p.id !== personId);
};

const selectKeyword = (kw) => {
  selectedKeywords.value.push(kw);
  searchKeywordsQuery.value = "";
  showKeywordsDropdown.value = false;
};

const removeKeyword = (kwId) => {
  selectedKeywords.value = selectedKeywords.value.filter(k => k.id !== kwId);
};

const update = () => {
  localStorage.setItem("genre", selectedGenre.value);
  localStorage.setItem("people", JSON.stringify(selectedPeople.value));
  localStorage.setItem("keywords", JSON.stringify(selectedKeywords.value));
  localStorage.setItem("showAdult", showAdultContent.value);
  updateProfile(selectedGenre.value,
    selectedKeywords.value,
    selectedPeople.value,
    showAdultContent.value);
  router.push("/browse");
}
</script>

<template>
<form @submit.prevent="update">
  <fieldset class="fieldset border-secondary rounded-box w-xs sm:w-xl md:w-2xl">
    <label for="genre-select" class="label">Genre:</label>
    <select v-model="selectedGenre" class="select w-full" id="genre-select">
      <option selected>Aucun genre</option>
      <option v-for="genre in genres" :key="genre.id" :value="genre.id"> {{ genre.name }} </option>
    </select>

    <div class="form-control w-full relative mb-4">
      <label class="label font-semibold" for="searchPeople">Personnes</label>
      <input
        type="text"
        id="searchPeople"
        placeholder="Rechercher une personne..."
        class="input input-bordered w-full"
        v-model="searchPeopleQuery"
        @focus="showPeopleDropdown = true"
      />

      <ul v-if="showPeopleDropdown && people.length > 0" class="menu bg-base-200 w-full rounded-box absolute top-full left-0 z-50 shadow-lg mt-1 max-h-48 overflow-y-auto">
        <li v-for="person in people" :key="person.id">
          <button type="button" @click="selectPerson(person)">{{ person.name }}</button>
        </li>
      </ul>
      <div v-if="selectedPeople.length > 0" class="flex flex-wrap gap-2 mb-2">
        <div v-for="person in selectedPeople" @click="removePerson(person.id)" :key="person.id" class=" badge badge-secondary gap-2 p-3 m-1 cursor-pointer">
          {{ person.name }} ✕
        </div>
      </div>
    </div>

    <div class="form-control w-full relative mb-4">
      <label class="label font-semibold" for="keywords">Mots-clés</label>

      <input
        type="text"
        id="keywords"
        placeholder="Rechercher un mot-clé..."
        class="input input-bordered w-full"
        v-model="searchKeywordsQuery"
        @focus="showKeywordsDropdown = true"
      />

      <div v-if="selectedKeywords.length > 0" class="flex flex-wrap gap-2 mb-2 m-1">
        <div v-for="kw in selectedKeywords" @click="removeKeyword(kw.id)" :key="kw.id" class="badge badge-accent gap-2 p-3 cursor-pointer">
          {{ kw.name }} ✕
        </div>
      </div>

      <ul v-if="showKeywordsDropdown && keywords.length > 0" class="menu bg-base-200 w-full rounded-box absolute top-[100%] left-0 z-50 shadow-lg mt-1 max-h-48 overflow-y-auto">
        <li v-for="kw in keywords" :key="kw.id">
          <button type="button" @click="selectKeyword(kw)">{{ kw.name }}</button>
        </li>
      </ul>
    </div>
    <label for="showAdult" class="label">Afficher le contenu pour adultes</label>
    <input type="checkbox" v-model="showAdultContent" class="toggle toggle-primary mb-4" id="showAdult" />
    <input type="submit" value="Mettre à jour le profil" class="btn btn-primary"/>
  </fieldset>
</form>
</template>

<style scoped>

</style>
