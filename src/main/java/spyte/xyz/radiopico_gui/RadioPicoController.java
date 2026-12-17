package spyte.xyz.radiopico_gui;

import com.sun.nio.sctp.AbstractNotificationHandler;
import io.github.palexdev.materialfx.controls.MFXComboBox;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.util.StringConverter;
import org.simplejavable.Peripheral;

import java.time.Duration;

public class RadioPicoController {
    Bluetooth bt = new Bluetooth();
    @FXML
    private Label welcomeText;

    @FXML
    private MFXComboBox<Peripheral> bleDeviceComboBox;

    @FXML
    protected void onHelloButtonClick() {

        bleDeviceComboBox.setConverter(new StringConverter<Peripheral>() {
            @Override
            public String toString(Peripheral object) {
                return object.getIdentifier();
            }

            @Override
            public Peripheral fromString(String string) {
                return null;
            }
        });

        bleDeviceComboBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            System.out.println("Łączenie z " + newVal.getIdentifier());
        });

        bt.scan(Duration.ofMillis(5000))
                .thenAccept(devices -> {
                    bleDeviceComboBox.clear();
                    for (Peripheral peripheral : devices) {
                        String name = peripheral.getIdentifier();
                        if(name != null && !name.trim().isEmpty()) bleDeviceComboBox.getItems().add(peripheral);
                    }
                });

    }
}
