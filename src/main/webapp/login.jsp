<%@ include file="WEB-INF/includes/header.jspf" %>
<%
    String error = (String) request.getAttribute("error");
%>
<div class="row justify-content-center">
    <div class="col-md-5">
        <div class="card p-4">
            <h3 class="mb-3 text-center">Admin Login</h3>
            <% if (error != null) { %>
                <div class="alert alert-danger"><%=error%></div>
            <% } %>
            <form method="post" action="login">
                <div class="mb-3">
                    <label class="form-label">Username</label>
                    <input type="text" name="username" class="form-control" required/>
                </div>
                <div class="mb-3">
                    <label class="form-label">Password</label>
                    <input type="password" name="password" class="form-control" required/>
                </div>
                <button class="btn btn-primary w-100">Login</button>
            </form>
        </div>
    </div>
</div>
<%@ include file="WEB-INF/includes/footer.jspf" %>
