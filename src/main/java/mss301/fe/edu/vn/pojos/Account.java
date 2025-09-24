package mss301.fe.edu.vn.pojos;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "accounts")
public class Account implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "account_id")
    private int accountID;

    @Column(name = "acount_name")
    private String accountName;

    @Column(name = "email")
    private String email;

    public Account() {
    }

    @Column(name = "password")
    private String password;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;

    // Add role to constructor
    public Account(int accountID, String accountName, String email, String password, Role role) {
        this.accountID = accountID;
        this.accountName = accountName;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Add getter and setter for role
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public int getAccountID() {
        return accountID;
    }

    public void setAccountID(int accountID) {
        this.accountID = accountID;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
