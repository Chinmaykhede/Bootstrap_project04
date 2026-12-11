
<%@page import="in.co.rays.proj4.controller.PlantCareCtl"%>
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
 <jsp:useBean id="bean" class="in.co.rays.proj4.bean.PlantCareBean"
        scope="request"></jsp:useBean>

	<%@include file="Header.jsp"%>
	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>
     

	<div align="center">

		<h1> <%=bean != null && bean.getId() > 0 ? "Update PlantCare" : "Add PlantCare"%></h1>
		<h3 style="color: green"> <%=succ%></h3>
		<h3 style="color: red" ><%=error%></h3>

		<form action="<%=ORSView.PLANTCARE_CTL%>" method="post">
			<table>
				<tr>
					<th>PlantName</th>
					<td><input type="text" name="plantName" value="<%=DataUtility.getStringData(bean.getPlantName())%>"
						placeholder="enter your plantName"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("plantName", request)%></td>
				</tr>
				<tr>
					<th>PlantType</th>
					<td><input type="text" name="plantType" value="<%=DataUtility.getStringData(bean.getPlantType())%>"
						placeholder="enter your plantType"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("plantType", request)%></td>
				</tr>
				<tr>
					<th>WateringInterval</th>
					<td><input type="number" name="wateringInterval" value="<%=DataUtility.getStringData(bean.getWateringInterval())%>"
						placeholder="enter your wateringInterval"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("wateringInterval", request)%></td>
				</tr>
				<tr>
					<th>SunlightRequirement</th>
					<td><input type="text" name="sunlightRequirement" value="<%=DataUtility.getStringData(bean.getSunlightRequirement())%>"
						placeholder="enter your sunlightRequirement"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("sunlightRequirement", request)%></td>
				</tr>
					<th>PurchaseDate</th>
					<td><input type="date" name="purchaseDate" value="<%=DataUtility.getStringData(bean.getPurchaseDate())%>"
						placeholder="enter your purchaseDate"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("purchaseDate", request)%></td>
				</tr>
				<tr>
				<td><input type="hidden" name="id" value="<%=bean.getId() %>"></td>
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value=<%=PlantCareCtl.OP_SAVE%>></td>
				</tr>

			</table>

		</form>


	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>