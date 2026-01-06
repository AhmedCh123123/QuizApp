# Android Quiz Application

This is a mini-project for a study notes and quiz application, built for Android using Java and XML. The application allows users to create quizzes, add questions, and take them, with a focus on robust state management across Android OS events.

---

## Features Implemented

*   **Persistent Storage:** All quizzes and questions are saved in a local Room database, ensuring data is not lost when the app closes.
*   **Dynamic Quiz List:** The main screen displays a list of all available quizzes from the database using a `RecyclerView`.
*   **Create Quizzes & Questions:** Users can create new quizzes with titles and add multiple-choice questions to them.
*   **Quiz-Taking Engine:** A dedicated screen allows users to take a quiz one question at a time.
*   **Answer Shuffling:** Answer choices for each question are randomized to ensure a fair quiz experience.
*   **Instant Feedback & Scoring:** The app immediately validates answers, provides visual feedback (green for correct, red for incorrect), and keeps a running score.
*   **State Preservation with ViewModel:** The quiz progress (current question and score) is preserved during screen rotations, preventing any loss of data.
*   **Dedicated Results Screen:** A final results screen displays the user's score upon quiz completion.
*   **Toolbar Navigation:** A modern `Toolbar` is used for navigation, showing the quiz title and a back arrow.
*   **Progress Indicator:** A text counter informs the user of their progress through the quiz (e.g., "Question: 3 / 10").

---

## Navigation Flow

1.  **Main Screen (`MainActivity`)**: The app opens to a list of all created quizzes. A floating action button allows the user to navigate to the quiz creation screen.
2.  **Create Quiz Screen (`CreateQuizActivity`)**: Users can enter a quiz title and add multiple questions. Saving the quiz stores it in the database and returns the user to the main screen.
3.  **Take Quiz Screen (`TakeQuizActivity`)**: Tapping on a quiz from the main list starts the quiz. The user answers questions one by one. They can navigate back at any time using the toolbar's back arrow.
4.  **Results Screen (`ResultsActivity`)**: After answering the final question, the user is automatically taken to a results screen that displays their final score. From here, they can finish and return to the main quiz list.

---

## Technology Stack

*   **Framework:** Java & XML (Native Android)
*   **Database:** Room Persistence Library
*   **Architecture Components:** ViewModel, LiveData
*   **UI Components:** RecyclerView, CardView, Toolbar, EditText, Button, RadioGroup

