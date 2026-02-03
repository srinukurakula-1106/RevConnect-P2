package com.example.revconnect;

import com.example.revconnect.Models.Comment;
import com.example.revconnect.Models.Post;
import com.example.revconnect.Models.User;
import com.example.revconnect.Service.CommentService;
import com.example.revconnect.Service.LikeService;
import com.example.revconnect.Service.PostService;
import com.example.revconnect.Service.UserService;
import com.example.revconnect.Models.AccountType;


import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class ConsoleUI implements CommandLineRunner {

    private final UserService userService;
    private final PostService postService;
    private final LikeService likeService;
    private final CommentService commentService;

    private User loggedInUser;

    public ConsoleUI(UserService userService,
                     PostService postService,
                     LikeService likeService,
                     CommentService commentService) {

        this.userService = userService;
        this.postService = postService;
        this.likeService = likeService;
        this.commentService = commentService;
    }

    @Override
    public void run(String... args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== REVCONNECT =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("0. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> register(sc);
                case 2 -> login(sc);
                case 0 -> {
                    System.out.println("Goodbye 👋");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    // ================= REGISTER =================
    private void register(Scanner sc) {

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        System.out.println("\nSelect Account Type:");
        System.out.println("1. Personal");
        System.out.println("2. Creator");
        System.out.println("3. Business");
        System.out.print("Choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        AccountType accountType;

        switch (choice) {
            case 2:
                accountType = AccountType.CREATOR;
                break;
            case 3:
                accountType = AccountType.BUSINESS;
                break;
            default:
                accountType = AccountType.PERSONAL;
        }

        User user = new User(username, email, password, accountType);
        userService.register(user);

        System.out.println("✅ Registration successful as " + accountType);
    }


    // ================= LOGIN =================
    private void login(Scanner sc) {

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        loggedInUser = userService.login(email, password);

        if (loggedInUser == null) {
            System.out.println("❌ Invalid credentials");
            return;
        }

        System.out.println("✅ Welcome " + loggedInUser.getUsername());
        userMenu(sc);
    }

    // ================= USER MENU =================
    private void userMenu(Scanner sc) {

        while (true) {
            System.out.println("\n===== USER MENU =====");
            System.out.println("1. Create Post");
            System.out.println("2. View My Posts");
            System.out.println("3. Like Post");
            System.out.println("4. Comment on Post");
            System.out.println("5. Logout");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> createPost(sc);
                case 2 -> viewMyPosts();
                case 3 -> likePost(sc);
                case 4 -> commentPost(sc);
                case 5 -> {
                    loggedInUser = null;
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    // ================= CREATE POST =================
    private void createPost(Scanner sc) {

        System.out.print("Post content: ");
        String content = sc.nextLine();

        System.out.print("Hashtags: ");
        String hashtags = sc.nextLine();

        Post post = new Post(content, hashtags, loggedInUser);
        postService.createPost(post);

        System.out.println("✅ Post created");
    }

    // ================= VIEW POSTS =================
    private void viewMyPosts() {

        List<Post> posts = postService.getUserPosts(loggedInUser.getId());

        System.out.println("\n--- My Posts ---");

        for (Post p : posts) {
            System.out.println("Post ID: " + p.getId());
            System.out.println("Content: " + p.getContent());
            System.out.println("-------------------");
        }
    }

    // ================= LIKE =================
    private void likePost(Scanner sc) {

        System.out.print("Post ID: ");
        Long postId = sc.nextLong();
        sc.nextLine();

        likeService.likePost(loggedInUser.getId(), postId);
        System.out.println("❤️ Post liked");
    }

    // ================= COMMENT =================
    private void commentPost(Scanner sc) {

        System.out.print("Post ID: ");
        Long postId = sc.nextLong();
        sc.nextLine();

        System.out.print("Comment: ");
        String text = sc.nextLine();

        Post post = postService.getPostById(postId);

        if (post == null) {
            System.out.println("❌ Post not found");
            return;
        }

        Comment comment = new Comment(text, loggedInUser, post);
        commentService.addComment(comment);

        System.out.println("💬 Comment added successfully");
    }
}
