import {API_URL} from "@/config.js";

export async function browseTopYearMovies(year) {
  return await fetch(API_URL + "/browse/topyear/" + year);
}
