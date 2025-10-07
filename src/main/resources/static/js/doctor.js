window.addEventListener('DOMContentLoaded', async () => {
    const user = JSON.parse(localStorage.getItem('user'));
    if (!user || user.role !== 'DOCTOR') {
        window.location.href = '/login.html';
        return;
    }

    // Load appointments
    const appointmentsDiv = document.getElementById('appointments');
    const response = await fetch(`/api/appointments/doctor/${user.id}`);
    const appointments = await response.json();

    if (appointments.length === 0) appointmentsDiv.innerHTML = '<p>No appointments</p>';
    else {
        appointmentsDiv.innerHTML = appointments.map(a => `
            <div class="card">
                <strong>Patient:</strong> ${a.patient.name} <br>
                <strong>Date:</strong> ${new Date(a.appointmentTime).toLocaleString()}
            </div>
        `).join('');
    }

    // Handle prescription form
    const form = document.getElementById('prescriptionForm');
    const patientSelect = document.getElementById('patientSelect');

    // Load patients
    const patientsRes = await fetch('/api/patients');
    const patients = await patientsRes.json();
    patientSelect.innerHTML = patients.map(p => `<option value="${p.id}">${p.name}</option>`).join('');

    form.addEventListener('submit', async (e) => {
        e.preventDefault();
        const description = form.description.value;
        const patientId = form.patientSelect.value;

        const res = await fetch('/api/prescriptions', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                doctorId: user.id,
                patientId: patientId,
                description: description
            })
        });

        if (res.ok) {
            alert('Prescription saved!');
            form.description.value = '';
        } else {
            const err = await res.json();
            alert('Error: ' + err.message);
        }
    });
});
