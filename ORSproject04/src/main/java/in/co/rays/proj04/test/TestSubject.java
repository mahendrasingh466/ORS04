
package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.util.List;

import in.co.rays.proj04.bean.SubjectBean;
import in.co.rays.proj04.model.SubjectModel;

public class TestSubject {

    public static void main(String[] args) {

         add();
//        update();
        // delete();
        // search();
        // findByPK();
    }

    // ADD SUBJECT
    private static void add() {

        SubjectBean bean = new SubjectBean();
        SubjectModel md = new SubjectModel();

        bean.setName("Java");
        bean.setCourseId(1);
        bean.setCourseName("Java Full Stack");
        bean.setDescription("Core Java Programming");

        bean.setCreatedBy("Admin");
        bean.setModifiedBy("Admin");

        bean.setCreatedDatetime(
            new Timestamp(System.currentTimeMillis()));

        bean.setModifiedDatetime(
            new Timestamp(System.currentTimeMillis()));

        long id = md.add(bean);

        System.out.println("Subject Added Successfully: " + id);
    }

    // UPDATE SUBJECT
    private static void update() {

        SubjectBean bean = new SubjectBean();
        SubjectModel md = new SubjectModel();

        bean.setId(1);

        bean.setName("Advanced Java");
        bean.setCourseId(1);
        bean.setCourseName("Java Full Stack");
        bean.setDescription("Advanced Java Programming");

        bean.setCreatedBy("Admin");
        bean.setModifiedBy("Admin");

        bean.setCreatedDatetime(
            new Timestamp(System.currentTimeMillis()));

        bean.setModifiedDatetime(
            new Timestamp(System.currentTimeMillis()));

        md.update(bean);

        System.out.println("Subject Updated Successfully");
    }

    // DELETE SUBJECT
    private static void delete() {

        SubjectModel md = new SubjectModel();

        md.delete(1);

        System.out.println("Subject Deleted Successfully");
    }

    // SEARCH SUBJECT WITH PAGINATION
    private static void search() {

        SubjectBean bean = new SubjectBean();
        SubjectModel md = new SubjectModel();

        bean.setName("Java");
        // bean.setCourseId(1);
        // bean.setCourseName("Java Full Stack");

        int pageNo = 1;
        int pageSize = 5;

        List<SubjectBean> list =
                md.search(bean, pageNo, pageSize);

        for (SubjectBean subject : list) {

            System.out.println("ID: " + subject.getId());
            System.out.println("Name: " + subject.getName());
            System.out.println("Course ID: " + subject.getCourseId());
            System.out.println("Course Name: " + subject.getCourseName());
            System.out.println("Description: " + subject.getDescription());

            System.out.println("------------------------");
        }
    }

    // FIND SUBJECT BY PRIMARY KEY
    private static void findByPK() {

        SubjectModel md = new SubjectModel();

        SubjectBean bean = md.findByPK(1);

        if (bean != null) {

            System.out.println("Subject Found");
            System.out.println("ID: " + bean.getId());
            System.out.println("Name: " + bean.getName());
            System.out.println("Course ID: " + bean.getCourseId());
            System.out.println("Course Name: " + bean.getCourseName());
            System.out.println("Description: " + bean.getDescription());

        } else {

            System.out.println("Subject Not Found");
        }
    }
}
