package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class SignUpScreen {
    
    private TextField fullNameField;
    private TextField emailField;
    private PasswordField passwordField;
    private PasswordField confirmPasswordField;
    private Label errorLabel;
    private Label successLabel;
    
    public BorderPane createContent() {
        BorderPane root = new BorderPane();
        root.setPrefSize(1000, 650);
        
        // Panneau gauche centré
        StackPane leftPanel = createLeftPanel();
        leftPanel.setPrefWidth(450);
        
        // Panneau droit avec fond noir
        StackPane rightPanel = createRightPanel();
        
        root.setLeft(leftPanel);
        root.setCenter(rightPanel);
        
        return root;
    }
    
    private StackPane createLeftPanel() {
        StackPane leftPanel = new StackPane();
        leftPanel.setStyle("-fx-background-color: white;");
        
        // Conteneur principal centré
        StackPane centeredContainer = new StackPane();
        centeredContainer.setAlignment(Pos.CENTER);
        
        // Bordure décorative droite
        Rectangle border = new Rectangle(2, 550);
        border.setFill(Color.web("rgba(0, 255, 200, 0.3)"));
        border.setTranslateX(224);
        
        VBox content = new VBox(25);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));
        content.setMaxWidth(350);
        
        // Logo
        ImageView logoView = createLogo();
        
        // Titres centrés
        VBox titles = new VBox(15);
        titles.setAlignment(Pos.CENTER);
        
        Text appTitle = new Text("SmartLearn Analyzer");
        appTitle.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 34));
        appTitle.setFill(Color.web("#2c3e50"));
        
        Text subtitle = new Text("Create your account");
        subtitle.setFont(Font.font("Arial", FontWeight.NORMAL, 16));
        subtitle.setFill(Color.web("#7f8c8d"));
        
        titles.getChildren().addAll(appTitle, subtitle);
        
        // Bouton Sign In centré
        Button signInButton = createLeftPanelButton("Sign In");
        signInButton.setOnAction(e -> Main.showSignInScreen());
        
        content.getChildren().addAll(logoView, titles, signInButton);
        
        // Espaceur pour centrage vertical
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
        
        // Fond noir comme demandé
        rightPanel.setStyle("-fx-background-color: #000000;");
        
        VBox formContainer = new VBox(25);
        formContainer.setPadding(new Insets(40, 60, 40, 60));
        formContainer.setAlignment(Pos.CENTER);
        formContainer.setMaxWidth(450);
        
        // Header centré
        VBox header = createFormHeader();
        
        // Formulaire Sign Up
        VBox form = createSignUpForm();
        
        formContainer.getChildren().addAll(header, form);
        
        // Conteneur centré verticalement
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
        
        Text title = new Text("Create Account");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        title.setFill(Color.web("#00ffe2"));
        
        Text subtitle = new Text("Join SmartLearn today");
        subtitle.setFont(Font.font("Arial", 15));
        subtitle.setFill(Color.web("#96b4c9"));
        
        Rectangle line = new Rectangle(120, 3);
        line.setFill(Color.web("#00ffe2"));
        line.setArcWidth(10);
        line.setArcHeight(10);
        
        header.getChildren().addAll(title, subtitle, line);
        return header;
    }
    
    private VBox createSignUpForm() {
        VBox form = new VBox(15);
        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(25, 30, 25, 30));
        form.setStyle(
            "-fx-background-color: rgba(20, 20, 40, 0.8); " +
            "-fx-background-radius: 20; " +
            "-fx-border-color: rgba(0, 255, 200, 0.15); " +
            "-fx-border-width: 1; " +
            "-fx-border-radius: 20;"
        );
        
        // Labels d'état
        errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: #ff4757; -fx-font-size: 13;");
        errorLabel.setVisible(false);
        
        successLabel = new Label();
        successLabel.setStyle("-fx-text-fill: #00ff8c; -fx-font-size: 13;");
        successLabel.setVisible(false);
        
        // Champ Full Name
        fullNameField = new TextField();
        fullNameField.setPromptText("Full Name");
        styleTextField(fullNameField);
        fullNameField.setPrefHeight(45);
        fullNameField.setPrefWidth(350);
        
        // Champ Email
        emailField = new TextField();
        emailField.setPromptText("Email Address");
        styleTextField(emailField);
        emailField.setPrefHeight(45);
        emailField.setPrefWidth(350);
        
        // Champ Password
        passwordField = new PasswordField();
        passwordField.setPromptText("Password (min. 6 characters)");
        styleTextField(passwordField);
        passwordField.setPrefHeight(45);
        passwordField.setPrefWidth(350);
        
        // Champ Confirm Password
        confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm Password");
        styleTextField(confirmPasswordField);
        confirmPasswordField.setPrefHeight(45);
        confirmPasswordField.setPrefWidth(350);
        
        // Bouton Create Account
        Button createAccountButton = new Button("Create Account");
        styleCreateAccountButton(createAccountButton);
        createAccountButton.setPrefHeight(50);
        createAccountButton.setPrefWidth(350);
        createAccountButton.setOnAction(e -> handleCreateAccount());
        
        // Permettre la soumission avec la touche Entrée
        fullNameField.setOnAction(e -> handleCreateAccount());
        emailField.setOnAction(e -> handleCreateAccount());
        passwordField.setOnAction(e -> handleCreateAccount());
        confirmPasswordField.setOnAction(e -> handleCreateAccount());
        
        form.getChildren().addAll(
            errorLabel,
            successLabel,
            fullNameField,
            emailField,
            passwordField,
            confirmPasswordField,
            createAccountButton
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
    
    private void styleCreateAccountButton(Button button) {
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
    
    private void handleCreateAccount() {
        String fullName = fullNameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();
        
        // Réinitialiser les messages
        errorLabel.setVisible(false);
        successLabel.setVisible(false);
        
        // Validation
        if (fullName.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            showError("Veuillez remplir tous les champs");
            return;
        }
        
        if (!email.contains("@") || !email.contains(".")) {
            showError("Veuillez entrer une adresse email valide");
            return;
        }
        
        if (password.length() < 6) {
            showError("Le mot de passe doit contenir au moins 6 caractères");
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            showError("Les mots de passe ne correspondent pas");
            return;
        }
        
        // Création du compte
        UserManager userManager = Main.getUserManager();
        if (userManager.registerUser(fullName, email, password)) {
            // Succès
            showSuccess("Compte créé avec succès! Redirection...");
            
            // Redirection vers Home après 2 secondes
            new Thread(() -> {
                try {
                    Thread.sleep(2000);
                    javafx.application.Platform.runLater(() -> {
                        Main.showHomeScreen(email);
                    });
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();
        } else {
            // Échec
            showError("Cet email est déjà utilisé");
        }
    }
    
    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        
        // Changer la couleur des bordures en rouge
        emailField.setStyle(emailField.getStyle() + "-fx-border-color: #ff4757;");
        
        // Réinitialiser après 3 secondes
        new Thread(() -> {
            try {
                Thread.sleep(3000);
                javafx.application.Platform.runLater(() -> {
                    errorLabel.setVisible(false);
                    emailField.setStyle(emailField.getStyle().replace("-fx-border-color: #ff4757;", "-fx-border-color: #00ffe2;"));
                });
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
    
    private void showSuccess(String message) {
        successLabel.setText(message);
        successLabel.setVisible(true);
    }
}