
package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import in.co.rays.proj04.bean.SubjectBean;
import in.co.rays.proj04.expection.ApplicationException;
import in.co.rays.proj04.expection.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class SubjectModel extends BaseModel<SubjectBean> {

	@Override
	public long add(SubjectBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;

		try {

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			long id = nextPK();
			bean.setId(id);

			PreparedStatement ps = conn.prepareStatement("INSERT INTO " + getTable() + " VALUES(?,?,?,?,?,?,?,?,?)");

			ps.setLong(1, id);
			ps.setString(2, bean.getName());
			ps.setLong(3, bean.getCourseId());
			ps.setString(4, bean.getCourseName());
			ps.setString(5, bean.getDescription());
			ps.setString(6, bean.getCreatedBy());
			ps.setString(7, bean.getModifiedBy());
			ps.setTimestamp(8, bean.getCreatedDatetime());
			ps.setTimestamp(9, bean.getModifiedDatetime());

			ps.executeUpdate();
			conn.commit();

			return id;

		} catch (SQLException e) {

			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);

			throw new ApplicationException("Exception in adding Subject");

		} finally {

			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public void update(SubjectBean bean) throws ApplicationException {

		Connection conn = null;

		try {

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement ps = conn.prepareStatement(
					"UPDATE " + getTable() + " SET NAME=?, COURSE_ID=?, COURSE_NAME=?, DESCRIPTION=?, "
							+ "CREATED_BY=?, MODIFIED_BY=?, CREATED_DATETIME=?, " + "MODIFIED_DATETIME=? WHERE ID=?");

			ps.setString(1, bean.getName());
			ps.setLong(2, bean.getCourseId());
			ps.setString(3, bean.getCourseName());
			ps.setString(4, bean.getDescription());
			ps.setString(5, bean.getCreatedBy());
			ps.setString(6, bean.getModifiedBy());
			ps.setTimestamp(7, bean.getCreatedDatetime());
			ps.setTimestamp(8, bean.getModifiedDatetime());
			ps.setLong(9, bean.getId());

			ps.executeUpdate();
			conn.commit();

		} catch (SQLException e) {

			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);

			throw new ApplicationException("Exception in updating Subject");

		} finally {

			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public String getTable() {
		return "st_subject";
	}

	@Override
	public SubjectBean getBean() {
		return new SubjectBean();
	}

	@Override
	public String getWhereClause(SubjectBean bean) {

		StringBuffer sql = new StringBuffer("");

		if (bean != null) {

			if (bean.getId() > 0) {
				sql.append(" AND ID = " + bean.getId());
			}

			if (bean.getName() != null && bean.getName().length() > 0) {
				sql.append(" AND NAME LIKE '" + bean.getName() + "%'");
			}

			if (bean.getCourseId() > 0) {
				sql.append(" AND COURSE_ID = " + bean.getCourseId());
			}

			if (bean.getCourseName() != null && bean.getCourseName().length() > 0) {
				sql.append(" AND COURSE_NAME LIKE '" + bean.getCourseName() + "%'");
			}

			if (bean.getDescription() != null && bean.getDescription().length() > 0) {
				sql.append(" AND DESCRIPTION LIKE '%" + bean.getDescription() + "%'");
			}
		}

		return sql.toString();
	}

	@Override
	public List<SubjectBean> search(SubjectBean bean, int pageNo, int pageSize) throws ApplicationException {

		return super.search(bean, pageNo, pageSize);
	}
}
