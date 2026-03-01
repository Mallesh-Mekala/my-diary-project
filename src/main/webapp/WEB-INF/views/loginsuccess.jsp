<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Success</title>
<link rel="stylesheet" href="<c:url value='/resources/styles/loginsuccess.css'/>">
</head>
<body>

<div class="main">
    <div class="welcome-header">
        <span>Welcome <strong>${user.uname}</strong></span>
        <a href="./home">Signout</a>
    </div>
</div>

<div class="entries-section">

    <div class="entries-header">
        <p>List of Past Entries</p>
        <button type="button"
            onclick="window.location.href='<c:url value="/addentry"/>'">
            Add Entry
        </button>
    </div>

    <table border="1">
        <tr>
            <th>Date</th>
            <th>Actions</th>
        </tr>

        <c:if test="${empty entrieslist}">
            <tr>
                <td colspan="2" style="color:green;">
                    User not added to diary
                </td>
            </tr>
        </c:if>

        <c:forEach items="${entrieslist}" var="e">
            <tr>
                <td>
                ${e.entrydate}</td>
                <td>
                    <a href="./viewentry?id=${e.id}">View</a> |
                    <a href="./updateentry?id=${e.id}">Update</a> |
                    <a href="./deleteentry?id=${e.id}">Delete</a>
                </td>
            </tr>
        </c:forEach>

    </table>

</div>

</body>
</html>