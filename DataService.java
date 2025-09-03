import java.util.ArrayList;
import java.util.List;

public class DataService {
    private ArrayList<User> users;
    private ArrayList<Chore> chores;
    private ArrayList<Assignment> assignments;
    
    public DataService() {
        users = (ArrayList<User>) FileHandler.loadUsers();
        chores = (ArrayList<Chore>) FileHandler.loadChores();
        assignments = (ArrayList<Assignment>) FileHandler.loadAssignments();
    }
    
    public void saveAllData() {
        FileHandler.saveUsers(users);
        FileHandler.saveChores(chores);
        FileHandler.saveAssignments(assignments);
    }
    
    public boolean addUser(User user) {
        for (User u : users) {
            if (u.getId() == user.getId()) {
                return false;
            }
        }
        users.add(user);
        return true;
    }
    
    public User login(int id, String password) {
        for (User user : users) {
            if (user.getId() == id && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }
    
    public boolean addChore(Chore chore) {
        for (Chore c : chores) {
            if (c.getId() == chore.getId()) {
                return false;
            }
        }
        chores.add(chore);
        return true;
    }
    
    public boolean addAssignment(Assignment assignment) {
        for (Assignment a : assignments) {
            if (a.getId() == assignment.getId()) {
                return false;
            }
        }
        assignments.add(assignment);
        return true;
    }
    
    public ArrayList<User> getUsers() { return users; }
    public ArrayList<Chore> getChores() { return chores; }
    public ArrayList<Assignment> getAssignments() { return assignments; }
}