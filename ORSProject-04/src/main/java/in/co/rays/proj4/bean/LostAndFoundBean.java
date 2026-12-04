package in.co.rays.proj4.bean;

import java.sql.ResultSet;
import java.util.Date;

public class LostAndFoundBean extends BaseBean {

	private String itemName;
	private String itemColor;
	private String lostLocation;
	private Date lostDate;
	private String contactNumber;

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public String getItemColor() {
		return itemColor;
	}

	public void setItemColor(String itemColor) {
		this.itemColor = itemColor;
	}

	public String getLostLocation() {
		return lostLocation;
	}

	public void setLostLocation(String lostLocation) {
		this.lostLocation = lostLocation;
	}

	public Date getLostDate() {
		return lostDate;
	}

	public void setLostDate(Date lostDate) {
		this.lostDate = lostDate;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	@Override
	public String getValue() {

		return null;
	}

	@Override
	public void setResultSet(ResultSet rs) {

		try {

			setItemName(rs.getString("ITEM_NAME"));
			setItemColor(rs.getString("ITEM_COLOR"));
			setLostLocation(rs.getString("LOST_LOCATION"));
			setLostDate(rs.getDate("LOST_DATE"));
			setContactNumber(rs.getString("CONTACT_NUMBER"));

		} catch (Exception e) {
			e.printStackTrace();
		}
		super.setResultSet(rs);
	}

}
