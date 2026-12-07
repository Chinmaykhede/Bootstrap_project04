package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.LostAndFoundBean;
import in.co.rays.proj4.bean.PetAdoptionBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class PetAdoptionModel extends BaseModel<PetAdoptionBean> {

	@Override
	public long add(PetAdoptionBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		long pk = 0;

		PetAdoptionBean existBean = findByName(bean.getPetName());

		if (existBean != null) {

			throw new DuplicateRecordException("pet name allready exist");
		}

		try {
			pk = nextPk();

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getPetName());
			pstmt.setString(3, bean.getPetType());
			pstmt.setString(4, bean.getBreed());
			pstmt.setInt(5, bean.getAge());
			pstmt.setString(6, bean.getAdoptionStatus());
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
	public void update(PetAdoptionBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;

		PetAdoptionBean existBean = findByName(bean.getPetName());

		if (existBean != null && bean.getId() != existBean.getId()) {
			throw new DuplicateRecordException("pet name allready exist");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("Update " + getTable()
					+ " set pet_name=? ,pet_type=? ,breed=?, age=?, adoption_status=?, created_by=?, modified_by=?, modified_datetime=?, created_datetime=?  where id=?");
			pstmt.setString(1, bean.getPetName());
			pstmt.setString(2, bean.getPetType());
			pstmt.setString(3, bean.getBreed());
			pstmt.setInt(4, bean.getAge());
			pstmt.setString(5, bean.getAdoptionStatus());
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
	public String getWhereClause(PetAdoptionBean bean) {
		StringBuffer sql = new StringBuffer("");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id = " + bean.getId());
			}
			if (bean.getPetName() != null && bean.getPetName().length() > 0) {
				sql.append(" and pet_name like '" + bean.getPetName() + "%'");
			}
			if (bean.getPetType() != null && bean.getPetType().length() > 0) {
				sql.append(" and pet_type like '" + bean.getPetType() + "%'");
			}
			if (bean.getBreed() != null && bean.getBreed().length() > 0) {
				sql.append(" and breed like '" + bean.getBreed() + "%'");
			}
			if (bean.getAge() > 0) {
				sql.append(" and age " + bean.getAge());
			}
			if (bean.getAdoptionStatus() != null && bean.getAdoptionStatus().length() > 0) {
				sql.append(" and adoption_status like '" + bean.getAdoptionStatus() + "%'");
			}
		}
		return sql.toString();
	}

	@Override
	public String getTable() {

		return "st_petadoption";
	}

	@Override
	public PetAdoptionBean getBean() {

		return new PetAdoptionBean();
	}

	public PetAdoptionBean findByName(String pet_name) {

		PetAdoptionBean bean = findByUniqueColumn("pet_name", pet_name);

		return bean;
	}

}
