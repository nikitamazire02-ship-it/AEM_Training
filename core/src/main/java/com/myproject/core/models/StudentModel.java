package com.myproject.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class StudentModel {

    @ValueMapValue
    private String fullName;

    @ValueMapValue
    private String email;

    @ValueMapValue
    private String rollNumber;

    @ValueMapValue
    private String dob;

    @ValueMapValue
    private String course;

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public String getDob() {
        return dob;
    }

    public String getCourse() {
        return course;
    }
}
