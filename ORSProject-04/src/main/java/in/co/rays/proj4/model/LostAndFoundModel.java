package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.ATMBean;
import in.co.rays.proj4.bean.LostAndFoundBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class LostAndFoundModel extends BaseModel<LostAndFoundBean> {

	@Override
	public long add(LostAndFoundBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		long pk = 0;

		LostAndFoundBean existBean = findByName(bean.getItemName());

		if (existBean != null) {

			throw new DuplicateRecordException("item name allready exist");
		}

		try {
			pk = nextPk();

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getItemName());
			pstmt.setString(3, bean.getItemColor());
			pstmt.setString(4, bean.getLostLocation());
			pstmt.setDate(5, new java.sql.Date(bean.getLostDate().getTime()));
			pstmt.setString(6, bean.getContactNumber());

			pstmt.setString(7, bean.getCreatedBy());
			pstmt.setString(8, bean.getModifiedBy());
			pstmt.setTimestamp(9, bean.getCreatedDatetime());
			pstmt.setTimestamp(10, bean.getModifiedDatetime());

			int i = pstmt.executeUpdate();
			conn.commit();

		} catch (SQLException e) {

			JDBCDataSource.trnRollBack(conn);
		} finally {

			JDBCDataSource.closeConnection(conn);
		}

		return pk;
	}

	@Override
	public void update(LostAndFoundBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;

		LostAndFoundBean existBean = findByName(bean.getItemName());

		if (existBean != null && bean.getId() != existBean.getId()) {
			throw new DuplicateRecordException("item name allready exist");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("Update " + getTable()
					+ " set item_name=? ,item_color=? ,lost_location=?, lost_date=?, contact_numbe, created_by=?, modified_by=?, modified_datetime=?, created_datetime=?  where id=?");
			pstmt.setString(1, bean.getItemName());
			pstmt.setString(2, bean.getItemColor());
			pstmt.setString(3, bean.getLostLocation());
			pstmt.setDate(4, new java.sql.Date(bean.getLostDate().getTime()));
			pstmt.setString(5, bean.getContactNumber());

			pstmt.setString(6, bean.getCreatedBy());
			pstmt.setString(7, bean.getModifiedBy());
			pstmt.setTimestamp(8, bean.getCreatedDatetime());
			pstmt.setTimestamp(9, bean.getModifiedDatetime());

			pstmt.setLong(10, bean.getId());

			int i = pstmt.executeUpdate();
			conn.commit();

		} catch (SQLException e) {
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

	}

	@Override
	public String getWhereClause(LostAndFoundBean bean) {

		StringBuffer sql = new StringBuffer("");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id = " + bean.getId());
			}
			if (bean.getItemName() != null && bean.getItemName().length() > 0) {
				sql.append(" and item_name like '" + bean.getItemName() + "%'");
			}
			if (bean.getItemColor() != null && bean.getItemColor().length() > 0) {
				sql.append(" and item_color like '" + bean.getItemColor() + "%'");
			}
			if (bean.getLostLocation() != null && bean.getLostLocation().length() > 0) {
				sql.append(" and item_location like '" + bean.getLostLocation() + "%'");
			}
			if (bean.getLostDate() != null) {
				sql.append(" and lost_date like '" + new java.sql.Date(bean.getLostDate().getTime()) + "%'");
			}
			if (bean.getContactNumber() != null && bean.getContactNumber().length() > 0) {
				sql.append(" and contact_number like '" + bean.getContactNumber() + "%'");
			}
		}
		return sql.toString();
	}

	@Override
	public String getTable() {

		return "lost_and_found";
	}

	@Override
	public LostAndFoundBean getBean() {

		return new LostAndFoundBean();
	}

	public LostAndFoundBean findByName(String item_name) {

		LostAndFoundBean bean = findByUniqueColumn("item_name", item_name);

		return bean;
	}

}
