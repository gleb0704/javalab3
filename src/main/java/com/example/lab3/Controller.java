package com.example.lab3;

import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.io.File;

public class Controller {
    @FXML private ImageView imageView;
    @FXML private Label counterLabel;
    @FXML private Label infoLabel;

    @FXML private ComboBox<String> filterBox;
    @FXML private ComboBox<String> effectBox;
    @FXML private ToggleButton autoPlayButton;

    private File currentFolder;
    private ImageCollection collection;
    private Iterator iterator;
    private Timeline timeline;
    private int effectCounter = 0;

    public void init(File folder) {
        this.currentFolder = folder;

        filterBox.getItems().addAll("Все форматы", ".jpg", ".jpeg", ".png");
        filterBox.getSelectionModel().selectFirst();

        effectBox.getItems().addAll("Чередование", "Проявление (Fade)", "Масштабирование (Scale)", "Сдвиг (Translate)");
        effectBox.getSelectionModel().selectFirst();

        timeline = new Timeline(new KeyFrame(Duration.seconds(3), event -> showNext()));
        timeline.setCycleCount(Timeline.INDEFINITE);

        loadCollection("Все форматы");
    }

    @FXML
    public void onFilterChanged() {
        String selectedFilter = filterBox.getValue();
        loadCollection(selectedFilter);
    }

    private void loadCollection(String filter) {
        if (filter.equals("Все форматы")) {
            collection = new ImageCollection(currentFolder, ".jpg", ".jpeg", ".png");
        } else {
            collection = new ImageCollection(currentFolder, filter);
        }

        iterator = collection.getIterator();

        if (iterator.hasNext()) {
            showFirst();
        } else {
            imageView.setImage(null);
            counterLabel.setText("0 из 0");
            infoLabel.setText("В папке нет файлов формата " + filter);
        }
    }

    @FXML
    public void toggleAutoPlay() {
        if (autoPlayButton.isSelected()) {
            autoPlayButton.setText("⏸ Пауза");
            autoPlayButton.setStyle("-fx-base: #90caf9;");
            timeline.play();
        } else {
            autoPlayButton.setText("▶ Автопросмотр");
            autoPlayButton.setStyle("-fx-base: #e0e0e0;");
            timeline.pause();
        }
    }

    private void updateUI(File file) {
        if (file == null) return;

        imageView.setOpacity(1.0);
        imageView.setScaleX(1.0);
        imageView.setScaleY(1.0);
        imageView.setTranslateX(0);

        imageView.setImage(ImageLoader.loadFromFile(file));
        counterLabel.setText((iterator.getCurrentIndex() + 1) + " из " + collection.size());
        infoLabel.setText("Файл: " + file.getName() + "\n" + ImageLoader.getExifData(file));

        applyAnimation();
    }

    private void applyAnimation() {
        String selectedEffect = effectBox.getValue();
        Duration duration = Duration.millis(600);
        Transition animation = null;

        if (selectedEffect.equals("Чередование")) {
            selectedEffect = switch (effectCounter) {
                case 0 -> "Проявление (Fade)";
                case 1 -> "Масштабирование (Scale)";
                default -> "Сдвиг (Translate)";
            };
            effectCounter = (effectCounter + 1) % 3;
        }

        switch (selectedEffect) {
            case "Проявление (Fade)":
                FadeTransition ft = new FadeTransition(duration, imageView);
                ft.setFromValue(0.1);
                ft.setToValue(1.0);
                animation = ft;
                break;
            case "Масштабирование (Scale)":
                ScaleTransition st = new ScaleTransition(duration, imageView);
                st.setFromX(0.5); st.setFromY(0.5);
                st.setToX(1.0); st.setToY(1.0);
                animation = st;
                break;
            case "Сдвиг (Translate)":
                TranslateTransition tt = new TranslateTransition(duration, imageView);
                tt.setFromX(-200);
                tt.setToX(0);
                animation = tt;
                break;
        }

        if (animation != null) {
            animation.play();
        }
    }

    @FXML
    public void showNext() {
        if (iterator != null && iterator.hasNext()) {
            updateUI((File) iterator.next());
        }
    }

    @FXML
    public void showPrev() {
        if (iterator != null && iterator.hasPreview()) {
            updateUI((File) iterator.preview());
        }
    }

    @FXML
    public void showFirst() {
        if (iterator != null) {
            iterator.reset();
            updateUI((File) iterator.next());
        }
    }

    @FXML
    public void showLast() {
        if (iterator != null) {
            iterator.last();
            updateUI((File) iterator.next());
        }
    }
}