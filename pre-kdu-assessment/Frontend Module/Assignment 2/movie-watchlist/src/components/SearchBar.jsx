import PropTypes from 'prop-types';

export default function SearchBar({ value, onChange }) {

  SearchBar.propTypes = {
  value: PropTypes.func.isRequired, 
  onChange: PropTypes.func.isRequired
  };

  return (
    <input
      className="search-input"
      value={value}
      onChange={e => onChange(e.target.value)}
      placeholder="Search movies..."
    />
  );
}
