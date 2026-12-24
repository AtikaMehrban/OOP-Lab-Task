import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class LoginSystem extends Application {

@Override
public void start(Stage stage){

Label l1=new Label("Username :");
TextField txt1=new TextField();
txt1.setPromptText("Enter the username");

Label l2=new Label("Password :");
PasswordField pf=new PasswordField();
pf.setPromptText("Enter the Password");

Label checkbox=new Label();
CheckBox cb=new CheckBox("I am not a Robot");
Label login=new Label();

Button b1=new Button("LOGIN");
b1.setOnAction(e->{
if(!cb.isSelected()){
	checkbox.setText("Please Check the Box");
}
else{
	checkbox.setText(" ");
}

String userName=txt1.getText();
String userPassword=pf.getText();

if(userName.isEmpty()||userPassword.isEmpty()){
	login.setText("Please Enter UserName and Password");
}
else if(userName.equals("admin") && userPassword.equals("123")){
	Stage stage2=new Stage();
	Label st2l1=new Label("WELCOME");
	VBox root=new VBox(10);
	root.getChildren().add(st2l1);
	Scene scene2=new Scene(root,400,300);
	
	stage2.setTitle("WELCOME TO THE SYSTEM");
	stage2.setScene(scene2);
	stage2.show();
}

else{
	login.setText("Invalid Entry");

}
});

Button b2=new Button("CLEAR");
b2.setOnAction(e->{
	txt1.clear();
	pf.clear();
	login.setText(" ");
	cb.setSelected(false);
});
HBox hb1=new HBox(20,l1,txt1);
HBox hb2=new HBox(20,l2,pf);
HBox hb3=new HBox(20,b1,b2);
HBox hb4=new HBox(20,cb,checkbox);

VBox vb1=new VBox(20,hb1,hb2,hb3,login,hb4);
Scene scene=new Scene(vb1,400,300);
stage.setTitle("LOGIN SYSTEM");
stage.setScene(scene);
stage.show();

}
public static void main(String[] args){

launch(args);

}
}





