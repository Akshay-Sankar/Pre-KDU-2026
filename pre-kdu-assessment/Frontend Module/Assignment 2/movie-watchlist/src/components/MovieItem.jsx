import PropTypes from 'prop-types';

export default function MovieItem({ movie, onDelete, onToggleWatched }) {

  MovieItem.propTypes = {
    movie: PropTypes.func.isRequired, 
    onToggleWatched: PropTypes.func.isRequired, 
    onDelete: PropTypes.func.isRequired
    };

  return (
    <div className="movie-row">
      <div className={movie.watched ? "watched" : ""}>
        <div className="movie-title">{movie.name}</div>
        <div className="stars">
          {"★".repeat(movie.rating)}
        </div>
      </div>

      <div style={{ display: "flex", gap: "0.6rem" }}>
        <button
          className="watch-btn"
          onClick={() => onToggleWatched(movie.id)}
          title="Toggle watched"
        >
          {movie.watched ? "✓" : "○"}
        </button>

        <button
          className="delete-btn"
          onClick={() => onDelete(movie.id)}
          title="Delete"
        >
          🗑
        </button>
      </div>
    </div>
  );
}
