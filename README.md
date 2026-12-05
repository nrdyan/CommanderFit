# CommanderFit – Weekly Fitness Tracker

## 1. Project Overview
CommanderFit is an Android mobile application designed to help commanders monitor and record their weekly fitness activities.
The application allows users to record running distances and strength training activities, monitor their weekly running progress, and review their saved activity results.
The application aims to encourage users to maintain physical fitness, build discipline, and develop a consistent exercise routine through a simple and user-friendly interface.

## 2. Problem Statement
Maintaining physical fitness requires discipline and consistency. However, users may find it difficult to monitor their weekly fitness activities and track their progress towards their fitness goals.
Without proper tracking, users may not know how much exercise they have completed or how much progress they have made.
CommanderFit provides a convenient way to record fitness activities and monitor weekly running progress.

## 3. Project Objectives
- To help users record their weekly fitness activities.
- To allow users to monitor their running distance.
- To track progress towards a weekly running target of 15 KM.
- To display the remaining distance needed to achieve the weekly target.
- To save and retrieve recorded fitness activity results.
- To provide a simple and user-friendly mobile application.

## 4. Main Features
- **Record Activity:** Allows users to record running, push-up, sit-up, half-squat and plank activities.
- **Activity Results:** Displays saved fitness activity results, including activity type, value, and date and time.
- **Weekly Progress Tracking:** Displays the total running distance completed during the current week.
- **Weekly Running Target:** Provides a fixed weekly running target of 15 KM.
- **Progress Monitoring:** Displays total running distance, remaining distance and a visual progress bar.
- **About Page:** Displays information about the CommanderFit application and its purpose.
- **GitHub Repository:** Allows users to access the project's GitHub repository directly through the About page.

## 5. Application Logic
### Inputs
1. Fitness activity type.
2. Running distance (KM).
3. Number of repetitions for strength training activities.
4. Duration in seconds for plank activity.

### Processing Rules
1. Users select a fitness activity.
2. Users enter the corresponding activity value.
3. The application validates the input.
4. The application saves the activity information using SharedPreferences.
5. For running activities, the distance is added to the current week's running total.

### Weekly Running Progress
1. Weekly running target:
   'Target = 15 KM'
2. Calculate total running distance:
   'Total Distance = Previous Distance + New Running Distance'
3. Calculate remaining distance:
   'Remaining Distance = Maximum of (15 − Total Distance, 0)'
4. Calculate progress percentage:
   'Progress = (Total Distance ÷ 15) × 100'
5. Determine progress status:
   - Below 50%: Low Progress
   - 50% to below 100%: In Progress
   - 100% or above: Target Achieved

### Outputs
- Saved fitness activity information.
- Total weekly running distance (KM).
- Remaining running distance (KM).
- Weekly progress percentage.
- Visual progress bar.

## 6. Technologies Used
- Android Studio
- Kotlin
- XML Layouts
- SharedPreferences
- Android Intent
- Git and GitHub
- Material Design Components

## 7. Installation and Setup
1. Download or clone this repository.
2. Open Android Studio.
3. Select Open and choose the downloaded CommanderFit project folder.
4. Allow Gradle to sync.
5. Connect an Android device or start an emulator.
6. Run the application using Android Studio.

### Clone Repository
'''bash
git clone https://github.com/nrdyan/CommanderFit.git
'''

## 8. Data Storage
CommanderFit uses SharedPreferences for local data storage.

It stores:
- Latest recorded fitness activity.
- Latest activity value.
- Activity date and time.
- Weekly running distance.
  
The application stores data locally on the device and does not require an internet connection for its main fitness tracking functions.

## 9. Input Validation
The application validates user inputs to prevent invalid activity records.

- Activity type must be selected.
- Activity value cannot be empty.
- Activity value must be a valid positive number.
- Invalid inputs are rejected.
- An error message is displayed when the entered value is invalid.

## 10. Testing

The application is tested using different fitness activities and running distances to ensure that its main functions work correctly.

Testing includes:
- Recording different fitness activities.
- Saving activity results.
- Retrieving saved activity information.
- Calculating weekly running distance.
- Checking remaining distance towards the 15 KM target.
- Updating the weekly progress bar.
- Testing the About page and GitHub repository button.

A detailed test case table containing test inputs, expected results, actual results and pass/fail status can be provided in the project's testing documentation.

## 11. Known Limitations

- The application uses local storage and does not synchronise records between devices.
- The Saved Results page currently displays the latest recorded activity rather than a complete list of previous activities.
- Weekly running progress is calculated based on the current calendar week.
- The application does not provide real-time fitness tracking.
- Users must manually enter their fitness activity results.

## 12. Developer Information

**Project Name:** CommanderFit – Weekly Fitness Tracker  
**Student Name:** Diyana
**Student ID:** 2025237538
**Group:** CS2703B2
**Programme Code:** CS270

## 13. Repository

GitHub: https://github.com/nrdyan/CommanderFit

---

## Application Screenshots

### 1. Home Page

The Home Page displays the CommanderFit application title, welcome message, weekly running target of 15 KM, and navigation buttons to access the main application features.

![CommanderFit Home Page](screenshots/home.jpg)

### 2. Record Activity Page

The Record Activity Page allows users to select a fitness activity and enter their running distance, repetitions or plank duration.

![CommanderFit Record Activity](screenshots/record.jpg)

### 3. Saved Results Page

The Saved Results Page displays the latest recorded fitness activity, including its value and date and time.

![CommanderFit Saved Results](screenshots/results.jpg)

### 4. Weekly Progress Page

The Weekly Progress Page displays the user's total running distance, remaining distance and visual progress towards the 15 KM weekly target.

![CommanderFit Weekly Progress](screenshots/weekly-progress.jpg)

### 5. About Page

The About Page provides information about the CommanderFit application, its purpose, main features and project goals. It also includes a button to access the GitHub repository.

![CommanderFit About Page](screenshots/about.jpg)
