<%@ page import="java.util.List" %>
<%@ page import="com.hospital.app.model.Appointment" %>
<%@ page import="com.hospital.app.model.Doctor" %>
<%@ include file="WEB-INF/includes/header.jspf" %>
<%
    String error = (String) request.getAttribute("error");
    List<Doctor> doctors = (List<Doctor>) request.getAttribute("doctors");
    List<Appointment> schedule = (List<Appointment>) request.getAttribute("schedule");
    String selectedDoctorId = (String) request.getAttribute("selectedDoctorId");
    String selectedDate = (String) request.getAttribute("selectedDate");
%>
<div class="row">
    <div class="col-md-4 mb-4">
        <div class="card p-4">
            <h3 class="mb-3">View Doctor Schedule</h3>
            <% if (error != null) { %>
                <div class="alert alert-danger"><%=error%></div>
            <% } %>
            <form method="get" action="schedule">
                <div class="mb-3">
                    <label class="form-label">Doctor</label>
                    <select name="doctorId" class="form-select" required>
                        <option value="">Select doctor</option>
                        <% if (doctors != null) {
                               for (Doctor d : doctors) { %>
                            <option value="<%=d.getId()%>"
                                <%= (selectedDoctorId != null && selectedDoctorId.equals(String.valueOf(d.getId()))) ? "selected" : "" %>>
                                <%=d.getName()%> (<%=d.getSpecialization()%>)
                            </option>
                        <%   }
                           } %>
                    </select>
                </div>
                <div class="mb-3">
                    <label class="form-label">Date</label>
                    <input type="date" name="date" class="form-control"
                           value="<%= selectedDate != null ? selectedDate : "" %>" required/>
                </div>
                <button class="btn btn-primary w-100">View Schedule</button>
            </form>
        </div>
    </div>
    <div class="col-md-8 mb-4">
        <div class="card p-4">
            <h3 class="mb-3">Daily Schedule</h3>
            <table class="table table-hover align-middle">
                <thead class="table-light">
                <tr>
                    <th>Time</th>
                    <th>Patient</th>
                    <th>Status</th>
                </tr>
                </thead>
                <tbody>
                <% if (schedule != null && !schedule.isEmpty()) {
                       for (Appointment a : schedule) { %>
                    <tr>
                        <td><%=a.getTime()%></td>
                        <td><%=a.getPatient().getName()%> (Age <%=a.getPatient().getAge()%>)</td>
                        <td><%=a.getStatus()%></td>
                    </tr>
                <%   }
                   } else { %>
                    <tr><td colspan="3" class="text-center text-muted">No appointments for selected date.</td></tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>
</div>
<%@ include file="WEB-INF/includes/footer.jspf" %>
