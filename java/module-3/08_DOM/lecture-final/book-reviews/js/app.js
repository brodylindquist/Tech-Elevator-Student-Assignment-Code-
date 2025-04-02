
/**
 * Get the book titles from the server and add them as options
 * to the book select.
 */
function setBookDropdown() {

  axios.get('http://127.0.0.1:3000/books/titles')
    .then((response) => {
      const titles = response.data;
      const bookSelect = document.getElementById('book-select');
      // For-loop used to generate index values.
      for (let i = 0; i < titles.length; i++) {
        const titleOption = document.createElement('option');
        titleOption.value = i;
        titleOption.text = titles[i];
        bookSelect.add(titleOption);
      };
      // Add a change listener to book select
      bookSelect.addEventListener('change', (event) => {
        const bookId = event.target.value;
        displayBookReviews(bookId);
      });
    })
    .catch((error) => {
      const errorLabel = document.getElementById('error-label');
      if (error.response) {
        errorLabel.innerText = `Request error. Status Code: ${error.response.status}`;
      } else if (error.request) {
        errorLabel.innerText = `Server could not be reached. ${error.message}`;
      } else {
        errorLabel.innerText = 'Request failure. Please contact support';
      }
    });
}

/**
 * Display the reviews for a given bookId
 *
 * @param {*} bookId
 */
function displayBookReviews(bookId) {

  axios.get(`http://127.0.0.1:3000/books/${bookId}/reviews`)
    .then((response) => {
      const book = response.data;
      setBookDescription(book);
      displayReviews(book);
    })
    .catch((error) => {
      const errorLabel = document.getElementById('error-label');
      if (error.response) {
        errorLabel.innerText = `Request error. Status Code: ${error.response.status}`;
      } else if (error.request) {
        errorLabel.innerText = `Server could not be reached. ${error.message}`;
      } else {
        errorLabel.innerText = 'Request failure. Please contact support';
      }
    });
}

/**
 * Set the book description.
 */
function setBookDescription(book) {
  document.getElementById('book-description').textContent = book.description;
}

/**
 * Display all of the reviews for a given book.
 * Loop over the array of reviews and use some helper functions
 * to create the elements needed for the markup and add them to the DOM.
 */
function displayReviews(book) {

  // Clear any existing reviews.
  const reviews = document.getElementById('reviews');
  reviews.innerText = '';

  book.reviews.forEach((review) => {
    const container = document.createElement('div');
    container.setAttribute('class', 'review');
    addReviewer(container, review.reviewer);
    addRating(container, review.rating);
    addTitle(container, review.title);
    addReview(container, review.review);
    reviews.appendChild(container);
  });
}

/**
 * Create a new h2 element with the name of the reviewer and append it to
 * the parent element that is passed to me.
 *
 * @param {HTMLElement} el: The element to append the reviewer to
 * @param {string} name The name of the reviewer
 */
function addReviewer(parent, name) {
  const reviewer = document.createElement('h2');
  reviewer.textContent = name;
  parent.appendChild(reviewer);
}

/**
 * Add the rating div along with a star image for the number of ratings 1-5
 * @param {HTMLElement} parent
 * @param {Number} numberOfStars
 */
function addRating(parent, numberOfStars) {
  const rating = document.createElement('div');
  rating.setAttribute('class', 'rating');
  for (let n = 0; n < numberOfStars; ++n) {
    const star = document.createElement('img');
    star.setAttribute('class', 'ratingStar');
    star.src = 'img/star.png';
    rating.appendChild(star);
  }
  parent.appendChild(rating);
}

/**
 * Add an h3 element along with the review title
 * @param {HTMLElement} parent
 * @param {string} title
 */
function addTitle(parent, title) {
  const h3 = document.createElement('h3');
  h3.textContent = title;
  parent.appendChild(h3);
}

/**
 * Add the product review
 * @param {HTMLElement} parent
 * @param {string} review
 */
function addReview(parent, review) {
  const feedback = document.createElement('p');
  feedback.textContent = review;
  parent.appendChild(feedback);
}

document.addEventListener('DOMContentLoaded', function() {

  // Set the title options on book select
  setBookDropdown();

});
