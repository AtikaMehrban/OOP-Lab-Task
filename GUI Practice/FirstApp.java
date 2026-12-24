import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class FirstApp extends Application {

@Override
public void start(Stage stage) {

Label l1=new Label(" Enter Your Name");
Button b1=new Button("Click me");
Textfield tf=new Textfield();
tf.setPromptText("Enter Name:");
PasswordField pf=new PasswordField();
pf.setPromptText("Enter Password");

CheckBox cb=new CheckBox("I am not a Robot");
RadioButton r1=new RadioButton("Male");
RadioButton r2=new RadioButton("Female");
ToggleGroup group= new ToggleGroup();
r1.setToggleGroup(group);
r2.setToggleGroup(group);
VBox vbox=new VBox(10);

vbox.getChildren().addAll(
	l1,
	b1,
	tf
	);

HBox hbox=new HBox(10);


Button b1=new Button("Click Me");

b1.setonAction(e -> {

	System.out.println("Button Clicked");
});

Scene scene=new Scene(l1,600,400);
stage.setTitle("My first GUI");
stage.setScene(scene);
stage.show();
}
public static void main(String[] args) {
launch(args);

}
}
	