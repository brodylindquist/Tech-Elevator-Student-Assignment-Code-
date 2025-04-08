import { describe, test, expect, beforeEach, vi } from 'vitest';
import { render, screen, waitFor, fireEvent } from '@testing-library/react';
import '@testing-library/jest-dom';
import BooksView from '../src/views/BooksView/BooksView';
import BookService from '../src/services/BookService';

vi.mock('../src/services/BookService');

describe('BooksView tests', () => {
  beforeEach(() => {
    vi.resetAllMocks();

    const mockBooks = {
      data: [
        {
          id: 1,
          title: 'Mock Book 1',
          authors: [{ id: 22, fullName: 'Author One' }],
          genres: [{ id: 333, name: 'Fiction' }],
          overview: 'Mock overview',
          coverImage: '/mock-cover.jpg'
        },
        {
          id: 2,
          title: 'Mock Book 2',
          authors: [{ id: 44, fullName: 'Author Two' }],
          genres: [{ id: 555, name: 'Non-Fiction' }],
          overview: 'Mock overview 2',
          coverImage: '/mock-cover-2.jpg'
        }
      ],
    };

    BookService.getBooks.mockResolvedValue(mockBooks);
  });

  test('Step Three: useEffect fetches books and updates state', async () => {
    render(<BooksView />);

    // Ensure loading message appears first
    expect(screen.getByText(/loading/i)).toBeInTheDocument();

    // Wait until loading disappears and books are rendered
    await waitFor(() => {
      expect(screen.queryByText(/loading/i)).not.toBeInTheDocument();
      expect(screen.getByText(/total books: 2/i)).toBeInTheDocument();
    });
  });

  test('Step Three: BooksView uses BookCard to render books', async () => {
    render(<BooksView />);

    // Wait until loading disappears and books are rendered
    await waitFor(() => {
      expect(screen.queryByText(/loading/i)).not.toBeInTheDocument();
    });

    const bookCards = screen.getAllByRole('article');
    expect(bookCards.length).toBe(2);
    bookCards.forEach((card) => {
      expect(card).toHaveAttribute('class', expect.stringContaining('bookCard'));
    });
  });

  test('Step Five: The likedBooks count is initially 0', async () => {
    render(<BooksView />);

    // Wait until loading disappears and books are rendered
    await waitFor(() => {
      expect(screen.queryByText(/loading/i)).not.toBeInTheDocument();
    });

    expect(screen.getByText(/liked books: 0/i)).toBeInTheDocument();
  });

  test('Step Five: Clicking Like button increases likedBooks count', async () => {
    render(<BooksView />);

    // Wait until loading disappears and books are rendered
    await waitFor(() => {
      expect(screen.queryByText(/loading/i)).not.toBeInTheDocument();
    });

    const likeButtons = screen.getAllByText(/🤍 like/i);
    fireEvent.click(likeButtons[0]);

    await waitFor(() => {
      expect(screen.getByText(/liked books: 1/i)).toBeInTheDocument();
    });
  });

  test('Step Five: Clicking Like again decreases likedBooks count', async () => {
    render(<BooksView />);

    // Wait until loading disappears and books are rendered
    await waitFor(() => {
      expect(screen.queryByText(/loading/i)).not.toBeInTheDocument();
    });

    const likeButtons = screen.getAllByText(/🤍 like/i);
    const likeButton = likeButtons[0];
    fireEvent.click(likeButton); // Like once

    // ensure the liked count increased
    await waitFor(() => {
      expect(screen.getByText(/liked books: 1/i)).toBeInTheDocument();
    });

    fireEvent.click(likeButton); // Unlike

    // ensure the liked count decreased
    await waitFor(() => {
      expect(screen.getByText(/liked books: 0/i)).toBeInTheDocument();
    });
  });

});
