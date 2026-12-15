package com.myproject.core.models;

import com.day.cq.wcm.api.Page;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ScriptVariable;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Model(
    adaptables = SlingHttpServletRequest.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class StudentListModel {

    @ScriptVariable
    private Page currentPage;

    private List<StudentModel> students = new ArrayList<>();

    @PostConstruct
    protected void init() {
        if (currentPage != null && currentPage.getContentResource() != null) {
            Resource studentsNode = currentPage.getContentResource().getChild("students");
            if (studentsNode != null) {
                for (Resource child : studentsNode.getChildren()) {
                    StudentModel student = child.adaptTo(StudentModel.class);
                    if (student != null) {
                        students.add(student);
                    }
                }
            }
        }
    }

    public List<StudentModel> getStudents() {
        return Collections.unmodifiableList(students);
    }
}
