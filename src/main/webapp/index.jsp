<%@ include file="WEB-INF/includes/header.jspf" %>
<%
    String adminUser = (String) session.getAttribute("adminUser");
%>
<div class="row justify-content-center">
    <div class="col-md-8">
        <div class="card p-4 text-center">
            <h1 class="mb-3">Hospital Appointment Management</h1>
            <p class="text-muted mb-4">
                Manage doctors, patients, and appointments with a clean web interface.
            </p>
            <div class="d-flex justify-content-center gap-3 flex-wrap">
                <% if (adminUser != null) { %>
                    <a href="doctors" class="btn btn-primary px-4">Manage Doctors</a>
                    <a href="patients" class="btn btn-outline-primary px-4">Manage Patients</a>
                    <a href="appointments" class="btn btn-primary px-4">Appointments</a>
                    <a href="schedule" class="btn btn-outline-primary px-4">Daily Schedule</a>
                <% } else { %>
                    <a href="login" class="btn btn-primary px-4">Admin Login</a>
                <% } %>
            </div>
        </div>
    </div>
</div>
<%@ include file="WEB-INF/includes/footer.jspf" %>
