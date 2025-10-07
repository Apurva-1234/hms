window.addEventListener('DOMContentLoaded', async () => {
    const form = document.getElementById('billingForm');
    const patientSelect = document.getElementById('patientSelect');

    // Load patients
    const patientsRes = await fetch('/api/patients');
    const patients = await patientsRes.json();
    patientSelect.innerHTML = patients.map(p => `<option value="${p.id}">${p.name}</option>`).join('');

    form.addEventListener('submit', async (e) => {
        e.preventDefault();
        const amount = form.amount.value;
        const description = form.description.value;
        const patientId = form.patientSelect.value;

        const res = await fetch('/api/bills', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                patientId,
                amount,
                description
            })
        });

        if (res.ok) {
            alert('Bill created successfully!');
            form.amount.value = '';
            form.description.value = '';
        } else {
            const err = await res.json();
            alert('Error: ' + err.message);
        }
    });
});
