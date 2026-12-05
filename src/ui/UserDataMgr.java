/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import util.DataMgr;
/**
 *
 * @author Brian
 */
public class UserDataMgr extends DataMgr {
    private ArrayList<User> userList;

    public UserDataMgr() {
        super("Users");
        userList = new ArrayList<>();
    }
    public void addUser(User user) {
        userList.add(user);
        writeToJson(userList);
    }
    public ArrayList<User> getUsers() {
        ArrayList<?> rawList = readFromJson(new TypeToken<ArrayList<User>>(){});
        userList = (ArrayList<User>) rawList;
        return userList;
    }
}
