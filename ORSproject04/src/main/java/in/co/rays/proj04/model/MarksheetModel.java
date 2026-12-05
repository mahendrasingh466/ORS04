
package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import in.co.rays.proj04.bean.MarksheetBean;
import in.co.rays.proj04.expection.ApplicationException;
import in.co.rays.proj04.expection.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class MarksheetModel extends BaseModel<MarksheetBean> {

	@Override
	public long add(MarksheetBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;

		try {

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			long id = nextPK();
			bean.setId(id);

			PreparedStatement ps = conn
					.prepareStatement("INSERT INTO " + getTable() + " VALUES(?,?,?,?,?,?,?,?,?,?,?)");

			ps.setLong(1, id);
			ps.setString(2, bean.getRollNo());
			ps.setLong(3, bean.getStudentId());
			ps.setString(4, bean.getName());
			ps.setInt(5, bean.getPhysics());
			ps.setInt(6, bean.getChemistry());
			ps.setInt(7, bean.getMaths());
			ps.setString(8, bean.getCreatedBy());
			ps.setString(9, bean.getModifiedBy());
			ps.setTimestamp(10, bean.getCreatedDatetime());
			ps.setTimestamp(11, bean.getModifiedDatetime());

			ps.executeUpdate();

			conn.commit();

			return id;

		} catch (SQLException e) {

			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);

			throw new ApplicationException("Exception in adding Marksheet");

		} finally {

			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public void update(MarksheetBean bean) throws ApplicationException {

		Connection conn = null;

		try {

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement ps = conn
					.prepareStatement("UPDATE " + getTable() + " SET ROLL_NO=?, STUDENT_ID=?, NAME=?, PHYSICS=?, "
							+ "CHEMISTRY=?, MATHS=?, CREATED_BY=?, MODIFIED_BY=?, "
							+ "CREATED_DATETIME=?, MODIFIED_DATETIME=? WHERE ID=?");

			ps.setString(1, bean.getRollNo());
			ps.setLong(2, bean.getStudentId());
			ps.setString(3, bean.getName());
			ps.setInt(4, bean.getPhysics());
			ps.setInt(5, bean.getChemistry());
			ps.setInt(6, bean.getMaths());
			ps.setString(7, bean.getCreatedBy());
			ps.setString(8, bean.getModifiedBy());
			ps.setTimestamp(9, bean.getCreatedDatetime());
			ps.setTimestamp(10, bean.getModifiedDatetime());
			ps.setLong(11, bean.getId());

			ps.executeUpdate();

			conn.commit();

		} catch (SQLException e) {

			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);

			throw new ApplicationException("Exception in updating Marksheet");

		} finally {

			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public String getTable() {

		return "st_marksheet";
	}

	@Override
	public MarksheetBean getBean() {

		return new MarksheetBean();
	}

	@Override
	public String getWhereClause(MarksheetBean bean) {

		StringBuffer sql = new StringBuffer("");

		if (bean != null) {

			if (bean.getId() > 0) {
				sql.append(" AND ID = " + bean.getId());
			}

			if (bean.getRollNo() != null && bean.getRollNo().length() > 0) {

				sql.append(" AND ROLL_NO LIKE '" + bean.getRollNo() + "%'");
			}

			if (bean.getStudentId() > 0) {
				sql.append(" AND STUDENT_ID = " + bean.getStudentId());
			}

			if (bean.getName() != null && bean.getName().length() > 0) {

				sql.append(" AND NAME LIKE '" + bean.getName() + "%'");
			}
		}

		return sql.toString();
	}

	@Override
	public List<MarksheetBean> search(MarksheetBean bean, int pageNo, int pageSize) throws ApplicationException {

		return super.search(bean, pageNo, pageSize);
	}
}
