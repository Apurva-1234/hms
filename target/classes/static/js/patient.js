window.addEventListener('DOMContentLoaded', async () => {
    const user = JSON.parse(localStorage.getItem('user'));
    if (!user || user.role !== 'PATIENT') {
        window.location.href = '/login.html';
        return;
    }

    // Load appointments
    const appointmentsDiv = document.getElementById('appointments');
    const response = await fetch(`/api/appointments/patient/${user.id}`);
    const appointments = await response.json();

    if (appointments.length === 0) appointmentsDiv.innerHTML = '<p>No appointments</p>';
    else {
        appointmentsDiv.innerHTML = appointments.map(a => `
            <div class="card">
                <strong>Doctor:</strong> ${a.doctor.name} <br>
                <strong>Date:</strong> ${new Date(a.appointmentTime).toLocaleString()}
            </div>
        `).join('');
    }

    // Load prescriptions
    const prescriptionsDiv = document.getElementById('prescriptions');
    const presRes = await fetch(`/api/prescriptions/patient/${user.id}`);
    const prescriptions = await presRes.json();

    if (prescriptions.length === 0) prescriptionsDiv.innerHTML = '<p>No prescriptions</p>';
    else {
        prescriptionsDiv.innerHTML = prescriptions.map(p => `
            <div class="card">
                <strong>Doctor:</strong> ${p.doctor.name} <br>
                <strong>Prescription:</strong> ${p.description}
            </div>
        `).join('');
    }

    // Load bills
    const billsDiv = document.getElementById('bills');
    const billRes = await fetch(`/api/bills/patient/${user.id}`);
    const bills = await billRes.json();

    if (bills.length === 0) billsDiv.innerHTML = '<p>No bills</p>';
    else {
        billsDiv.innerHTML = bills.map(b => `
            <div class="card">
                <strong>Amount:</strong> $${b.amount} <br>
                <strong>Description:</strong> ${b.description}
            </div>
        `).join('');
    }
});
