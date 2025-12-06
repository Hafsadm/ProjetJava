package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;

public class Main extends Application {
    
    private static Stage primaryStage;
    private static UserManager userManager = new UserManager();
    
    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        
        primaryStage.setWidth(1000);
        primaryStage.setHeight(650);
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(600);
        
        userManager.initialize();
        
        showSignInScreen();
        
        primaryStage.setTitle("SmartLearn Analyzer");
        primaryStage.show();
        primaryStage.centerOnScreen();
    }
    
    // Méthodes de navigation
    public static void showSignInScreen() {
        SignInScreen signInScreen = new SignInScreen();
        Scene scene = new Scene(signInScreen.createContent());
        primaryStage.setScene(scene);
        primaryStage.setTitle("SmartLearn Analyzer - Sign In");
    }
    
    public static void showSignUpScreen() {
        SignUpScreen signUpScreen = new SignUpScreen();
        Scene scene = new Scene(signUpScreen.createContent());
        primaryStage.setScene(scene);
        primaryStage.setTitle("SmartLearn Analyzer - Create Account");
    }
    
    public static void showForgotPasswordScreen() {
        ForgotPasswordScreen forgotPasswordScreen = new ForgotPasswordScreen();
        Scene scene = new Scene(forgotPasswordScreen.createContent());
        primaryStage.setScene(scene);
        primaryStage.setTitle("SmartLearn Analyzer - Reset Password");
    }
    
    public static void showHomeScreen(String email) {
        HomeScreen homeScreen = new HomeScreen(email);
        Scene scene = new Scene(homeScreen.createContent());
        primaryStage.setScene(scene);
        primaryStage.setTitle("SmartLearn Analyzer - Home");
    }
    
    // Getter pour UserManager
    public static UserManager getUserManager() {
        return userManager;
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}