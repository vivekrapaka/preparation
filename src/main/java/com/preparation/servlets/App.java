package com.preparation.servlets;

import org.apache.catalina.startup.Tomcat;
import java.io.File;

public class App {

    public static void main(String[] args) throws Exception {

        Tomcat tomcat = new Tomcat();
        tomcat.setPort(9090);

        var context = tomcat.addContext("", new File(".").getAbsolutePath());

        Tomcat.addServlet(context, "userServlet", new UserServlet());
        context.addServletMappingDecoded("/user", "userServlet");

        tomcat.start();

        System.out.println("Running at http://localhost:9090/user");

        tomcat.getServer().await();
    }
}