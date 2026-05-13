package controllers;

import DAO.CourseDAO;
import DAO.EnrollmentDAO;
import DAO.StudentDAO;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleStringProperty;
import models.Course;
import models.Student;
import models.Enrollment;

public class EnrollmentController implements Initializable {

    @FXML
    private ComboBox<Student> sID; // تم تغيير النوع إلى Student
    @FXML
    private ComboBox<Course> cID;  // تم تغيير النوع إلى Course
    @FXML
    private DatePicker datePacker;
    @FXML
    private TableView<Enrollment> tableView;
    @FXML
    private TableColumn<Enrollment, Integer> enrollmentIdTC;
    @FXML
    private TableColumn<Enrollment, String> enrollmentDateTC;
    @FXML
    private TableColumn<Enrollment, String> studentNameTC;
    @FXML
    private TableColumn<Enrollment, String> courseNameTC;

    // تعريف الـ DAOs
    EnrollmentDAO enrollmentdao = new EnrollmentDAO();
    StudentDAO studentdao = new StudentDAO();
    CourseDAO coursedao = new CourseDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        // ربط أعمدة الجدول بالخصائص
        enrollmentIdTC.setCellValueFactory(new PropertyValueFactory<>("enrollmentId"));
        enrollmentDateTC.setCellValueFactory(new PropertyValueFactory<>("enrollmentDate"));

        // جلب الأسماء من خلال الكائنات المرتبطة (Relations)
        studentNameTC.setCellValueFactory(cell -> 
            new SimpleStringProperty(cell.getValue().getStudent().getStudentName()));

        courseNameTC.setCellValueFactory(cell -> 
            new SimpleStringProperty(cell.getValue().getCourse().getCourseName()));

        // تعبئة الكومبو بوكس بالكائنات كاملة
        sID.getItems().setAll(studentdao.getAllStudents());
        cID.getItems().setAll(coursedao.getAllCourses());

        // إضافة مستمع لحدث اختيار صف من الجدول لتعبئة الحقول تلقائياً
        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                sID.setValue(newVal.getStudent());
                cID.setValue(newVal.getCourse());
                datePacker.setValue(LocalDate.parse(newVal.getEnrollmentDate()));
            }
        });
    }

    @FXML
    private void addHandle(ActionEvent event) {
        if (validate()) {
            // إنشاء كائن التسجيل الجديد وإسناد الكائنات المختارة له
            Enrollment e = new Enrollment();
            e.setStudent(sID.getValue());
            e.setCourse(cID.getValue());
            e.setEnrollmentDate(datePacker.getValue().toString());

            boolean success = enrollmentdao.insertOne(e);

            if (success) {
                clearForm();
                viewHandle(event);
                showAlert("information", "Success", null, "Enrollment Added Successfully");
            } else {
                showAlert("warning", "Duplicate", null, "Student already enrolled in this course");
            }
        }
    }

    @FXML
    private void updateHandle(ActionEvent event) {
        Enrollment selected = tableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("warning", "No Selection", null, "Please select a record from the table");
            return;
        }

        if (validate()) {
            selected.setStudent(sID.getValue());
            selected.setCourse(cID.getValue());
            selected.setEnrollmentDate(datePacker.getValue().toString());

            if (enrollmentdao.updateOne(selected)) {
                clearForm();
                viewHandle(event);
                showAlert("information", "Success", null, "Updated Successfully");
            }
        }
    }

    @FXML
    private void deleteHandle(ActionEvent event) {
        Enrollment selected = tableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("warning", "No Selection", null, "Please select a record from the table");
            return;
        }

        if (enrollmentdao.deleteOne(selected)) {
            clearForm();
            viewHandle(event);
            showAlert("information", "Success", null, "Deleted Successfully");
        }
    }

    @FXML
    private void viewHandle(ActionEvent event) {
        tableView.getItems().setAll(enrollmentdao.findAll());
    }

    public boolean validate() {
        if (sID.getValue() == null) {
            showAlert("warning", "Validation Error", null, "Please select Student!");
            return false;
        }
        if (cID.getValue() == null) {
            showAlert("warning", "Validation Error", null, "Please select Course!");
            return false;
        }
        if (datePacker.getValue() == null) {
            showAlert("warning", "Validation Error", null, "Please select Date!");
            return false;
        }
        return true;
    }

    public void showAlert(String type, String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.NONE);
        if (type.equals("information")) alert.setAlertType(Alert.AlertType.INFORMATION);
        else if (type.equals("warning")) alert.setAlertType(Alert.AlertType.WARNING);
        else if (type.equals("error")) alert.setAlertType(Alert.AlertType.ERROR);

        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void clearForm() {
        sID.setValue(null);
        cID.setValue(null);
        datePacker.setValue(null);
        tableView.getSelectionModel().clearSelection();
    }
}