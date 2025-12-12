import React, { useState, useEffect } from 'react';
import { filmAPI, categoryAPI } from '../services/api';
import { useAuth } from '../context/AuthContext';
import FilmForm from './FilmForm';

const Films = () => {
  const { isAdmin } = useAuth();
  const [films, setFilms] = useState([]);
  const [categories, setCategories] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  const [showForm, setShowForm] = useState(false);
  const [editingFilm, setEditingFilm] = useState(null);
  const [searchTerm, setSearchTerm] = useState('');
  const [selectedCategory, setSelectedCategory] = useState('');
  const [sortField, setSortField] = useState('title');
  const [sortOrder, setSortOrder] = useState('asc');
  const [currentPage, setCurrentPage] = useState(1);
  const itemsPerPage = 10;

  useEffect(() => {
    loadFilms();
    loadCategories();
  }, []);

  useEffect(() => {
    if (showForm) {
      loadCategories();
    }
  }, [showForm]);

  const loadFilms = async () => {
    try {
      setLoading(true);
      const response = await filmAPI.getAll();
      setFilms(response.data);
      setError('');
    } catch (err) {
      setError('Failed to load films');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const loadCategories = async () => {
    try {
      const response = await categoryAPI.getAll();
      setCategories(response.data || []);
    } catch (err) {
      console.error('Failed to load categories:', err);
      setCategories([]);
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm('Are you sure you want to delete this film?')) {
      return;
    }

    try {
      await filmAPI.delete(id);
      setSuccess('Film deleted successfully');
      loadFilms();
      setTimeout(() => setSuccess(''), 3000);
    } catch (err) {
      setError('Failed to delete film');
      setTimeout(() => setError(''), 3000);
    }
  };

  const handleEdit = (film) => {
    setEditingFilm(film);
    loadCategories();
    setShowForm(true);
  };

  const handleAddFilm = () => {
    loadCategories();
    setShowForm(true);
  };

  const handleFormClose = () => {
    setShowForm(false);
    setEditingFilm(null);
  };

  const handleFormSuccess = () => {
    setShowForm(false);
    setEditingFilm(null);
    loadFilms();
    loadCategories();
    setSuccess('Film saved successfully');
    setTimeout(() => setSuccess(''), 3000);
  };

  const handleSort = (field) => {
    if (sortField === field) {
      setSortOrder(sortOrder === 'asc' ? 'desc' : 'asc');
    } else {
      setSortField(field);
      setSortOrder('asc');
    }
  };

  // Filter and sort films
  const filteredFilms = films
    .filter((film) => {
      const matchesSearch = film.title
        .toLowerCase()
        .includes(searchTerm.toLowerCase()) ||
        (film.director && film.director.toLowerCase().includes(searchTerm.toLowerCase()));
      const matchesCategory =
        !selectedCategory || film.category?.id === parseInt(selectedCategory);
      return matchesSearch && matchesCategory;
    })
    .sort((a, b) => {
      let aValue = a[sortField];
      let bValue = b[sortField];

      if (sortField === 'category') {
        aValue = a.category?.name || '';
        bValue = b.category?.name || '';
      }

      if (typeof aValue === 'string') {
        aValue = aValue.toLowerCase();
        bValue = bValue ? bValue.toLowerCase() : '';
      }

      if (sortOrder === 'asc') {
        return aValue > bValue ? 1 : -1;
      } else {
        return aValue < bValue ? 1 : -1;
      }
    });

  // Pagination
  const totalPages = Math.ceil(filteredFilms.length / itemsPerPage);
  const startIndex = (currentPage - 1) * itemsPerPage;
  const paginatedFilms = filteredFilms.slice(
    startIndex,
    startIndex + itemsPerPage
  );

  const getSortClass = (field) => {
    if (sortField !== field) return 'sortable';
    return `sortable sort-${sortOrder}`;
  };

  if (loading) {
    return <div className="loading">Loading films...</div>;
  }

  return (
    <div>
      <div className="page-header">
        <h1 className="page-title">🎬 Films</h1>
        {isAdmin() && (
          <button className="btn btn-primary" onClick={handleAddFilm}>
            Add Film
          </button>
        )}
      </div>

      {error && <div className="alert alert-error">{error}</div>}
      {success && <div className="alert alert-success">{success}</div>}

      <div className="search-filter">
        <input
          type="text"
          placeholder="Search films by title or director..."
          value={searchTerm}
          onChange={(e) => {
            setSearchTerm(e.target.value);
            setCurrentPage(1);
          }}
        />
        <select
          value={selectedCategory}
          onChange={(e) => {
            setSelectedCategory(e.target.value);
            setCurrentPage(1);
          }}
        >
          <option value="">All Categories</option>
          {categories.map((cat) => (
            <option key={cat.id} value={cat.id}>
              {cat.name}
            </option>
          ))}
        </select>
      </div>

      {showForm && (
        <FilmForm
          film={editingFilm}
          categories={categories}
          onClose={handleFormClose}
          onSuccess={handleFormSuccess}
        />
      )}

      <div className="table-container">
        {paginatedFilms.length === 0 ? (
          <div className="card empty-state">
            <div className="empty-state-icon">🎬</div>
            <p>No films found</p>
          </div>
        ) : (
          <table>
            <thead>
              <tr>
                <th
                  className={getSortClass('title')}
                  onClick={() => handleSort('title')}
                >
                  Title
                </th>
                <th
                  className={getSortClass('director')}
                  onClick={() => handleSort('director')}
                >
                  Director
                </th>
                <th
                  className={getSortClass('releaseYear')}
                  onClick={() => handleSort('releaseYear')}
                >
                  Year
                </th>
                <th
                  className={getSortClass('duration')}
                  onClick={() => handleSort('duration')}
                >
                  Duration
                </th>
                <th
                  className={getSortClass('rating')}
                  onClick={() => handleSort('rating')}
                >
                  Rating
                </th>
                <th
                  className={getSortClass('category')}
                  onClick={() => handleSort('category')}
                >
                  Category
                </th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {paginatedFilms.map((film) => (
                <tr key={film.id}>
                  <td>{film.title}</td>
                  <td>{film.director || '-'}</td>
                  <td>{film.releaseYear || '-'}</td>
                  <td>{film.duration ? `${film.duration} min` : '-'}</td>
                  <td>{film.rating ? `${film.rating}/10` : '-'}</td>
                  <td>{film.category?.name || '-'}</td>
                  <td>
                    {isAdmin() && (
                      <div className="action-buttons">
                        <button
                          className="btn btn-secondary btn-sm"
                          onClick={() => handleEdit(film)}
                        >
                          Edit
                        </button>
                        <button
                          className="btn btn-danger btn-sm"
                          onClick={() => handleDelete(film.id)}
                        >
                          Delete
                        </button>
                      </div>
                    )}
                    {!isAdmin() && <span style={{ color: '#999' }}>View only</span>}
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>

      {totalPages > 1 && (
        <div className="pagination">
          <button
            onClick={() => setCurrentPage((p) => Math.max(1, p - 1))}
            disabled={currentPage === 1}
          >
            Previous
          </button>
          <span className="pagination-info">
            Page {currentPage} of {totalPages} ({filteredFilms.length} films)
          </span>
          <button
            onClick={() => setCurrentPage((p) => Math.min(totalPages, p + 1))}
            disabled={currentPage === totalPages}
          >
            Next
          </button>
        </div>
      )}
    </div>
  );
};

export default Films;


