import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.*;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletSession;
public class ViewCartServlet extends HttpServlet{
    protected void doget(HttpServletRequest request,
    HttpServletResponse response)
    throws ServletException,IoException{
        HttpSession session=request.getSession();
        List<String>cart=(List<String>)session.getAttribute("cart");
        response.setContentType("text/html");
        PrintWriter out=response.getWriter();
        out.println("<h2>Your cart</h2>");
        if(cart!=null){
            for(String book:cart){
                out.println(book+"<br>");
            }
        }
        else{
            out.println("cart is empty");
        }
    }
}