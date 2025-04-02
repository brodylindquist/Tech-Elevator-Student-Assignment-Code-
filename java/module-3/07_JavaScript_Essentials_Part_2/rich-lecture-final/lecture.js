import axios from 'axios';
import { response } from 'express';

/***********************************************
 * Objects, constructor functions, and methods
 ***********************************************
 */

 let literalCarObject = {
    engine: 'V6',
    doors: 4,
    transmission: 'manual'
 }

 console.table(literalCarObject);

let mathAdd = (x,y)=>x+y;

console.log(mathAdd);
console.log( mathAdd(3,5));

 function Car(name, engine, doorCount, transmissionType){
    this.name = name;
    this.engine = engine;
    this.doors = doorCount;
    this.transmission = transmissionType;
 }


 Car.prototype.start = function() {
    console.log(this.name + ' says Vroom');
}

 const taxi = new Car('Taxi','4cyl', 4, 'Automatic');
 const mustang = new Car('Mustang','8cyl', 2, 'Manual');
 const f150 = new Car('F-150','8cyl', 2, 'Automatic');

 f150.payload = 1700;

 f150.start();

 let fleet = [taxi, mustang, f150];

 console.log("My Current Fleet");

 fleet.forEach((veh) => {console.table(veh.name);});

console.log(Car) ;

console.log(new Car());



/**********************************************
 * Destructuring assignment and spread syntax
 **********************************************
 */

 const [firstCar] = fleet;

 console.log(`The first vehicle is ${firstCar.name}`);

 const doubleFleet = [...fleet, ...fleet];
  console.table(doubleFleet);

  const combinedFleets = [fleet,fleet];
  console.table(combinedFleets);


for(let prop in firstCar){

    console.log(prop + " : " + firstCar[prop] );

}

 


/*****************************************************
 * Functions, function expressions, and arrow syntax
 *****************************************************
 */


/**********************
 * Callback functions
 **********************
 */


/*******************************************
 * Array methods with synchronous callbacks
 *******************************************
 */


/********************************************
 * Asynchronous callbacks and API requests
 ********************************************
 */

const http = axios.create({baseURL: 'https://api.weather.gov/alerts/active'});

function getAlertsByState(state){

    http.get(`/region/${state}`).then((response) => {

        console.log(response.status);

       response.data.features.forEach(
        (feature) => {
            console.log(feature.properties.areaDesc);
        }
       );
    }).catch((error) => {console.log(error.status + ": " + error.statusText)});

}

getAlertsByState('XX');
