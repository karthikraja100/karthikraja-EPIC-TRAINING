package zoho3;

import java.util.ArrayList;

class User{
int id;
String name;
int pass;
String role;
User(int id,String name,int pass,String role){
	this.id=id;
	this.name=name;
	this.pass=pass;
	this.role=role;
}
}

class Product{
int pid;
String pname;
int stock;
int rate;
Product(int pid,String pname,int stock,int rate){
	this.pid=pid;
	this.pname=pname;
	this.stock=stock;
	this.rate=rate;
}
}


//1.register and login
class Register{
	int ucount=0;
	ArrayList<User> users= new ArrayList<>();

	
	public int encrypt(String pass) {
		int epass=pass.hashCode();
		return epass;
	}
	
	public boolean validate(String pass) {
		return pass.length()>=8 && pass.matches(".*[a-z].*") && pass.matches(".*[A-Z].*") && pass.matches(".*[0-9].*") && pass.matches(".*[@#$%^&*].*");
	}
	
	public void register(String name,String pass,String role) {
		
		if(!validate(pass)) {
			System.out.println("Give a valid password to register.");
		}
		else {
			int epass=encrypt(pass);
			users.add(new User(ucount,name,epass,role));
			ucount++;
		}
		
	}
	
	public boolean login(String name,String pass) {
		return 
	}
	
}
public class Shopping {

}
