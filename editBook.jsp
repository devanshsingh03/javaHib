<%@ page import="hibernate.Books" %>

<%
    Books b = (Books) request.getAttribute("book");
%>

<h2>Edit Book</h2>

<form action="updateBook" method="post">

    <input type="hidden" name="id" value="<%= b.getId() %>">

    Title: <input type="text" name="title" value="<%= b.getTitle() %>"><br><br>
    Author: <input type="text" name="author" value="<%= b.getAuthor() %>"><br><br>
    Genre: <input type="text" name="genre" value="<%= b.getGenre() %>"><br><br>

    <button type="submit">Update</button>
</form>

<br>
<a href="viewBooks">Back</a>
