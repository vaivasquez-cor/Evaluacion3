package cl.duoc.tallerbicicletas.controller;

import cl.duoc.tallerbicicletas.model.Bicicleta;
import cl.duoc.tallerbicicletas.model.BicicletaElectrica;
import cl.duoc.tallerbicicletas.model.BicicletaMontanya;
import cl.duoc.tallerbicicletas.repository.BibicletaRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class BicicletaController {
    @FXML private Label labelTitulo;
    @FXML private Label labelId;
    @FXML private Label labelTipo;
    @FXML private Label labelCodigo;
    @FXML private Label labelAnio;
    @FXML private Label labelPeso;
    @FXML private Label labelElectrica;
    @FXML private Label labelAutonomia;
    @FXML private Label labelMontanya;
    @FXML private Label labelSuspensiones;
    @FXML private Label labelMensaje;
    @FXML private ComboBox<String> comboBoxTipo;
    @FXML private TextField textFieldId;
    @FXML private TextField textFieldCodigo;
    @FXML private TextField textFieldAnio;
    @FXML private TextField textFieldPeso;
    @FXML private TextField textFieldAutonomia;
    @FXML private TextField textFieldSuspensiones;
    @FXML private CheckBox checkBoxBateriaCertificada;
    @FXML private CheckBox checkBoxGarantia;
    @FXML private Button buttonGuardar;
    @FXML private Button buttonModificar;
    @FXML private Button buttonBuscar;
    @FXML private Button buttonEliminar;
    @FXML private TableView<Bicicleta> tableViewBicicletas;
    @FXML private TableColumn<Bicicleta, Integer> tableColumnId;
    @FXML private TableColumn<Bicicleta, String> tableColumnTipo;
    @FXML private TableColumn<Bicicleta, String> tableColumnCodigo;
    @FXML private TableColumn<Bicicleta, Integer> tableColumnAnio;
    @FXML private TableColumn<Bicicleta, Double> tableColumnPeso;
    @FXML private TableColumn<Bicicleta, Double> tableColumnCosto;

    @FXML
    private void initialize() {
        /*algo por aquí?*/
        cargarTabla();
        /* ↑ ↑ ↑ ↑ ↑ ↑ ↑ */
        comboBoxTipo.getItems().setAll("Eléctrica", "Montaña");
        comboBoxTipo.setOnAction(e -> {
            String tipo = comboBoxTipo.getValue();
            habilitarCampos("Eléctrica".equals(tipo));
        });
    }

    @FXML
    private void guardarBicicleta() {
        try {
            Bicicleta b;
            String tipo = comboBoxTipo.getValue();
            if (tipo == null || tipo.isEmpty()) {
                mostrarMensaje("Debe seleccionar el tipo de bicicleta");
                return;
            }
            String codigo = textFieldCodigo.getText();
            int anio = Integer.parseInt(textFieldAnio.getText());
            double peso = Double.parseDouble(textFieldPeso.getText());

            if ("Eléctrica".equals(tipo)) {
                int autonomia = Integer.parseInt(textFieldAutonomia.getText());
                boolean bateriaCertificada = checkBoxBateriaCertificada.isSelected();
                boolean garantia = checkBoxGarantia.isSelected();
                b = new BicicletaElectrica(codigo, anio, peso, autonomia, bateriaCertificada);
                if (garantia) {
                    ((BicicletaElectrica) b).activarGarantiaExtendida();
                }
            } else {
                int suspensiones = Integer.parseInt(textFieldSuspensiones.getText());
                b = new BicicletaMontanya(codigo, anio, peso, suspensiones);
            }
            /* ↓ Inicio de tu código ↓ */
            boolean resp=new BibicletaRepository().agregarBicicleta(b);
            if(resp){
                mostrarMensaje("Bicicleta agregada!");
                cargarTabla();
                limpiar();


            }else {
                mostrarMensaje("Bicicleta no agregada!!");
            }
            /* ↑ Fin de tu código ↑ */

        } catch (NumberFormatException ex) {
            mostrarMensaje("Debe escribir números en campos numéricos");
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML
    private void modificarBicicleta() {
        try {
            Bicicleta b;
            int id = Integer.parseInt(textFieldId.getText());
            String tipo = comboBoxTipo.getValue();
            if (tipo == null || tipo.isEmpty()) {
                mostrarMensaje("Debe seleccionar el tipo de bicicleta");
                return;
            }
            String codigo = textFieldCodigo.getText();
            int anio = Integer.parseInt(textFieldAnio.getText());
            double peso = Double.parseDouble(textFieldPeso.getText());

            if ("Eléctrica".equals(tipo)) {
                int autonomia = Integer.parseInt(textFieldAutonomia.getText());
                boolean bateriaCertificada = checkBoxBateriaCertificada.isSelected();
                boolean garantia = checkBoxGarantia.isSelected();
                b = new BicicletaElectrica(id, codigo, anio, peso, autonomia, bateriaCertificada, garantia);
            } else {
                int suspensiones = Integer.parseInt(textFieldSuspensiones.getText());
                b = new BicicletaMontanya(id, codigo, anio, peso, suspensiones);
            }
            /* ↓ Inicio de tu código ↓ */
            boolean resp=new BibicletaRepository().modificarBicicleta(b);
            if(resp){
                mostrarMensaje("Bicicleta agregada!");
                limpiar();
                cargarTabla();
            }else {
                mostrarMensaje("Bicicleta no agregada!!");
            }
            /* ↑ Fin de tu código ↑ */
            buttonModificar.setDisable(true);
            buttonGuardar.setDisable(false);
        } catch (NumberFormatException ex) {
            mostrarMensaje("Debe escribir números en campos numéricos");
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML
    private void buscarBicicleta() {
        try {
            Bicicleta b = tableViewBicicletas.getSelectionModel().getSelectedItem();
            if (b == null) {
                mostrarMensaje("Debe seleccionar una bicicleta de la tabla.");
                return;
            }
            int id = b.getId();
            buttonModificar.setDisable(false);
            buttonGuardar.setDisable(true);
            /* ↓ Inicio de tu código ↓ */

            /* ↑ Fin de tu código ↑ */
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML
    private void eliminarBicicleta() {
        try {
            Bicicleta b = tableViewBicicletas.getSelectionModel().getSelectedItem();
            if (b == null) {
                mostrarMensaje("Debe seleccionar una bicicleta de la tabla.");
                return;
            }
            int id = b.getId();
            /* ↓ Inicio de tu código ↓ */
            boolean resp=new BibicletaRepository().eliminarBicicleta(id);
            if(resp){
                mostrarMensaje("Bicicleta agregada!");
                limpiar();
                cargarTabla();
            }else {
                mostrarMensaje("Bicicleta no agregada!!");
            }
            /* ↑ Fin de tu código ↑ */
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    public void limpiar() {
        textFieldId.clear();
        textFieldCodigo.clear();
        textFieldAnio.clear();
        textFieldPeso.clear();
        textFieldAutonomia.clear();
        textFieldSuspensiones.clear();
        comboBoxTipo.getSelectionModel().clearSelection();
        checkBoxBateriaCertificada.setSelected(false);
        checkBoxGarantia.setSelected(false);
        textFieldAutonomia.setDisable(true);
        checkBoxBateriaCertificada.setDisable(true);
        checkBoxGarantia.setDisable(true);
        textFieldSuspensiones.setDisable(true);
        buttonGuardar.setDisable(false);
        buttonModificar.setDisable(true);
        labelMensaje.setText("");
    }

    public void cargarTabla() {
        try {
            tableColumnId.setCellValueFactory(new PropertyValueFactory<>("id"));
            tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
            tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
            tableColumnAnio.setCellValueFactory(new PropertyValueFactory<>("anioFabricacion"));
            tableColumnPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
            tableColumnCosto.setCellValueFactory(new PropertyValueFactory<>("costo"));

            ObservableList<Bicicleta>data= FXCollections.observableArrayList(new BibicletaRepository().obtenerBicicletas());
            tableViewBicicletas.setItems(data);
        } catch (Exception ex) {
            System.err.println(ex.getMessage());;
        }

        /* ↓ Inicio de tu código ↓ */

        /* ↑ Fin de tu código ↑ */
    }

    public void mostrarMensaje(String mensaje) {
        labelMensaje.setText(mensaje);
    }

    public void habilitarCampos(boolean habilitar) {
        textFieldAutonomia.setDisable(!habilitar);
        checkBoxBateriaCertificada.setDisable(!habilitar);
        checkBoxGarantia.setDisable(!habilitar);
        textFieldSuspensiones.setDisable(habilitar);
    }

}
