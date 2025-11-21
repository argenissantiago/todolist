<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>To-Do List</title>
    <style>
        body { font-family: system-ui, -apple-system, Segoe UI, Roboto, Arial; margin: 2rem; }
        form { margin: 1rem 0; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border-bottom: 1px solid #ddd; padding: .5rem; text-align: left; }
        .actions { white-space: nowrap; }
        input[type="text"], input[type="date"] { padding: .4rem; }
        button { padding: .4rem .8rem; cursor: pointer; }
    </style>
</head>
<body>
<h1>To-Do List</h1>

<form method="post" action="${pageContext.request.contextPath}/todos/add">
    <input type="text" name="title" placeholder="What do you need to do?" required />
    <input type="date" name="dueDate" />
    <button type="submit">Add</button>
</form>

<c:choose>
    <c:when test="${empty items}">
        <p>No items yet. Add one!</p>
    </c:when>
    <c:otherwise>
        <table>
            <thead>
            <tr><th>ID</th><th>Title</th><th>Due</th><th class="actions">Actions</th></tr>
            </thead>
            <tbody>
            <c:forEach var="t" items="${items}">
                <tr>
                    <td>${t.id}</td>
                    <td>${t.title}</td>
                    <td><c:out value="${t.dueDate}" /></td>
                    <td class="actions">
                        <form method="post" action="${pageContext.request.contextPath}/todos/delete" style="display:inline">
                            <input type="hidden" name="id" value="${t.id}" />
                            <button type="submit" onclick="return confirm('Delete this item?')">Delete</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:otherwise>
</c:choose>
</body>
</html>
