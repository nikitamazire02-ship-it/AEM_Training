document.addEventListener("DOMContentLoaded", function () {
console.log("calling line 2");

    const form = document.getElementById("studentForm");
    const container = document.querySelector(".student-container");
    const tableBody = document.getElementById("studentTableBody");

    if (!form) return;

    form.addEventListener("submit", async function (event) {
        event.preventDefault();

        const pagePath = container.getAttribute("data-page-path");
        const formData = new URLSearchParams(new FormData(form));
        formData.append("pagePath", pagePath);

        try {
            // Fetch AEM CSRF token for POST requests
            const csrfResponse = await fetch("/libs/granite/csrf/token.json");
            const csrfData = await csrfResponse.json();

            const response = await fetch("/bin/submitStudentRecord", {
                method: "POST",
                headers: {
                    "Content-Type": "application/x-www-form-urlencoded",
                    "CSRF-Token": csrfData.token
                },
                body: formData.toString()
            });

            const result = await response.json();

            if (result.success) {
                appendRowToTable(result);
                form.reset();
            } else {
                alert("Error: " + (result.message || "Could not save record."));
            }
        } catch (error) {
            console.error("Submission failed:", error);
        }
    });

    function appendRowToTable(data) {
        const row = document.createElement("tr");
        row.innerHTML = `
            <td>${escapeHtml(data.fullName)}</td>
            <td>${escapeHtml(data.email)}</td>
            <td>${escapeHtml(data.rollNumber)}</td>
            <td>${escapeHtml(data.dob)}</td>
            <td>${escapeHtml(data.course)}</td>
        `;
        tableBody.appendChild(row);
    }

    function escapeHtml(text) {
        const div = document.createElement("div");
        div.textContent = text || "";
        return div.innerHTML;
    }
});
