package com.Model;

public class UserBean {


		private int id;
		private String myname;
		private String myemail;
		private String mypass;
		
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getMyname() {
			return myname;
		}
		public void setMyname(String myname) {
			this.myname = myname;
		}
		public String getMyemail() {
			return myemail;
		}
		public void setMyemail(String myemail) {
			this.myemail = myemail;
		}
		public String getMypass() {
			return mypass;
		}
		public void setMypass(String mypass) {
			this.mypass = mypass;
		}
		
		
		@Override
		public String toString() {
			return "UserBean [id=" + id + ", myname=" + myname + ", myemail=" + myemail + ", mypass=" + mypass
					 + "]";
		}
		
		
	}


