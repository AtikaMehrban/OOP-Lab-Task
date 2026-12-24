
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class LibrarySystem extends Application {

    ArrayList<Book> books = new ArrayList<>();
    ObservableList<Book> tableData =
            FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {

        TextField txtTitle = new TextField();
        txtTitle.setPromptText("Book Title");

        TextField txtAuthor = new TextField();
        txtAuthor.setPromptText("Author Name");

        TextField txtYear = new TextField();
        txtYear.setPromptText("Year (1900-2026)");

        ComboBox<String> cmbCategory = new ComboBox<>();
        cmbCategory.getItems().addAll(
                "Fiction", "Science", "History", "CS");
        cmbCategory.setValue("Fiction");

        Button btnAdd = new Button("Add Book");
        Button btnDelete = new Button("Delete Selected");

        Label lblMessage = new Label();

        TableView<Book> table = new TableView<>(tableData);

        TableColumn<Book, String> colTitle =
                new TableColumn<>("Title");
        colTitle.setCellValueFactory(
                new PropertyValueFactory<>("title"));

        TableColumn<Book, String> colAuthor =
                new TableColumn<>("Author");
        colAuthor.setCellValueFactory(
                new PropertyValueFactory<>("author"));

        TableColumn<Book, Integer> colYear =
                new TableColumn<>("Year");
        colYear.setCellValueFactory(
                new PropertyValueFactory<>("year"));

        TableColumn<Book, String> colCat =
                new TableColumn<>("Category");
        colCat.setCellValueFactory(
                new PropertyValueFactory<>("category"));

        table.getColumns().addAll(
                colTitle, colAuthor, colYear, colCat);

      
        btnAdd.setOnAction(e -> {

            String title = txtTitle.getText().trim();
            String author = txtAuthor.getText().trim();
            String cat = cmbCategory.getValue();

            if (title.isEmpty() || author.isEmpty()
                    || txtYear.getText().trim().isEmpty()) {

                lblMessage.setText("Please fill all fields!");
                return;
            }

            try {

                int year = Integer.parseInt(
                        txtYear.getText().trim());

                if (year < 1900 || year > 2026) {
                    lblMessage.setText(
                            "Year must be between 1900 and 2026!");
                    return;
                }

                Book b = new Book(title, author, year, cat);

                // Save in text file

                FileWriter fw = new FileWriter("books.txt", true);
                BufferedWriter bw = new BufferedWriter(fw);

                bw.write(title + "," + author + "," + year + "," + cat);
                bw.newLine();

                bw.close();

                // Add in table

                tableData.add(b);

                lblMessage.setText("Book saved successfully!");

                txtTitle.clear();
                txtAuthor.clear();
                txtYear.clear();

            } catch (NumberFormatException ex) {

                lblMessage.setText("Enter a valid year!");

            } catch (IOException ex) {

                lblMessage.setText("File saving error!");
            }
        });


                btnDelete.setOnAction(e -> {

            Book selected =
                    table.getSelectionModel().getSelectedItem();

            if (selected == null) {
                lblMessage.setText(
                        "Please select a book first!");
                return;
            }

            try {

                FileWriter fw = new FileWriter("temp.txt");
                BufferedWriter bw = new BufferedWriter(fw);

                // Read existing file

                FileReader fr = new FileReader("books.txt");
                BufferedReader br = new BufferedReader(fr);

                String line;

                while ((line = br.readLine()) != null) {

                    String[] data = line.split(",", -1);

                    if (!(data.length == 4
                            && data[0].equals(selected.getTitle())
                            && data[1].equals(selected.getAuthor())
                            && data[2].equals(String.valueOf(selected.getYear()))
                            && data[3].equals(selected.getCategory()))) {

                        bw.write(line);
                        bw.newLine();
                    }
                }

                br.close();
                bw.close();

                

                File oldFile = new File("books.txt");
                File newFile = new File("temp.txt");

                oldFile.delete();
                newFile.renameTo(oldFile);

                tableData.remove(selected);

                lblMessage.setText("Book deleted successfully!");

            } catch (IOException ex) {

                lblMessage.setText("File error!");
            }
        });


        HBox inputs = new HBox(
                10, txtTitle, txtAuthor, txtYear, cmbCategory);

        HBox buttons = new HBox(10, btnAdd, btnDelete);

        VBox root = new VBox(
                12, inputs, buttons, lblMessage, table);

        root.setPadding(new Insets(15));

        stage.setTitle("Library Book Entry Desk");
        stage.setScene(new Scene(root, 750, 400));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
