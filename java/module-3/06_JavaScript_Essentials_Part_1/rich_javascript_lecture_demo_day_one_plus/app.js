/* TODO: INSTRUCTOR OUTLINE TO BUILD UP THIS DEMO AS JS Essentials Part 1.5 
            TO TRANSITION TO DAY 2 AND BRIDGE Intro To Tools NPM UNIT 

1. Starting with a blank folder, create app.js and utility.js
2. Add some basic export functions to utility.js
3. Import all from utility.js as preferred name
4. From root, call npm init -y
5. run node app.js
6. Layer in additional import of external module cowsay
7. call npm install to pull down cowsay module
8. run node app.js again to show imported cow talk
9. OPTIONAL: Create index.html document adding script tag of type module to demonstrate
        enhanced day 1 script use

*/


import * as utils from './utility.js';
import cowsay from 'cowsay';

const message = cowsay.say({
  text: "Hello, Java Green!",
  e: "oO",
  T: "U",
});

console.log(message);

console.log (utils.addNumbers(5,6,7));