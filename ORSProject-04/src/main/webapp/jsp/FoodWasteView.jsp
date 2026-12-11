
<%@page import="in.co.rays.proj4.controller.FoodWasteCtl"%>
<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.controller.ORSView"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
 <jsp:useBean id="bean" class="in.co.rays.proj4.bean.FoodWasteBean"
        scope="request"></jsp:useBean>

	<%@include file="Header.jsp"%>
	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>
     

	<div align="center">

		<h1> <%=bean != null && bean.getId() > 0 ? "Update FoodWaste" : "Add FoodWaste"%></h1>
		<h3 style="color: green"> <%=succ%></h3>
		<h3 style="color: red" ><%=error%></h3>

		<form action="<%=ORSView.FOODWASTE_CTL%>" method="post">
			<table>
				<tr>
					<th>FoodWaste</th>
					<td><input type="text" name="foodName" value="<%=DataUtility.getStringData(bean.getFoodName())%>"
						placeholder="enter your foodName"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("foodName", request)%></td>
				</tr>
				<tr>
					<th>QuantityKg</th>
					<td><input type="number" name="quantiyKg" value="<%=DataUtility.getStringData(bean.getQuantiyKg())%>"
						placeholder="enter your quantiyKg"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("quantiyKg", request)%></td>
				</tr>
				<tr>
					<th>PickupLocation</th>
					<td><input type="text" name="pickupLocation" value="<%=DataUtility.getStringData(bean.getPickupLocation())%>"
						placeholder="enter your pickupLocation"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("pickupLocation", request)%></td>
				</tr>
				<tr>
					<th>ExpiryTime</th>
					<td><input type="date" name="expiryTime" value="<%=DataUtility.getStringData(bean.getExpiryTime())%>"
						placeholder="enter your expiryTime"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("expiryTime", request)%></td>
				</tr>
					<th>DonationStatus</th>
					<td><input type="text" name="donationStatus" value="<%=DataUtility.getStringData(bean.getDonationStatus())%>"
						placeholder="enter your donationStatus"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("donationStatus", request)%></td>
				</tr>
				<tr>
				<td><input type="hidden" name="id" value="<%=bean.getId() %>"></td>
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value=<%=FoodWasteCtl.OP_SAVE%>></td>
				</tr>

			</table>

		</form>


	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>