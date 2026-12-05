
package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import in.co.rays.proj04.bean.StudentBean;
import in.co.rays.proj04.model.StudentModel;

public class TestStudent {

    public static void main(String[] args) throws ParseException {

         add();
//        update();
        // delete();
        // search();
        // findByPK();
    }

    // ADD STUDENT
    private static void add() throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        StudentBean bean = new StudentBean();
        StudentModel md = new StudentModel();

        bean.setFirstName("Rahul");
        bean.setLastName("Sharma");
        bean.setDob(sdf.parse("2002-02-02"));
        bean.setMobileNo("9876543210");
        bean.setEmail("rahul@gmail.com");
        bean.setGender("MALE");
        bean.setCollegeId(1);
        bean.setCollegeName("Rays Technology");

        bean.setCreatedBy("Admin");
        bean.setModifiedBy("Admin");

        bean.setCreatedDatetime(
            new Timestamp(System.currentTimeMillis()));

        bean.setModifiedDatetime(
            new Timestamp(System.currentTimeMillis()));

        long id = md.add(bean);

        System.out.println("Student Added Successfully: " + id);
    }

    // UPDATE STUDENT
    private static void update() {

        StudentBean bean = new StudentBean();
        StudentModel md = new StudentModel();

        bean.setId(1);

        bean.setFirstName("Rahul");
        bean.setLastName("Sharma");
        bean.setDob(new Date());
        bean.setMobileNo("9999999999");
        bean.setGender("MALE");
        bean.setEmail("rahul123@gmail.com");
        bean.setCollegeId(2);
        bean.setCollegeName("ABC College");

        bean.setCreatedBy("Admin");
        bean.setModifiedBy("Admin");

        bean.setCreatedDatetime(
            new Timestamp(System.currentTimeMillis()));

        bean.setModifiedDatetime(
            new Timestamp(System.currentTimeMillis()));

        md.update(bean);

        System.out.println("Student Updated Successfully");
    }

    // DELETE STUDENT
    private static void delete() {

        StudentModel md = new StudentModel();

        md.delete(1);

        System.out.println("Student Deleted Successfully");
    }

    private static void search() {

        StudentBean bean = new StudentBean();
        StudentModel md = new StudentModel();

        // Search criteria
        bean.setFirstName("Rahul");

        int pageNo = 1;
        int pageSize = 5;

        List<StudentBean> list = md.search(bean, pageNo, pageSize);

        for (StudentBean student : list) {

            System.out.println("ID: " + student.getId());
            System.out.println("First Name: " + student.getFirstName());
            System.out.println("Last Name: " + student.getLastName());
            System.out.println("DOB: " + student.getDob());
            System.out.println("Mobile: " + student.getMobileNo());
            System.out.println("Email: " + student.getEmail());
            System.out.println("College ID: " + student.getCollegeId());
            System.out.println("College Name: " + student.getCollegeName());

            System.out.println("----------------------");
        }
    }

    private static void findByPK() {

        StudentModel md = new StudentModel();

        StudentBean bean = md.findByPK(1);

        if (bean != null) {

            System.out.println("Student Found");
            System.out.println("ID: " + bean.getId());
            System.out.println("First Name: " + bean.getFirstName());
            System.out.println("Last Name: " + bean.getLastName());
            System.out.println("Email: " + bean.getEmail());
            System.out.println("Mobile: " + bean.getMobileNo());

        } else {

            System.out.println("Student Not Found");
        }
    }
}
