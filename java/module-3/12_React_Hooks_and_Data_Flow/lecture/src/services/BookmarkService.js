import axios from 'axios';

/**
 * This service class is used to interact with the Bookmark Manager server API.
 * All methods return a Promise so that the calling code can handle both success and
 * error responses appropriately.
 */
export default {
  getMyBookmarks() {
    return axios.get('/bookmarks');
  },

  getPublicBookmarks(searchString) {
    if (searchString) {
      return axios.get(`/bookmarks/public?search=${searchString}`);
    } else {
      return axios.get('/bookmarks/public');
    }
  },

  getPublicBookmarksForUser(userId) {
    return axios.get(`/bookmarks/users/${userId}`);
  },

  addBookmark(bookmark) {
    return axios.post('/bookmarks', bookmark);
  },

  updateBookmark(bookmark) {
    return axios.put(`/bookmarks/${bookmark.bookmarkId}`, bookmark);
  },

  deleteBookmarkById(bookmarkId) {
    return axios.delete(`/bookmarks/${bookmarkId}`);
  },

  getTagsForBookmark(bookmark) {
    return axios.get(`/bookmarks/${bookmark.bookmarkId}/tags`);
  },

  getAllTags() {
    return axios.get('/tags');
  },
};
