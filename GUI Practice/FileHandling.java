import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.io.*;


public class FileHandling extends Application {

    @Override
    public void start(Stage stage) {

Label l1=new Label("Enter Name=");
TextField txt1=new TextField();
txt1.setPromptText("enter name");

Label l2=new Label("Enter Reg no.=");
TextField txt2=new TextField();
txt2.setPromptText("enter reg no.");

 Button b1 = new Button("Save");
  Button b2 = new Button("Read");
  Button b3 = new Button("Clear");

Label save=new Label();


// CHECKBOX

CheckBox cb=new CheckBox("I am NOT a ROBOT");

//CHOICEBOX

ChoiceBox<String> choice = new ChoiceBox<>();
choice.getItems().add("Not selected");
choice.getItems().add("Male");
choice.getItems().add("Female");
choice.getItems().add("Other");

choice.setValue("Not selected");

//LIST VIEW


ListView<String> list = new ListView<>();
list.getItems().add("Ali");
list.getItems().add("Ahmed");
list.getItems().add("Fatima");
list.getItems().add("Ayesha");

String name = list.getSelectionModel().getSelectedItem();

b1.setOnAction(e->{
	String name=txt1.getText().trim();
	String RegNo=txt2.getText().trim();
	String gender = choice.getValue();

	if (name.isEmpty() || RegNo.isEmpty() || gender.isEmpty()) {
        save.setText("Please enter all information!");
        return;
    }
	try{
	FileWriter fw = new FileWriter("StudentFileHand.txt",true);
		
       	BufferedWriter bw=new BufferedWriter(fw);
	bw.write("STUDENT NAME IS :" + name);
	bw.newLine();
	bw.write("STUDENT REGNO. IS :" + RegNo);
	bw.newLine();
	bw.write("STUDENT Gender IS :" + gender);
	bw.newLine();

        bw.close();

	save.setText("Data saved successfully!");

}
catch (IOException ex){
		save.setText("Error saving file!");
}
});
TextArea ta = new TextArea();
ta.setEditable(false);
ta.setWrapText(true);
	b2.setOnAction(e->{
	
	try( FileReader fr=new FileReader("StudentFileHand.txt")){

	   BufferedReader br=new BufferedReader(fr);
	   

	String line;
	String data=" ";
	
	while((line=br.readLine())!=null) {

	data=data+line+"\n";

}
	br.close();

	ta.setText(data);

} catch (IOException ex) {

	ta.setText("File Not Found!");

}

});

b3.setOnAction(e->{
	txt1.clear();
	txt2.clear();
	ta.clear();
	cb.setSelected(false);
	choice.setValue(null);
	save.setText("Fields cleared!");

});

 HBox hb1=new HBox(20,l1,txt1);
HBox hb2=new HBox(20,l2,txt2);
HBox hb3=new HBox(30,b1,b2,b3,btn);

VBox vb1=new VBox(15,hb1,hb2,hb3,cb,save,ta,choice,list);

Scene scene=new Scene(vb1,400,400);
stage.setTitle("File Handling");
stage.setScene(scene);
stage.show();
}
public static void main(String[] args) {
launch(args);

}
}






