<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Students</title>
</head>
<body>

    <h1>Student list</h1>

    <h1>Solution de la question 1</h1>
    <p>Student name: ${param.name}</p>

    <h1>Solution de la question 2</h1>

    <c:if test="${empty param.name}">
        <p>Please enter your name.</p>
    </c:if>

    <c:if test="${not empty param.name}">
        <p>Welcome <c:out value="${param.name}" />!</p>
    </c:if>

    <h1>Solution de la question 3  c:forEach</h1>

    <c:forEach var="i" begin="1" end="5">
        <p>Number: ${i}</p>
    </c:forEach>

    <h1>Solution de la question 3  c:set</h1>

    <c:set var="studentName" value="Ayoub" />

    <p>Student name: ${studentName}</p>

</body>
</html>