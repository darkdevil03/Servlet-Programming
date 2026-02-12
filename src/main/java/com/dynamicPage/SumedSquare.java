package com.dynamicPage;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/sumSquare")
public class SumedSquare extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
        throws  IOException {

        // 4. Session sum attribute getting through session
        HttpSession session=request.getSession();

        int sq= (int) (session.getAttribute("sum"));
        sq*=sq;
        PrintWriter out = response.getWriter();
        out.println("Sum Square = "+sq);

        /*

        // 2. Request Dispatcher receive request using attribute of request obj;
        int k = (int) request.getAttribute("sumPass");
        int sq = k * k;
        PrintWriter out = response.getWriter();
        out.println("Connecting/Sharing the two Servlet");
        out.println("Square Sum: "+sq);

        // 3. getting the request from index.jsp based on the response of AddServlet response of URL Rewriting redirect
        int k=Integer.parseInt(request.getParameter("k"));
        k*=k;
        PrintWriter out = response.getWriter();
        out.println("Sum Square = "+k);

         */
    }
}
