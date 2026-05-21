const API_URL = import.meta.env.VITE_API_URL;

export async function browseTopYearMovies(year) {
  return await fetch(API_URL + "/browse/topyear/" + year);
}
