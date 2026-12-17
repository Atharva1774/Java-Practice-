<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Student Directory</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<main>
  <h1>Students</h1>
  <c:if test="${param.success == '1'}"><p class="success">Student registered.</p></c:if>
  <c:if test="${not empty error}"><p class="error" role="alert"><c:out value="${error}"/></p></c:if>

  <form action="${pageContext.request.contextPath}/students" method="get">
    <label>Search by name or course
      <input name="keyword" value="<c:out value='${keyword}'/>">
    </label>
    <button type="submit">Search</button>
    <a href="${pageContext.request.contextPath}/students">Show all</a>
  </form>

  <c:if test="${empty students and empty error}"><p>No students found.</p></c:if>
  <c:if test="${not empty students}">
    <div class="scroll">
    <table>
      <tr><th>ID</th><th>Full name</th><th>Email</th><th>Age</th><th>Course</th></tr>
      <c:forEach var="s" items="${students}">
        <tr>
          <td><c:out value="${s.id}"/></td>
          <td><c:out value="${s.fullName}"/></td>
          <td><c:out value="${s.email}"/></td>
          <td><c:out value="${s.age}"/></td>
          <td><c:out value="${s.course}"/></td>
        </tr>
      </c:forEach>
    </table>
    </div>
  </c:if>
  <p><a href="${pageContext.request.contextPath}/register">Register a student</a></p>
</main>
</body>
</html>
