package tecnm.celaya.edu.mx.infocombustibleapp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import tecnm.celaya.edu.mx.infocombustibleapp.modules.ViajesCar;

import java.io.File;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

public class HelloController implements Initializable {
    // --- Componentes de la UI (Sección Superior y Tabla) ---
    @FXML private Button registros;
    @FXML private TableView<ViajesCar> tablaViajes;
    @FXML private TableColumn<ViajesCar, Integer> colId;
    @FXML private TableColumn<ViajesCar, String> colMarca;
    @FXML private TableColumn<ViajesCar, String> colModelo;
    @FXML private TableColumn<ViajesCar, Integer> colKmInicio;
    @FXML private TableColumn<ViajesCar, Integer> colKmFinal;
    @FXML private TableColumn<ViajesCar, Integer> colLitros;

    // --- Componentes de la UI (Sección de Detalles) ---
    @FXML private ImageView imgFotografia;
    @FXML private TextField txtColor, txtTransmision, txtFrenos, txtPuertas, rendimiento, consumo100km;

    // --- Componentes de la UI (Sección Planificador) ---
    @FXML private ComboBox<String> origen, destino;
    @FXML private TextField txtRendimientoPromedio, precioGasolina;
    @FXML private Button calcular;
    @FXML private Label lblResultadoViaje, lblCostoViaje;

    // --- Variables de la clase ---
    private Connection connsql;
    private final ObservableList<ViajesCar> viajesCars = FXCollections.observableArrayList();
    private Image imagenNoDisponible;
    private Map<String, Double> distancias;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        configurarTabla();
        configurarListenerTabla();
        inicializarDistancias();
        lblResultadoViaje.setVisible(false); // Ocultar resultados al inicio
        lblCostoViaje.setVisible(false);

        try {
            imagenNoDisponible = new Image(new File("src/main/resources/tecnm/celaya/edu/mx/infocombustibleapp/images/not-found.png").toURI().toString());
        } catch (Exception e) {
            System.err.println("No se pudo cargar la imagen 'no disponible'.");
        }

