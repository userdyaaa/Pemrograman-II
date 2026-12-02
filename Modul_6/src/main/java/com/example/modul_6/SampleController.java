package com.example.modul_6;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class SampleController {
    @FXML
    private TableView<Mahasiswa> tabelMahasiswa;

    @FXML
    private TableColumn<Mahasiswa, String> kolomNim;

    @FXML
    private TableColumn<Mahasiswa, String> kolomNama;

    @FXML
    public void initialize() {
        kolomNim.setCellValueFactory(new PropertyValueFactory<>("nim"));
        kolomNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        ObservableList<Mahasiswa> data = FXCollections.observableArrayList(
                new Mahasiswa(1, "Yuan", "19"),
                new Mahasiswa(2, "Jiaxu", "199"),
                new Mahasiswa(3, "Shangzhi", "251081"),
                new Mahasiswa(4, "Heyu", "190876545"),
                new Mahasiswa(5, "Ruonan", "19876543"),
                new Mahasiswa(6, "Luxixiao", "657891"),
                new Mahasiswa(7, "Yifan", "98765432"),
                new Mahasiswa(8, "Mumu", "786543"),
                new Mahasiswa(9, "Pingju", "1241239"),
                new Mahasiswa(10, "Chengxue", "1241240")
        );

        tabelMahasiswa.setItems(data);
    }
}