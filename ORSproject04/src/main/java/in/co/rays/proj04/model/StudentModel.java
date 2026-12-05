package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import in.co.rays.proj04.bean.StudentBean;
import in.co.rays.proj04.expection.ApplicationException;
import in.co.rays.proj04.expection.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class StudentModel extends BaseModel<StudentBean> {

	@Override
	public long add(StudentBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		conn = JDBCDataSource.getConnection();

		try {
			conn.setAutoCommit(false);
			PreparedStatement ps = conn.prepareStatement(
				    "INSERT INTO " + getTable() +
				    " VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)"
				);
			
			
			long id = nextPK();
			bean.setId(id);

			ps.setLong(1, id);
			ps.setString(2, bean.getFirstName());
			ps.setString(3, bean.getLastName());
			ps.setDate(4, new java.sql.Date(bean.getDob().getTime()));
			ps.setString(5, bean.getMobileNo());
			ps.setString(6, bean.getGender());
			ps.setString(7, bean.getEmail());
			ps.setLong(8, bean.getCollegeId());
			ps.setString(9, bean.getCollegeName());
			ps.setString(10, bean.getCreatedBy());
			ps.setString(11, bean.getModifiedBy());
			ps.setTimestamp(12, bean.getCreatedDatetime());
			ps.setTimestamp(13, bean.getModifiedDatetime());
			ps.executeUpdate();
			conn.commit();

		} catch (SQLException e) {
			e.printStackTrace();
			// TODO Auto-generated catch block
			JDBCDataSource.trnRollBack(conn);

		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return bean.getId();
	}

	public void update(StudentBean bean) throws ApplicationException {

		Connection conn = null;

		try {

			conn = JDBCDataSource.getConnection();

			conn.setAutoCommit(false);

			PreparedStatement ps = conn.prepareStatement("UPDATE " + getTable()
					+ " SET FIRST_NAME=?, LAST_NAME=?, DOB=?, MOBILE_NO=?, GENDER=?, EMAIL=?,COLLEGE_ID=?, COLLEGE_NAME=?, CREATED_BY=?, MODIFIED_BY=?, CREATED_DATETIME=?, MODIFIED_DATETIME=? WHERE ID=?");

			ps.setString(1, bean.getFirstName());
			ps.setString(2, bean.getLastName());
			ps.setDate(3, new java.sql.Date(bean.getDob().getTime()));
			ps.setString(4, bean.getMobileNo());
	        ps.setString(5, bean.getGender());

			ps.setString(6, bean.getEmail());
			ps.setLong(7, bean.getCollegeId());
			ps.setString(8, bean.getCollegeName());

			ps.setString(9, bean.getCreatedBy());
			ps.setString(10, bean.getModifiedBy());
			ps.setTimestamp(11, bean.getCreatedDatetime());
			ps.setTimestamp(12, bean.getModifiedDatetime());

			ps.setLong(13, bean.getId());

			ps.executeUpdate();

			conn.commit();

		} catch (SQLException e) {

			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);

			throw new ApplicationException("Exception in updating Student");

		} finally {

			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public String getTable() {
		// TODO Auto-generated method stub
		return "st_student";
	}

	@Override
	public StudentBean getBean() {
		// TODO Auto-generated method stub
		return new StudentBean();
	}

	@Override
	public String getWhereClause(StudentBean bean) {

	    StringBuffer sql = new StringBuffer("");

	    if (bean != null) {

	        if (bean.getId() > 0) {
	            sql.append(" AND ID = " + bean.getId());
	        }

	        if (bean.getFirstName() != null &&
	                bean.getFirstName().length() > 0) {
	            sql.append(" AND FIRST_NAME LIKE '" +
	                    bean.getFirstName() + "%'");
	        }

	        if (bean.getLastName() != null &&
	                bean.getLastName().length() > 0) {
	            sql.append(" AND LAST_NAME LIKE '" +
	                    bean.getLastName() + "%'");
	        }

	        if (bean.getEmail() != null &&
	                bean.getEmail().length() > 0) {
	            sql.append(" AND EMAIL LIKE '" +
	                    bean.getEmail() + "%'");
	        }

	        if (bean.getCollegeName() != null &&
	                bean.getCollegeName().length() > 0) {
	            sql.append(" AND COLLEGE_NAME LIKE '" +
	                    bean.getCollegeName() + "%'");
	        }
	    }

	    return sql.toString();
	}
	
	@Override
	public List<StudentBean> search(StudentBean bean, int pageNo, int pageSize) throws ApplicationException {
		return search(bean, pageNo, pageSize);
	}
	

}
