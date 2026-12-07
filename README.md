# Sentimo Analysis – English Sentiment Analysis App

**Sentimo Analysis** is an Android application that analyzes English text and classifies its sentiment into three categories: **Positive, Negative, and Neutral**. The application uses a TensorFlow Lite machine learning model to generate sentiment predictions from user-provided text.

## Features

- **English Sentiment Analysis:** Analyze English text and predict its sentiment.
- **Three Sentiment Categories:** Classifies input as Positive, Negative, or Neutral.
- **Machine Learning Integration:** Uses a TensorFlow Lite model for sentiment prediction.
- **User Authentication:** Supports email/password registration and login.
- **Google Sign-In:** Allows users to authenticate using their Google accounts.
- **Search History:** Keeps a record of previously analyzed text.
- **User Profile:** Provides profile and account options.
- **Android Interface:** Simple interface for entering text and viewing results.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Android application development |
| XML | User interface design |
| Android Studio | Development environment |
| TensorFlow Lite | On-device machine learning inference |
| Firebase Authentication | User registration and login |
| Google Sign-In | Google account authentication |
| SharedPreferences | Local search history storage |
| Gradle | Build and dependency management |

## How It Works

1. **User Input:** The user enters English text in the application.
2. **Text Preprocessing:** The input is converted into tokens using the model's word-index vocabulary. The input is padded to the model's expected length.
3. **Model Processing:** The tokenized text is passed to the TensorFlow Lite model.
4. **Sentiment Classification:** The model produces scores for three sentiment classes.
5. **Result Display:** The application displays the predicted sentiment.
6. **History:** Previously analyzed text can be accessed through the history section.

### Sentiment Categories

- **Positive** – Text expressing positive emotions or opinions.
- **Negative** – Text expressing negative emotions or opinions.
- **Neutral** – Text that is neither clearly positive nor negative.

## Application Modules

- **Login & Registration:** User authentication using Firebase Authentication and Google Sign-In.
- **Home:** Provides the interface for entering text for sentiment analysis.
- **Search Results:** Displays the submitted text and its predicted sentiment.
- **History:** Displays previously analyzed text.
- **Profile:** Provides access to user profile and account options.

## Entity Relationship Diagram

The following Mermaid diagram represents the main entities and relationships in the application. It is embedded directly in this README, so no separate diagram image is required.

```mermaid
flowchart TB
    U[User]
    UN([name])
    UE([Email])
    UP([password])

    TI[Text Input]
    TIC([text_content])

    H[History]
    HC([text_content])
    HR([Sentiment_result])

    ML[Machine Learning Model]
    DNN([Deep Neural Network Model])

    TR[Training Data]
    TRN([dataset_name])

    TE[Test Data]
    TEN([dataset_name])

    SR[Sentiment Result]
    POS([positive])
    NEG([negative])
    NEU([neutral])

    UN --- U
    UE --- U
    UP --- U

    U -->|Enters| TI
    TI --- TIC
    U -->|Views| H
    H --- HC
    H --- HR

    TI -->|Processed by| ML
    ML --- DNN
    ML -->|Trained using| TR
    TR --- TRN
    ML -->|Tested using| TE
    TE --- TEN

    TR -->|Generates| SR
    TE -->|Evaluates| SR
    SR --- POS
    SR --- NEG
    SR --- NEU
```

## Machine Learning Model

The Android application loads a TensorFlow Lite model from its assets and uses a word-index JSON file to convert input words into numeric tokens.

- **Model file:** `sentiment_model.tflite`
- **Vocabulary file:** `word_index.json`
- **Maximum input length in the app:** 100 tokens
- **Output classes:** Negative, Positive, and Neutral

The model is run within the Android application using TensorFlow Lite.

## Authentication & Data Storage

- **Firebase Authentication** handles user registration and login.
- **Google Sign-In** provides an alternative authentication method.
- **SharedPreferences** is used by the application to store search history locally on the device.

## Future Improvements

- Improve sentiment prediction accuracy.
- Expand and improve the English training dataset.
- Improve text preprocessing and handling of unknown words.
- Add sentiment statistics and visualizations.
- Enhance the search history experience.

## Project Information

- **Project Name:** Sentimo Analysis
- **Platform:** Android
- **Language:** Java
- **Sentiment Analysis Language:** English
- **Domain:** Machine Learning, Natural Language Processing, and Mobile Application Development

---

If you find this project interesting, consider giving the repository a star!
