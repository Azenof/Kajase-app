import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    public static void saveUsers(List<User> users) {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream("users.dat"))) {
            output.writeObject(users);
        } catch (IOException e) {
        }
    }
    
    public static void saveChores(List<Chore> chores) {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream("chores.dat"))) {
            output.writeObject(chores);
        } catch (IOException e) {
        }
    }
    
    public static void saveAssignments(List<Assignment> assignments) {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream("assignments.dat"))) {
            output.writeObject(assignments);
        } catch (IOException e) {
        }
    }
    
    public static List<User> loadUsers() {
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream("users.dat"))) {
            return (List<User>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }
    
    public static List<Chore> loadChores() {
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream("chores.dat"))) {
            return (List<Chore>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }
    
    public static List<Assignment> loadAssignments() {
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream("assignments.dat"))) {
            return (List<Assignment>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }
}