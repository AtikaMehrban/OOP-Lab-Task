import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class FirstGui extends Application {

@Override
public void start(Stage stage){
Label l1=new Label("Name1=");
TextField txt1=new TextField();
txt1.setPromptText("Enter Name");
Label l2=new Label("Name2=");
TextField txt2=new TextField();
txt2.setPromptText("Enter Name");
Label l3=new Label("Name3=");
TextField txt3=new TextField();
txt3.setPromptText("Enter Name");


Label checkbox=new Label();
CheckBox cb=new CheckBox("I am not a Robot");

Label names=new Label();


Button btn1=new Button("Next");
btn1.setOnAction(e->{


if(!cb.isSelected()){
	checkbox.setText("Please Check the Box! ");}
else {
checkbox.setText("Please Check the Box");} 

if(txt1.getText().isEmpty()||txt2.getText().isEmpty()||txt3.getText().isEmpty()){
	names.setText("Please Enter UserName");
}
else{
	

stage.hide();
Stage stage2=new Stage();


Label l4=new Label("Registration no.1=");
TextField txt4=new TextField();
txt4.setPromptText("Enter Reg No.");
Label l5=new Label("Registration no.2=");
TextField txt5=new TextField();
txt5.setPromptText("Enter Reg No.");
Label l6=new Label("Registration no.3=");
TextField txt6=new TextField();
txt6.setPromptText("Enter Reg No.");

Label save1=new Label();

Button btn2=new Button("Save");
Button btn3=new Button("Previous");
btn3.setOnAction(e1->{
stage2.hide();
stage.show();
});

btn2.setOnAction(e2->{
save1.setText("Saved Sucessfully!");
});
HBox hb4=new HBox(20,l4,txt4);
HBox hb5=new HBox(20,l5,txt5);
HBox hb6=new HBox(20,l6,txt6);
HBox hbsave=new HBox(20,btn2,save1);

VBox vb2=new VBox(20,hb4,hb5,hb6,hbsave,btn3);
Scene scene2=new Scene(vb2,400,300);

stage2.setTitle("Welcome To the Second Page");
stage2.setScene(scene2);
stage2.show();



}

RadioButton r1=new RadioButton("Male");
RadioButton r2=new RadioButton("Female");
ToggleGroup group= new ToggleGroup();
r1.setToggleGroup(group);
r2.setToggleGroup(group);


HBox hb1=new HBox(20,l1,txt1);
HBox hb2=new HBox(20,l2,txt2);
HBox hb3=new HBox(20,l3,txt3);
HBox hb7=new HBox(20,r1,r2);
HBox hbcheckbox=new HBox(20,cb,checkbox);

VBox vb1=new VBox(20,hb1,hb2,hb3,btn1,hbcheckbox,hb7);



Scene scene=new Scene(vb1,400,300);
stage.setTitle("WElCOME TO FIRST PAGE");
stage.setScene(scene);
stage.show();

}
}

public static void main(String[] args) {
launch(args);

}
}
	
