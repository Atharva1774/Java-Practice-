<%@ page contentType="text/html;charset=UTF-8" import="java.util.List, com.academy.model.Student, com.academy.util.Html" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Student List</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<main>
  <h1>Students</h1>
  <% if ("1".equals(request.getParameter("success"))) { %>
    <p class="success">Student registered.</p>
  <% } %>
  <% if (request.getAttribute("error") != null) { %>
    <p class="error" role="alert"><%= Html.escape((String) request.getAttribute("error")) %></p>
  <% } %>
  <%
    List<Student> students = (List<Student>) request.getAttribute("students");
    if (students != null && students.isEmpty()) {
  %>
    <p>No students yet. Register the first one.</p>
  <% } else if (students != null) { %>
    <div class="scroll">
    <table>
      <tr><th>ID</th><th>Full name</th><th>Email</th><th>Age</th><th>Course</th></tr>
      <% for (Student s : students) { %>
        <tr>
          <td><%= s.getId() %></td>
          <td><%= Html.escape(s.getFullName()) %></td>
          <td><%= Html.escape(s.getEmail()) %></td>
          <td><%= s.getAge() %></td>
          <td><%= Html.escape(s.getCourse()) %></td>
        </tr>
      <% } %>
    </table>
    </div>
  <% } %>
  <p><a href="${pageContext.request.contextPath}/register">Register another student</a></p>
</main>
</body>
</html>
