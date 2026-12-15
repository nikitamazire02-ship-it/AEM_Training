package com.myproject.core.servlets;

import com.google.gson.JsonObject;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceUtil;
import org.apache.sling.api.servlets.HttpConstants;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletPaths;
import org.osgi.service.component.annotations.Component;

import javax.servlet.Servlet;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component(service = Servlet.class)
@SlingServletPaths("/bin/submitStudentRecord")
public class SubmitRecordsServlet extends SlingAllMethodsServlet {

    @Override
    protected void doPost(SlingHttpServletRequest request, SlingHttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String pagePath = request.getParameter("pagePath");
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String rollNumber = request.getParameter("rollNumber");
        String dob = request.getParameter("dob");
        String course = request.getParameter("course");

        JsonObject json = new JsonObject();
        ResourceResolver resolver = request.getResourceResolver();

        try {
            // Target <pagePath>/jcr:content/students
            String studentsContainerPath = pagePath + "/jcr:content/students";
            Resource studentsFolder = ResourceUtil.getOrCreateResource(
                resolver,
                studentsContainerPath,
                "nt:unstructured",
                "nt:unstructured",
                true
            );

            // Create a unique node per student record
            String nodeName = "student_" + System.currentTimeMillis();
            Map<String, Object> props = new HashMap<>();
            props.put("jcr:primaryType", "nt:unstructured");
            props.put("fullName", fullName);
            props.put("email", email);
            props.put("rollNumber", rollNumber);
            props.put("dob", dob);
            props.put("course", course);

            resolver.create(studentsFolder, nodeName, props);
            resolver.commit();

            json.addProperty("success", true);
            json.addProperty("message", "Student data received");
            json.addProperty("fullName", fullName);
            json.addProperty("email", email);
            json.addProperty("rollNumber", rollNumber);
            json.addProperty("dob", dob);
            json.addProperty("course", course);
        } catch (Exception e) {
            response.setStatus(SlingHttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            json.addProperty("success", false);
            json.addProperty("message", e.getMessage());
        }

        response.getWriter().write(json.toString());
    }
}
