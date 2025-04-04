import axios from "axios";

const books = axios.create({baseURL: "https://teapi.netlify.app/api/books"});
const movies = axios.create({baseURL: "https://teapi.netlify.app/api/movies"})

/**
 * Get all books from the API
 * @returns {Promise} A promise that resolves with an array of book objects
 */
function getBooks() {
    return books.get().then(response => response.data);
}

/**
 * Get a book by its ID
 * @param {number} id The ID of the book to retrieve
 * @returns {Promise} A promise that resolves with the book object
 */
function getBookById(id) {
    return books.get("/"+id).then(response => response.data);
}

/**
 * Get all movies from the API
 * @returns {Promise} A promise that resolves with an array of movie objects
 */
function getMovies() {
    return movies.get().then(response => response.data);
}

/**
 * Get a movie by its ID
 * @param {number} id The ID of the movie to retrieve
 * @returns {Promise} A promise that resolves with the movie object
 */
function getMovieById(id) {
    return movies.get("/"+id).then(response => response.data);
}


// do not modify the following line
export { getBooks, getBookById, getMovies, getMovieById };