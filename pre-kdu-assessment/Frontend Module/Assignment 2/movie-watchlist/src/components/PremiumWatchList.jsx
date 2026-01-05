import MovieItem from "./MovieItem";
import PropTypes from 'prop-types';
import { useState , useEffect } from "react";

export default function PremiumWatchList({onDelete, onToggleWatched }) {
  
  const [premiumMovies, setPremiumMovies] = useState([]);

  useEffect(() => {
    addPremiumMovie()
    addPremiumMovie()
    addPremiumMovie()
  });

  PremiumWatchList.propTypes = {
      movies: PropTypes.func.isRequired, 
      onToggleWatched: PropTypes.func.isRequired, 
      onDelete: PropTypes.func.isRequired
      };
  
      
  const addPremiumMovie = (movie) => {
    setPremiumMovies(prev => [...prev, movie]);
  };

  return (
    <div >
      <div className="list">
            {premiumMovies.map(movie => (
              <MovieItem
                key={movie.id}
                movie={movie}
                onDelete={onDelete}
                onToggleWatched={onToggleWatched}
              />
            ))}
          </div>
    </div>
  );
}