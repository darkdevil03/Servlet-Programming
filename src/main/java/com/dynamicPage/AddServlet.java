package com.dynamicPage;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class AddServlet extends HelloServlet{

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException{

        int i=Integer.parseInt(req.getParameter("num1"));
        int j=Integer.parseInt(req.getParameter("num2"));
        int k=i+j;

        // 3. Send Redirect of URL writing of Session Management of get type only,
        // Not for post method HTTP Status 405 – Method Not Allowed
        res.sendRedirect("sumSquare?k="+k);  // URL Rewriting

        /*
        // 1. The below print will not processed at page output before or afeter connecting
        PrintWriter out = res.getWriter();
        out.println("Addition of "+i+" & "+j+" = "+k);

        // 2. For connecting/sharing the two servlet
        req.setAttribute("sumPass",k); // Attribute set the sum value of k to req object

        RequestDispatcher rd = req.getRequestDispatcher("sumSquare");
        rd.forward(req,res);


         */

    }
}
