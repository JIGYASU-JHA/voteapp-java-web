import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.*;

public class VoteSrv extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        String name = req.getParameter("pname");
        String tage = req.getParameter("page");

        pw.println("<html><body bgcolor='cyan'>");

        if (name != null) {
            name = name.trim();
        }

        if (name == null || name.equals("") || !name.matches("^[A-Za-z ]+$")) {
            pw.println("<h2 style='color:red'>Invalid Name</h2>");
            pw.println("</body></html>");
            return;
        }

        int age = 0;

        try {
            age = Integer.parseInt(tage);
        } catch (Exception e) {
            pw.println("<h2 style='color:red'>Invalid Age</h2>");
            pw.println("</body></html>");
            return;
        }

        if (age <= 0) {
            pw.println("<h2 style='color:red'>Age must be positive</h2>");
            pw.println("</body></html>");
            return;
        }

        pw.println("<h2>Name: " + name + "</h2>");
        pw.println("<h2>Age: " + age + "</h2>");

        if (age >= 18) {
            pw.println("<h2 style='color:green'>You are eligible to vote</h2>");
        } else {
            pw.println("<h2 style='color:red'>You are NOT eligible to vote</h2>");
        }

         pw.println("<hr>");
        pw.println("<h2>Request Header Details</h2>");

        pw.println("<table border='1' cellpadding='5'>");
        pw.println("<tr><th>Header Name</th><th>Header Value</th></tr>");

        Enumeration<String> headers = req.getHeaderNames();

        while (headers.hasMoreElements()) {
            String headerName = headers.nextElement();
            String headerValue = req.getHeader(headerName);

            pw.println("<tr>");
            pw.println("<td>" + headerName + "</td>");
            pw.println("<td>" + headerValue + "</td>");
            pw.println("</tr>");
        }

        pw.println("</table>");

        pw.println("<hr>");
        pw.println("<h2>URL Details</h2>");
        pw.println("<p><b>Request URL:</b> " + req.getRequestURL() + "</p>");
        pw.println("<p><b>Request URI:</b> " + req.getRequestURI() + "</p>");
        pw.println("<p><b>Query String:</b> " + req.getQueryString() + "</p>");
        pw.println("<p><b>HTTP Method:</b> " + req.getMethod() + "</p>");

        pw.println("</body></html>");
        pw.close();
    }
}