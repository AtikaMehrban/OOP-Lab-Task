import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.ArrayList;


public class LibraryApp extends Application{

	ArrayList<Book> books = new ArrayList<>();
	ObservableList<Book> tableData = FXCollections.observableList(books);

	@Override 
	public void start(Stage stage){

	TextField txtTitle = new TextField();
	txtTitle.setPromptText("Book Title");

	TextField txtAuthor = new TextField();
        txtAuthor.setPromptText("Author Name");

        TextField txtYear = new TextField();
        txtYear.setPromptText("Year (1900-2026)");

        ComboBox<String> cmbCategory = new ComboBox<>();
        cmbCategory.getItems().addAll("Fiction", "Science", "History", "CS");
        cmbCategory.setValue("Fiction");

        Button btnAdd = new Button("Add Book");
        Button btnDelete = new Button("Delete Selected");




       
        TableView<Book> table = new TableView<>(tableData);

        TableColumn<Book, String> colTitle = new TableColumn<>("Title");
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));

        TableColumn<Book, String> colAuthor = new TableColumn<>("Author");
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));

        TableColumn<Book, Integer> colYear = new TableColumn<>("Year");
        colYear.setCellValueFactory(new PropertyValueFactory<>("year"));

        TableColumn<Book, String> colCat = new TableColumn<>("Category");
        colCat.setCellValueFactory(new PropertyValueFactory<>("category"));

        table.getColumns().addAll(colTitle, colAuthor, colYear, colCat);








        btnAdd.setOnAction(e -> {
            String title = txtTitle.getText().trim();
            String author = txtAuthor.getText().trim();
            String cat = cmbCategory.getValue();

           
            if (title.isEmpty() || author.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Title and Author cannot be empty!");
                alert.showAndWait();
                return;
            }

            
            try {
                int year = Integer.parseInt(txtYear.getText().trim());
                if (year < 1900 || year > 2026) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Year must be between 1900 and 2026!");
                    alert.showAndWait();
                    return;
                }

               

                Book b = new Book(title, author, year, cat);
                tableData.add(b);

               
                txtTitle.clear();
                txtAuthor.clear();
                txtYear.clear();

            } catch (NumberFormatException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Please enter a valid number for Year!");
                alert.showAndWait();
            }
        });









	
        btnDelete.setOnAction(e -> {
            Book selected = table.getSelectionModel().getSelectedItem();

            if (selected == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setContentText("Please select a book from the table first!");
                alert.showAndWait();
                return;
            }

           
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setContentText("Delete book: " + selected.getTitle() + "?");
            if (confirm.showAndWait().get() == ButtonType.OK) {
                tableData.remove(selected);
            }
        });






	
        HBox inputs = new HBox(10, txtTitle, txtAuthor, txtYear, cmbCategory);
        HBox buttons = new HBox(10, btnAdd, btnDelete);
        VBox root = new VBox(12, inputs, buttons, table);
        root.setPadding(new Insets(15));

        stage.setTitle("Library Book Entry Desk");
        stage.setScene(new Scene(root, 650, 400));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}