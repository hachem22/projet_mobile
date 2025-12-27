# Health & Fitness Tracker - Android Application

A comprehensive mobile health and fitness tracking application built with Java for Android.

## 📱 Features

### Module 1: Nutrition Tracking (🥗)
- Add, edit, delete, and view meals
- Track calories, protein, carbs, and fats
- Daily calorie summary
- Integration with Spoonacular API for nutritional data

### Module 2: Physical Activities (🏃)
- Track exercises and workouts
- Record duration, distance, and calories burned
- Activity history
- Exercise suggestions via Fitness API

### Module 3: Health Metrics (❤️)
- Track weight, BMI, blood pressure, and heart rate
- Visual charts and graphs
- Health progress monitoring

### Module 4: Goals & Planning (📆)
- Set and track fitness, nutrition, and weight goals
- Progress visualization with progress bars
- Goal deadlines and reminders

### Module 5: Notifications & Community (🔔)
- Push notifications via Firebase Cloud Messaging
- Notification management
- Community features

## 🛠️ Technical Stack

- **Language**: Java
- **Min SDK**: API 24 (Android 7.0)
- **Target SDK**: API 34 (Android 14)
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room (SQLite)
- **Networking**: Retrofit + OkHttp
- **UI**: Material Design 3
- **Push Notifications**: Firebase Cloud Messaging
- **Charts**: MPAndroidChart

## 📦 Dependencies

- AndroidX Core & AppCompat
- Material Design Components
- Room Database
- Lifecycle Components (ViewModel, LiveData)
- Retrofit & Gson
- Firebase (Messaging, Analytics)
- MPAndroidChart
- RecyclerView & CardView

## 🚀 Setup Instructions

### 1. Firebase Setup
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project or use existing one
3. Add an Android app with package name: `com.healthfitness.tracker`
4. Download `google-services.json`
5. Replace the template file in `app/google-services.json` with your downloaded file

### 2. API Keys

#### Spoonacular API (Nutrition)
1. Sign up at [Spoonacular](https://spoonacular.com/food-api)
2. Get your API key
3. Update `ApiClient.java` or create a constants file with your key

#### Fitness API (Optional)
1. Sign up at [API Ninjas](https://api-ninjas.com/)
2. Get your API key for exercises endpoint

### 3. Build & Run
```bash
# Open project in Android Studio
# Sync Gradle files
# Run on emulator or physical device
```

## 📂 Project Structure

```
app/src/main/java/com/healthfitness/tracker/
├── database/
│   ├── entity/          # Room entities (Meal, Activity, HealthMetric, Goal, Notification)
│   ├── dao/             # Data Access Objects
│   └── AppDatabase.java
├── repository/          # Repository layer for each module
├── viewmodel/           # ViewModels for MVVM
├── api/                 # Retrofit API services
│   └── model/           # API response models
├── ui/                  # Activities and Adapters
│   ├── nutrition/
│   ├── activities/
│   ├── health/
│   ├── goals/
│   └── community/
├── service/             # Firebase Messaging Service
└── MainActivity.java
```

## 👥 Team Collaboration

This project is designed for 5 team members:

- **Member 1**: Nutrition Tracking module
- **Member 2**: Physical Activities module
- **Member 3**: Health Metrics module
- **Member 4**: Goals & Planning module
- **Member 5**: Notifications & Community module

Each module is independent and can be developed separately after the core setup.

## 🎨 Design

- Vibrant color scheme with module-specific colors
- Material Design 3 components
- Smooth animations and transitions
- Responsive layouts
- Dark mode support (colors defined)

## 📝 License

This project is created for educational purposes.

## 🔧 Troubleshooting

### Build Issues
- Ensure Java 17 is configured in Android Studio
- Sync Gradle files
- Clean and rebuild project

### Firebase Issues
- Verify `google-services.json` is in the correct location
- Check package name matches Firebase configuration
- Enable Cloud Messaging in Firebase Console

### API Issues
- Verify API keys are correct
- Check internet permissions in AndroidManifest.xml
- Test API endpoints separately

## 📞 Support

For issues or questions, refer to the implementation plan document.
