import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class DisplayServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String age = request.getParameter("age");
        String email = request.getParameter("email");

        out.println("<html><body>");
        out.println("<h2>User Details</h2>");
        out.println("<table border='1'>");

        out.println("<tr><th>Name</th><td>" + name + "</td></tr>");
        out.println("<tr><th>Age</th><td>" + age + "</td></tr>");
        out.println("<tr><th>Email</th><td>" + email + "</td></tr>");

        out.println("</table>");
        out.println("</body></html>");
    }
}