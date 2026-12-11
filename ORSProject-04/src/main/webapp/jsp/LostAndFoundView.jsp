<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.controller.LostAndFoundCtl"%>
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
 <jsp:useBean id="bean" class="in.co.rays.proj4.bean.LostAndFoundBean"
        scope="request"></jsp:useBean>

	<%@include file="Header.jsp"%>
	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>
     

	<div align="center">

		<h1> <%=bean != null && bean.getId() > 0 ? "Update LostAndFound" : "Add LostAndFound"%></h1>
		<h3 style="color: green"> <%=succ%></h3>
		<h3 style="color: red" ><%=error%></h3>

		<form action="<%=ORSView.LOSTANDFOUND_CTL%>" method="post">
			<table>
				<tr>
					<th>ItemName</th>
					<td><input type="text" name="itemName" value="<%=DataUtility.getStringData(bean.getItemName())%>"
						placeholder="enter your itemName"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("itemName", request)%></td>
				</tr>
				<tr>
					<th>ItemColor</th>
					<td><input type="text" name="itemColor" value="<%=DataUtility.getStringData(bean.getItemColor())%>"
						placeholder="enter your itemColor"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("itemColor", request)%></td>
				</tr>
				<tr>
					<th>LostLocation</th>
					<td><input type="text" name="lostLocation" value="<%=DataUtility.getStringData(bean.getLostLocation())%>"
						placeholder="enter your lostLocation"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lostLocation", request)%></td>
				</tr>
				<tr>
					<th>LostDate</th>
					<td><input type="date" name="lostDate" value="<%=DataUtility.getStringData(bean.getLostDate())%>"
						placeholder="enter your lostDate"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lostDate", request)%></td>
				</tr>
					<th>ContactNumber</th>
					<td><input type="text" name="contactNumber" value="<%=DataUtility.getStringData(bean.getContactNumber())%>"
						placeholder="enter your contactNumber"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("contactNumber", request)%></td>
				</tr>
				<tr>
				<td><input type="hidden" name="id" value="<%=bean.getId() %>"></td>
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value=<%=LostAndFoundCtl.OP_SAVE%>></td>
				</tr>

			</table>

		</form>


	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>