
public class RegistrationForm extends Application {

    @Override
    public void start(Stage stage) {

        Label l1 = new Label("Registration Number:");
        TextField t1 = new TextField();

        Label l2 = new Label("Marks:");
        TextField t2 = new TextField();

        Button save = new Button("Save");
        Button next = new Button("Next");

        // Save Button using Lambda Expression
        save.setOnAction(e -> {
            try {
                FileWriter fw = new FileWriter("student.txt");

                fw.write("Registration Number: " + t1.getText());
                fw.write("\nMarks: " + t2.getText());

                fw.close();

                Alert a = new Alert(Alert.AlertType.INFORMATION);
                a.setContentText("Data Saved Successfully!");
                a.show();

            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        // Next Button using Lambda Expression
        next.setOnAction(e -> {
            NextPage.show();
        });

        VBox root = new VBox(10);
        root.getChildren().addAll(l1, t1, l2, t2, save, next);

        Scene scene = new Scene(root, 300, 250);

        stage.setTitle("Registration Form");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}