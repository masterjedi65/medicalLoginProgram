package mmPackage;

public abstract class Users {
	protected int id;
	protected String username;
	protected String name;
	protected String password;
	protected String email;

public Users(int id, String username, String name, String email, String password){
	this.id = id;
	this.username = username;
	this.email = email;
	this.name = name;
	this.password = password;
}

public void setEmail(String email) {
	this.email = email;
}

public void setName(String name) {
	this.name = name;
}

public void setPassword(String password) {
	this.password = password;
}

public int getID() {
	return id;
}

public String getUsername() {
	return username;
}

public String getEmail() {
	return email;
}

public String getName() {
	return name;
}

public String getPassword() {
	return password;
}

@Override
public String toString() {
	return ("ID: " + id + ", Username: " + username + ", Email: " + email + ", Name: " + name);
}

}
