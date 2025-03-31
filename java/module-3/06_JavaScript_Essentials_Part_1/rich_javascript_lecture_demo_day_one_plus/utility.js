
// TODO: INSTRUCTOR NOTE: Create some basic functions for export aligned with JS Essentials Part 1

export function addNumbers( ){

    const args = [...arguments];

    return args.reduce((sum, element) => 
        sum + element
    ,0);


}