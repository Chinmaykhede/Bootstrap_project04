
package in.co.rays.proj4.controller;

import org.apache.log4j.Logger;

import in.co.rays.proj4.bean.ATMBean;
import in.co.rays.proj4.model.ATMModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

/**
 * ATMCtl handles HTTP requests related to ATM information.
 *
 * @author Chinmay Khede
 */

@WebServlet("/ctl/ATMCtl")
public class ATMCtl extends BaseCtl<ATMBean, ATMModel> {

    private static Logger log = Logger.getLogger(ATMCtl.class);

    /**
     * Validates ATM form data.
     */

    @Override
    protected boolean validate(HttpServletRequest request) {

        log.info("========== ATM VALIDATION STARTED ==========");

        boolean pass = true;

        String location = request.getParameter("location");

        String bankName = request.getParameter("bank_name");

        String cashAvailable = request.getParameter("cash_available");

        String status = request.getParameter("atmStatus");

        log.info("Location       : [" + location + "]");
        log.info("Bank Name      : [" + bankName + "]");
        log.info("Cash Available : [" + cashAvailable + "]");
        log.info("ATM Status     : [" + status + "]");

        // Location Validation

        if (DataValidator.isNull(location)) {

            request.setAttribute("location", "location is required");

            log.error("Location validation failed");

            pass = false;
        }

        // Bank Name Validation

        if (DataValidator.isNull(bankName)) {

            request.setAttribute("bankName", "bank name is required");

            log.error("Bank Name validation failed");

            pass = false;
        }

        // Cash Available Validation

        if (DataValidator.isNull(cashAvailable)) {

            request.setAttribute("cashAvailable", "cash is required");

            log.error("Cash Available validation failed");

            pass = false;

        } else if (!DataValidator.isDouble(cashAvailable)) {

            request.setAttribute("cashAvailable", "please enter valid cash amount");

            log.error("Invalid Cash Available");

            pass = false;
        }

        // ATM Status Validation

        if (DataValidator.isNull(status)) {

            request.setAttribute("status", "status is required");

            log.error("Status validation failed");

            pass = false;
        }

        log.info("Final validation result: " + pass);

        log.info("========== ATM VALIDATION COMPLETED ==========");

        return pass;
    }

    /**
     * Populates ATMBean from request parameters.
     */

    @Override
    protected ATMBean populateBean(HttpServletRequest request) {

        log.debug("ATMCtl populateBean method started");

        ATMBean bean = new ATMBean();

        bean.setId(
            DataUtility.getLong(request.getParameter("id"))
        );

        bean.setLocation(
            DataUtility.getString(request.getParameter("location"))
        );

        bean.setBankName(
            DataUtility.getString(request.getParameter("bank_name"))
        );

        bean.setCashAvailable(
            DataUtility.getDouble(request.getParameter("cash_available"))
        );

        bean.setStatus(
            DataUtility.getString(request.getParameter("atmStatus"))
        );

        populateDTO(bean, request);

        log.info("ATMBean populated successfully");

        log.debug("ATMCtl populateBean method completed");

        return bean;
    }

    /**
     * Returns ATMModel object.
     */

    @Override
    public ATMModel getModel() {

        log.debug("ATMCtl getModel method started");

        ATMModel model = new ATMModel();

        log.info("ATMModel object created successfully");

        log.debug("ATMCtl getModel method completed");

        return model;
    }

    /**
     * Returns ATM JSP view.
     */

    @Override
    public String getView() {

        log.debug("ATMCtl getView method started");

        log.info("ATM view returned successfully");

        log.debug("ATMCtl getView method completed");

        return ORSView.ATM_VIEW;
    }
}
