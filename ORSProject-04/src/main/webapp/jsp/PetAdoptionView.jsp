<%@page import="in.co.rays.proj4.controller.PetAdoptionCtl"%>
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
 <jsp:useBean id="bean" class="in.co.rays.proj4.bean.PetAdoptionBean"
        scope="request"></jsp:useBean>

	<%@include file="Header.jsp"%>
	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>
     

	<div align="center">

		<h1> <%=bean != null && bean.getId() > 0 ? "Update PetAdoption" : "Add PetAdoption"%></h1>
		<h3 style="color: green"> <%=succ%></h3>
		<h3 style="color: red" ><%=error%></h3>

		<form action="<%=ORSView.PETADOPTION_CTL%>" method="post">
			<table>
				<tr>
					<th>PetName</th>
					<td><input type="text" name="petName" value="<%=DataUtility.getStringData(bean.getPetName())%>"
						placeholder="enter your petName"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("petName", request)%></td>
				</tr>
				<tr>
					<th>PetType</th>
					<td><input type="text" name="petType" value="<%=DataUtility.getStringData(bean.getPetType())%>"
						placeholder="enter your petType"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("petType", request)%></td>
				</tr>
				<tr>
					<th>Breed</th>
					<td><input type="text" name="breed" value="<%=DataUtility.getStringData(bean.getBreed())%>"
						placeholder="enter your breed"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("breed", request)%></td>
				</tr>
				<tr>
					<th>Age</th>
					<td><input type="number" name="age" value="<%=DataUtility.getStringData(bean.getAge())%>"
						placeholder="enter your age"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("age", request)%></td>
				</tr>
					<th>AdoptionStatus</th>
					<td><input type="text" name="adoptionStatus" value="<%=DataUtility.getStringData(bean.getAdoptionStatus())%>"
						placeholder="enter your adoptionStatus"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("adoptionStatus", request)%></td>
				</tr>
				<tr>
				<td><input type="hidden" name="id" value="<%=bean.getId() %>"></td>
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value=<%=PetAdoptionCtl.OP_SAVE%>></td>
				</tr>

			</table>

		</form>


	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>