const api = "http://localhost:8080";

// Form inputs and buttons
const regName = document.getElementById("regName");
const regEmail = document.getElementById("regEmail");
const regPassword = document.getElementById("regPassword");
const btn = document.getElementById("register");
const loginBtn = document.getElementById("login");
const loginEmail = document.getElementById("loginEmail");
const loginPassword = document.getElementById("loginPassword");

// Layout sections and other UI elements
const authSection = document.getElementById("authSection");
const courseSection = document.getElementById("courseSection");
const logoutBtn = document.getElementById("logoutBtn");
const registerForm = document.getElementById("registerForm");
const loginForm = document.getElementById("loginForm");
const searchBox = document.getElementById("searchBox");
const courseTable = document.getElementById("courseTable");
const enrolledList = document.getElementById("enrolledList");

let studentID = localStorage.getItem("studentId");
console.log("Stored studentId:", studentID);

loginBtn.addEventListener("click", async () => {
    try {
        const response = await fetch(`${api}/students/login`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                email: loginEmail.value,
                password: loginPassword.value
            })
        });

        if (!response.ok) {
            console.error("Login failed with status:", response.status);
            alert("Login failed. Please check your credentials.");
            return;
        }

        const data = await response.json();
        console.log("Login response:", data);

        // Keep local state and storage in sync
        studentID = data.email;
        localStorage.setItem("studentId", studentID);

        showCourses();
    } catch (error) {
        console.error("Error during login:", error);
        alert("An unexpected error occurred during login.");
    }
});

btn.addEventListener("click", async () => {
    try {
        const response = await fetch(`${api}/students/register`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                name: regName.value,
                email: regEmail.value,
                password: regPassword.value
            })
        });

        if (!response.ok) {
            console.error("Registration failed with status:", response.status);
            alert("Registration failed. Please try again.");
            return;
        }

        const data = await response.json();
        console.log("Registration response:", data);

        // After successful registration, show the login form
        showLogin();
    } catch (error) {
        console.error("Error during registration:", error);
        alert("An unexpected error occurred during registration.");
    }
});

async function loadCourses() {
    try {
        const response = await fetch(`${api}/course/all`, {
            method: "GET",
            headers: {
                "Content-Type": "application/json"
            }
        });

        if (!response.ok) {
            console.error("Failed to load courses with status:", response.status);
            alert("Unable to load courses at the moment.");
            return;
        }

        const data = await response.json();
        console.log("Courses:", data);

        // Clear existing rows so results stay in sync
        if (courseTable) {
            courseTable.innerHTML = "";
        }

        const searchTerm = (searchBox?.value || "").trim().toLowerCase();

        data
            .filter(element => {
                if (!searchTerm) return true;
                const nameMatch = element.name?.toLowerCase().includes(searchTerm);
                const instructorMatch = element.instructor?.toLowerCase().includes(searchTerm);
                return nameMatch || instructorMatch;
            })
            .forEach(element => {
                const row = document.createElement("tr");

                row.innerHTML = `
                <td>${element.name}</td>
                <td>${element.instructor}</td>
                <td>${element.duration}</td>
                <td>${element.status}</td>
                <td>
                    <button onclick="enrollment(${element.id})">Enroll</button>
                </td>
                `;

                courseTable.appendChild(row);
            });
    } catch (error) {
        console.error("Error while loading courses:", error);
        alert("An unexpected error occurred while loading courses.");
    }
}

async function enrollment(courseId) {
    if (!studentID) {
        alert("Please login before enrolling in a course.");
        return;
    }

    try {
        const response = await fetch(`${api}/enrollment/create`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                studentEmail: studentID,
                courseId: courseId
            })
        });

        if (!response.ok) {
            console.error("Enrollment failed with status:", response.status);
            alert("Enrollment failed. Please try again.");
            return;
        }

        const data = await response.json();
        console.log("Enrollment response:", data);

        // Optionally reflect enrollment in the UI if backend returns details
        // Here we just reload courses / enrolled list hook if needed in future
        // loadEnrollments(); // if you implement such an endpoint later
    } catch (error) {
        console.error("Error during enrollment:", error);
        alert("An unexpected error occurred during enrollment.");
    }
}

if(studentID){
    showCourses();
}



function showCourses() {
    authSection.style.display = "none";
    courseSection.style.display = "block";
    logoutBtn.style.display = "inline";
    loadCourses();
}

function showRegister() {
    registerForm.style.display = "block";
    loginForm.style.display = "none";
}

function showLogin() {
    loginForm.style.display = "block";
    registerForm.style.display = "none";
}

function logout() {
    // Clear local storage and in-memory state
    localStorage.removeItem("studentId");
    studentID = null;

    // Reset UI back to auth view
    authSection.style.display = "block";
    courseSection.style.display = "none";
    logoutBtn.style.display = "none";

    // Optional: clear forms and tables so everything is in a clean state
    if (regName) regName.value = "";
    if (regEmail) regEmail.value = "";
    if (regPassword) regPassword.value = "";
    if (loginEmail) loginEmail.value = "";
    if (loginPassword) loginPassword.value = "";
    if (searchBox) searchBox.value = "";
    if (courseTable) courseTable.innerHTML = "";
    if (enrolledList) enrolledList.innerHTML = "";
}


