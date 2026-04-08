<%@page import="com.bean.ExpenseCategory"%>
<%@page import="com.dao.ExpenseCategoryImplementation"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%@include file="header.jsp" %>
<%@include file="sidebar.html" %>


<%
ExpenseCategoryImplementation impl=new ExpenseCategoryImplementation();
ExpenseCategory bean=impl.getCatDetailsByCatidId(Integer.parseInt(request.getParameter("catId")));

%>
 <main id="main" class="main">

    <div class="pagetitle">
      <h1>Form Elements</h1>
      <nav>
        <ol class="breadcrumb">
          <li class="breadcrumb-item"><a href="home.jsp">Home</a></li>
          <li class="breadcrumb-item">Update Expense Category</li>
          <li class="breadcrumb-item active">Update</li>
        </ol>
      </nav>
    </div><!-- End Page Title -->

    <section class="section">
      <div class="row">
        <div class="col-lg-6">

          <div class="card">
            <div class="card-body">
              <h5 class="card-title">update incomes Category</h5>

              <!-- General Form Elements -->
              <form action="UpdateExpenseCategory">
                <div class="row mb-3">
                  <div class="col-sm-10">
                    <input type="text" class="form-control" placeholder="Category Name" name="cname" value="<%=bean.getExpCatName()%>">
                  </div>
                </div>
               
                
                <div class="row mb-3">
                  <div class="col-sm-10">
                    <textarea class="form-control" style="height: 100px" placeholder="Category Details" name="cdetails"><%=bean.getExpCatDetails()%></textarea>
                  </div>
                </div>
                
                <div class="row mb-3">
                  <div class="col-sm-10">
                    <input type="hidden" class="form-control" placeholder="Category Name" name="catID" value="<%=request.getParameter("catId")%>">
                  </div>
                </div>
               
                <div class="row mb-3">
                  <div class="col-sm-10">
                    <button type="submit" class="btn btn-primary">Update</button>
                  </div>
                </div>

              </form><!-- End General Form Elements -->

            </div>
          </div>

        
        </div>
      </div>
    </section>

  </main><!-- End #main -->
</body>
</html>