# Calculator App

A modern Android calculator application built with Jetpack Compose, featuring a sleek dark theme and intuitive user interface.

## Features

### 🧮 Calculator Functionality
- **Basic Operations**: Addition (+), Subtraction (−), Multiplication (×), Division (÷)
- **Advanced Features**: 
  - Clear (C) - Reset all calculations
  - Plus/Minus (±) - Toggle number sign
  - Percentage (%) - Convert to percentage
  - Grand Total (GT) - Track cumulative calculations
  - Decimal point (.) - Support for decimal numbers

### 🎨 User Interface
- **Dark Theme**: Modern dark background with orange accents
- **Tab Navigation**: Calculator and Converter tabs (Converter coming soon)
- **Responsive Design**: Clean, organized button layout
- **Visual Feedback**: Proper button states and interactions

### 📱 Technical Features
- Built with **Jetpack Compose** for modern UI development
- **Material Design 3** components
- **Kotlin** programming language
- **Android API 35** compatibility
- Minimum SDK: 24 (Android 7.0)

## Screenshots

The app features:
- Clean calculator interface with dark theme
- Navigation tabs for Calculator and Converter
- Display showing previous calculations and current result
- Organized button grid with proper spacing
- Orange accent color for primary actions

## Getting Started

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 35
- Kotlin 1.8+

### Installation
1. Clone the repository:
   ```bash
   git clone https://github.com/yourusername/calculator-app.git
   ```

2. Open the project in Android Studio

3. Sync Gradle files and build the project

4. Run on an emulator or physical device

### Building
```bash
./gradlew assembleDebug
```

## Project Structure

```
app/
├── src/main/
│   ├── java/com/example/calulator/
│   │   ├── MainActivity.kt          # Main calculator implementation
│   │   └── ui/theme/
│   │       ├── Color.kt            # Color definitions
│   │       ├── Theme.kt            # App theme configuration
│   │       └── Type.kt             # Typography definitions
│   └── res/                        # Android resources
└── build.gradle.kts               # App-level build configuration
```

## Usage

### Calculator Operations
1. **Basic Calculation**: Enter numbers and use operation buttons
2. **Clear**: Press 'C' to reset all calculations
3. **Grand Total**: Press 'GT' to view accumulated total
4. **Decimal Numbers**: Use '.' button for decimal input
5. **Percentage**: Press '%' to convert current number to percentage

### Navigation
- Switch between Calculator and Converter tabs
- Calculator tab is fully functional
- Converter tab shows placeholder (coming soon)

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Acknowledgments

- Built with Jetpack Compose
- Material Design 3 components
- Modern Android development practices
