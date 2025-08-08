module com.fortune.assignmentcsc514 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
   // requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    opens com.fortune.assignmentcsc514 to javafx.fxml;
    opens com.fortune.assignmentcsc514.ui.cashier to javafx.fxml;
    opens com.fortune.assignmentcsc514.ui.admin to javafx.fxml;
    exports com.fortune.assignmentcsc514;
    exports com.fortune.assignmentcsc514.ui.admin;
}