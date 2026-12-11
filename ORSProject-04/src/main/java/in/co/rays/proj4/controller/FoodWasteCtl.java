package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.FoodWasteBean;
import in.co.rays.proj4.bean.PlantCareBean;
import in.co.rays.proj4.model.FoodWasteModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/FoodWasteCtl")
public class FoodWasteCtl extends BaseCtl<FoodWasteBean, FoodWasteModel> {

	@Override
	protected boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("foodName"))) {
			request.setAttribute("foodName", "foodName is required");

			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("quantiyKg"))) {
			request.setAttribute("quantiyKg", "quantiyKg is required");

			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("pickupLocation"))) {
			request.setAttribute("pickupLocation", "pickupLocation is required");

			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("expiryTime"))) {
			request.setAttribute("expiryTime", "expiryTime is required");

			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("donationStatus"))) {
			request.setAttribute("donationStatus", "donationStatus is required");

			pass = false;
		}

		return pass;

	}

	@Override
	protected FoodWasteBean populateBean(HttpServletRequest request) {

		FoodWasteBean bean = new FoodWasteBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setFoodName(DataUtility.getString(request.getParameter("foodName")));
		bean.setQuantiyKg(DataUtility.getDouble(request.getParameter("quantiyKg")));
		bean.setPickupLocation(DataUtility.getString(request.getParameter("pickupLocation")));
		bean.setExpiryTime(DataUtility.getDate(request.getParameter("expiryTime")));
		bean.setDonationStatus(DataUtility.getString(request.getParameter("donationStatus")));

		populateDTO(bean, request);

		return bean;
	}

	@Override
	public FoodWasteModel getModel() {

		FoodWasteModel model = new FoodWasteModel();
		return model;
	}

	@Override
	public String getView() {

		return ORSView.FOODWASTE_VIEW;
	}

}
