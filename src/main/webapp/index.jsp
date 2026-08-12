<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<h1><%= "Hello World!" %>
</h1>
<br/>
<a href="hello-servlet">Hello Servlet</a>
<a href="estudianteServlet">estudiante</a>

<form action="numerosServlet" method="post">
    <p>
        <label>Numero 1:</label>
        <input type="number" name="num1" placeholder="Numero 1"/>
    </p>
    <p>
        <label>Numero 2:</label>
        <input type="number" name="num2" placeholder="Numero 2"/>
    </p><p>
        <label>Numero 3:</label>
        <input type="number" name="num3" placeholder="Numero 3"/>
    </p>
    <p>
        <label>Numero 4:</label>
        <input type="number" name="num4" placeholder="Numero 4"/>
    </p><p>
        <label>Numero 5:</label>
        <input type="number" name="num5" placeholder="Numero 5"/>
    </p>
    <button type="submit">Calcular</button>
</form>
</body>
</html>