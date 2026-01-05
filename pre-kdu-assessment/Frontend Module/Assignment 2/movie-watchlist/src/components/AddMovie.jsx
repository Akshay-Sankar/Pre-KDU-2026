import { useState } from "react";
import PropTypes from 'prop-types';

export default function AddMovie({ onAdd }) {
  const [name, setName] = useState("");
  const [rating, setRating] = useState(5);

  const handleAdd = () => {
    if (!name.trim()) {
      alert("Movie name cannot be empty");
      return;
    }

    onAdd({
      id: Date.now(),
      name: name.trim(),
      rating,
      watched: false
    });

    setName("");
    setRating(5);
  };

  AddMovie.propTypes = {
  onAdd: PropTypes.func.isRequired, 
  };

  return (
    <div className="card">
      <label>Movie Name</label>
      <input
        value={name}
        onChange={e => setName(e.target.value)}
        placeholder="Enter movie name..."
      />

      <label>Rating</label>
      <select
        value={rating}
        onChange={e => setRating(Number(e.target.value))}
      >
        {[1,2,3,4,5].map(n => (
          <option key={n} value={n}>{n} Stars</option>
        ))}
      </select>

      <button className="primary-btn" onClick={handleAdd}>
        + Add to Watchlist
      </button>
    </div>
  );
}
