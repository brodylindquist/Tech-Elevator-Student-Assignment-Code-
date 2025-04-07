import { beforeEach, describe, expect, test } from 'vitest';
import { render, screen } from '@testing-library/react';
import MoviesView from '../src/views/MoviesView/MoviesView';
import MovieService from '../src/services/MovieService';

const allMovies = MovieService.getMovies();
const likedMovies = [3, 4, 7, 9];

beforeEach(() => {
  render(<MoviesView />);
});

describe('MoviesView component tests', () => {
  test('Step Two: Should have a table', () => {
    const tableElement = screen.getByRole('table');
    expect(tableElement).toBeDefined();
    expect(tableElement.tagName).toBe('TABLE');
  });

  test('Step Two: Should have a table head', () => {
    const tableElement = screen.getByRole('table');
    expect(tableElement).toBeDefined();

    const firstTableRowElement = tableElement.children[0];
    expect(firstTableRowElement).toBeDefined();
    expect(firstTableRowElement.tagName).toBe('THEAD');
  });

  test('Step Two: Should have 5 columns in table', () => {
    const tableRowElements = screen.getAllByRole('row');
    expect(tableRowElements).toBeDefined();
    expect(tableRowElements.length).toBeGreaterThan(0); // need to have at least one row to determine the number of columns
    expect(tableRowElements[0].children.length).toBeGreaterThanOrEqual(5); // won't penalize if there's more than five
  });

  test('Step Two: Should have all movie data in table body', () => {
    const tableElement = screen.getByRole('table');
    const allRows = Array.from(tableElement.rows);
    const tableRows = allRows.filter((row) => row.children[0].tagName !== 'TH'); // filter header row
    expect(tableRows.length).toBe(allMovies.length);
    for (const tableRow of tableRows) {
      expect(tableRow.textContent).toBeDefined();
      expect(allMovies.some((movie) => tableRow.textContent.includes(movie.title))).toBeTruthy();
      expect(allMovies.some((movie) => tableRow.textContent.includes(movie.releaseDate))).toBeTruthy();
      expect(allMovies.some((movie) => tableRow.textContent.includes(movie.rating))).toBeTruthy();
      expect(allMovies.some((movie) => tableRow.textContent.includes(movie.director))).toBeTruthy();
      expect(allMovies.some((movie) => tableRow.textContent.includes(movie.userLiked ? 'Liked' : ''))).toBeTruthy();
    }
  });

  test('Step Three: Should have a styled table', () => {
    const tableElement = screen.getByRole('table');
    expect(tableElement).toBeDefined();
    expect(tableElement.tagName).toBe('TABLE');
    expect(tableElement.classList).toBeDefined();
    expect(tableElement.classList.value).toContain('tableFull');
  });

  test('Step Three: Should have movie title in table cell with class "movieTitle"', () => {
    for (const movie of allMovies) {
      const movieTitleElement = screen.getByText(movie.title);
      expect(movieTitleElement).toBeDefined();
      expect(movieTitleElement.tagName).toBe('TD');
      expect(movieTitleElement.classList).toBeDefined();
      expect(movieTitleElement.classList.value).toContain('movieTitle');
    }
  });

  test('Step Four: Should have a Like/Unlike button in each row', () => {
    for (const movie of allMovies) {
      const movieTitleElement = screen.getByText(movie.title);
      const movieRow = movieTitleElement.parentElement;
      const buttonElement = movieRow.querySelector('button');
      expect(buttonElement).toBeDefined();
      expect(buttonElement.tagName).toBe('BUTTON');
      expect(buttonElement.classList).toBeDefined();
      expect(buttonElement.classList.value).toContain('likeButton');
      expect(buttonElement.textContent).toBeDefined();
      if (likedMovies.includes(movie.movieId)) {
        expect(buttonElement.textContent).toBe('Unlike');
      } else {
        expect(buttonElement.textContent).toBe('Like');
      }
    }
  });

  test('Step Five: Should have a button with text "Unlike" after clicking "Like"', () => {
    for (const nonLikedMovie of allMovies.filter((movie) => !likedMovies.includes(movie.movieId))) {
      const movieTitleElement = screen.getByText(nonLikedMovie.title);
      const movieRow = movieTitleElement.parentElement;
      const buttonElement = movieRow.querySelector('button');
      expect(buttonElement).toBeDefined();
      expect(buttonElement.tagName).toBe('BUTTON');
      expect(buttonElement.textContent).toBe('Like');
      buttonElement.click();
      expect(buttonElement.textContent).toBe('Unlike');
    }
  });

  test('Step Five: Should have a button with text "Like" after clicking "Unlike"', () => {
    for (const likedMovie of allMovies.filter((movie) => likedMovies.includes(movie.movieId))) {
      const movieTitleElement = screen.getByText(likedMovie.title);
      const movieRow = movieTitleElement.parentElement;
      const buttonElement = movieRow.querySelector('button');
      expect(buttonElement).toBeDefined();
      expect(buttonElement.tagName).toBe('BUTTON');
      expect(buttonElement.textContent).toBe('Unlike');
      buttonElement.click();
      expect(buttonElement.textContent).toBe('Like');
    }
  });

});
