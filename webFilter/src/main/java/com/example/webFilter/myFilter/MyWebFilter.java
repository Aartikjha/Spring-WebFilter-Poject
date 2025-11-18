package com.example.webFilter.myFilter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class MyWebFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest)  servletRequest;
        HttpServletResponse res = (HttpServletResponse) servletResponse;
        String path = req.getRequestURI();
        if (path.equals("/home")){
            String name = servletRequest.getParameter("name");
             if (name.length() != 0) {
                 filterChain.doFilter( servletRequest,servletResponse);
             }else {
                 System.out.println("Name is empty!");
             }
        }
      else {
            filterChain.doFilter(servletRequest, servletResponse);

        }
    }
}
