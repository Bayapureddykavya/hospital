<%@ page import="java.util.List" %>
<%@ page import="com.hospital.app.model.Patient" %>
<%@ include file="WEB-INF/includes/header.jspf" %>
<%
    String error = (String) request.getAttribute("error");
    String success = (String) request.getAttribute("success");
    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
%>
<div class="row">
    <div class="col-md-5 mb-4">
        <div class="card p-4">
            <h3 class="mb-3">Register Patient</h3>
            <% if (error != null) { %>
                <div class="alert alert-danger"><%=error%></div>
            <% } %>
            <% if (success != null) { %>
                <div class="alert alert-success"><%=success%></div>
            <% } %>
            <form method="post" action="patients">
                <div class="mb-3">
                    <label class="form-label">Name</label>
                    <input type="text" name="name" class="form-control" required/>
                </div>
                <div class="mb-3">
                    <label class="form-label">Age</label>
                    <input type="number" name="age" class="form-control" required/>
                </div>
                <div class="mb-3">
                    <label class="form-label">Phone</label>
                    <input type="text" name="phone" class="form-control" required/>
                </div>
                <button class="btn btn-primary w-100">Register</button>
            </form>
        </div>
    </div>
    <div class="col-md-7 mb-4">
        <div class="card p-4">
            <h3 class="mb-3">Patients List</h3>
            <table class="table table-hover align-middle">
                <thead class="table-light">
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Age</th>
                    <th>Phone</th>
                </tr>
                </thead>
                <tbody>
                <% if (patients != null && !patients.isEmpty()) {
                       for (Patient p : patients) { %>
                    <tr>
                        <td><%=p.getId()%></td>
                        <td><%=p.getName()%></td>
                        <td><%=p.getAge()%></td>
                        <td><%=p.getPhone()%></td>
                    </tr>
                <%   }
                   } else { %>
                    <tr><td colspan="4" class="text-center text-muted">No patients found.</td></tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>
</div>
<%@ include file="WEB-INF/includes/footer.jspf" %>
