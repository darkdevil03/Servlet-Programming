package com.dynamicPage;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.HttpCookie;

public class AddServlet extends HelloServlet{

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException{

        int i=Integer.parseInt(req.getParameter("num1"));
        int j=Integer.parseInt(req.getParameter("num2"));
        int k=i+j;

        // 5. Cookie for data sharing between servlet
        Cookie cookie=new Cookie("sum",k+"");
        res.addCookie(cookie);

        res.sendRedirect("sumSquare");

        /*
        // 1. The below print will not processed at page output before or afeter connecting
        PrintWriter out = res.getWriter();
        out.println("Addition of "+i+" & "+j+" = "+k);

        // 2. For connecting/sharing the two servlet
        req.setAttribute("sumPass",k); // Attribute set the sum value of k to req object

        RequestDispatcher rd = req.getRequestDispatcher("sumSquare");
        rd.forward(req,res);

        // 3. Send Redirect of URL writing of get type only,
        // Not for post method HTTP Status 405 – Method Not Allowed
        res.sendRedirect("sumSquare?k="+k);  // URL Rewriting

        // 4. Session Management using Session
        HttpSession session=req.getSession();
        session.setAttribute("sum",k);

        res.sendRedirect("sumSquare");

         */

    }
}
