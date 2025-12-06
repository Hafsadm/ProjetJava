package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class ForgotPasswordScreen {
    
    private TextField emailField;
    private Label messageLabel;
    
    public BorderPane createContent() {
        BorderPane root = new BorderPane();
        root.setPrefSize(1000, 650);
        
        // Panneau gauche centré
        StackPane leftPanel = createLeftPanel();
        leftPanel.setPrefWidth(450);
        
        // Panneau droit avec formulaire
        StackPane rightPanel = createRightPanel();
        
        root.setLeft(leftPanel);
        root.setCenter(rightPanel);
        
        return root;
    }
    
    private StackPane createLeftPanel() {
        StackPane leftPanel = new StackPane();
        leftPanel.setStyle("-fx-background-color: white;");
        
        StackPane centeredContainer = new StackPane();
        centeredContainer.setAlignment(Pos.CENTER);
        
        Rectangle border = new Rectangle(2, 550);
        border.setFill(Color.web("rgba(0, 255, 200, 0.3)"));
        border.setTranslateX(224);
        
        VBox content = new VBox(25);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));
        content.setMaxWidth(350);
        
        ImageView logoView = createLogo();
        
        VBox titles = new VBox(15);
        titles.setAlignment(Pos.CENTER);
        
        Text appTitle = new Text("SmartLearn Analyzer");
        appTitle.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 34));
        appTitle.setFill(Color.web("#2c3e50"));
        
        Text subtitle = new Text("Reset your password");
        subtitle.setFont(Font.font("Arial", FontWeight.NORMAL, 16));
        subtitle.setFill(Color.web("#7f8c8d"));
        
        titles.getChildren().addAll(appTitle, subtitle);
        
        Button signInButton = createLeftPanelButton("Sign In");
        signInButton.setOnAction(e -> Main.showSignInScreen());
        
        content.getChildren().addAll(logoView, titles, signInButton);
        
        Region topSpacer = new Region();
        Region bottomSpacer = new Region();
        VBox.setVgrow(topSpacer, Priority.ALWAYS);
        VBox.setVgrow(bottomSpacer, Priority.ALWAYS);
        
        VBox verticalCenter = new VBox(topSpacer, content, bottomSpacer);
        verticalCenter.setAlignment(Pos.CENTER);
        
        centeredContainer.getChildren().addAll(verticalCenter, border);
        leftPanel.getChildren().add(centeredContainer);
        
        return leftPanel;
    }
    
    private ImageView createLogo() {
        ImageView logoView = new ImageView();
        try {
            Image logo = new Image(getClass().getResourceAsStream("/Assets/logo.png"));
            logoView.setImage(logo);
            logoView.setFitWidth(220);
            logoView.setFitHeight(220);
            
            DropShadow glow = new DropShadow(45, Color.web("#00ffe5"));
            glow.setSpread(0.35);
            logoView.setEffect(glow);
        } catch (Exception e) {
            logoView.setFitWidth(220);
            logoView.setFitHeight(220);
            logoView.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #00ffe2, #00b3ff); " +
                "-fx-background-radius: 110;"
            );
        }
        return logoView;
    }
    
    private Button createLeftPanelButton(String text) {
        Button button = new Button(text);
        button.setPrefWidth(280);
        button.setPrefHeight(50);
        button.setStyle(
            "-fx-background-radius: 12;" +
            "-fx-text-fill: #000;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 16;" +
            "-fx-background-color: linear-gradient(to right, #00ffd9, #00b3ff);" +
            "-fx-effect: dropshadow(gaussian, #00f6ff, 20, 0.3, 0, 0);" +
            "-fx-cursor: hand;"
        );
        
        button.setOnMouseEntered(e -> button.setStyle(
            "-fx-background-radius: 12;" +
            "-fx-text-fill: #000;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 16;" +
            "-fx-background-color: linear-gradient(to right, #00ffcc, #00a8ff);" +
            "-fx-effect: dropshadow(gaussian, #00f6ff, 25, 0.4, 0, 0);" +
            "-fx-cursor: hand;"
        ));
        
        button.setOnMouseExited(e -> button.setStyle(
            "-fx-background-radius: 12;" +
            "-fx-text-fill: #000;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 16;" +
            "-fx-background-color: linear-gradient(to right, #00ffd9, #00b3ff);" +
            "-fx-effect: dropshadow(gaussian, #00f6ff, 20, 0.3, 0, 0);" +
            "-fx-cursor: hand;"
        ));
        
        return button;
    }
    
    private StackPane createRightPanel() {
        StackPane rightPanel = new StackPane();
        rightPanel.setAlignment(Pos.CENTER);
        
        LinearGradient gradient = new LinearGradient(
            0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#0e0e1a")),
            new Stop(1, Color.web("#050509"))
        );
        rightPanel.setBackground(new Background(new BackgroundFill(gradient, CornerRadii.EMPTY, Insets.EMPTY)));
        
        VBox formContainer = new VBox(30);
        formContainer.setPadding(new Insets(40, 60, 40, 60));
        formContainer.setAlignment(Pos.CENTER);
        formContainer.setMaxWidth(450);
        
        VBox header = createFormHeader();
        VBox form = createForgotPasswordForm();
        
        formContainer.getChildren().addAll(header, form);
        
        Region topSpacer = new Region();
        Region bottomSpacer = new Region();
        VBox.setVgrow(topSpacer, Priority.ALWAYS);
        VBox.setVgrow(bottomSpacer, Priority.ALWAYS);
        
        VBox verticalCenter = new VBox(topSpacer, formContainer, bottomSpacer);
        verticalCenter.setAlignment(Pos.CENTER);
        
        rightPanel.getChildren().add(verticalCenter);
        
        return rightPanel;
    }
    
    private VBox createFormHeader() {
        VBox header = new VBox(15);
        header.setAlignment(Pos.CENTER);
        
        ImageView lockIcon = new ImageView();
        lockIcon.setFitWidth(100);
        lockIcon.setFitHeight(100);
        lockIcon.setStyle(
            "-fx-background-color: #00ffe2;" +
            "-fx-background-radius: 50;"
        );
        
        Text title = new Text("Reset Password");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        title.setFill(Color.web("#00ffe2"));
        
        Text subtitle = new Text("We'll help you recover your account");
        subtitle.setFont(Font.font("Arial", 15));
        subtitle.setFill(Color.web("#96b4c9"));
        
        header.getChildren().addAll(lockIcon, title, subtitle);
        return header;
    }
    
    private VBox createForgotPasswordForm() {
        VBox form = new VBox(25);
        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(25, 30, 25, 30));
        form.setStyle(
            "-fx-background-color: rgba(20, 20, 40, 0.55); " +
            "-fx-background-radius: 20; " +
            "-fx-border-color: rgba(0, 255, 200, 0.15); " +
            "-fx-border-width: 1; " +
            "-fx-border-radius: 20;"
        );
        
        // Message label
        messageLabel = new Label();
        messageLabel.setStyle("-fx-text-fill: #00ff8c; -fx-font-size: 13;");
        messageLabel.setVisible(false);
        
        // Instructions
        Label instructions = new Label("Enter your email address and we'll send you instructions to reset your password.");
        instructions.setFont(Font.font("Arial", 14));
        instructions.setTextFill(Color.web("#96b4c9"));
        instructions.setWrapText(true);
        instructions.setMaxWidth(350);
        instructions.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
        instructions.setPadding(new Insets(0, 0, 10, 0));
        
        // Champ Email
        emailField = new TextField();
        emailField.setPromptText("Enter your email address");
        styleTextField(emailField);
        emailField.setPrefHeight(48);
        emailField.setPrefWidth(350);
        
        // Bouton Reset
        Button resetButton = new Button("Reset Password");
        styleResetButton(resetButton);
        resetButton.setPrefHeight(50);
        resetButton.setPrefWidth(350);
        resetButton.setOnAction(e -> handleResetPassword());
        
        // Lien pour retourner à Sign In
        HBox backLinkContainer = new HBox();
        backLinkContainer.setAlignment(Pos.CENTER);
        
        Hyperlink backLink = new Hyperlink("Back to Sign In");
        styleBackLink(backLink);
        backLink.setOnAction(e -> Main.showSignInScreen());
        
        backLinkContainer.getChildren().add(backLink);
        
        form.getChildren().addAll(
            messageLabel,
            instructions,
            emailField,
            resetButton,
            backLinkContainer
        );
        
        return form;
    }
    
    private void styleTextField(TextField field) {
        field.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #d9f7ff;" +
            "-fx-prompt-text-fill: #6a8499;" +
            "-fx-border-color: #00ffe2;" +
            "-fx-border-width: 0 0 2 0;" +
            "-fx-font-size: 15;"
        );
        
        field.setOnMouseEntered(e -> field.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #d9f7ff;" +
            "-fx-border-color: #00c8ff;" +
            "-fx-border-width: 0 0 2.5 0;" +
            "-fx-font-size: 15;"
        ));
        
        field.setOnMouseExited(e -> field.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #d9f7ff;" +
            "-fx-border-color: #00ffe2;" +
            "-fx-border-width: 0 0 2 0;" +
            "-fx-font-size: 15;"
        ));
    }
    
    private void styleResetButton(Button button) {
        button.setStyle(
            "-fx-background-radius: 12;" +
            "-fx-font-size: 16;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #000;" +
            "-fx-background-color: linear-gradient(to right, #00ffbf, #00c8ff);" +
            "-fx-effect: dropshadow(gaussian, #00ffe2, 25, 0.25, 0, 0);" +
            "-fx-cursor: hand;"
        );
        
        button.setOnMouseEntered(e -> button.setStyle(
            "-fx-background-radius: 12;" +
            "-fx-font-size: 16;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #000;" +
            "-fx-background-color: linear-gradient(to right, #00ffcc, #00a8ff);" +
            "-fx-effect: dropshadow(gaussian, #00ffe2, 35, 0.35, 0, 0);" +
            "-fx-cursor: hand;"
        ));
        
        button.setOnMouseExited(e -> button.setStyle(
            "-fx-background-radius: 12;" +
            "-fx-font-size: 16;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #000;" +
            "-fx-background-color: linear-gradient(to right, #00ffbf, #00c8ff);" +
            "-fx-effect: dropshadow(gaussian, #00ffe2, 25, 0.25, 0, 0);" +
            "-fx-cursor: hand;"
        ));
    }
    
    private void styleBackLink(Hyperlink link) {
        link.setStyle(
            "-fx-text-fill: #00ffe9;" +
            "-fx-font-size: 14;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 10 0 0 0;"
        );
        
        link.setOnMouseEntered(e -> link.setStyle(
            "-fx-text-fill: #00ffcc;" +
            "-fx-font-size: 14;" +
            "-fx-underline: true;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 10 0 0 0;"
        ));
        
        link.setOnMouseExited(e -> link.setStyle(
            "-fx-text-fill: #00ffe9;" +
            "-fx-font-size: 14;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 10 0 0 0;"
        ));
    }
    
    private void handleResetPassword() {
        String email = emailField.getText().trim();
        
        if (email.isEmpty() || !email.contains("@")) {
            showMessage("Veuillez entrer une adresse email valide", "#ff4757");
            return;
        }
        
        UserManager userManager = Main.getUserManager();
        if (userManager.userExists(email)) {
            // Simuler l'envoi d'email
            showMessage("Instructions de réinitialisation envoyées à " + email, "#00ff8c");
            
            // Ajouter à l'historique
            userManager.addHistoryEntry(email, "MOT_DE_PASSE_DEMANDE", "Demande de réinitialisation de mot de passe", null);
            
            // Effacer le champ
            emailField.clear();
        } else {
            showMessage("Aucun compte trouvé avec cet email", "#ff4757");
        }
    }
    
    private void showMessage(String message, String color) {
        messageLabel.setText(message);
        messageLabel.setStyle("-fx-text-fill: " + color + "; -fx-font-size: 13;");
        messageLabel.setVisible(true);
        
        // Cacher le message après 5 secondes
        new Thread(() -> {
            try {
                Thread.sleep(5000);
                javafx.application.Platform.runLater(() -> {
                    messageLabel.setVisible(false);
                });
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
}