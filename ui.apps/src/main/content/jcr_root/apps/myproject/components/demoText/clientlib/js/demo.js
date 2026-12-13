console.log("I'm calling....");

document.addEventListener("DOMContentLoaded", () => {
  const form = document.createElement("form");
  form.id = "studentForm";

  function createField(labelText, type, name, required = true) {
    const wrapper = document.createElement("div");
    wrapper.className = "form-group";

    const label = document.createElement("label");
    label.textContent = labelText;
    label.htmlFor = name;

    const input = document.createElement("input");
    input.type = type;
    input.id = name;
    input.name = name;
    input.required = required;

    wrapper.appendChild(label);
    wrapper.appendChild(input);
    return wrapper;
  }

  form.appendChild(createField("Full Name:", "text", "fullName"));
  form.appendChild(createField("Email Address:", "email", "email"));
  form.appendChild(createField("Roll Number:", "text", "rollNumber"));
  form.appendChild(createField("Date of Birth:", "date", "dob"));

  const courseWrapper = document.createElement("div");
  courseWrapper.className = "form-group";

  const courseLabel = document.createElement("label");
  courseLabel.textContent = "Course:";
  courseLabel.htmlFor = "course";

  const courseSelect = document.createElement("select");
  courseSelect.id = "course";
  courseSelect.name = "course";

  ["Computer Science", "Mechanical Engineering", "Electronics", "Business"].forEach((course) => {
    const option = document.createElement("option");
    option.value = course.toLowerCase().replace(/\s+/g, "-");
    option.textContent = course;
    courseSelect.appendChild(option);
  });

  courseWrapper.appendChild(courseLabel);
  courseWrapper.appendChild(courseSelect);
  form.appendChild(courseWrapper);

  const submitBtn = document.createElement("button");
  submitBtn.type = "submit";
  submitBtn.textContent = "Register Student";
  form.appendChild(submitBtn);

form.addEventListener("submit", (event) => {
    event.preventDefault();

    const formData = new FormData(form);

    $.ajax({
        url: "/bin/submitStudentRecord",
        type: "POST",
        data: formData,

        processData: false,  // Prevent jQuery serialization
        contentType: false,  // Browser sets multipart content type

        success: function (response) {
            console.log("Servlet Response:", response);

            alert(`Student ${formData.get("fullName")} registered successfully!`);

            form.reset();
        },

        error: function (xhr, status, error) {
            console.error("Submission failed:", xhr.responseText || error);
        }
    });
});

  document.body.appendChild(form);
});
