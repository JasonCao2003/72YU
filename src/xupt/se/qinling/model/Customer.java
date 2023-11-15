package xupt.se.qinling.model;

public class Customer {
	private int cus_id =0;
	private String cus_uid="";
	private String cus_pwd="";
	public Customer() {
		cus_id=0;
	}

	public Customer(int cus_id, String cus_uid, String cus_pwd) {
		this.cus_id = cus_id;
		this.cus_uid = cus_uid;
		this.cus_pwd = cus_pwd;
	}

	public int getCus_id() {
		return cus_id;
	}

	public void setCus_id(int cus_id) {
		this.cus_id = cus_id;
	}

	public String getCus_uid() {
		return cus_uid;
	}

	public void setCus_uid(String cus_uid) {
		this.cus_uid = cus_uid;
	}

	public String getCus_pwd() {
		return cus_pwd;
	}

	public void setCus_pwd(String cus_pwd) {
		this.cus_pwd = cus_pwd;
	}
}