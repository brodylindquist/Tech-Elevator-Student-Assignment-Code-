# A note about the `challenge` package and tests

This exercise has an additional challenge to the students to implement the classes using `BigDecimal`. The exercise isn't scored on the challenge, only the initial work of implementing the classes with `int`. The tests in the `challenge` folder/package aren't part of the student code. The intention is for a member of the instruction staff to run the tests on behalf of the student, or separately distribute the tests for students wishing to work on the challenge as well.

As part of the student exercise submission process, the LMS removes everything in the student's `src/test/` directory and copies the `exercise-final` version of `src/test/java/com/techelevator/` to the Docker image. The tests are then run by `mvn test`. If the challenge validation tests were in that path, the LMS would include those tests while scoring the student's work.
