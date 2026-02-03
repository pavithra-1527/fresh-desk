const API_URL = "http://localhost:8082/tickets";

// CREATE or UPDATE
function createOrUpdateTicket() {
    const id = document.getElementById("ticketId").value;
    const subject = document.getElementById("subject").value;
    const status = document.getElementById("status").value;
    const priority = document.getElementById("priority").value;

    const ticket = { subject, status, priority };

    if (id === "") {
        // CREATE
        fetch(API_URL, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(ticket)
        })
        .then(() => {
            alert("Ticket Created");
            clearForm();
            loadTickets();
        });
    } else {
        // UPDATE
        fetch(`${API_URL}/${id}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(ticket)
        })
        .then(() => {
            alert("Ticket Updated");
            clearForm();
            loadTickets();
        });
    }
}

// LOAD
function loadTickets() {
    fetch(API_URL)
        .then(res => res.json())
        .then(data => {
            const table = document.getElementById("ticketTable");
            table.innerHTML = "";

            data.forEach(ticket => {
                table.innerHTML += `
                <tr>
                    <td>${ticket.id}</td>
                    <td>${ticket.subject}</td>
                    <td>${ticket.status}</td>
                    <td>${ticket.priority}</td>
                    <td>
                        <button class="edit" onclick="editTicket(${ticket.id}, '${ticket.subject}', '${ticket.status}', '${ticket.priority}')">Edit</button>
                        <button class="delete" onclick="deleteTicket(${ticket.id})">Delete</button>
                    </td>
                </tr>`;
            });
        });
}

// EDIT (THIS WAS MISSING / WRONG BEFORE)
function editTicket(id, subject, status, priority) {
    document.getElementById("ticketId").value = id;
    document.getElementById("subject").value = subject;
    document.getElementById("status").value = status;
    document.getElementById("priority").value = priority;
}

// DELETE
function deleteTicket(id) {
    fetch(`${API_URL}/${id}`, { method: "DELETE" })
        .then(() => {
            alert("Ticket Deleted");
            loadTickets();
        });
}

// CLEAR
function clearForm() {
    document.getElementById("ticketId").value = "";
    document.getElementById("subject").value = "";
    document.getElementById("status").value = "";
    document.getElementById("priority").value = "";
}
