module org.devnqminh.demojavafx2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    requires jakarta.persistence;
    requires org.hibernate.orm.core;

    // Cho phép FXML inject vào controller
    opens org.devnqminh.demojavafx2 to javafx.fxml;

    // Cho phép Hibernate + JavaFX TableView truy cập entity
    opens org.devnqminh.demojavafx2.pojo to org.hibernate.orm.core, javafx.base;

    // Export package chính để app có thể dùng
    exports org.devnqminh.demojavafx2;
}
