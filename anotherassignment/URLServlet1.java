import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class URLServlet1 extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = "Kartikeya";

        out.println("<h2>Welcome " + name + "</h2>");
        out.println("<a href='url2?user=" + name + "'>Go to Next Page</a>");
    }
}