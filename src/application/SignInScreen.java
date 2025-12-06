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

public class SignInScreen {
    
    private TextField emailField;
    private PasswordField passwordField;
    private Label errorLabel;
    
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
        
        Text subtitle = new Text("AI-Powered Education Platform");
        subtitle.setFont(Font.font("Arial", FontWeight.NORMAL, 16));
        subtitle.setFill(Color.web("#7f8c8d"));
        
        titles.getChildren().addAll(appTitle, subtitle);
        
        // Bouton Create Account centré
        Button createAccountButton = createLeftPanelButton("Create Account");
        createAccountButton.setOnAction(e -> Main.showSignUpScreen());
        
        content.getChildren().addAll(logoView, titles, createAccountButton);
        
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
        
        // Fond gradient du design original
        LinearGradient gradient = new LinearGradient(
            0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#0e0e1a")),
            new Stop(1, Color.web("#050509"))
        );
        rightPanel.setBackground(new Background(new BackgroundFill(gradient, CornerRadii.EMPTY, Insets.EMPTY)));
        
        VBox formContainer = new VBox(25);
        formContainer.setPadding(new Insets(40, 60, 40, 60));
        formContainer.setAlignment(Pos.CENTER);
        formContainer.setMaxWidth(450);
        
        // Header centré
        VBox header = createFormHeader();
        
        // Formulaire Sign In
        VBox form = createSignInForm();
        
        // Liens en bas
        VBox bottomLinks = createBottomLinks();
        
        formContainer.getChildren().addAll(header, form, bottomLinks);
        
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
        
        Text title = new Text("Welcome Back");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        title.setFill(Color.web("#00ffe2"));
        
        Text subtitle = new Text("Sign in to your account");
        subtitle.setFont(Font.font("Arial", 15));
        subtitle.setFill(Color.web("#96b4c9"));
        
        Rectangle line = new Rectangle(120, 3);
        line.setFill(Color.web("#00ffe2"));
        line.setArcWidth(10);
        line.setArcHeight(10);
        
