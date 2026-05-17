package org.example;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import servlets.MessageServlet;
import servlets.UserServlet;

import java.io.File;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws LifecycleException {
        Tomcat tomcat = new Tomcat();
        tomcat.setBaseDir("temp");
        tomcat.setPort(8080);

        String webappDir = new File("src/main/webapp").getAbsolutePath();
        Context context = tomcat.addWebapp("/messenger", webappDir);

        Tomcat.addServlet(context, "UserServlet", new UserServlet());
        context.addServletMappingDecoded("/user", "UserServlet");
        Tomcat.addServlet(context, "MessageServlet", new MessageServlet());
        context.addServletMappingDecoded("/message", "MessageServlet");

        tomcat.start();
        tomcat.getConnector();
        tomcat.getServer().await();
    }
}