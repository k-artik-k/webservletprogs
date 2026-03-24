import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.Date;

public class DateServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        Date d = new Date();

        out.println("<html><body>");
        out.println("<h2>Current Date and Time</h2>");
        out.println("<p>" + d.toString() + "</p>");
        out.println("</body></html>");
    }
}