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

import java.util.List;

public class HomeScreen {
    
    private String userEmail;
    private UserManager userManager;
    private TextArea historyTextArea;
    
    public HomeScreen(String email) {
        this.userEmail = email;
        this.userManager = Main.getUserManager();
    }
    
    public BorderPane createContent() {
        BorderPane root = new BorderPane();
        root.setPrefSize(1200, 700);
        
        // Panneau gauche (menu)
        StackPane leftPanel = createLeftPanel();
        leftPanel.setPrefWidth(300);
        
        // Panneau central (contenu principal)
        StackPane centerPanel = createCenterPanel();
        
        root.setLeft(leftPanel);
        root.setCenter(centerPanel);
        
        return root;
    }
    
    private StackPane createLeftPanel() {
        StackPane leftPanel = new StackPane();
        
        // Fond gradient
        LinearGradient gradient = new LinearGradient(
            0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#0e0e1a")),
            new Stop(1, Color.web("#050509"))
        );
        leftPanel.setBackground(new Background(new BackgroundFill(gradient, CornerRadii.EMPTY, Insets.EMPTY)));
        
        // Bordure décorative droite
        Rectangle border = new Rectangle(2, 700);
        border.setFill(Color.web("rgba(0, 255, 200, 0.3)"));
        border.setTranslateX(149);
        
        VBox menuContainer = new VBox(20);
        menuContainer.setPadding(new Insets(40, 30, 40, 30));
        menuContainer.setAlignment(Pos.TOP_CENTER);
        
        // Logo
        ImageView logoView = createLogo();
        
        // Informations utilisateur
        VBox userInfo = createUserInfo();
        
        // Menu
        VBox menu = createMenu();
        
        menuContainer.getChildren().addAll(logoView, userInfo, menu);
        leftPanel.getChildren().addAll(border, menuContainer);
        
        return leftPanel;
    }
    
