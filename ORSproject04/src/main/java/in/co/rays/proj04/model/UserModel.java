package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import in.co.rays.proj04.bean.UserBean;
import in.co.rays.proj04.expection.ApplicationException;
import in.co.rays.proj04.expection.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class UserModel  extends BaseModel<UserBean>{

	@Override
	public long add(UserBean bean) throws ApplicationException, DuplicateRecordException {
Connection conn=null;
conn=JDBCDataSource.getConnection();

try {
	

	UserBean existBean = findByLogin(bean.getLogin());

	if (existBean != null) {
		throw new DuplicateRecordException("Login id already exists");
	}
	
	conn.setAutoCommit(false);

	PreparedStatement pst= conn.prepareStatement("INSERT INTO " +getTable() + " VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)");

	pst.setInt(1, nextPK());
	pst.setString(2, bean.getFirstName());
	pst.setString(3, bean.getLastName());
	pst.setString(4, bean.getLogin());
	pst.setString(5, bean.getPassword());
	pst.setDate(6, new java.sql.Date(bean.getDob().getTime()));
	pst.setString(7, bean.getMobileNo());
	pst.setLong(8, bean.getRoleId());
	pst.setString(9,bean.getGender());
	pst.setString(10,bean.getCreatedBy());
	pst.setString(11, bean.getModifiedBy());
	pst.setTimestamp(12, bean.getCreatedDatetime());
	pst.setTimestamp(13, bean.getModifiedDatetime());
	pst.executeUpdate();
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

	@Override
	public void update(UserBean bean)
	        throws ApplicationException, DuplicateRecordException {

	    Connection conn = null;

	    try {
	        conn = JDBCDataSource.getConnection();
	        conn.setAutoCommit(false);

	        PreparedStatement pst = conn.prepareStatement(
	            "UPDATE " + getTable() +
	            " SET FIRST_NAME=?, LAST_NAME=?, LOGIN=?, PASSWORD=?, DOB=?, " +
	            "MOBILE_NO=?, ROLE_ID=?, GENDER=?, CREATED_BY=?, MODIFIED_BY=?, " +
	            "CREATED_DATETIME=?, MODIFIED_DATETIME=? WHERE ID=?"
	        );

	        pst.setString(1, bean.getFirstName());
	        pst.setString(2, bean.getLastName());
	        pst.setString(3, bean.getLogin());
	        pst.setString(4, bean.getPassword());
	        pst.setDate(5, new java.sql.Date(bean.getDob().getTime()));
	        pst.setString(6, bean.getMobileNo());
	        pst.setLong(7, bean.getRoleId());
	        pst.setString(8, bean.getGender());
	        pst.setString(9, bean.getCreatedBy());
	        pst.setString(10, bean.getModifiedBy());
	        pst.setTimestamp(11, bean.getCreatedDatetime());
	        pst.setTimestamp(12, bean.getModifiedDatetime());
	        pst.setLong(13, bean.getId());

	        pst.executeUpdate();

	        conn.commit();

	    } catch (SQLException e) {

	        e.printStackTrace();
	        JDBCDataSource.trnRollBack(conn);

	    } finally {

	        JDBCDataSource.closeConnection(conn);
	    }
	}

	@Override
	public String getTable() {
		// TODO Auto-generated method stub
		return "st_user";
	}

	@Override
	public UserBean getBean() {
		// TODO Auto-generated method stub
		return new UserBean();
	}

	@Override
	public String getWhereClause(UserBean bean) {

		StringBuffer sql = new StringBuffer("");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id = " + bean.getId());
			}
			if (bean.getFirstName() != null && bean.getFirstName().length() > 0) {
				sql.append(" and first_name like '" + bean.getFirstName() + "%'");
			}
			if (bean.getLastName() != null && bean.getLastName().length() > 0) {
				sql.append(" and last_name like '" + bean.getLastName() + "%'");
			}
			if (bean.getLogin() != null && bean.getLogin().length() > 0) {
				sql.append(" and login like '" + bean.getLogin() + "%'");
			}
			if (bean.getPassword() != null && bean.getPassword().length() > 0) {
				sql.append(" and password like '" + bean.getPassword() + "%'");
			}
			if (bean.getDob() != null && bean.getDob().getTime() > 0) {
				sql.append(" and dob like '" + new java.sql.Date(bean.getDob().getTime()) + "%'");
			}

		}

		return sql.toString();
	}

	public UserBean authenticate(String login, String password) {
		UserBean bean = findByLogin(login);

		if (bean != null && bean.getPassword().equals(password)) {
			return bean;

		} else {

			return null;
		}
	}

	public Long registerUser(UserBean bean) {

		long id = add(bean);
		System.out.println("userRegister succesfully");

		return id;

	}

	public UserBean findByLogin(String login) {
		UserBean bean = findByUniqueColumn("login", login);
		return bean;

	}


	
	@Override
	public List<UserBean> search(UserBean bean, int pageNo, int pageSize)
	        throws ApplicationException {

	    return search(bean, pageNo, pageSize);
	}
	
	
	
}
