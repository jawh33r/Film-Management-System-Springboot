import React, { useState, useEffect } from 'react';
import { filmAPI } from '../services/api';

const FilmForm = ({ film, categories, onClose, onSuccess }) => {
  const [formData, setFormData] = useState({
    title: '',
    description: '',
    director: '',
    releaseYear: '',
    duration: '',
    rating: '',
    category: '',
  });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    if (film) {
      setFormData({
        title: film.title || '',
        description: film.description || '',
        director: film.director || '',
        releaseYear: film.releaseYear || '',
        duration: film.duration || '',
        rating: film.rating || '',
        category: film.category?.id || '',
      });
    } else {
      setFormData({
        title: '',
        description: '',
        director: '',
        releaseYear: '',
        duration: '',
        rating: '',
        category: '',
      });
    }
  }, [film]);

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
    setError('');
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    try {
      if (!formData.title || !formData.director || !formData.releaseYear) {
        setError('Title, director, and release year are required fields');
        setLoading(false);
        return;
      }

      if (!formData.category) {
        setError('Please select a category');
        setLoading(false);
        return;
      }

      const categoryId = parseInt(formData.category);
      const selectedCat = categories.find((c) => c.id === categoryId);

      if (!selectedCat) {
        setError('Selected category is invalid');
        setLoading(false);
        return;
      }

      const filmData = {
        title: formData.title,
        description: formData.description,
        director: formData.director,
        releaseYear: parseInt(formData.releaseYear),
        duration: formData.duration ? parseInt(formData.duration) : null,
        rating: formData.rating ? parseFloat(formData.rating) : null,
        category: selectedCat,
      };

      if (film) {
        await filmAPI.update(film.id, filmData);
      } else {
        await filmAPI.create(filmData);
      }

      onSuccess();
    } catch (err) {
      console.error('Error:', err);
      const errorMsg = err.response?.data?.message || err.response?.data || 'Failed to save film. Please try again.';
      setError(typeof errorMsg === 'string' ? errorMsg : JSON.stringify(errorMsg));
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="card">
      <h2>{film ? 'Edit Film' : 'Add New Film'}</h2>
      {error && <div className="alert alert-error">{error}</div>}
      <form onSubmit={handleSubmit}>
        <div className="form-group">
          <label>Title *</label>
          <input
            type="text"
            name="title"
            value={formData.title}
            onChange={handleChange}
            required
          />
        </div>
        <div className="form-group">
          <label>Description</label>
          <textarea
            name="description"
            value={formData.description}
            onChange={handleChange}
          />
        </div>
        <div className="form-group">
          <label>Director *</label>
          <input
            type="text"
            name="director"
            value={formData.director}
            onChange={handleChange}
            required
          />
        </div>
        <div className="form-group">
          <label>Release Year *</label>
          <input
            type="number"
            name="releaseYear"
            min="1800"
            max="2100"
            value={formData.releaseYear}
            onChange={handleChange}
            required
          />
        </div>
        <div className="form-group">
          <label>Duration (minutes)</label>
          <input
            type="number"
            name="duration"
            min="1"
            value={formData.duration}
            onChange={handleChange}
          />
        </div>
        <div className="form-group">
          <label>Rating (0-10)</label>
          <input
            type="number"
            name="rating"
            step="0.1"
            min="0"
            max="10"
            value={formData.rating}
            onChange={handleChange}
          />
        </div>
        <div className="form-group">
          <label>Category *</label>
          <select
            name="category"
            value={formData.category}
            onChange={handleChange}
            required
          >
            <option value="">Select a category</option>
            {categories && categories.length > 0 ? (
              categories.map((cat) => (
                <option key={cat.id} value={cat.id}>
                  {cat.name}
                </option>
              ))
            ) : (
              <option disabled>No categories available</option>
            )}
          </select>
        </div>
        <div className="form-actions">
          <button
            type="button"
            className="btn btn-secondary"
            onClick={onClose}
            disabled={loading}
          >
            Cancel
          </button>
          <button type="submit" className="btn btn-primary" disabled={loading}>
            {loading ? 'Saving...' : film ? 'Update' : 'Create'}
          </button>
        </div>
      </form>
    </div>
  );
};

export default FilmForm;


