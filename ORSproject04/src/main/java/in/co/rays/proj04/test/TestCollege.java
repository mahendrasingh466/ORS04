
package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.util.List;

import in.co.rays.proj04.bean.CollegeBean;
import in.co.rays.proj04.model.CollegeModel;

public class TestCollege {

    public static void main(String[] args) {

         add();
//        update();
        // delete();
        // search();
        // findByPK();
    }

    // ADD COLLEGE
    private static void add() {

        CollegeBean bean = new CollegeBean();
        CollegeModel md = new CollegeModel();

        bean.setName("Rays Technology");
        bean.setAddress("Vijay Nagar");
        bean.setState("Madhya Pradesh");
        bean.setCity("Indore");
        bean.setPhoneNo("9876543210");

        bean.setCreatedBy("Admin");
        bean.setModifiedBy("Admin");

        bean.setCreatedDatetime(
            new Timestamp(System.currentTimeMillis()));

        bean.setModifiedDatetime(
            new Timestamp(System.currentTimeMillis()));

        long id = md.add(bean);

        System.out.println("College Added Successfully: " + id);
    }

    // UPDATE COLLEGE
    private static void update() {

        CollegeBean bean = new CollegeBean();
        CollegeModel md = new CollegeModel();

        bean.setId(1);

        bean.setName("ABC College");
        bean.setAddress("Bhawarkua");
        bean.setState("Madhya Pradesh");
        bean.setCity("Indore");
        bean.setPhoneNo("9999999999");

        bean.setCreatedBy("Admin");
        bean.setModifiedBy("Admin");

        bean.setCreatedDatetime(
            new Timestamp(System.currentTimeMillis()));

        bean.setModifiedDatetime(
            new Timestamp(System.currentTimeMillis()));

        md.update(bean);

        System.out.println("College Updated Successfully");
    }

    // DELETE COLLEGE
    private static void delete() {

        CollegeModel md = new CollegeModel();

        md.delete(1);

        System.out.println("College Deleted Successfully");
    }

    // SEARCH COLLEGE WITH PAGINATION
    private static void search() {

        CollegeBean bean = new CollegeBean();
        CollegeModel md = new CollegeModel();

        // Search criteria
        bean.setName("Rays");
        // bean.setCity("Indore");
        // bean.setState("Madhya Pradesh");
        // bean.setAddress("Vijay");

        int pageNo = 1;
        int pageSize = 5;

        List<CollegeBean> list =
                md.search(bean, pageNo, pageSize);

        for (CollegeBean college : list) {

            System.out.println("ID: " + college.getId());
            System.out.println("Name: " + college.getName());
            System.out.println("Address: " + college.getAddress());
            System.out.println("State: " + college.getState());
            System.out.println("City: " + college.getCity());
            System.out.println("Phone: " + college.getPhoneNo());

            System.out.println("------------------------");
        }
    }

    private static void findByPK() {

        CollegeModel md = new CollegeModel();

        CollegeBean bean = md.findByPK(1);

        if (bean != null) {

            System.out.println("College Found");
            System.out.println("ID: " + bean.getId());
            System.out.println("Name: " + bean.getName());
            System.out.println("Address: " + bean.getAddress());
            System.out.println("City: " + bean.getCity());
            System.out.println("State: " + bean.getState());
            System.out.println("Phone: " + bean.getPhoneNo());

        } else {

            System.out.println("College Not Found");
        }
    }
}
