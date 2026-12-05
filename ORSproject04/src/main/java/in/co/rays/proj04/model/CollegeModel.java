
package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import in.co.rays.proj04.bean.CollegeBean;
import in.co.rays.proj04.expection.ApplicationException;
import in.co.rays.proj04.expection.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class CollegeModel extends BaseModel<CollegeBean> {

	@Override
	public long add(CollegeBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;

		try {

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			long id = nextPK();
			bean.setId(id);

			PreparedStatement ps = conn.prepareStatement("INSERT INTO " + getTable() + " VALUES(?,?,?,?,?,?,?,?,?,?)");

			ps.setLong(1, id);
			ps.setString(2, bean.getName());
			ps.setString(3, bean.getAddress());
			ps.setString(4, bean.getState());
			ps.setString(5, bean.getCity());
			ps.setString(6, bean.getPhoneNo());
			ps.setString(7, bean.getCreatedBy());
			ps.setString(8, bean.getModifiedBy());
			ps.setTimestamp(9, bean.getCreatedDatetime());
			ps.setTimestamp(10, bean.getModifiedDatetime());

			ps.executeUpdate();

			conn.commit();

			return id;

		} catch (SQLException e) {

			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);

			throw new ApplicationException("Exception in adding College");

		} finally {

			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public void update(CollegeBean bean) throws ApplicationException {

		Connection conn = null;

		try {

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement ps = conn
					.prepareStatement("UPDATE " + getTable() + " SET NAME=?, ADDRESS=?, STATE=?, CITY=?, PHONE_NO=?, "
							+ "CREATED_BY=?, MODIFIED_BY=?, CREATED_DATETIME=?, " + "MODIFIED_DATETIME=? WHERE ID=?");

			ps.setString(1, bean.getName());
			ps.setString(2, bean.getAddress());
			ps.setString(3, bean.getState());
			ps.setString(4, bean.getCity());
			ps.setString(5, bean.getPhoneNo());
			ps.setString(6, bean.getCreatedBy());
			ps.setString(7, bean.getModifiedBy());
			ps.setTimestamp(8, bean.getCreatedDatetime());
			ps.setTimestamp(9, bean.getModifiedDatetime());
			ps.setLong(10, bean.getId());

			ps.executeUpdate();

			conn.commit();

		} catch (SQLException e) {

			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);

			throw new ApplicationException("Exception in updating College");

		} finally {

			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public String getTable() {

		return "st_college";
	}

	@Override
	public CollegeBean getBean() {

		return new CollegeBean();
	}

	@Override
	public String getWhereClause(CollegeBean bean) {

		StringBuffer sql = new StringBuffer("");

		if (bean != null) {

			if (bean.getId() > 0) {
				sql.append(" AND ID = " + bean.getId());
			}

			if (bean.getName() != null && bean.getName().length() > 0) {

				sql.append(" AND NAME LIKE '" + bean.getName() + "%'");
			}

			if (bean.getAddress() != null && bean.getAddress().length() > 0) {

				sql.append(" AND ADDRESS LIKE '" + bean.getAddress() + "%'");
			}

			if (bean.getState() != null && bean.getState().length() > 0) {

				sql.append(" AND STATE LIKE '" + bean.getState() + "%'");
			}

			if (bean.getCity() != null && bean.getCity().length() > 0) {

				sql.append(" AND CITY LIKE '" + bean.getCity() + "%'");
			}

			if (bean.getPhoneNo() != null && bean.getPhoneNo().length() > 0) {

				sql.append(" AND PHONE_NO LIKE '" + bean.getPhoneNo() + "%'");
			}
		}

		return sql.toString();
	}

	@Override
	public List<CollegeBean> search(CollegeBean bean, int pageNo, int pageSize) throws ApplicationException {

		return super.search(bean, pageNo, pageSize);
	}
}
