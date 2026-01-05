import { useState } from "react";
import AddMovie from "./components/AddMovie";
import SearchBar from "./components/SearchBar";
import MovieList from "./components/MovieList";

export default function MovieService() {
  const [movies, setMovies] = useState([]);
  const [search, setSearch] = useState("");

  const addMovie = (movie) => {
    setMovies(prev => [...prev, movie]);
  };

  const deleteMovie = (id) => {
    setMovies(prev => prev.filter(m => m.id !== id));
  };

  const clearAll = () => {
    setMovies([]);
  };

  const filteredMovies = movies.filter(m =>
    m.name.toLowerCase().includes(search.toLowerCase())
  );

  const toggleWatched = (id) => {
    setMovies(prev =>
      prev.map(m =>
        m.id === id ? { ...m, watched: !m.watched } : m
      )
    );
  };


  return (
    <div className="app">
      <h1>Movie Watchlist</h1>
      <p className="subtitle">Track movies you want to watch</p>

      <AddMovie onAdd={addMovie} />

      


      <SearchBar value={search} onChange={setSearch} />


      <div className="count-row">
        <span>Movies in Watchlist: {filteredMovies.length}</span>
        {movies.length > 0 && (
          <button className="clear-btn" onClick={clearAll}>Clear All</button>
        )}
      </div>

      {movies.length > 0 && filteredMovies.length === 0 ? (
          <p className="empty">
            No movies found. Try a different search!
          </p>
        ) : (
          <MovieList
            movies={filteredMovies}
            onDelete={deleteMovie}
            onToggleWatched={toggleWatched}
          />
        )}
    </div>
  );
}