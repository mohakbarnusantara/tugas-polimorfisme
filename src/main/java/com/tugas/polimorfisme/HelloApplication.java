package com.tugas.polimorfisme;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class HelloApplication extends Application {

    // 1. STATE (Mirip dengan useState di React)
    private List<Task> tasks = new ArrayList<>();

    // Elemen UI yang perlu di-update secara dinamis
    private VBox taskListContainer;
    private Label lblActiveCount;
    private Label lblFooter;

    // 2. MODEL DATA (Representasi object dari array tasks di React)
    class Task {
        long id;
        String text;
        boolean completed;

        public Task(long id, String text, boolean completed) {
            this.id = id;
            this.text = text;
            this.completed = completed;
        }
    }

    @Override
    public void start(Stage primaryStage) {
        // Inisialisasi data awal (seperti di state awal React)
        tasks.add(new Task(1, "Menyelesaikan laporan proyek", false));
        tasks.add(new Task(2, "Belanja kebutuhan dapur", true));
        tasks.add(new Task(3, "Olahraga ringan 30 menit", false));

        // --- BAGIAN HEADER ---
        VBox header = new VBox(5);
        header.setStyle("-fx-background-color: #4f46e5; -fx-padding: 20; -fx-background-radius: 15 15 0 0;");

        Label lblTitle = new Label("📋 Daftar Tugas");
        lblTitle.setTextFill(Color.WHITE);
        lblTitle.setFont(Font.font("System", FontWeight.BOLD, 24));

        lblActiveCount = new Label();
        lblActiveCount.setTextFill(Color.web("#c7d2fe")); // Warna indigo-200
        header.getChildren().addAll(lblTitle, lblActiveCount);

        // --- FORM INPUT TUGAS BARU ---
        HBox formInput = new HBox(10);
        formInput.setStyle("-fx-background-color: #f8fafc; -fx-padding: 20; -fx-border-color: transparent transparent #f1f5f9 transparent; -fx-border-width: 0 0 1 0;");
        formInput.setAlignment(Pos.CENTER);

        TextField txtNewTask = new TextField();
        txtNewTask.setPromptText("Tambahkan tugas baru...");
        txtNewTask.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10; -fx-font-size: 14px;");
        HBox.setHgrow(txtNewTask, Priority.ALWAYS); // Flex-1 di Tailwind

        Button btnAdd = new Button("➕");
        btnAdd.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 10 15; -fx-cursor: hand;");

        // Hover effect manual
        btnAdd.setOnMouseEntered(e -> btnAdd.setStyle("-fx-background-color: #4338ca; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 10 15; -fx-cursor: hand;"));
        btnAdd.setOnMouseExited(e -> btnAdd.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 10 15; -fx-cursor: hand;"));

        formInput.getChildren().addAll(txtNewTask, btnAdd);

        // Fungsi Tambah Tugas (Mirip fungsi addTask di React)
        btnAdd.setOnAction(e -> {
            String text = txtNewTask.getText();
            if (!text.trim().isEmpty()) {
                tasks.add(new Task(System.currentTimeMillis(), text, false));
                txtNewTask.clear();
                renderUI(); // Panggil ulang render setelah state berubah
            }
        });

        // --- DAFTAR TUGAS CONTAINER ---
        taskListContainer = new VBox(5);
        taskListContainer.setStyle("-fx-padding: 15; -fx-background-color: white;");

        // ScrollPane agar daftar bisa di-scroll jika panjang
        ScrollPane scrollPane = new ScrollPane(taskListContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: white; -fx-border-color: transparent;");
        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        // --- FOOTER ---
        lblFooter = new Label("Tetap semangat menyelesaikan tugasmu hari ini! 🚀");
        lblFooter.setStyle("-fx-text-fill: #64748b; -fx-padding: 15;"); // Warna slate-500
        HBox footerContainer = new HBox(lblFooter);
        footerContainer.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #f1f5f9 transparent transparent transparent; -fx-border-width: 1 0 0 0; -fx-background-radius: 0 0 15 15;");
        footerContainer.setAlignment(Pos.CENTER);

        // --- KARTU UTAMA (Container Utama) ---
        VBox cardRoot = new VBox(header, formInput, scrollPane, footerContainer);
        cardRoot.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 15, 0, 0, 5);");

        // Root paling luar (Background Slate-100)
        VBox appRoot = new VBox(cardRoot);
        appRoot.setStyle("-fx-background-color: #f1f5f9;");
        appRoot.setPadding(new Insets(30));
        appRoot.setAlignment(Pos.CENTER);

        // Tampilkan awal
        renderUI();

        Scene scene = new Scene(appRoot, 450, 600);
        primaryStage.setTitle("Aplikasi To-Do List");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // 3. FUNGSI RENDER (Mirip dengan return() di dalam map React)
    private void renderUI() {
        // Hitung tugas yang belum selesai
        long activeCount = tasks.stream().filter(t -> !t.completed).count();
        lblActiveCount.setText(activeCount + " tugas belum selesai");

        // Tampilkan/sembunyikan footer
        lblFooter.setVisible(!tasks.isEmpty());

        // Kosongkan container sebelum menggambar ulang
        taskListContainer.getChildren().clear();

        if (tasks.isEmpty()) {
            Label emptyMsg = new Label("Belum ada tugas. Silakan tambahkan!");
            emptyMsg.setStyle("-fx-text-fill: #64748b; -fx-padding: 30;");
            HBox emptyBox = new HBox(emptyMsg);
            emptyBox.setAlignment(Pos.CENTER);
            taskListContainer.getChildren().add(emptyBox);
            return;
        }

        // Loop array tasks dan buat UI untuk setiap item (Mirip tasks.map() di React)
        for (Task task : tasks) {
            HBox taskRow = new HBox(15);
            taskRow.setAlignment(Pos.CENTER_LEFT);
            taskRow.setPadding(new Insets(15));

            // Styling dinamis berdasarkan status task
            if (task.completed) {
                taskRow.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8; -fx-border-color: #f1f5f9; -fx-border-radius: 8;");
            } else {
                taskRow.setStyle("-fx-background-color: white; -fx-background-radius: 8; -fx-border-color: #e2e8f0; -fx-border-radius: 8;");
            }

            // Tombol Check/Uncheck (Toggle)
            Button btnToggle = new Button(task.completed ? "✔️" : "◯");
            btnToggle.setStyle("-fx-background-color: transparent; -fx-text-fill: " + (task.completed ? "#10b981" : "#94a3b8") + "; -fx-font-size: 16px; -fx-cursor: hand;");
            btnToggle.setOnAction(e -> {
                task.completed = !task.completed;
                renderUI(); // Render ulang saat state diubah
            });

            // Teks Tugas
            Label lblText = new Label(task.text);
            lblText.setFont(Font.font(16));
            if (task.completed) {
                lblText.setStyle("-fx-text-fill: #94a3b8;"); // Warna abu-abu
                // JavaFX tidak punya CSS line-through bawaan untuk Label yang mudah, jadi kita biarkan warna redup
            } else {
                lblText.setStyle("-fx-text-fill: #334155;"); // Warna gelap
            }

            // Spacer (mendorong tombol hapus ke ujung kanan)
            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);

            // Tombol Hapus
            Button btnDelete = new Button("🗑");
            btnDelete.setStyle("-fx-background-color: transparent; -fx-text-fill: #94a3b8; -fx-font-size: 16px; -fx-cursor: hand;");
            btnDelete.setOnMouseEntered(e -> btnDelete.setStyle("-fx-background-color: #fee2e2; -fx-text-fill: #ef4444; -fx-background-radius: 8; -fx-font-size: 16px;"));
            btnDelete.setOnMouseExited(e -> btnDelete.setStyle("-fx-background-color: transparent; -fx-text-fill: #94a3b8; -fx-font-size: 16px;"));
            btnDelete.setOnAction(e -> {
                tasks.remove(task);
                renderUI(); // Render ulang saat task dihapus
            });

            taskRow.getChildren().addAll(btnToggle, lblText, spacer, btnDelete);
            taskListContainer.getChildren().add(taskRow);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}