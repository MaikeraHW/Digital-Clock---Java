import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;


    public class DigitalClock extends Application{

        final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        @Override
        public void start(Stage palco){

            Label clockTime = new Label();

            //creating keyframes

            //Creating clock
            KeyFrame timeUpdate = new KeyFrame(Duration.ZERO, e -> {
                clockTime.setText(LocalDateTime.now().format(formatter));
            });

            //Update Interval
            KeyFrame clockInterval = new KeyFrame(Duration.seconds(1));

            Timeline clock = new Timeline();
            clock.getKeyFrames().addAll(timeUpdate, clockInterval);

            clock.setCycleCount(Animation.INDEFINITE);
            clock.play();

            VBox vbox = new VBox(clockTime);
            vbox.setAlignment(Pos.CENTER);

            Scene cena = new Scene(vbox,200,200);

            palco.setTitle("Digital clock");
            palco.setScene(cena);
            palco.show();

        }

        public static void main(String[] args) {
            launch(args);
        }

    }