<%@ page contentType="text/html;charset=UTF-8" import="com.academy.util.Html" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Student Registration</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<main>
  <h1>Register a student</h1>
  <% if (request.getAttribute("error") != null) { %>
    <p class="error" role="alert"><%= Html.escape((String) request.getAttribute("error")) %></p>
  <% } %>
  <form action="${pageContext.request.contextPath}/register" method="post">
    <label>Full name
      <input name="fullName" maxlength="100" required value="<%= Html.escape(request.getParameter("fullName")) %>">
    </label>
    <label>Email
      <input type="email" name="email" maxlength="150" required value="<%= Html.escape(request.getParameter("email")) %>">
    </label>
    <label>Age
      <input type="number" name="age" min="16" max="100" required value="<%= Html.escape(request.getParameter("age")) %>">
    </label>
    <label>Course
      <select name="course" required>
        <option value="">Select a course</option>
        <% for (String c : new String[]{"Java Full Stack", "Python", "Data Science", "Web Development"}) { %>
          <option <%= c.equals(request.getParameter("course")) ? "selected" : "" %>><%= c %></option>
        <% } %>
      </select>
    </label>
    <button type="submit">Register student</button>
  </form>
  <p><a href="${pageContext.request.contextPath}/students">View student list</a></p>
</main>
</body>
</html>
