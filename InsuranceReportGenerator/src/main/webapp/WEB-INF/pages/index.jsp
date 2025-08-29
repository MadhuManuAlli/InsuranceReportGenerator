<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insurance Applications</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
<style>
    body {
        background: #f4f6f9; /* soft background */
    }
    .report-card {
        max-width:100%;
        margin: 20px auto;
        background: #fff;
        border-radius: 15px;
        box-shadow: 0 4px 12px rgba(0,0,0,0.1);
        padding: 20px;
    }
    .report-title {
        font-weight: bold;
        color: #0d6efd;
    }
    table th {
        background-color: #e9ecef;
        font-weight: 600;
        text-align: center;
    }
    table td {
        vertical-align: middle;
        text-align: center;
    }
</style>
</head>
<body>
<div class="container mt-4">

    <!-- Search Form Card -->
    <div class="report-card">
    
        <h4 class="mb-4 text-center report-title">Search Filters</h4>

        <form:form method="post" modelAttribute="search" action="/search">

            <!-- Row 1 -->
            <div class="row g-3">
                <div class="col-md-4">
                    <label class="form-label fw-semibold">Plan Name</label>
                    <form:select path="planName" cssClass="form-select">
                        <form:option value="">Select</form:option>
                        <form:options items="${planNames}" />
                    </form:select>
                </div>

                <div class="col-md-4">
                    <label class="form-label fw-semibold">Plan Status</label>
                    <form:select path="planStatus" cssClass="form-select">
                        <form:option value="">Select</form:option>
                        <form:options items="${planstatus}" />
                    </form:select>
                </div>

                <div class="col-md-4">
                    <label class="form-label fw-semibold">Gender</label>
                    <form:select path="Gender" cssClass="form-select">
                        <form:option value="">Select</form:option>
                        <form:option value="Male">Male</form:option>
                        <form:option value="Fe-Male">Fe-Male</form:option>
                    </form:select>
                </div>
            </div>

            <!-- Row 2 -->
            <div class="row g-3 mt-3">
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Start Date</label>
                    <form:input path="StartDate" type="date" cssClass="form-control" />
                </div>

                <div class="col-md-6">
                    <label class="form-label fw-semibold">End Date</label>
                    <form:input path="EndDate" type="date" cssClass="form-control" />
                </div>
            </div>

            <!-- Buttons -->
            <div class="row mt-4 g-2">
                <div class="col-md-6 d-grid">
                    <form:button class="btn btn-primary">Search</form:button>
                </div>
                <div class="col-md-6 d-grid">
                    <a href="/home" class="btn btn-outline-secondary w-100"class="btn btn-outline-secondary" type="reset">Reset</a>
                </div>
            </div>
            
            <div class="p-3">
            <a href="/Excel" class="btn btn-success btn-sm me-2">
                <i class="bi bi-file-earmark-excel-fill"></i> Export Excel
            </a>
            <a href="/pdf" class="btn btn-danger btn-sm">
                <i class="bi bi-file-earmark-pdf-fill"></i> Export PDF
            </a>
        </div>

        </form:form>
    </div>

    <!-- Report Table Card -->
    <div class="report-card">
        <h3 class="text-center mb-4 report-title">Insurance Report</h3>

        <div class="table-responsive">
            <table class="table table-striped table-bordered shadow-sm mt-3">
    <thead class="table-dark">
        <tr>
            <th>Citizen Id</th>
            <th>Citizen Name</th>
            <th>Gender</th>
            <th>Phone No</th>
            <th>Email</th>
            <th>Plan Name</th>
            <th>Plan Status</th>
            <th>Start Date</th>
            <th>End Date</th>
            <th>Termination Date</th>
            <th>Termination Reason</th>
        </tr>
    </thead>
    <tbody>
        <c:choose>
    <c:when test="${empty items}">
        <tr class="p-3">
            <td colspan="11" class="text-center text-danger fw-bold">
                No Records Found
            </td>
        </tr>
    </c:when>

    <c:otherwise>
        <c:forEach items="${items}" var="plan" varStatus="index">
            <tr>
                <td>${index.count}</td>
                <td>${plan.citizenName}</td>
                <td>${plan.gender}</td>
                <td>${plan.phoneNo}</td>
                <td>${plan.email}</td>
                <td>${plan.planName}</td>
                <td>${plan.planStatus}</td>
                <td>${plan.startDate}</td>
                <td>${plan.endDate}</td>
                <td>${plan.terminatedDate}</td>
                <td>${plan.terminationReason}</td>
            </tr>
        </c:forEach>
    </c:otherwise>
</c:choose>
 </tbody>
    
</table>

       </div>
    </div>

</div>

</body>
</html>