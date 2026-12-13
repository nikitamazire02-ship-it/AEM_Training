package com.myproject.core.servlets;

import java.io.IOException;

import javax.servlet.Servlet;
import javax.servlet.ServletException;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;

import com.google.gson.JsonObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(
    service = Servlet.class,
    property = {
        "sling.servlet.paths=/bin/submitStudentRecord",
        "sling.servlet.methods=POST"
    }
)
public class SubmitRecordsServlet
        extends SlingAllMethodsServlet {

    private static final long serialVersionUID = 1L;
    private static final Logger LOG = LoggerFactory.getLogger(SubmitRecordsServlet.class);


    @Override
    protected void doPost(
            SlingHttpServletRequest request,
            SlingHttpServletResponse response)
            throws ServletException, IOException {

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String rollNumber = request.getParameter("rollNumber");
        String dob = request.getParameter("dob");
        String course = request.getParameter("course");
        
        
        LOG.info("fullName...."+fullName);
        LOG.info("course...."+course);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        JsonObject json = new JsonObject();

        if (fullName == null || fullName.trim().isEmpty()) {

            response.setStatus(400);

            json.addProperty("success", false);
            json.addProperty("message", "Full name is required");

        } else {

            // Add business logic and JCR persistence here

            response.setStatus(200);

            json.addProperty("success", true);
            json.addProperty("message", "Student data received");
            json.addProperty("fullName", fullName);
            json.addProperty("email", email);
            json.addProperty("rollNumber", rollNumber);
            json.addProperty("dob", dob);
            json.addProperty("course", course);
        }
        LOG.info("fullName....2.."+fullName);
        LOG.info("course....2..."+course);

        response.getWriter().write(json.toString());
    }
}