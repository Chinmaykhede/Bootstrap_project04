package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.ATMBean;
import in.co.rays.proj4.bean.LostAndFoundBean;
import in.co.rays.proj4.model.ATMModel;
import in.co.rays.proj4.model.LostAndFoundModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/LostAndFoundCtl")
public class LostAndFoundCtl extends BaseCtl<LostAndFoundBean, LostAndFoundModel> {

	@Override
	protected boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("itemName"))) {
			request.setAttribute("itemName", "itemName is required");

			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("itemColor"))) {
			request.setAttribute("itemColor", "itemColor is required");

			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("lostLocation"))) {
			request.setAttribute("lostLocation", "lostLocation is required");

			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("lostDate"))) {
			request.setAttribute("lostDate", "lostDate is required");

			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("contactNumber"))) {
			request.setAttribute("contactNumber", "contactNumber is required");

			pass = false;
		}

		return pass;
	}

	@Override
	protected LostAndFoundBean populateBean(HttpServletRequest request) {

		LostAndFoundBean bean = new LostAndFoundBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setItemName(DataUtility.getString(request.getParameter("itemName")));
		bean.setItemColor(DataUtility.getString(request.getParameter("itemColor")));
		bean.setLostLocation(DataUtility.getString(request.getParameter("lostLocation")));
		bean.setLostDate(DataUtility.getDate(request.getParameter("lostDate")));
		bean.setContactNumber(DataUtility.getString(request.getParameter("contactNumber")));

		populateDTO(bean, request);

		return bean;
	}

	@Override
	public LostAndFoundModel getModel() {

		LostAndFoundModel model = new LostAndFoundModel();

		return model;
	}

	@Override
	public String getView() {

		return ORSView.LOSTANDFOUND_VIEW;
	}
}
