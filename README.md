# README

This repository includes all curriculum materials for use by instructors and students during the 14-week bootcamp. The materials present in this repository are a snapshot of merged curriculum materials as of 12/23/2024.

## Organization

This repository is organized first by language, module, and day within the module.

## Java

* [Final capstone](./java/final-capstone/)
* [Module 1](./java/module-1/)
* [Module 2](./java/module-2/)
* [Module 3](./java/module-3/)
* [Resources](./java/resources/)

## Notes

* Be aware that you don't want to distribute every subfolder to students. When you prepare to make a unit available to students, you'll want to copy these subfolders of the unit folder:
    * `exercise`
    * `lecture`
    * `tutorial`
    * `tutorial-final`

> Note that each tutorial topic tells the student that they can reference `tutorial-final` if they need to, so you must distribute this also.

* After your lecture, you'll distribute `lecture-final`, but usually that's the one you worked on in class, not necessarily the one from this repository.
* The `resources` folder in each language contains a bit of extra content. It holds these subfolders:
    * `intellij`: This folder holds a sample application for the student to open as they read the *IntelliJ* unit of *Intro to Tools*.
    * `postgresql`: This folder holds scripts to create the databases used in the tutorials, lectures, and exercises during module 2. You'll also find database ERDs here.

> It's recommended that you include the entire `resources` folder with your initial distribution and then reference it as you need to during the cohort.

* There are a few cases where a single day in the cohort covers more than one unit in the materials. For example, on Day 16 you'll cover *Exception Handling* as well as *File I/O - Reading*. In such cases, the "day" portion of the folder name includes `a`/`b`, as in `16a_Exception_Handling` and `16b_File_IO_Reading`. _This is a good indication to remind your students that they'll need to read both units._ In these cases, one of the units is usually very light.
* Not every review day includes content in the current curriculum. In the cases where there is no review code, the folder is named with the word *EMPTY*, as in `module-3/14_Review_Day_EMPTY`. Again, this is to give you a heads-up that there is no content there, and you'll need to provide something for your students.
