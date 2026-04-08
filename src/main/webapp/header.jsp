<%@page import="com.bean.Users"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<meta content="width=device-width, initial-scale=1.0" name="viewport">

<title>Personal Inventory System</title>
<meta content="" name="description">
<meta content="" name="keywords">

<!-- Favicons -->
<link href="assets/img/favicon.png" rel="icon">
<link href="assets/img/apple-touch-icon.png" rel="apple-touch-icon">

<!-- Google Fonts -->
<link href="https://fonts.gstatic.com" rel="preconnect">
<link
	href="https://fonts.googleapis.com/css?family=Open+Sans:300,300i,400,400i,600,600i,700,700i|Nunito:300,300i,400,400i,600,600i,700,700i|Poppins:300,300i,400,400i,500,500i,600,600i,700,700i"
	rel="stylesheet">

<!-- Vendor CSS Files -->
<link href="assets/vendor/bootstrap/css/bootstrap.min.css"
	rel="stylesheet">
<link href="assets/vendor/bootstrap-icons/bootstrap-icons.css"
	rel="stylesheet">
<link href="assets/vendor/boxicons/css/boxicons.min.css"
	rel="stylesheet">
<link href="assets/vendor/quill/quill.snow.css" rel="stylesheet">
<link href="assets/vendor/quill/quill.bubble.css" rel="stylesheet">
<link href="assets/vendor/remixicon/remixicon.css" rel="stylesheet">
<link href="assets/vendor/simple-datatables/style.css" rel="stylesheet">

<!-- Template Main CSS File -->
<link href="assets/css/style.css" rel="stylesheet">

<!-- =======================================================
  * Template Name: NiceAdmin - v2.2.2
  * Template URL: https://bootstrapmade.com/nice-admin-bootstrap-admin-html-template/
  * Author: BootstrapMade.com
  * License: https://bootstrapmade.com/license/
  ======================================================== -->
</head>
<body>
	<%!
   Users user=null;
   %>
	<% 
		user=(Users)session.getAttribute("usr");
	    if(user==null)
	    {
	    	response.sendRedirect("page-login.jsp?messgage='session time out'");
	    }
	   
	%>
	
	
	<!-- -header start -->
<header id="header" class="header fixed-top d-flex align-items-center">

    <div class="d-flex align-items-center justify-content-between">
      <a href="index.html" class="logo d-flex align-items-center">
        <img src="https://cdn.vectorstock.com/i/500p/68/19/patriotic-pis-logo-with-star-and-american-flag-vector-53016819.avif" alt="">
        <span class="d-none d-lg-block">Personal Inventory System</span>
      </a>
      <i class="bi bi-list toggle-sidebar-btn"></i>
    </div><!-- End Logo -->


    <nav class="header-nav ms-auto">
      <ul class="d-flex align-items-center">

      

         

        <li class="nav-item dropdown pe-3">

          <a class="nav-link nav-profile d-flex align-items-center pe-0" href="#" data-bs-toggle="dropdown">
            <img src="data:image/jpeg;base64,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" alt="Profile" class="rounded-circle">
            <span class="d-none d-md-block dropdown-toggle ps-2"><%=user.getUserName() %></span>
          </a><!-- End Profile Iamge Icon -->

         
        </li><!-- End Profile Nav -->

      </ul>
    </nav><!-- End Icons Navigation -->

  </header><!-- End Header -->
	<!-- End Header -->
</body>
</html>