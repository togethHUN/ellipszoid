/*
* File: module-info.java
* Author: Tóth Gergely
* Copyright: 2026, Tóth Gergely
* Group: Szoft I/N
* Date: 2026-04-24
* Github: https://github.com/togethHUN/
* Licenc: MIT
*/


module com.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;
    opens com.example to javafx.fxml;
    exports com.example;
}
