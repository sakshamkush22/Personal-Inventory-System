<%@page import="org.w3c.dom.html.HTMLHtmlElement"%>
<%@page import="com.bean.Users"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="utf-8">
  <meta content="width=device-width, initial-scale=1.0" name="viewport">

  <title>Users / Profile - NiceAdmin Bootstrap Template</title>
  <meta content="" name="description">
  <meta content="" name="keywords">

  <!-- Favicons -->
  <link href="assets/img/favicon.png" rel="icon">
  <link href="assets/img/apple-touch-icon.png" rel="apple-touch-icon">

  <!-- Google Fonts -->
  <link href="https://fonts.gstatic.com" rel="preconnect">
  <link href="https://fonts.googleapis.com/css?family=Open+Sans:300,300i,400,400i,600,600i,700,700i|Nunito:300,300i,400,400i,600,600i,700,700i|Poppins:300,300i,400,400i,500,500i,600,600i,700,700i" rel="stylesheet">

  <!-- Vendor CSS Files -->
  <link href="assets/vendor/bootstrap/css/bootstrap.min.css" rel="stylesheet">
  <link href="assets/vendor/bootstrap-icons/bootstrap-icons.css" rel="stylesheet">
  <link href="assets/vendor/boxicons/css/boxicons.min.css" rel="stylesheet">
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


 <%HttpSession session1 = request.getSession(); 
 Users user=(Users)session.getAttribute("usr");
 %>
 <% if(user==null)
    {
	 String msg="session time Out";

	 response.sendRedirect("page-login.jsp?messgage="+msg);
    }else
	 {
		 

%>
  <%@include file="header.jsp" %>
  
 <!----sidebar file add----->
 <%@include file="sidebar.html" %>
 <%
 Users usr=(Users)session.getAttribute("usr"); 
 %>
   <!----Header file add----->

  <main id="main" class="main">

    <div class="pagetitle">
      <h1>Profile</h1>
      <nav>
        <ol class="breadcrumb">
          <li class="breadcrumb-item"><a href="home.jsp">Home</a></li>
          <li class="breadcrumb-item">Users</li>
          <li class="breadcrumb-item active">Profile</li>
        </ol>
      </nav>
    </div><!-- End Page Title -->

    <section class="section profile">
      <div class="row">
        <div class="col-xl-4">

          <div class="card">
            <div class="card-body profile-card pt-4 d-flex flex-column align-items-center">

              <img src="data:image/jpeg;base64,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" alt="Profile" class="rounded-circle">
              <h2><%= usr.getName() %></h2>
              <h3>Web Designer</h3>
              <div class="social-links mt-2">
                <a href="#" class="twitter"><i class="bi bi-twitter"></i></a>
                <a href="#" class="facebook"><i class="bi bi-facebook"></i></a>
                <a href="#" class="instagram"><i class="bi bi-instagram"></i></a>
                <a href="#" class="linkedin"><i class="bi bi-linkedin"></i></a>
              </div>
            </div>
          </div>

        </div>

        <div class="col-xl-8">

          <div class="card">
            <div class="card-body pt-3">
              <!-- Bordered Tabs -->
              <ul class="nav nav-tabs nav-tabs-bordered">

                <li class="nav-item">
                  <button class="nav-link active" data-bs-toggle="tab" data-bs-target="#profile-overview">Overview</button>
                </li>

                <li class="nav-item">
                  <button class="nav-link" data-bs-toggle="tab" data-bs-target="#profile-edit">Edit Profile</button>
                </li>

                <li class="nav-item">
                  <button class="nav-link" data-bs-toggle="tab" data-bs-target="#profile-settings">Settings</button>
                </li>

                <li class="nav-item">
                  <button class="nav-link" data-bs-toggle="tab" data-bs-target="#profile-change-password">Change Password</button>
                </li>

              </ul>
              <div class="tab-content pt-2">

                <div class="tab-pane fade show active profile-overview" id="profile-overview">
                  <h5 class="card-title">About</h5>
                  <p class="small fst-italic">Explane About Your Self with in 500 Charectors.</p>

                  <h5 class="card-title">Profile Details</h5>

                  <div class="row">
                    <div class="col-lg-3 col-md-4 label ">Full Name</div>
                    <div class="col-lg-9 col-md-8"><%= usr.getName() %></div>
                  </div>

                  <div class="row">
                    <div class="col-lg-3 col-md-4 label">User Name</div>
                    <div class="col-lg-9 col-md-8"><%=usr.getUserName() %></div>
                  </div>

                  <div class="row">
                    <div class="col-lg-3 col-md-4 label">Address</div>
                    <div class="col-lg-9 col-md-8"><%=usr.getAddress()%></div>
                  </div>

                  <div class="row">
                    <div class="col-lg-3 col-md-4 label">Phone</div>
                    <div class="col-lg-9 col-md-8"><%=usr.getMobile() %></div>
                  </div>

              
                  <div class="row">
                    <div class="col-lg-3 col-md-4 label">Email</div>
                    <div class="col-lg-9 col-md-8"><%=usr.getEmail()%></div>
                  </div>

                </div>

                <div class="tab-pane fade profile-edit pt-3" id="profile-edit">

                  <!-- Profile Edit Form -->
                  <form action="updateProfile">
                    <div class="row mb-3">
                      <label for="profileImage" class="col-md-4 col-lg-3 col-form-label">Profile Image</label>
                      <div class="col-md-8 col-lg-9">
                        <img src="assets/img/profile-img.jpg" alt="Profile">
                        <div class="pt-2">
                          <a href="#" class="btn btn-primary btn-sm" title="Upload new profile image"><i class="bi bi-upload"></i></a>
                          <a href="#" class="btn btn-danger btn-sm" title="Remove my profile image"><i class="bi bi-trash"></i></a>
                        </div>
                      </div>
                    </div>

                    <div class="row mb-3">
                      <label for="fullName" class="col-md-4 col-lg-3 col-form-label">Full Name</label>
                      <div class="col-md-8 col-lg-9">
                        <input name="name" type="text" class="form-control" id="fullName" value="<%= usr.getName() %>">
                      </div>
                    </div>

                    <div class="row mb-3">
                      <label for="about" class="col-md-4 col-lg-3 col-form-label">About</label>
                      <div class="col-md-8 col-lg-9">
                        <textarea name="about" class="form-control" id="about" style="height: 100px">Explane About Your Self with in 500 Charectors</textarea>
                      </div>
                    </div>

                    <div class="row mb-3">
                      <label for="Address" class="col-md-4 col-lg-3 col-form-label">Address</label>
                      <div class="col-md-8 col-lg-9">
                        <input name="addresss" type="text" class="form-control" id="Address" value="<%=usr.getAddress()%>">
                      </div>
                    </div>

                    <div class="row mb-3">
                      <label for="Phone" class="col-md-4 col-lg-3 col-form-label">Phone</label>
                      <div class="col-md-8 col-lg-9">
                        <input name="mobile" type="text" class="form-control" id="Phone" value="<%=usr.getMobile() %>">
                      </div>
                    </div>

                    <div class="row mb-3">
                      <label for="Email" class="col-md-4 col-lg-3 col-form-label">Email</label>
                      <div class="col-md-8 col-lg-9">
                        <input name="email" type="email" class="form-control" id="Email" value="<%=usr.getEmail()%>">
                      </div>
                    </div>
                    
                    
                    

                  


                  

                 


                   


                    <div class="text-center">
                      <button type="submit" class="btn btn-primary">Save Changes</button>
                    </div>
                  </form><!-- End Profile Edit Form -->

                </div>

                <div class="tab-pane fade pt-3" id="profile-settings">

                  <!-- Settings Form -->
                  <form>

                    <div class="row mb-3">
                      <label for="fullName" class="col-md-4 col-lg-3 col-form-label">Email Notifications</label>
                      <div class="col-md-8 col-lg-9">
                        <div class="form-check">
                          <input class="form-check-input" type="checkbox" id="changesMade" checked>
                          <label class="form-check-label" for="changesMade">
                            Changes made to your account
                          </label>
                        </div>
                        <div class="form-check">
                          <input class="form-check-input" type="checkbox" id="newProducts" checked>
                          <label class="form-check-label" for="newProducts">
                            Information on new products and services
                          </label>
                        </div>
                        <div class="form-check">
                          <input class="form-check-input" type="checkbox" id="proOffers">
                          <label class="form-check-label" for="proOffers">
                            Marketing and promo offers
                          </label>
                        </div>
                        <div class="form-check">
                          <input class="form-check-input" type="checkbox" id="securityNotify" checked disabled>
                          <label class="form-check-label" for="securityNotify">
                            Security alerts
                          </label>
                        </div>
                      </div>
                    </div>

                    <div class="text-center">
                      <button type="submit" class="btn btn-primary">Save Changes</button>
                    </div>
                  </form><!-- End settings Form -->

                </div>

                <div class="tab-pane fade pt-3" id="profile-change-password">
                  <!-- Change Password Form -->
                  <form action="updatePassword">

                    <div class="row mb-3">
                      <label for="currentPassword" class="col-md-4 col-lg-3 col-form-label">Current Password</label>
                      <div class="col-md-8 col-lg-9">
                        <input name="password" type="password" class="form-control" id="currentPassword">
                      </div>
                    </div>

                    <div class="row mb-3">
                      <label for="newPassword" class="col-md-4 col-lg-3 col-form-label">New Password</label>
                      <div class="col-md-8 col-lg-9">
                        <input name="newpassword" type="password" class="form-control" id="newPassword">
                      </div>
                    </div>

                    <div class="row mb-3">
                      <label for="renewPassword" class="col-md-4 col-lg-3 col-form-label">Re-enter New Password</label>
                      <div class="col-md-8 col-lg-9">
                        <input name="renewpassword" type="password" class="form-control" id="renewPassword">
                      </div>
                    </div>

                    <div class="text-center">
                      <button type="submit" class="btn btn-primary">Change Password</button>
                    </div>
                  </form><!-- End Change Password Form -->

                </div>

              </div><!-- End Bordered Tabs -->

            </div>
          </div>

        </div>
      </div>
    </section>

  </main><!-- End #main -->
  <%
	 }
  
  %>

  <!-- ======= Footer ======= -->
  <footer id="footer" class="footer">
    <div class="copyright">
      &copy; Copyright <strong><span>NiceAdmin</span></strong>. All Rights Reserved
    </div>
    <div class="credits">
      <!-- All the links in the footer should remain intact. -->
      <!-- You can delete the links only if you purchased the pro version. -->
      <!-- Licensing information: https://bootstrapmade.com/license/ -->
      <!-- Purchase the pro version with working PHP/AJAX contact form: https://bootstrapmade.com/nice-admin-bootstrap-admin-html-template/ -->
      Designed by <a href="https://bootstrapmade.com/">BootstrapMade</a>
    </div>
  </footer><!-- End Footer -->

  <a href="#" class="back-to-top d-flex align-items-center justify-content-center"><i class="bi bi-arrow-up-short"></i></a>

  <!-- Vendor JS Files -->
  <script src="assets/vendor/apexcharts/apexcharts.min.js"></script>
  <script src="assets/vendor/bootstrap/js/bootstrap.bundle.min.js"></script>
  <script src="assets/vendor/chart.js/chart.min.js"></script>
  <script src="assets/vendor/echarts/echarts.min.js"></script>
  <script src="assets/vendor/quill/quill.min.js"></script>
  <script src="assets/vendor/simple-datatables/simple-datatables.js"></script>
  <script src="assets/vendor/tinymce/tinymce.min.js"></script>
  <script src="assets/vendor/php-email-form/validate.js"></script>

  <!-- Template Main JS File -->
  <script src="assets/js/main.js"></script>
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