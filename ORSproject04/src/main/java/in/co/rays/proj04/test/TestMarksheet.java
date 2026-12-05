
package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.util.List;

import in.co.rays.proj04.bean.MarksheetBean;
import in.co.rays.proj04.model.MarksheetModel;

public class TestMarksheet {

    public static void main(String[] args) {

         add();
//        update();
        // delete();
        // search();
        // findByPK();
    }

    // ADD MARKSHEET
    private static void add() {

        MarksheetBean bean = new MarksheetBean();
        MarksheetModel md = new MarksheetModel();

        bean.setRollNo("R101");
        bean.setStudentId(1);
        bean.setName("Rahul Sharma");

        bean.setPhysics(85);
        bean.setChemistry(80);
        bean.setMaths(90);

        bean.setCreatedBy("Admin");
        bean.setModifiedBy("Admin");

        bean.setCreatedDatetime(
            new Timestamp(System.currentTimeMillis()));

        bean.setModifiedDatetime(
            new Timestamp(System.currentTimeMillis()));

        long id = md.add(bean);

        System.out.println("Marksheet Added Successfully: " + id);
    }

    // UPDATE MARKSHEET
    private static void update() {

        MarksheetBean bean = new MarksheetBean();
        MarksheetModel md = new MarksheetModel();

        bean.setId(1);

        bean.setRollNo("R101");
        bean.setStudentId(1);
        bean.setName("Rahul Sharma");

        bean.setPhysics(90);
        bean.setChemistry(85);
        bean.setMaths(95);

        bean.setCreatedBy("Admin");
        bean.setModifiedBy("Admin");

        bean.setCreatedDatetime(
            new Timestamp(System.currentTimeMillis()));

        bean.setModifiedDatetime(
            new Timestamp(System.currentTimeMillis()));

        md.update(bean);

        System.out.println("Marksheet Updated Successfully");
    }

    // DELETE MARKSHEET
    private static void delete() {

        MarksheetModel md = new MarksheetModel();

        md.delete(1);

        System.out.println("Marksheet Deleted Successfully");
    }

    // SEARCH MARKSHEET WITH PAGINATION
    private static void search() {

        MarksheetBean bean = new MarksheetBean();
        MarksheetModel md = new MarksheetModel();

        bean.setRollNo("R101");
        // bean.setStudentId(1);
        // bean.setName("Rahul");

        int pageNo = 1;
        int pageSize = 5;

        List<MarksheetBean> list =
                md.search(bean, pageNo, pageSize);

        for (MarksheetBean marksheet : list) {

            System.out.println("ID: " + marksheet.getId());
            System.out.println("Roll No: " + marksheet.getRollNo());
            System.out.println("Student ID: " + marksheet.getStudentId());
            System.out.println("Name: " + marksheet.getName());
            System.out.println("Physics: " + marksheet.getPhysics());
            System.out.println("Chemistry: " + marksheet.getChemistry());
            System.out.println("Maths: " + marksheet.getMaths());

            System.out.println("------------------------");
        }
    }

    private static void findByPK() {

        MarksheetModel md = new MarksheetModel();

        MarksheetBean bean = md.findByPK(1);

        if (bean != null) {

            System.out.println("Marksheet Found");
            System.out.println("ID: " + bean.getId());
            System.out.println("Roll No: " + bean.getRollNo());
            System.out.println("Student ID: " + bean.getStudentId());
            System.out.println("Name: " + bean.getName());
            System.out.println("Physics: " + bean.getPhysics());
            System.out.println("Chemistry: " + bean.getChemistry());
            System.out.println("Maths: " + bean.getMaths());

        } else {

            System.out.println("Marksheet Not Found");
        }
    }
}
