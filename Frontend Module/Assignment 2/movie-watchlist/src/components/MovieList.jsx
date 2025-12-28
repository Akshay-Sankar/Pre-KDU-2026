import MovieItem from "./MovieItem";

export default function MovieList({ movies, onDelete, onToggleWatched }) {
  // Case 1: No movies at all
  if (movies.length === 0) {
    return (
      <p className="empty">
        Your watchlist is empty. Add your first movie!
      </p>
    );
  }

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
