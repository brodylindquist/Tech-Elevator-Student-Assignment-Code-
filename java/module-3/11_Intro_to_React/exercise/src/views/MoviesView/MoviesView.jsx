import MovieService from "../../services/MovieService";
import styles from "./MoviesView.module.css";

export default function MoviesView() {

  const movies = MovieService.getMovies();


  return (
    <>
      <header id="movie-list-header">
        <h2>Movies List</h2>
        <table className = {styles.tableFull}>
          <thead>
            <th>Title</th>
            <th>Release Date</th>
            <th>Rating</th>
            <th>Director</th>
            <th>Liked</th>
          </thead>
          {movies.map(movie => (
            <tr key = {movie.movieId}>
              <td className = {styles.movieTitle}>{movie.title}</td>
              <td>{movie.releaseDate}</td>
              <td>{movie.rating}</td>
              <td>{movie.director}</td>
              <td>
                <button class = {styles.likeButton} 
                onClick = {(event) => event.target.textContent = event.target.textContent=="Like"?"Unlike":"Like"}>
                {movie.userLiked?"Unlike":"Like"}
                </button>
              </td>
            </tr>
          ))}
        </table>
      </header>
    </>
  );
}
