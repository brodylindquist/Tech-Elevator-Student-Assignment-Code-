/**
 * This function gets the first shopping list from the server via Axios and
 * then calls the setShoppingListTitle() and displayGroceries() to perform the actual
 * display of the title and groceries.
 */
function displayShoppingList() {

}

/**
 * This function will get a reference to the title and set its text to the value
 * of the pageTitle variable that was set above.
 */
function setShoppingListTitle(shoppingList) {

}

/**
 * This function will loop over the array of groceries that was set above and add them to the DOM.
 */
function displayGroceries(shoppingList) {

}

/**
 * This function will be called when the button is clicked. You will need to get a reference
 * to every list item and add the class completed to each one
 */
function markCompleted() {

}

document.addEventListener('DOMContentLoaded', () => {
  // Attach a click listener to the button
  const button = document.querySelector('#mark-all-complete');
  button.addEventListener('click', markCompleted);

  // Get the first shopping list from the server and display
  displayShoppingList();
});
