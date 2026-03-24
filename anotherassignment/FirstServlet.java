import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class FirstServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter out = response.getWriter();
        out.println("<h2>This is First Servlet</h2>");

        RequestDispatcher rd = request.getRequestDispatcher("second");

        // CHANGE HERE depending on what you want:
        rd.forward(request, response);   // forward
        // rd.include(request, response); // include
    }
}