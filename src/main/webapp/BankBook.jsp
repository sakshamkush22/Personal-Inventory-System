<%@page import="com.bean.BankBook"%>
<%@page import="com.dao.BankBookImplementation"%>
<%@page import="com.dao.CashBookImplementation"%>
<%@page import="com.bean.ExpenseCategory"%>
<%@page import="com.dao.ExpenseCategoryImplementation"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.bean.IncomeCategory"%>
<%@page import="java.util.*"%>
<%@page import="java.sql.Date"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%@include file="header.jsp"%>
	<%@include file="sidebar.html"%>

	<%! String from;
	String to;
	
	%>

	<%
	 from=request.getParameter("from");
	 to=request.getParameter("to");
	
	%>
	<%
   BankBookImplementation bbIm=new BankBookImplementation();
   ArrayList<BankBook> al=bbIm.viewIncomesByUserId(user.getUserId()); 
   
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
							<h5 class="card-title">BANK BOOK</h5>
							<form class="row g-4" action="BankBook.jsp">

								<div class="col-md-4">
									<div class="form-floating">
										<input type="Date" class="form-control" id="floatingEmail"
											placeholder="FROM" name="from"> <label
											for="floatingEmail"> FROM</label>
									</div>
								</div>
								<div class="col-md-4">
									<div class="form-floating">
										<input type="Date" class="form-control" id="floatingPassword"
											placeholder="TO" name="to"> <label
											for="floatingPassword">TO</label>
									</div>
								</div>
								<div class="text-center col-md-1">
									<input type="submit" class="btn btn-primary" value="SEARCH">
								</div>
							</form>
							<!-- End floating Labels Form -->
							<!-- Table with stripped rows -->

							<%!
							
							ArrayList<BankBook> al=null;
							BankBook bankBook=null;
						    BankBookImplementation bbIm=null;
						    Iterator itr=null;
							
							
							%>


							<%
								if(from!=null)
								{
									if(from.isEmpty())
									{
										from=null;
									}
								}
							
							if(to!=null)
							{
								if(to.isEmpty())
								{
									to=null;
								}
							}
								
								%>
								
								

							<% 
								if(from!=null && to!=null)
								{
									bankBook=new BankBook();
								    System.out.println("hello");
									bbIm=new BankBookImplementation();
									al=bbIm.viewIncomesByUserIdBetweenDates(user.getUserId(), Date.valueOf(request.getParameter("from")), Date.valueOf(request.getParameter("to")));
									 itr=al.iterator();
								
								}
								else if(from!=null && to==null)
								{
									bankBook=new BankBook();
									bbIm=new BankBookImplementation();
									al=bbIm.viewIncomesByUserIdFromDate(user.getUserId(),Date.valueOf(request.getParameter("from")));
									 itr=al.iterator();
									
								}
								else if(to!=null && from==null)
								{
									bankBook=new BankBook();
									bbIm=new BankBookImplementation();
									al=bbIm.viewIncomesByUserIdFromDate(user.getUserId(),Date.valueOf(request.getParameter("to")));
									 itr=al.iterator();
									
								}
								else
								{
									bankBook=new BankBook();
									bbIm=new BankBookImplementation();
									al=bbIm.viewIncomesByUserId(user.getUserId());
									itr=al.iterator();
									
								}
								
								%>



							<table class="table datatable">
								<thead>
									<tr>
										<th scope="col">#</th>
										<th scope="col">Date</th>
										<th scope="col">Ammount</th>
										<th scope="col">Transecttion Type</th>
									</tr>
								</thead>
								<tbody>

									<%while(itr.hasNext()) 
									{ 
									BankBook bb=(BankBook)itr.next(); %>
									<tr>
										<td><%= bb.getBbId() %></td>
										<td scope="row"><%= bb.getTransectionDate() %></td>
										<td><%= bb.getAccount() %></td>
										<td><%=bb.getTransectionDateType() %></td>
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
</body>
</html>