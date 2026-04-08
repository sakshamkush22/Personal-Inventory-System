 
<%@page import="com.dao.ExpenseImplementation"%>
<%@page import="com.bean.Users"%>
<%@page import="com.bean.Incomes"%>
<%@page import="com.bean.Expense"%>
<%@page import="java.util.ArrayList"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
 <%
    session=request.getSession(false);
    String dateFrom=null;
    String dateTo=null;
    Users bean=null;
    ArrayList<Expense> alExpense=null;
    ArrayList<Incomes>alIncome=null;
    int alsize=0;
    try{
        dateFrom=request.getParameter("from");
        dateTo=request.getParameter("to");
    }
    catch(Exception e){
        e.printStackTrace();
    }
    if(session!=null){
    	bean=(Users)session.getAttribute("usr");
        if(bean!=null){
            if(bean.getUserId()>0){
                try{
                    if((dateFrom!=null && dateFrom!="") && (dateTo!=null && dateTo!="")){
                        alExpense=new ExpenseImplementation().getallExpenses_From_To(bean.getUserId(), Date.valueOf(dateFrom), Date.valueOf(dateTo));
                        alIncome=new ExpenseImplementation().getallIncomes_From_To(bean.getUserId(), Date.valueOf(dateFrom), Date.valueOf(dateTo));
                    }
                    else if(dateFrom!=null && dateFrom!=""){
                        alExpense=new ExpenseImpl()
                        		.getallExpenses_From(getUserId() Date.valueOf(dateFrom));
                        alIncome=new IncomeImpl().getallIncomes_From(getUserId(), Date.valueOf(dateFrom));
                    }
                    else if(dateTo!=null && dateTo!=""){
                        alExpense=new ExpenseImpl().getallExpenses_To(Date.valueOf(dateTo), bean.getUser_id());
                        alIncome=new IncomeImpl().getallIncomes_To(Date.valueOf(dateTo), bean.getUser_id());
                    }
                    else{
                        alExpense=new ExpenseImpl().getallExpenses(bean.getUser_id());
                        alIncome=new IncomeImpl().getallIncomes(bean.getUser_id());
                    }
                        alsize=(alExpense.size()>alIncome.size()) ? alExpense.size() : alIncome.size();
                    }  
                catch(Exception e){
                    e.printStackTrace();
                }
            }
            else{
                response.sendRedirect("./user-login.jsp?msg=sessionexpire_1");
            }
        }
        else{
            response.sendRedirect("./user-login.jsp?msg=sessionexpire_2");
        }
    }
    else{
        response.sendRedirect("./user-login.jsp?msg=sessionexpire_3");
    }
%> 
 <!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="utf-8">
  <meta content="width=device-width, initial-scale=1.0" name="viewport">

  <title> Balance Sheet  :: PIS </title>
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
 
</head>

<body>
  <!-- ======= Header ======= -->
  <%@include file="./commonpages/header.jsp" %>
  <!-- ======= Sidebar ======= -->
  <%@include file="./commonpages/sidebar.jsp" %>
 
  <main id="main" class="main">

    <div class="pagetitle">
      <h1>Balance Sheet </h1>
      <nav>
        <ol class="breadcrumb">
          <li class="breadcrumb-item"><a href="home.jsp">Home</a></li>           
          <li class="breadcrumb-item active">Balance Sheet </li>
        </ol>
      </nav>
    </div><!-- End Page Title -->

     
    <section class="section">
      <div class="row">
        <div class="col-lg-12">

          <div class="card">
            <div class="card-body">
              <h5 class="card-title">Balance Sheet</h5>
              <form class="row g-3" action="./balance-sheet.jsp">
                  <div class="col-md-1"></div>
                <div class="col-md-4">
                  <label for="from" class="form-label">FROM</label>
                  <input type="date" name="from" class="form-control" id="from">
                </div>
                <div class="col-md-4">
                  <label for="to" class="form-label">TO</label>
                  <input type="date" name="to" class="form-control" id="to">
                </div>
                  <div class="col-md-2">
                   
                      <input type="submit" class="btn btn-primary  " style="margin-top:30px;" value="Search">
                </div>
                  
              </form>
              <br><br>
              
              
              
              <!-- Table with stripped rows -->
              <table class="table datatable">
                <thead>
                     
                  <tr>                    
                    <th> Date  </th>
                    <th> Income  </th>                     
                    <th>Amount</th>
                    <th> Date  </th>
                    <th> Expense  </th>                     
                    <th>Amount</th> 
                  </tr>
                </thead>
                <tbody>
                    <tr>
                        <td colspan="3">Income</td>
                       <td colspan="3">Expense</td>
                       
                    </tr>
                    <%
                        
                         Iterator<Income>itr2=alIncome.iterator();
                          Iterator<Expense>itr1=alExpense.iterator();
                         int sn=100;
                         for(int i=0; i<alsize; i++){    
                 %>
                
                 
                 <tr>
                      <% 
                            if(i<alIncome.size()){
                                Income incBean=alIncome.get(i);
                     %>
                     
                    
                     <td><%=incBean.getTransaction_date()%></td>
                     <td><%=incBean.getInc_ac()%></td>
                     <td><%=incBean.getAmount()%></td>
                     <% }//if
                         else{
                     %>
                     <td colspan="3"></td>
                     <% }//else
                         if(i<alExpense.size()){
                            Expense expBean=alExpense.get(i);
                     %>
                     <td><%=expBean.getTransaction_date()%></td>
                     <td><%=expBean.getExp_ac()%></td>
                     <td><%=expBean.getAmount()%></td>
                     <% }//if
                         else{
                     %>
                     <td colspan="3"></td>
                     <%
                        }//else
                     %>
                 </tr>
                 <%
                    }//for 
                 %>
                </tbody>
              </table>
              <!-- End Table with stripped rows -->
      </div>
          </div>

        </div>
                
      </div>
    </section>


  </main><!-- End #main -->
  <!-- ======= Footer ======= -->
  <%@include file="./commonpages/footer.jsp" %>
   

  <a href="#" class="back-to-top d-flex align-items-center justify-content-center"><i class="bi bi-arrow-up-short"></i></a>

  <!-- Vendor JS Files -->
  <script src="assets/vendor/apexcharts/apexcharts.min.js"></script>
  <script src="assets/vendor/bootstrap/js/bootstrap.bundle.min.js"></script>
  <script src="assets/vendor/chart.js/chart.umd.js"></script>
  <script src="assets/vendor/echarts/echarts.min.js"></script>
  <script src="assets/vendor/quill/quill.js"></script>
  <script src="assets/vendor/simple-datatables/simple-datatables.js"></script>
  <script src="assets/vendor/tinymce/tinymce.min.js"></script>
  <script src="assets/vendor/php-email-form/validate.js"></script>

  <!-- Template Main JS File -->
  <script src="assets/js/main.js"></script>

</body>

</html>