    private ImageView createLogo() {
        ImageView logoView = new ImageView();
        try {
            Image logo = new Image(getClass().getResourceAsStream("/Assets/logo.png"));
            logoView.setImage(logo);
            logoView.setFitWidth(100);
            logoView.setFitHeight(100);
            
            DropShadow glow = new DropShadow(30, Color.web("#00ffe5"));
            glow.setSpread(0.3);
            logoView.setEffect(glow);
        } catch (Exception e) {
            logoView.setFitWidth(100);
            logoView.setFitHeight(100);
            logoView.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #00ffe2, #00b3ff); " +
                "-fx-background-radius: 50;"
            );
        }
        return logoView;
    }
    
    private VBox createUserInfo() {
        VBox userInfo = new VBox(10);
        userInfo.setAlignment(Pos.CENTER);
        
        String fullName = userManager.getUserFullName(userEmail);
        
        Label nameLabel = new Label(fullName);
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        nameLabel.setTextFill(Color.web("#00ffe2"));
        
        Label emailLabel = new Label(userEmail);
        emailLabel.setFont(Font.font("Arial", 12));
        emailLabel.setTextFill(Color.web("#96b4c9"));
        
        // Ligne séparatrice
        Rectangle line = new Rectangle(150, 2);
        line.setFill(Color.web("rgba(0, 255, 200, 0.3)"));
        
        userInfo.getChildren().addAll(nameLabel, emailLabel, line);
        return userInfo;
    }
    
    private VBox createMenu() {
        VBox menu = new VBox(10);
        menu.setAlignment(Pos.CENTER);
        
        // Bouton Dashboard
        Button dashboardBtn = createMenuButton("📊 Dashboard");
        
        // Bouton Historique
        Button historyBtn = createMenuButton("📜 Historique");
        historyBtn.setOnAction(e -> loadHistory());
        
        // Bouton Paramètres
        Button settingsBtn = createMenuButton("⚙️ Paramètres");
        
        // Bouton Déconnexion
        Button logoutBtn = createMenuButton("🚪 Déconnexion");
        logoutBtn.setStyle(
            "-fx-background-color: rgba(255, 71, 87, 0.2);" +
            "-fx-text-fill: #ff4757;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 14;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 12px 24px;" +
            "-fx-cursor: hand;"
        );
        logoutBtn.setOnAction(e -> Main.showSignInScreen());
        
        menu.getChildren().addAll(dashboardBtn, historyBtn, settingsBtn, logoutBtn);
        return menu;
    }
    
    private Button createMenuButton(String text) {
        Button button = new Button(text);
        button.setPrefWidth(200);
        button.setPrefHeight(45);
        button.setStyle(
            "-fx-background-color: rgba(0, 255, 226, 0.1);" +
            "-fx-text-fill: #d9f7ff;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 14;" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #00ffe2;" +
            "-fx-border-width: 1;" +
            "-fx-border-radius: 8;" +
            "-fx-cursor: hand;"
        );
        
        button.setOnMouseEntered(e -> button.setStyle(
            "-fx-background-color: rgba(0, 255, 226, 0.2);" +
            "-fx-text-fill: #00ffcc;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 14;" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #00ffcc;" +
            "-fx-border-width: 1;" +
            "-fx-border-radius: 8;" +
            "-fx-cursor: hand;"
        ));
        
        button.setOnMouseExited(e -> button.setStyle(
            "-fx-background-color: rgba(0, 255, 226, 0.1);" +
            "-fx-text-fill: #d9f7ff;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 14;" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #00ffe2;" +
            "-fx-border-width: 1;" +
            "-fx-border-radius: 8;" +
            "-fx-cursor: hand;"
        ));
        
        return button;
    }
    
    private StackPane createCenterPanel() {
        StackPane centerPanel = new StackPane();
        centerPanel.setStyle("-fx-background-color: #f8f9fa;");
        
        VBox content = new VBox(30);
        content.setPadding(new Insets(40));
        content.setAlignment(Pos.TOP_CENTER);
        
        // Header
        VBox header = new VBox(15);
        header.setAlignment(Pos.CENTER);
        
        Text welcomeText = new Text("Bienvenue sur SmartLearn Analyzer");
        welcomeText.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        welcomeText.setFill(Color.web("#2c3e50"));
        
        Text subtitle = new Text("Votre plateforme d'analyse éducative intelligente");
        subtitle.setFont(Font.font("Arial", 16));
        subtitle.setFill(Color.web("#7f8c8d"));
        
        header.getChildren().addAll(welcomeText, subtitle);
        
        // Statistiques
        HBox statsContainer = createStatsContainer();
        
        // Zone d'historique
        VBox historyContainer = createHistoryContainer();
        
        content.getChildren().addAll(header, statsContainer, historyContainer);
        centerPanel.getChildren().add(content);
        
        return centerPanel;
    }
    
    private HBox createStatsContainer() {
        HBox statsContainer = new HBox(20);
        statsContainer.setAlignment(Pos.CENTER);
        
        // Stat 1
        VBox stat1 = createStatBox("📈 Sessions", "12", "Cette semaine");
        
        // Stat 2
        VBox stat2 = createStatBox("🎯 Progression", "78%", "Moyenne générale");
        
        // Stat 3
        VBox stat3 = createStatBox("⏱️ Temps", "24h", "Total d'apprentissage");
        
        statsContainer.getChildren().addAll(stat1, stat2, stat3);
        return statsContainer;
    }
    
    private VBox createStatBox(String title, String value, String description) {
        VBox statBox = new VBox(10);
        statBox.setAlignment(Pos.CENTER);
        statBox.setPadding(new Insets(20));
        statBox.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 15;" +
            "-fx-border-color: #e9ecef;" +
            "-fx-border-width: 1;" +
            "-fx-border-radius: 15;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.2, 0, 2);"
        );
        statBox.setPrefWidth(180);
        
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        titleLabel.setTextFill(Color.web("#7f8c8d"));
        
        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 32));
        valueLabel.setTextFill(Color.web("#00b894"));
        
        Label descLabel = new Label(description);
        descLabel.setFont(Font.font("Arial", 12));
        descLabel.setTextFill(Color.web("#95a5a6"));
        
        statBox.getChildren().addAll(titleLabel, valueLabel, descLabel);
        return statBox;
    }
    
    private VBox createHistoryContainer() {
        VBox historyContainer = new VBox(15);
        historyContainer.setPadding(new Insets(20));
        historyContainer.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 15;" +
            "-fx-border-color: #e9ecef;" +
            "-fx-border-width: 1;" +
            "-fx-border-radius: 15;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.2, 0, 2);"
        );
        historyContainer.setPrefWidth(800);
        historyContainer.setPrefHeight(300);
        
        Label historyTitle = new Label("📜 Historique des activités");
        historyTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        historyTitle.setTextFill(Color.web("#2c3e50"));
        
        // Zone de texte pour l'historique
        historyTextArea = new TextArea();
        historyTextArea.setEditable(false);
        historyTextArea.setWrapText(true);
        historyTextArea.setStyle(
            "-fx-control-inner-background: #f8f9fa;" +
            "-fx-text-fill: #2d3436;" +
            "-fx-font-size: 13;" +
            "-fx-border-color: #e9ecef;" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;"
        );
        historyTextArea.setPrefHeight(200);
        
        // Bouton rafraîchir
        Button refreshBtn = new Button("🔄 Rafraîchir l'historique");
        refreshBtn.setStyle(
            "-fx-background-color: #00b894;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 13;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 8px 16px;" +
            "-fx-cursor: hand;"
        );
        refreshBtn.setOnAction(e -> loadHistory());
        
        HBox buttonContainer = new HBox();
        buttonContainer.setAlignment(Pos.CENTER_RIGHT);
        buttonContainer.getChildren().add(refreshBtn);
        
        // Charger l'historique initial
        loadHistory();
        
        historyContainer.getChildren().addAll(historyTitle, historyTextArea, buttonContainer);
        return historyContainer;
    }
    
    private void loadHistory() {
        List<String> history = userManager.getUserHistory(userEmail);
        StringBuilder historyText = new StringBuilder();
        
        if (history.isEmpty()) {
            historyText.append("Aucune activité enregistrée pour le moment.\n");
            historyText.append("Votre historique apparaîtra ici au fur et à mesure de votre utilisation.");
        } else {
            for (String entry : history) {
                historyText.append(entry).append("\n");
            }
        }
        
        historyTextArea.setText(historyText.toString());
        
        // Ajouter une nouvelle entrée d'historique
        userManager.addHistoryEntry(userEmail, "HISTORIQUE_CONSULTE", "Consultation de l'historique", null);
    }
}