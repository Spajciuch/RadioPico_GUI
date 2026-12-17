module spyte.xyz.radiopico_gui {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires MaterialFX;
    requires org.simpleble;
    requires jdk.sctp;

    opens spyte.xyz.radiopico_gui to javafx.fxml;
    exports spyte.xyz.radiopico_gui;
}