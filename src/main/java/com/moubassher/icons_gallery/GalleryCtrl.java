package com.moubassher.icons_gallery;

import com.dlsc.gemsfx.SearchTextField;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.net.URL;
import java.util.ResourceBundle;

public class GalleryCtrl implements Initializable {


    @FXML
    private TableView<Icon> iconTable;

    @FXML
    private TableColumn<?, String> nameCol, enumCol, iconCol, libraryCol;

    @FXML
    private ChoiceBox<?> packSelector;

    @FXML
    private SearchTextField searchField;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
