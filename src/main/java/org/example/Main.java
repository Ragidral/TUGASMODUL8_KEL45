
package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Label judul = new Label("PENGOLAHAN NILAI MAHASISWA");
        judul.setFont(Font.font("Arial", 22));
        judul.setTextFill(Color.WHITE);

        Label namaLabel = new Label("Nama Mahasiswa");
        TextField namaField = new TextField();

        Label nimLabel = new Label("NIM");
        TextField nimField = new TextField();

        Label prodiLabel = new Label("Program Studi");
        TextField prodiField = new TextField();

        Label tugasLabel = new Label("Nilai Tugas");
        TextField tugasField = new TextField();

        Label utsLabel = new Label("Nilai UTS");
        TextField utsField = new TextField();

        Label uasLabel = new Label("Nilai UAS");
        TextField uasField = new TextField();

        Label hasil = new Label("Hasil perhitungan akan muncul di sini");
        hasil.setFont(Font.font("Arial", 14));
        hasil.setWrapText(true);

        Button hitung = new Button("Hitung Nilai");
        Button reset = new Button("Reset");

        hitung.setStyle(
                "-fx-background-color: #2563eb;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;"
        );

        reset.setStyle(
                "-fx-background-color: #64748b;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;"
        );

        hitung.setOnAction(e -> {
            try {
                String nama = namaField.getText();
                String nim = nimField.getText();
                String prodi = prodiField.getText();

                if (nama.isEmpty() || nim.isEmpty() ||
                        prodi.isEmpty() || tugasField.getText().isEmpty() ||
                        utsField.getText().isEmpty() ||
                        uasField.getText().isEmpty()) {

                    hasil.setText("Semua data harus diisi!");
                    return;
                }

                double tugas = Double.parseDouble(tugasField.getText());
                double uts = Double.parseDouble(utsField.getText());
                double uas = Double.parseDouble(uasField.getText());

                if (tugas < 0 || tugas > 100 ||
                        uts < 0 || uts > 100 ||
                        uas < 0 || uas > 100) {

                    hasil.setText("Nilai harus antara 0 sampai 100!");
                    return;
                }

                double akhir = (tugas * 0.30) +
                        (uts * 0.30) +
                        (uas * 0.40);

                String huruf;

                if (akhir >= 80) {
                    huruf = "A";
                } else if (akhir >= 70) {
                    huruf = "B";
                } else if (akhir >= 60) {
                    huruf = "C";
                } else if (akhir >= 50) {
                    huruf = "D";
                } else {
                    huruf = "E";
                }

                String status = akhir >= 60 ?
                        "LULUS" : "TIDAK LULUS";

                hasil.setText(
                        "HASIL PENGOLAHAN NILAI\n\n" +
                                "Nama: " + nama + "\n" +
                                "NIM: " + nim + "\n" +
                                "Program Studi: " + prodi + "\n" +
                                "Nilai Akhir: " + String.format("%.2f", akhir) + "\n" +
                                "Nilai Huruf: " + huruf + "\n" +
                                "Status: " + status
                );

            } catch (NumberFormatException ex) {
                hasil.setText("Masukkan nilai menggunakan angka!");
            }
        });

        reset.setOnAction(e -> {
            namaField.clear();
            nimField.clear();
            prodiField.clear();
            tugasField.clear();
            utsField.clear();
            uasField.clear();
            hasil.setText("Hasil perhitungan akan muncul di sini");
        });

        VBox form = new VBox(10);

        form.getChildren().addAll(
                namaLabel, namaField,
                nimLabel, nimField,
                prodiLabel, prodiField,
                tugasLabel, tugasField,
                utsLabel, utsField,
                uasLabel, uasField,
                hitung, reset,
                new Separator(),
                hasil
        );

        form.setPadding(new Insets(25));
        form.setMaxWidth(450);
        form.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;"
        );

        Label watermark = new Label("Kelompok 45 shift 8");
        watermark.setTextFill(Color.WHITE);

        VBox utama = new VBox(20, judul, form, watermark);
        utama.setAlignment(Pos.CENTER);
        utama.setPadding(new Insets(25));
        utama.setStyle(
                "-fx-background-color: linear-gradient(" +
                        "to bottom right, #0f172a, #2563eb);"
        );

        Scene scene = new Scene(utama, 600, 850);

        stage.setTitle("Pengolahan Nilai Mahasiswa");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}