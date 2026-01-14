<%@ page import="java.util.List" %>
<%@ page import="com.hospital.app.model.Doctor" %>
<%@ include file="WEB-INF/includes/header.jspf" %>
<%
    String error = (String) request.getAttribute("error");
    String success = (String) request.getAttribute("success");
    List<Doctor> doctors = (List<Doctor>) request.getAttribute("doctors");
%>
<div class="row">
    <div class="col-md-5 mb-4">
        <div class="card p-4">
            <h3 class="mb-3">Add Doctor</h3>
            <% if (error != null) { %>
                <div class="alert alert-danger"><%=error%></div>
            <% } %>
            <% if (success != null) { %>
                <div class="alert alert-success"><%=success%></div>
            <% } %>
            <form method="post" action="doctors">
                <div class="mb-3">
                    <label class="form-label">Name</label>
                    <input type="text" name="name" class="form-control" required/>
                </div>
                <div class="mb-3">
                    <label class="form-label">Specialization</label>
                    <input type="text" name="specialization" class="form-control" required/>
                </div>
                <button class="btn btn-primary w-100">Add Doctor</button>
            </form>
        </div>
    </div>
    <div class="col-md-7 mb-4">
        <div class="card p-4">
            <h3 class="mb-3">Doctors List</h3>
            <table class="table table-hover align-middle">
                <thead class="table-light">
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Specialization</th>
                </tr>
                </thead>
                <tbody>
                <% if (doctors != null && !doctors.isEmpty()) {
                       for (Doctor d : doctors) { %>
                    <tr>
                        <td><%=d.getId()%></td>
                        <td><%=d.getName()%></td>
                        <td><%=d.getSpecialization()%></td>
                    </tr>
                <%   }
                   } else { %>
                    <tr><td colspan="3" class="text-center text-muted">No doctors found.</td></tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>
</div>
<%@ include file="WEB-INF/includes/footer.jspf" %>
