
<%@page import="in.co.rays.proj4.bean.FoodWasteBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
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
	<%@include file="Header.jsp"%>
	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	List<FoodWasteBean> list = ServletUtility.getList(request);
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<FoodWasteBean> it = list.iterator();
	%>
	
	
	
	<div align="center">
		<h1>FoodWaste List</h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>
		<form action="<%=ORSView.FOODWASTE_LIST_CTL%>" method="post">
			<table>
                  <%-- <tr>
					<th>Name</th>
					<td><input type="text" name="name" value=""
						placeholder="search by college name"><input type="submit"
						name="operation" value="<%=LostAndFoundCtl.OP_SEARCH%>"></td>
				</tr> --%>
			</table>
			<table border="5px" width="100%">
				<tr style="background: skyblue;text-align: center">
					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">Select
						All</th>
					<th>S No.</th>
					<th>FoodName</th>
					<th>QuantityKg</th>
					<th>PickupLocation</th>
					<th>ExpiryTime</th>
					<th>DonationStatus</th>
					<th>Edit</th>
				</tr>
				<%
				while (it.hasNext()) {
					FoodWasteBean bean = it.next();
				%>
				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getFoodName()%></td>
					<td><%=bean.getQuantiyKg()%></td>
					<td><%=bean.getPickupLocation()%></td>
					<td><%=bean.getExpiryTime()%></td>
					<td><%=bean.getDonationStatus()%></td>
					<td><a href="<%=ORSView.FOODWASTE_CTL + "?id=" + bean.getId()%>">Edit</a></td>
				</tr>
				<%
				}
				%>

			</table>
		<%@include file="ListFooter.jsp"%>
		</form>
	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>