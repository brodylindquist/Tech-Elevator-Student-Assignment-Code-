import { describe, test, expect, vi } from 'vitest';
import { render, screen, fireEvent } from '@testing-library/react';
import '@testing-library/jest-dom';
import BookCard from '../src/components/BookCard/BookCard';

const mockBook = {
  id: 1,
  title: 'Mock Book 1',
  authors: [{ id: 22, fullName: 'Author One' }],
  genres: [{ id: 333, name: 'Fiction' }],
  overview: 'Mock overview',
  coverImage: '/mock-cover.jpg',
};

const [likeTextRegEx, likedTextRegex] = [/🤍 like/i , /❤️ liked/i];

describe('BookCard tests', () => {

  test('Step Four: BookCard receives book prop and displays the correct title', () => {
    render(<BookCard book={mockBook} onLike={() => {}} />);
    expect(screen.getByText(mockBook.title)).toBeInTheDocument();
  });

  test('Step Four: BookCard receives book prop and displays the correct overview', () => {
    render(<BookCard book={mockBook} onLike={() => {}} />);
    expect(screen.getByText(mockBook.overview)).toBeInTheDocument();
  });

  test('Step Four: BookCard receives book prop and displays book cover image', () => {
    render(<BookCard book={mockBook} onLike={() => {}} />);
    const img = screen.getByRole('img');
    expect(img).toHaveAttribute('src', expect.stringContaining(mockBook.coverImage));
  });

  test('Step Four: BookCard has a like button', () => {
    render(<BookCard book={mockBook} onLike={() => {}} />);
    expect(screen.getByRole('button', { name: likeTextRegEx })).toBeInTheDocument();
  });

  test('Step Five: BookCard receives callback prop and calls it when button is clicked', () => {
    const mockOnLike = vi.fn();

    render(<BookCard book={mockBook} onLike={mockOnLike} />);

    // Click the Like button
    const likeButtons = screen.getAllByText(likeTextRegEx);
    const likeButton = likeButtons[0];
    fireEvent.click(likeButton);

    // Ensure onLike was called with the correct argument
    expect(mockOnLike).toHaveBeenCalledWith(1);

    // Ensure button text changes to 'Liked'
    expect(likeButton).toHaveTextContent(likedTextRegex);

    // Click again to unlike
    fireEvent.click(likeButton);
    expect(mockOnLike).toHaveBeenCalledWith(-1);
  });

});
