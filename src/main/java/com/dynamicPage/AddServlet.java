package com.dynamicPage;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class AddServlet extends HelloServlet{


public void service(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {
    int i=Integer.parseInt(req.getParameter("num1"));
    int j=Integer.parseInt(req.getParameter("num2"));
    int k=i+j;

    //res.setContentType("text/html");
    PrintWriter out = res.getWriter();
    out.println("add ="+k);
}
}
