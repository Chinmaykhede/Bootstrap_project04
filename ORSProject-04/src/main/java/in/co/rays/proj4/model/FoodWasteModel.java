package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.FoodWasteBean;
import in.co.rays.proj4.bean.PlantCareBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class FoodWasteModel extends BaseModel<FoodWasteBean> {

	@Override
	public long add(FoodWasteBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		long pk = 0;

		FoodWasteBean existBean = findByName(bean.getFoodName());

		if (existBean != null) {

			throw new DuplicateRecordException("food name allready exist");
		}

		try {
			pk = nextPk();

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getFoodName());
			pstmt.setDouble(3, bean.getQuantiyKg());
			pstmt.setString(4, bean.getPickupLocation());
			pstmt.setDate(5, new java.sql.Date(bean.getExpiryTime().getTime()));
			pstmt.setString(6, bean.getDonationStatus());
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
	public void update(FoodWasteBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;

		FoodWasteBean existBean = findByName(bean.getFoodName());

		if (existBean != null && bean.getId() != existBean.getId()) {
			throw new DuplicateRecordException("food name allready exist");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("Update " + getTable()
					+ " set food_name=? ,quantity_kg=? ,pickup_location=?, expiry_time=?, donation_status=?, created_by=?, modified_by=?, modified_datetime=?, created_datetime=?  where id=?");
			pstmt.setString(1, bean.getFoodName());
			pstmt.setDouble(2, bean.getQuantiyKg());
			pstmt.setString(3, bean.getPickupLocation());
			pstmt.setDate(4, new java.sql.Date(bean.getExpiryTime().getTime()));
			pstmt.setString(5, bean.getDonationStatus());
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
	public String getWhereClause(FoodWasteBean bean) {

		StringBuffer sql = new StringBuffer("");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id = " + bean.getId());
			}
			if (bean.getFoodName() != null && bean.getFoodName().length() > 0) {
				sql.append(" and food_name like '" + bean.getFoodName() + "%'");
			}
			if (bean.getQuantiyKg() > 0) {
				sql.append(" and quantity_kg = " + bean.getQuantiyKg());
			}
			if (bean.getPickupLocation() != null && bean.getPickupLocation().length() > 0) {
				sql.append(" and pickup_location like '" + bean.getPickupLocation() + "%'");
			}
			if (bean.getExpiryTime() != null) {
				sql.append(" and expiry_time " + bean.getExpiryTime());
			}
			if (bean.getDonationStatus() != null && bean.getDonationStatus().length() > 0) {
				sql.append(" and donation_status like '" + bean.getDonationStatus() + "%'");
			}
		}
		return sql.toString();
	}

	@Override
	public String getTable() {

		return "st_foodwaste";
	}

	@Override
	public FoodWasteBean getBean() {

		return new FoodWasteBean();
	}

	public FoodWasteBean findByName(String food_name) {

		FoodWasteBean bean = findByUniqueColumn("food_name", food_name);

		return bean;
	}

}
