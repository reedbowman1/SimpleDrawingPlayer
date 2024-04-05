# Graphic Music Interface

## Project Description
This project is a graphical musical staff interface, where a user can add notes to a timeline in a GUI and see them 
displayed using conventional music notation. The user is able to remove and, add notes, as well as choose a time
signature.

This project is mainly intended for those who want to create a melody quickly and edit it while hearing the playback
continuously. This project is interesting to me, as I am studying Applied Music Technology, and I am often working
closely with music notation software. I would like to gain a better understanding of
notation software layout and GUI's in Java.

## User Stories
- As a user, I want to be able to **add** a new note to a list of note values on a staff.
- As a user, I want to be able to **remove** the last note from the note values on a staff.
- As a user, I want to be able to **choose** the time signature of a track
- As a user, I want to **see** all of my notes added to a staff in the order I have added them, with the correct
noteheads and order.
- As a user, I want to be able to **save** my staff to a file whenever I want.
- As a user, I want to be able to **load** my staff from a file whenever I want.
## Instructions for Grader
- To **initialize**, you must give the program a time signature (an int value). This will be the number of quarter notes
in a measure. For optimal performance, you want to keep this number _between 2 and 6_.
- You can generate the **first required action** (adding a note to the staff) by pressing the "Add New Note" button.
You can then input a note pitch and duration to see your note on the staff.
- You can generate the **second required action** (removing a note from the staff) by pressing the "Delete Last Note"
button. You will then see that the last note added has been removed from the staff.
- You can locate my **visual component** by seeing the treble clef, time signature, noteheads and accidentals, 
and measure lines.
- You can **save** the state of my application by pressing the "Save Sheet" button.
- You can **reload** the state of my application by pressing the "Load Sheet" button.
### Phase 4: Task 2
Event Log:

- Thu Apr 04 12:28:07 PDT 2024
Added note with pitch: 15, and length: DOTTED_EIGHTH

- Thu Apr 04 12:28:14 PDT 2024
Added note with pitch: 4, and length: WHOLE

- Thu Apr 04 12:28:25 PDT 2024
Added note with pitch: 10, and length: DOTTED_QUARTER

- Thu Apr 04 12:28:28 PDT 2024
Removed note with pitch: 10, and length: SIXTEENTH

- Thu Apr 04 12:28:36 PDT 2024
Removed note with pitch: 10, and length: QUARTER

- Thu Apr 04 12:28:46 PDT 2024
Added note with pitch: 12, and length: HALF

### Phase 4: Task 3

I think if I was given the opportunity to refactor my code, I would eliminate the Measure class. To do this, I would put
the responsibility of keeping the notes to a Measure in the ui. I would probably add a new class in the ui package
called MeasureRenderer and NoteRenderer, and put the responsibility of rendering the measure onto that class. That class
would also parse out how many beats are in each measure and split the notes accordingly. This would make more sense,
since the applications of the current Measure class in the model package are only used in the ui package. It would also
streamline the save/loading process, as well as the event logging process.

In addition to adding a class to the ui package, I would also split up the SheetRender class into editors for the sheet
itself, and a purely rendering class. Right now, the class has multiple responsibilities that include things beyond just
rendering the sheet itself. This would be streamlined by adding a class to take the responsibility of parsing out the
notes and beats in the measures.