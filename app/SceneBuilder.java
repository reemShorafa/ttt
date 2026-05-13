
package app;

import config.JPAUtil;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneBuilder extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {

        Parent p1 = FXMLLoader.load(
                getClass().getResource("../view/Enrollment.fxml")
        );

        Scene s = new Scene(p1);

        stage.setScene(s);
        stage.setTitle("Student Course Enrollment System");
        stage.show();
    }

    @Override
    public void stop() {

        JPAUtil.close();

    }
}