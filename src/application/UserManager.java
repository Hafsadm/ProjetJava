package application;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class UserManager {
    
    private static final String USERS_FILE = "users.txt";
    private static final String HISTORY_DIR = "user_history";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    // Initialiser le système de fichiers
    public void initialize() {
        try {
            // Créer le fichier users.txt s'il n'existe pas
            File usersFile = new File(USERS_FILE);
            if (!usersFile.exists()) {
                usersFile.createNewFile();
                System.out.println("Fichier users.txt créé avec succès.");
            }
            
            // Créer le dossier pour les historiques s'il n'existe pas
            File historyDir = new File(HISTORY_DIR);
            if (!historyDir.exists()) {
                historyDir.mkdir();
                System.out.println("Dossier d'historique créé avec succès.");
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de l'initialisation : " + e.getMessage());
        }
    }
    
    public boolean registerUser(String fullName, String email, String password) {
        try {
            if (userExists(email)) {
                System.err.println("L'email existe déjà : " + email);
                return false;
            }
            
            if (!isValidEmail(email)) {
                System.err.println("Email invalide : " + email);
                return false;
            }
            
            if (password.length() < 6) {
                System.err.println("Mot de passe trop court (minimum 6 caractères)");
                return false;
            }
            
            try (FileWriter fw = new FileWriter(USERS_FILE, true);
                 BufferedWriter bw = new BufferedWriter(fw);
                 PrintWriter out = new PrintWriter(bw)) {
                
                out.println(email + "|" + password + "|" + fullName);
                System.out.println("Utilisateur enregistré : " + email);
                
                // Créer le fichier d'historique pour cet utilisateur
                createUserHistoryFile(email, fullName);
                
                // Ajouter une entrée dans l'historique
                addHistoryEntry(email, "COMPTE_CREE", "Compte créé avec succès", null);
                
                return true;
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de l'enregistrement : " + e.getMessage());
            return false;
        }
    }
    
    // Connecter un utilisateur
    public boolean loginUser(String email, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 2) {
                    String storedEmail = parts[0];
                    String storedPassword = parts[1];
                    
                    if (storedEmail.equals(email) && storedPassword.equals(password)) {
                        System.out.println("Connexion réussie : " + email);
                        
                        // Ajouter une entrée dans l'historique
                        addHistoryEntry(email, "CONNEXION", "Connexion réussie", null);
                        
                        return true;
                    }
                }
            }
            System.err.println("Email ou mot de passe incorrect pour : " + email);
            return false;
        } catch (IOException e) {
            System.err.println("Erreur lors de la connexion : " + e.getMessage());
            return false;
        }
    }
    
    // Vérifier si un utilisateur existe
    public boolean userExists(String email) {
        try (BufferedReader br = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 1 && parts[0].equals(email)) {
                    return true;
                }
            }
            return false;
        } catch (IOException e) {
            System.err.println("Erreur lors de la vérification : " + e.getMessage());
            return false;
        }
    }
    
    // Créer un fichier d'historique pour un utilisateur
    private void createUserHistoryFile(String email, String fullName) {
        try {
            String safeEmail = email.replaceAll("[^a-zA-Z0-9]", "_");
            String historyFile = HISTORY_DIR + File.separator + safeEmail + "_history.txt";
            
            File file = new File(historyFile);
            if (!file.exists()) {
                file.createNewFile();
                
                // Écrire l'en-tête du fichier d'historique
                try (FileWriter fw = new FileWriter(file, true);
                     BufferedWriter bw = new BufferedWriter(fw);
                     PrintWriter out = new PrintWriter(bw)) {
                    
                    out.println("==========================================");
                    out.println("HISTORIQUE DE L'UTILISATEUR : " + fullName);
                    out.println("EMAIL : " + email);
                    out.println("DATE DE CRÉATION : " + LocalDateTime.now().format(formatter));
                    out.println("==========================================");
                    out.println();
                    
                    System.out.println("Fichier d'historique créé : " + historyFile);
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la création du fichier d'historique : " + e.getMessage());
        }
    }
    
    // Ajouter une entrée dans l'historique
    public void addHistoryEntry(String email, String action, String details, String data) {
        try {
            String safeEmail = email.replaceAll("[^a-zA-Z0-9]", "_");
            String historyFile = HISTORY_DIR + File.separator + safeEmail + "_history.txt";
            
            try (FileWriter fw = new FileWriter(historyFile, true);
                 BufferedWriter bw = new BufferedWriter(fw);
                 PrintWriter out = new PrintWriter(bw)) {
                
                String timestamp = LocalDateTime.now().format(formatter);
                String entry = String.format("[%s] %s - %s", timestamp, action, details);
                
                if (data != null && !data.isEmpty()) {
                    entry += " | Données : " + data;
                }
                
                out.println(entry);
                System.out.println("Entrée ajoutée à l'historique : " + entry);
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de l'ajout à l'historique : " + e.getMessage());
        }
    }
    
    // Lire l'historique d'un utilisateur
    public List<String> getUserHistory(String email) {
        List<String> history = new ArrayList<>();
        try {
            String safeEmail = email.replaceAll("[^a-zA-Z0-9]", "_");
            String historyFile = HISTORY_DIR + File.separator + safeEmail + "_history.txt";
            
            File file = new File(historyFile);
            if (file.exists()) {
                try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        history.add(line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture de l'historique : " + e.getMessage());
        }
        return history;
    }
    
    // Obtenir le nom complet d'un utilisateur
    public String getUserFullName(String email) {
        try (BufferedReader br = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 3 && parts[0].equals(email)) {
                    return parts[2];
                }
            }
            return email; // Retourne l'email si le nom complet n'est pas trouvé
        } catch (IOException e) {
            System.err.println("Erreur lors de la récupération du nom : " + e.getMessage());
            return email;
        }
    }
    
    // Vérifier la validité de l'email
    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
    
    // Obtenir tous les utilisateurs (pour l'administration)
    public List<String[]> getAllUsers() {
        List<String[]> users = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 3) {
                    users.add(parts);
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture des utilisateurs : " + e.getMessage());
        }
        return users;
    }
    
    // Sauvegarder les données utilisateur (pour les mises à jour)
    public boolean saveUserData(String email, String newPassword, String newFullName) {
        List<String[]> users = getAllUsers();
        boolean found = false;
        
        try (PrintWriter out = new PrintWriter(new FileWriter(USERS_FILE))) {
            for (String[] user : users) {
                if (user[0].equals(email)) {
                    // Mettre à jour l'utilisateur
                    if (newPassword != null && !newPassword.isEmpty()) {
                        user[1] = newPassword;
                    }
                    if (newFullName != null && !newFullName.isEmpty()) {
                        user[2] = newFullName;
                    }
                    found = true;
                }
                out.println(user[0] + "|" + user[1] + "|" + user[2]);
            }
            
            if (found) {
                // Ajouter à l'historique
                if (newPassword != null) {
                    addHistoryEntry(email, "MOT_DE_PASSE_MODIFIE", "Mot de passe modifié", null);
                }
                if (newFullName != null) {
                    addHistoryEntry(email, "NOM_MODIFIE", "Nom modifié", "Nouveau nom: " + newFullName);
                }
            }
            
            return found;
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde : " + e.getMessage());
            return false;
        }
    }
}