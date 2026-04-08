<%@page import="com.bean.ExpenseCategory"%>
<%@page import="com.dao.ExpenseCategoryImplementation"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.bean.IncomeCategory"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.dao.IncomeCategoryImplementation"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%@ include file="header.jsp"%>
	<%@ include file="sidebar.html"%>
	
	
	
	
	<%
	ExpenseCategoryImplementation impI=new ExpenseCategoryImplementation();
	ArrayList<ExpenseCategory> al=impI.getCatDetailsByUserId(user.getUserId());
	Iterator itr=al.iterator();
	
	%>
	<main id="main" class="main">

		<div class="pagetitle">
			<h1></h1>
			<nav>
				<ol class="breadcrumb">
					<li class="breadcrumb-item"><a href="home.jsp">Home</a></li>
					<li class="breadcrumb-item">Income category</li>
					<li class="breadcrumb-item active">View</li>
				</ol>
			</nav>
		</div>
		<!-- End Page Title -->

		<section class="section">
			<div class="row">
				<div class="col-lg-12">

					<div class="card">
						<div class="card-body">
							<h5 class="card-title">All Expense Category</h5>

							<!-- Table with stripped rows -->
							<table class="table datatable">
								<thead>
									<tr>
										<th scope="col">#</th>
										<th scope="col">Name</th>
										<th scope="col">Details</th>
										<th scope="col">Action</th>
									</tr>
								</thead>
								<tbody>
								
								<% while(itr.hasNext())
								{
									ExpenseCategory bean=(ExpenseCategory)itr.next();

								%>
									<tr>
										<th scope="row"><%=bean.getExpCatid()%></th>
										<td><%=bean.getExpCatName()%></td>
										<td><%=bean.getExpCatDetails()%></td>
										
										<td><button type="button" class="btn btn-primary"><a href="update-expense-category.jsp?catId=<%=bean.getExpCatid()%>">Update</button>
											<button type="button" class="btn btn-secondary"><a href="DeleteExpenseCategory?catId=<%=bean.getExpCatid()%>">Delete</button></td>
									</tr>
                              <%} %>
								</tbody>
							</table>
							<!-- End Table with stripped rows -->

						</div>
					</div>

				</div>
			</div>
		</section>

	</main>
	<!-- End #main -->
	<%
	 String msg=request.getParameter("messgage");
	 if(msg!=null)
	 {%>
	<script type="text/javascript">
       alert("<%= msg%>");
    </script>
	<% }%>
</body>
</html>