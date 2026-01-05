import MovieItem from "./MovieItem";
import PropTypes from 'prop-types';

export default function MovieList({ movies, onDelete, onToggleWatched }) {
  // Case 1: No movies at all
  if (movies.length === 0) {
    return (
      <p className="empty">
        Your watchlist is empty. Add your first movie!
      </p>
    );
  }

    MovieList.propTypes = {
    movies: PropTypes.func.isRequired, 
    onToggleWatched: PropTypes.func.isRequired, 
    onDelete: PropTypes.func.isRequired
    };

  return (
    <div className="list">
      {movies.map(movie => (
        <MovieItem
          key={movie.id}
          movie={movie}
          onDelete={onDelete}
          onToggleWatched={onToggleWatched}
        />
      ))}
    </div>
  );
}