        header.getChildren().addAll(title, subtitle, line);
        return header;
    }
    
    private VBox createSignInForm() {
        VBox form = new VBox(15);
        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(25, 30, 25, 30));
        form.setStyle(
            "-fx-background-color: rgba(20, 20, 40, 0.55); " +
            "-fx-background-radius: 20; " +
            "-fx-border-color: rgba(0, 255, 200, 0.15); " +
            "-fx-border-width: 1; " +
            "-fx-border-radius: 20;"
        );
        
        // Label d'erreur
        errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: #ff4757; -fx-font-size: 13;");
        errorLabel.setVisible(false);
        
        // Champ Email
        emailField = new TextField();
        emailField.setPromptText("Email Address");
        styleTextField(emailField);
        emailField.setPrefHeight(48);
        emailField.setPrefWidth(350);
        
        // Champ Password avec lien Forgot Password juste en dessous
        VBox passwordContainer = new VBox(8);
        passwordContainer.setAlignment(Pos.CENTER);
        
        passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        styleTextField(passwordField);
        passwordField.setPrefHeight(48);
        passwordField.setPrefWidth(350);
        
        // Lien Forgot Password (juste en dessous du champ)
        HBox forgotPasswordContainer = new HBox();
        forgotPasswordContainer.setAlignment(Pos.CENTER_RIGHT);
        
        Hyperlink forgotPasswordLink = new Hyperlink("Forgot Password?");
        styleForgotPasswordLink(forgotPasswordLink);
        forgotPasswordLink.setOnAction(e -> Main.showForgotPasswordScreen());
        
        forgotPasswordContainer.getChildren().add(forgotPasswordLink);
        
        passwordContainer.getChildren().addAll(passwordField, forgotPasswordContainer);
        
        // Bouton Sign In
        Button signInButton = new Button("Sign In");
        styleSignInButton(signInButton);
        signInButton.setPrefHeight(50);
        signInButton.setPrefWidth(350);
        signInButton.setOnAction(e -> handleSignIn());
        
        // Permettre la connexion avec la touche Entrée
        emailField.setOnAction(e -> handleSignIn());
        passwordField.setOnAction(e -> handleSignIn());
        
        form.getChildren().addAll(
            errorLabel,
            emailField,
            passwordContainer,
            signInButton
        );
        
        return form;
    }
    
    private VBox createBottomLinks() {
        VBox bottomLinks = new VBox(15);
        bottomLinks.setAlignment(Pos.CENTER);
        bottomLinks.setPadding(new Insets(15, 0, 0, 0));
        
        Label accountLabel = new Label("New to SmartLearn?");
        accountLabel.setFont(Font.font("Arial", 14));
        accountLabel.setTextFill(Color.web("#96b4c9"));
        
        Hyperlink createAccountLink = new Hyperlink("Create Account");
        styleCreateAccountLink(createAccountLink);
        createAccountLink.setOnAction(e -> Main.showSignUpScreen());
        
        bottomLinks.getChildren().addAll(accountLabel, createAccountLink);
        return bottomLinks;
    }
    
    // Méthodes de style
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
    
    private void styleSignInButton(Button button) {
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
    
    private void styleForgotPasswordLink(Hyperlink link) {
        link.setStyle(
            "-fx-text-fill: #00ffe9;" +
            "-fx-font-size: 13;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 5 0 0 0;"
        );
        
        link.setOnMouseEntered(e -> link.setStyle(
            "-fx-text-fill: #00ffcc;" +
            "-fx-font-size: 13;" +
            "-fx-underline: true;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 5 0 0 0;"
        ));
        
        link.setOnMouseExited(e -> link.setStyle(
            "-fx-text-fill: #00ffe9;" +
            "-fx-font-size: 13;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 5 0 0 0;"
        ));
    }
    
    private void styleCreateAccountLink(Hyperlink link) {
        link.setStyle(
            "-fx-text-fill: #00ffe2;" +
            "-fx-font-size: 15;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 10px 30px;" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #00ffe2;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 8;" +
            "-fx-cursor: hand;"
        );
        
        link.setOnMouseEntered(e -> link.setStyle(
            "-fx-text-fill: #00ffcc;" +
            "-fx-font-size: 15;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 10px 30px;" +
            "-fx-background-color: rgba(0, 255, 226, 0.1);" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #00ffcc;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 8;" +
            "-fx-cursor: hand;"
        ));
        
        link.setOnMouseExited(e -> link.setStyle(
            "-fx-text-fill: #00ffe2;" +
            "-fx-font-size: 15;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 10px 30px;" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #00ffe2;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 8;" +
            "-fx-cursor: hand;"
        ));
    }
    
    private void handleSignIn() {
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        
        // Validation
        if (email.isEmpty() || password.isEmpty()) {
            showError("Veuillez remplir tous les champs");
            return;
        }
        
        if (!email.contains("@")) {
            showError("Veuillez entrer une adresse email valide");
            return;
        }
        
        // Vérification des identifiants
        UserManager userManager = Main.getUserManager();
        if (userManager.loginUser(email, password)) {
            // Connexion réussie
            Main.showHomeScreen(email);
        } else {
            // Identifiants incorrects
            showError("Email ou mot de passe incorrect");
        }
    }
    
    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        
        // Changer la couleur des bordures des champs en rouge
        emailField.setStyle(emailField.getStyle() + "-fx-border-color: #ff4757;");
        passwordField.setStyle(passwordField.getStyle() + "-fx-border-color: #ff4757;");
        
        // Réinitialiser après 3 secondes
        new Thread(() -> {
            try {
                Thread.sleep(3000);
                javafx.application.Platform.runLater(() -> {
                    errorLabel.setVisible(false);
                    emailField.setStyle(emailField.getStyle().replace("-fx-border-color: #ff4757;", "-fx-border-color: #00ffe2;"));
                    passwordField.setStyle(passwordField.getStyle().replace("-fx-border-color: #ff4757;", "-fx-border-color: #00ffe2;"));
                });
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
}