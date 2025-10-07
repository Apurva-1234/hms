// assets/scripts/register.js

document.getElementById('register-form').addEventListener('submit', async (e) => {
    e.preventDefault();

    const name = document.getElementById('reg-name').value;
    const email = document.getElementById('reg-email').value;
    const password = document.getElementById('reg-password').value;
    const confirmPassword = document.getElementById('reg-confirm-password').value;

    if(password !== confirmPassword) {
        alert("Passwords do not match!");
        return;
    }

    try {
        const response = await fetch('http://localhost:8080/api/users/register', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ name, email, password })
        });

        if(response.ok) {
            alert('Registered successfully! Login now.');
            window.location.href = 'login.html';
        } else {
            const err = await response.json();
            alert('Error: ' + err.message);
        }
    } catch(err) {
        console.error(err);
        alert('Network error');
    }
});
