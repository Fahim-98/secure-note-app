package student.ui;

import student.model.Note;
import student.model.User;
import student.repository.NoteRepository;
import student.service.AuthService;

import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final AuthService service = new AuthService();
    private User loggedInUser;

    public void start(){
        boolean running = true;


        while(running) {
            System.out.println("----Secure Note----");
            System.out.println("1. Login");
            System.out.println("2. Register User");
            System.out.println("3. Exit");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1"  -> login();
                case "2" -> register();
                case "3" -> running = false;
                default -> System.out.println("Invalid choice");
            }

        }

    }

    public void loggedInMenu () {
        boolean running = true;

        while(running) {
            System.out.println("----Secure Note----");
            System.out.println("1. Create Note");
            System.out.println("2. View Note");
            System.out.println("3. Logout User");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> createNote();
                case "2" -> viewNotes();
                case "3" -> running = false;
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void register(){
        System.out.println("Enter your username:");
        String username = scanner.nextLine();

        System.out.println("Enter your password:");
        String password = scanner.nextLine();

        boolean success = service.register(username,password);
        if(success){
            System.out.println("User registered successfully");
        } else {
            System.out.println("Could not register user");
        }

    }

    private void login(){
        System.out.println("Enter your username:");
        String username = scanner.nextLine().trim();

        System.out.println("Enter your password:");
        String password = scanner.nextLine().trim();

        User user = service.login(username,password);

        if(user != null){
            this.loggedInUser = user;
            System.out.println(user.getUsername() + "Successfully logged in");
            loggedInMenu();
        } else  {
            System.out.println("Username or Password is incorrect");
        }
    }

    private void createNote(){
        System.out.println("Enter note content:");
        String content = scanner.nextLine();

        NoteRepository noteRepository = new NoteRepository();
        boolean success = noteRepository.addNote(loggedInUser.getUsername(), content);

        if(success){
            System.out.println("Note Saved!");
        } else  {
            System.out.println("Failed to save note");
        }

    }

    private void viewNotes(){
        NoteRepository repo = new NoteRepository();
        List<Note> notes = repo.getNotesByUser(loggedInUser.getUsername());

        if(notes.isEmpty()){
            System.out.println("No notes found");
            return;
        }

        for(Note note : notes){
            System.out.println(note.getId() + ": " + note.getContent());
        }
    }



}
