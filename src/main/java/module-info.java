module edu.masanz.da.prog.pmf {
    requires javafx.controls;
    requires javafx.fxml;

    opens edu.masanz.da.prog.pmf to javafx.fxml;
    exports edu.masanz.da.prog.pmf;
}