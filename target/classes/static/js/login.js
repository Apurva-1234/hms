// assets/scripts/login.js

document.getElementById('login-form').addEventListener('submit', async (e) => {
    e.preventDefault();

    const email = document.getElementById('login-email').value;
    const password = document.getElementById('login-password').value;

    try {
        const response = await fetch('http://localhost:8080/api/users/login', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ email, password })
        });

        if(response.ok) {
            const data = await response.json();
            const role = data.role;

            if(role === 'ADMIN') window.location.href = 'admin-dashboard.html';
            else if(role === 'DOCTOR') window.location.href = 'doctor-dashboard.html';
            else window.location.href = 'patient-dashboard.html';
        } else {
            alert('Invalid credentials');
        }
    } catch(err) {
        console.error(err);
        alert('Network error');
    }
});
