/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

/**
 *
 * @author Brian
 */
public class User {
    private String role;
    private String name;
    private String username;
    private String password;

    public User(String role, String name, String username, String password) {
        this.role = role;
        this.name = name;
        this.username = username;
        this.password = password;
    }

    public String getRole() { return role; }
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
}
