<%@ page import="java.util.*, hibernate.Books" %>

<h2>All Books</h2>

<table border="1" cellpadding="10">
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Author</th>
        <th>Genre</th>
        <th>Action</th>
    </tr>

    <%
        @SuppressWarnings("unchecked")
        List<Books> list = (List<Books>) request.getAttribute("booksList");
        if(list != null){
            for (Books b : list) {
    %>

    <tr>
        <td><%= b.getId() %></td>
        <td><%= b.getTitle() %></td>
        <td><%= b.getAuthor() %></td>
        <td><%= b.getGenre() %></td>
        <td>
            <a href="editBook?id=<%= b.getId() %>">Edit</a>
            |
            <a href="deleteBook?id=<%= b.getId() %>"
               onclick="return confirm('Delete this book?');">
                Delete
            </a>
        </td>

    </tr>

    <%
            }
        }
    %>
</table>
