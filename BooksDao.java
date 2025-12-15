package
        hibernate;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BooksDao {
    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/books_db","root","daksh");
    }

    public int writeBooks(Books b) throws Exception{
        return 0;
    }
    public List<Books> getAllBooks() throws Exception{
        List<Books> books=new ArrayList<>();

        Connection con =BooksDao.getConnection();
        String q="select * from books";

        PreparedStatement ps= con.prepareStatement(q);
        ResultSet rs=ps.executeQuery();
        while(rs.next()){
            Books b=new Books(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4));
            books.add(b);
        }
        return books;
    }
    public int deleteBook(int id) throws Exception{
        String sql="delete from books where id=?";
        Connection con=getConnection();
        PreparedStatement ps=con.prepareStatement(sql);
        ps.setInt(1,id);
        return ps.executeUpdate();

    }
    public int updateBook(Books b) throws Exception{
        String sql="update books set title=?,author=?,genre=? where id =?";

        Connection con=getConnection();
        PreparedStatement ps=con.prepareStatement(sql);
        ps.setString(1,b.getTitle());
        ps.setString(2,b.getAuthor());
        ps.setString(3,b.getGenre());
        return ps.executeUpdate();
    }

    public Books getBookById(int id) throws Exception
    {
        String sql="select * from books where id =?";
        Connection con=getConnection();
        PreparedStatement ps=con.prepareStatement(sql);
        ps.setInt(1,id);
        ResultSet rs=ps.executeQuery();
        if(rs.next()){
            return new Books(rs.getInt("id"),rs.getString("title"),rs.getString("author"),rs.getString("genre"));
        }
        return null;
    }
}
