module com.quizapp.quizappenglish {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.quizapp.quizappenglish to javafx.fxml;
    exports com.quizapp.quizappenglish;
}
