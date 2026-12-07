# Sentimo Analysis – Konkani Sentiment Analysis App

**Sentimo Analysis** is an Android application developed to analyze the sentiment of Konkani text. It uses machine learning and natural language processing techniques to classify text into three sentiment categories: **Positive, Negative, and Neutral**.

The project aims to make sentiment analysis accessible for the Konkani language and help users understand the emotional tone of written text.

## ✨ Features

- **Konkani Sentiment Analysis:** Analyze Konkani text and predict its sentiment.
- **Three Sentiment Categories:** Classify text as Positive, Negative, or Neutral.
- **Machine Learning Integration:** Uses a TensorFlow Lite model for sentiment prediction.
- **User Authentication:** Supports email/password registration and login.
- **Google Sign-In:** Allows users to authenticate using their Google accounts.
- **Search History:** Keeps a record of previously analyzed text.
- **User Profile:** Provides a profile section for the signed-in user.
- **User-Friendly Interface:** Offers a simple Android interface.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Android application development |
| XML | User interface design |
| Android Studio | Development environment |
| TensorFlow Lite | Machine learning model inference |
| Firebase Authentication | User registration and login |
| Google Sign-In | Google account authentication |
| SharedPreferences | Local search history storage |
| Gradle | Build and dependency management |

## 🧠 How It Works

1. **User Input:** The user enters text in Konkani.
2. **Text Preprocessing:** The input is prepared for the sentiment analysis model.
3. **Model Processing:** The processed text is passed to the TensorFlow Lite model.
4. **Sentiment Classification:** The model predicts the sentiment category.
5. **Result Display:** The application displays the predicted sentiment.
6. **History Storage:** The analyzed text and result can be viewed in the history section.

### Sentiment Categories

- 😀 **Positive** – Text expressing positive emotions or opinions.
- 😞 **Negative** – Text expressing negative emotions or opinions.
- 😐 **Neutral** – Text that is neither clearly positive nor negative.

## 📱 Application Modules

- **Login & Registration:** User authentication using Firebase Authentication.
- **Home:** Provides the interface for entering text for sentiment analysis.
- **Search Results:** Displays the submitted text and its predicted sentiment.
- **History:** Displays previously analyzed text and sentiment results.
- **Profile:** Provides access to user profile information.

## 📊 Entity Relationship Diagram (ER Diagram)

The diagram below represents the main entities and relationships in Sentimo Analysis. It is written directly in Mermaid, so the diagram is embedded in this README and does not require a separate image file.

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

## 📦 Machine Learning Model

The application uses a TensorFlow Lite model for sentiment prediction.

- **Model format:** TensorFlow Lite (`.tflite`)
- **Sentiment classes:** Positive, Negative, and Neutral

The model is integrated into the Android application to perform sentiment prediction.

## 🔐 Authentication & Data Storage

- **Firebase Authentication** is used for user registration and login.
- **Google Sign-In** provides an alternative sign-in method.
- **SharedPreferences** is used to store search history locally on the device.

## 🚀 Future Improvements

- Improve sentiment prediction accuracy for Konkani text.
- Expand the Konkani vocabulary and training dataset.
- Support additional Konkani dialects and writing variations.
- Improve text preprocessing and handling of unknown words.
- Introduce sentiment statistics and visualizations.

## 👨‍💻 Project Information

- **Project Name:** Sentimo Analysis
- **Platform:** Android
- **Language:** Java
- **Domain:** Machine Learning, Natural Language Processing, and Mobile Application Development

---

⭐ If you find this project interesting, consider giving the repository a star!
