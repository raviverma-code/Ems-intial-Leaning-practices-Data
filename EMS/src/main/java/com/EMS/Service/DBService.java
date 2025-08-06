package com.EMS.Service;

import java.sql.ResultSet;

public interface DBService {
 public void ConnectDB();
 public boolean LoginVerify(String email, String password);
 public ResultSet Getdatabyemail(String email);
 public void createRegistration(String name, String course, String email_id, String mobile, int user_id);
 public ResultSet GetRegistrationByUser(int userid);
 public void deleteRegistration(String email);
 public ResultSet GetRegistrationById(int id);
 public void updateRegisterData(int id, String name, String course, String email, String mobile);
}