        try {
            connsql = MySQLConnection.getConnection();
            cargarComboBoxes();
        } catch (SQLException e) {
            mostrarAlertaError("Error de Conexión a la Base de Datos", e.getMessage());
        }
    }

    private void configurarTabla() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colKmInicio.setCellValueFactory(new PropertyValueFactory<>("kilometrajeInicial"));
        colKmFinal.setCellValueFactory(new PropertyValueFactory<>("kilometrajeFinal"));
        colLitros.setCellValueFactory(new PropertyValueFactory<>("litrosConsumidos"));
        tablaViajes.setItems(viajesCars);
    }

    private void configurarListenerTabla() {
        tablaViajes.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                mostrarDetallesViaje(newSelection);
            }
        });
    }

    private void inicializarDistancias() {
        distancias = new HashMap<>();
        distancias.put("Celaya-Irapuato", 55.0);
        distancias.put("Irapuato-Celaya", 55.0);
        distancias.put("Celaya-Querétaro", 50.0);
        distancias.put("Querétaro-Celaya", 50.0);
        distancias.put("Irapuato-León", 70.0);
        distancias.put("León-Irapuato", 70.0);
        distancias.put("Querétaro-CDMX", 215.0);
        distancias.put("CDMX-Querétaro", 215.0);
    }

    private void mostrarDetallesViaje(ViajesCar viaje) {
        txtColor.setText(viaje.getColor());
        txtTransmision.setText(viaje.getTipoTransmision());
        txtFrenos.setText(viaje.getTipoFreno());
        txtPuertas.setText(String.valueOf(viaje.getNumeroPuertas()));

        double kmRecorridos = viaje.getKilometrajeFinal() - viaje.getKilometrajeInicial();
        double litros = viaje.getLitrosConsumidos();

        if (litros > 0 && kmRecorridos > 0) {
            rendimiento.setText(String.format("%.2f km/L", kmRecorridos / litros));
            consumo100km.setText(String.format("%.2f L/100km", (litros / kmRecorridos) * 100));
        } else {
            rendimiento.setText("N/A");
            consumo100km.setText("N/A");
        }

        try {
            String rutaImagen = viaje.getFotografia();
            imgFotografia.setImage((rutaImagen != null && !rutaImagen.isEmpty() && new File(rutaImagen).exists()) ? new Image(new File(rutaImagen).toURI().toString()) : imagenNoDisponible);
        } catch (Exception e) {
            imgFotografia.setImage(imagenNoDisponible);
        }
    }

    @FXML
    public void mostrarRegistros(ActionEvent actionEvent) {
        if (connsql == null) {
            mostrarAlertaAdvertencia("Sin Conexión", "No se pudo establecer una conexión con la base de datos.");
            return;
        }
        viajesCars.clear();
        String query = "SELECT * FROM tabla_viajes_autos";
        try (Statement st = connsql.createStatement(); ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                ViajesCar vc = new ViajesCar();
                vc.setId(rs.getInt("id"));
                vc.setMarca(rs.getString("marca"));
                vc.setModelo(rs.getString("modelo"));
                vc.setKilometrajeInicial(rs.getInt("kilometraje inicial"));
                vc.setKilometrajeFinal(rs.getInt("kilometraje final"));
                vc.setLitrosConsumidos(rs.getInt("litros consumidos"));
                vc.setColor(rs.getString("color"));
                vc.setTipoTransmision(rs.getString("tipo transmisión"));
                vc.setTipoFreno(rs.getString("tipo freno"));
                vc.setNumeroPuertas(rs.getInt("número puertas"));
                vc.setFotografia(rs.getString("fotografia"));
                viajesCars.add(vc);
            }
        } catch (SQLException e) {
            mostrarAlertaError("Error al ejecutar la consulta", e.getMessage());
        }
    }

    private void cargarComboBoxes() {
        String origenQuery = "SELECT DISTINCT origen FROM tabla_viajes_autos WHERE origen IS NOT NULL AND origen != '' ORDER BY origen";
        String destinoQuery = "SELECT DISTINCT destino FROM tabla_viajes_autos WHERE destino IS NOT NULL AND destino != '' ORDER BY destino";
        try (Statement st = connsql.createStatement()) {
            ResultSet rsOrigenes = st.executeQuery(origenQuery);
            List<String> origenesList = new ArrayList<>();
            while (rsOrigenes.next()) { origenesList.add(rsOrigenes.getString("origen")); }
            origen.setItems(FXCollections.observableArrayList(origenesList));

            ResultSet rsDestinos = st.executeQuery(destinoQuery);
            List<String> destinosList = new ArrayList<>();
            while (rsDestinos.next()) { destinosList.add(rsDestinos.getString("destino")); }
            destino.setItems(FXCollections.observableArrayList(destinosList));
        } catch (SQLException e) {
            mostrarAlertaError("Error al cargar Origen/Destino", e.getMessage());
        }
    }

    @FXML
    public void calcularCostoViaje(ActionEvent actionEvent) {
        // 1. Validar y obtener entradas
        String origenSel = origen.getValue();
        String destinoSel = destino.getValue();

        if (origenSel == null || destinoSel == null) {
            mostrarAlertaAdvertencia("Datos incompletos", "Por favor, selecciona un origen y un destino.");
            return;
        }

        double rendimientoAuto, precioLitro;
        try {
            rendimientoAuto = Double.parseDouble(txtRendimientoPromedio.getText());
            precioLitro = Double.parseDouble(precioGasolina.getText());
        } catch (NumberFormatException | NullPointerException e) {
            mostrarAlertaAdvertencia("Datos inválidos", "El rendimiento y el precio de la gasolina deben ser números válidos.");
            return;
        }

        if (rendimientoAuto <= 0 || precioLitro <= 0) {
            mostrarAlertaAdvertencia("Datos inválidos", "El rendimiento y el precio deben ser mayores a cero.");
            return;
        }

        // 2. Obtener distancia
        String claveDistancia = origenSel + "-" + destinoSel;
        Double distancia = distancias.get(claveDistancia);

        if (distancia == null) {
            mostrarAlertaAdvertencia("Ruta no encontrada", "No se encontró la distancia para la ruta seleccionada.");
            return;
        }

        // 3. Calcular
        double litrosNecesarios = distancia / rendimientoAuto;
        double costoTotal = litrosNecesarios * precioLitro;

        // 4. Mostrar resultado
        lblCostoViaje.setText(String.format("Costo: $%.2f | Litros: %.1f L | Distancia: %.1f km", costoTotal, litrosNecesarios, distancia));
        lblResultadoViaje.setVisible(true);
        lblCostoViaje.setVisible(true);
    }

    private void mostrarAlertaError(String titulo, String contenido) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(titulo);
        alert.setContentText(contenido);
        alert.showAndWait();
    }

    private void mostrarAlertaAdvertencia(String titulo, String contenido) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Advertencia");
        alert.setHeaderText(titulo);
        alert.setContentText(contenido);
        alert.showAndWait();
    }
}
