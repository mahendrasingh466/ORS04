
package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import in.co.rays.proj04.bean.UserBean;
import in.co.rays.proj04.model.UserModel;

public class TestUser {

    public static void main(String[] args) throws ParseException {

//         add();
         update();
        // delete();
        // search();
        // findByPK();
        // findByLogin();
//        authenticate();
    }

    private static void add() throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        UserBean bean = new UserBean();
        UserModel md = new UserModel();

        bean.setFirstName("Rahul");
        bean.setLastName("Sharma");
        bean.setLogin("rahul123");
        bean.setPassword("12345");
		bean.setDob(sdf.parse("2002-02-02"));
        bean.setMobileNo("9876543210");
        bean.setRoleId(2);
        bean.setGender("Male");

        bean.setCreatedBy("Admin");
        bean.setModifiedBy("Admin");

        bean.setCreatedDatetime(
            new Timestamp(System.currentTimeMillis()));
        bean.setModifiedDatetime(
            new Timestamp(System.currentTimeMillis()));

        long id = md.add(bean);

        System.out.println("User Added Successfully: " + id);
    }

    private static void update() {

        UserBean bean = new UserBean();
        UserModel md = new UserModel();

        bean.setId(1);

        bean.setFirstName("Rahul");
        bean.setLastName("Sharma");
        bean.setLogin("rahul123");
        bean.setPassword("12345");
        bean.setDob(new Date());
        bean.setMobileNo("9876543210");
        bean.setRoleId(2);
        bean.setGender("Male");

        bean.setCreatedBy("Admin");
        bean.setModifiedBy("Admin");

        bean.setCreatedDatetime(
            new Timestamp(System.currentTimeMillis()));
        bean.setModifiedDatetime(
            new Timestamp(System.currentTimeMillis()));

        md.update(bean);

        System.out.println("User Updated Successfully");
    }

    private static void delete() {

        UserModel md = new UserModel();

        md.delete(1);

        System.out.println("User Deleted Successfully");
    }

//    private static void search() {
//
//        UserBean bean = new UserBean();
//        UserModel md = new UserModel();
//
//        List<UserBean> list = md.search(bean);
//
//        for (UserBean user : list) {
//
//            System.out.println("ID: " + user.getId());
//            System.out.println("First Name: " + user.getFirstName());
//            System.out.println("Last Name: " + user.getLastName());
//            System.out.println("Login: " + user.getLogin());
//            System.out.println("Mobile: " + user.getMobileNo());
//            System.out.println("Role ID: " + user.getRoleId());
//
//            System.out.println("-------------------");
//        }
//    }

    private static void findByPK() {

        UserModel md = new UserModel();

        UserBean bean = md.findByPK(1);

        System.out.println("First Name: " + bean.getFirstName());
        System.out.println("Last Name: " + bean.getLastName());
        System.out.println("Login: " + bean.getLogin());
        System.out.println("Mobile: " + bean.getMobileNo());
    }

    private static void findByLogin() {

        UserModel md = new UserModel();

        UserBean bean = md.findByLogin("rahul123");

        if (bean != null) {
            System.out.println("User Found");
            System.out.println("ID: " + bean.getId());
            System.out.println("Name: " + bean.getFirstName());
            System.out.println("Login: " + bean.getLogin());
        } else {
            System.out.println("User Not Found");
        }
    }

    private static void authenticate() {

        UserModel md = new UserModel();

        UserBean bean = md.authenticate("rahul123", "12345");

        if (bean != null) {
            System.out.println("Login Successfully");
            System.out.println("Welcome: " + bean.getFirstName());
        } else {
            System.out.println("Invalid Login ID or Password");
        }
    }
}
