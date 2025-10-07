// Show toast message
function showToast(message, type = 'success') {
    const toast = document.getElementById('toast');
    toast.textContent = message;
    toast.className = 'fixed top-5 right-5 px-4 py-2 rounded-lg shadow-lg text-white';
    if (type === 'success') toast.style.backgroundColor = '#16a34a'; // green
    if (type === 'error') toast.style.backgroundColor = '#dc2626'; // red
    toast.classList.remove('hidden');

    setTimeout(() => {
        toast.classList.add('hidden');
    }, 3000);
}

// ----- LOGIN -----
const loginBtn = document.getElementById('login-btn');
if (loginBtn) {
    loginBtn.addEventListener('click', () => {
        const email = document.getElementById('login-email').value.trim();
        const password = document.getElementById('login-password').value.trim();

        if (!email || !password) {
            showToast('All fields are required!', 'error');
            return;
        }

        // Simulate login success
        showToast('Login successful!');
        setTimeout(() => {
            window.location.href = 'doctor.html'; // just demo, redirect to doctor
        }, 1000);
    });
}

// ----- REGISTER -----
const registerBtn = document.getElementById('register-btn');
if (registerBtn) {
    registerBtn.addEventListener('click', () => {
        const name = document.getElementById('reg-name').value.trim();
        const email = document.getElementById('reg-email').value.trim();
        const password = document.getElementById('reg-password').value.trim();
        const confirm = document.getElementById('reg-confirm-password').value.trim();

        if (!name || !email || !password || !confirm) {
            showToast('All fields are required!', 'error');
            return;
        }

        if (password !== confirm) {
            showToast('Passwords do not match!', 'error');
            return;
        }

        // Simulate register success
        showToast('Registration successful!');
        setTimeout(() => {
            window.location.href = 'login.html';
        }, 1000);
    });
}

// ----- PRESCRIPTION FORM -----
const prescriptionBtn = document.getElementById('prescription-btn');
if (prescriptionBtn) {
    prescriptionBtn.addEventListener('click', () => {
        const patient = document.getElementById('presc-patient').value.trim();
        const details = document.getElementById('presc-details').value.trim();

        if (!patient || !details) {
            showToast('Please fill all prescription fields!', 'error');
            return;
        }

        showToast(`Prescription added for ${patient}`);
        // Clear fields
        document.getElementById('presc-patient').value = '';
        document.getElementById('presc-details').value = '';
    });
}

// ----- ADD MORE FORM VALIDATIONS HERE -----
// For appointment booking, patient dashboard, receptionist forms, etc.
// You can reuse showToast('message','type') for any validation feedback.
