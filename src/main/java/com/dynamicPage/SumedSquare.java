package com.dynamicPage;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/sumSquare")
public class SumedSquare extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
        throws  IOException {

        // 3. Session Management 1- URL Rewriting
        int k=Integer.parseInt(request.getParameter("k"));
        k*=k;
        PrintWriter out = response.getWriter();
        out.println("Sum Square = "+k);

        /*

        // 2. Request Dispatcher receive request using attribute of request obj;
        int k = (int) request.getAttribute("sumPass");
        int sq = k * k;
        PrintWriter out = response.getWriter();
        out.println("Connecting/Sharing the two Servlet");
        out.println("Square Sum: "+sq);

         */
    }
}
