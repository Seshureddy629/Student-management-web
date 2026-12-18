
<html>
<head>
    <title>Add Student</title>
</head>
<body>
    <h1>Add New Student</h1>

    <form action="${pageContext.request.contextPath}/students"
          method="post">

        Name: <input type="text" name="name" required>
        <br><br>

        Email: <input type="email" name="email" required>
        <br><br>

        Course: <input type="text" name="course" required>
        <br><br>

        <button type="submit">Save Student</button>
    </form>
</body>
</html>
