package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.PetAdoptionBean;
import in.co.rays.proj4.bean.PlantCareBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class PlantCareModel extends BaseModel<PlantCareBean> {

	@Override
	public long add(PlantCareBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		long pk = 0;

		PlantCareBean existBean = findByName(bean.getPlantName());

		if (existBean != null) {

			throw new DuplicateRecordException("plant name allready exist");
		}

		try {
			pk = nextPk();

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getPlantName());
			pstmt.setString(3, bean.getPlantType());
			pstmt.setInt(4, bean.getWateringInterval());
			pstmt.setString(5, bean.getSunlightRequirement());
			pstmt.setDate(6, new java.sql.Date(bean.getPurchaseDate().getTime()));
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
	public void update(PlantCareBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;

		PlantCareBean existBean = findByName(bean.getPlantName());

		if (existBean != null && bean.getId() != existBean.getId()) {
			throw new DuplicateRecordException("plant name allready exist");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("Update " + getTable()
					+ " set plant_name=? ,plant_type=? ,watering_interval=?, sunlight_requirement=?, purchase_date=?, created_by=?, modified_by=?, modified_datetime=?, created_datetime=?  where id=?");
			pstmt.setString(1, bean.getPlantName());
			pstmt.setString(2, bean.getPlantType());
			pstmt.setInt(3, bean.getWateringInterval());
			pstmt.setString(4, bean.getSunlightRequirement());
			pstmt.setDate(5, new java.sql.Date(bean.getPurchaseDate().getTime()));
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
	public String getWhereClause(PlantCareBean bean) {
		StringBuffer sql = new StringBuffer("");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id = " + bean.getId());
			}
			if (bean.getPlantName() != null && bean.getPlantName().length() > 0) {
				sql.append(" and plant_name like '" + bean.getPlantName() + "%'");
			}
			if (bean.getPlantType() != null && bean.getPlantType().length() > 0) {
				sql.append(" and plant_type like '" + bean.getPlantType() + "%'");
			}
			if (bean.getWateringInterval() > 0) {
				sql.append(" and watering_interval = " + bean.getWateringInterval());
			}

			if (bean.getSunlightRequirement() != null && bean.getSunlightRequirement().length() > 0) {
				sql.append(" and sunlight_requirement like '" + bean.getSunlightRequirement() + "%'");
			}
			if (bean.getPurchaseDate() != null) {
				sql.append(" and purchase_date = " + bean.getPurchaseDate());
			}
		}
		return sql.toString();
	}

	@Override
	public String getTable() {

		return "st_plantcare";
	}

	@Override
	public PlantCareBean getBean() {

		return new PlantCareBean();
	}

	public PlantCareBean findByName(String plant_name) {

		PlantCareBean bean = findByUniqueColumn("plant_name", plant_name);

		return bean;
	}

}
