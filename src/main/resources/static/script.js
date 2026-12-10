let allParkingHistory = [];
// Load parking summary
async function loadParkingSummary() {
    const response = await fetch("/api/parking/summary");
    const data = await response.json();

    document.getElementById("totalSlots").textContent = data.totalSlots;
    document.getElementById("availableSlots").textContent = data.availableSlots;
    document.getElementById("occupiedSlots").textContent = data.occupiedSlots;
}

// Load parking slots
async function loadParkingSlots() {
    const response = await fetch("/api/parking/slots");
    const slots = await response.json();

    const container = document.getElementById("parkingSlots");
    container.innerHTML = "";

    slots.forEach(slot => {
        const slotElement = document.createElement("div");

        slotElement.className = slot.occupied
            ? "slot occupied"
            : "slot available";

        // Car icon
        const icon = document.createElement("div");
        icon.textContent = "🚗";
        icon.style.fontSize = "30px";

        // Slot number
        const slotName = document.createElement("h3");
        slotName.textContent = slot.slotId;

        // Slot status
        const status = document.createElement("p");
        status.textContent = slot.occupied ? "Occupied" : "Available";

        // Add elements to slot card
        slotElement.appendChild(icon);
        slotElement.appendChild(slotName);
        slotElement.appendChild(status);

        // Apply status colors
        if (slot.occupied) {
            slotElement.style.backgroundColor = "#fff0f0";
            slotElement.style.color = "#c03939";
            slotElement.style.border = "1px solid #f3cccc";
        } else {
            slotElement.style.backgroundColor = "#e7f7ed";
            slotElement.style.color = "#188348";
            slotElement.style.border = "1px solid #c4ebd1";
        }

        container.appendChild(slotElement);
    });
}

// Park a vehicle
async function parkVehicle() {
    const vehicleNumber = document
        .getElementById("vehicleNumber")
        .value.trim()
        .toUpperCase();

    if (!vehicleNumber) {
        showMessage("Please enter a vehicle number.");
        return;
    }

    const response = await fetch(
        "/api/parking/park?vehicleNumber=" + encodeURIComponent(vehicleNumber),
        { method: "POST" }
    );

    const message = await response.text();

    showMessage(message);

    await refreshDashboard();
}

// Release a vehicle
async function releaseVehicle() {
    const vehicleNumber = document
        .getElementById("vehicleNumber")
        .value.trim()
        .toUpperCase();

    if (!vehicleNumber) {
        showMessage("Please enter a vehicle number.");
        return;
    }

    const response = await fetch(
        "/api/parking/release?vehicleNumber=" + encodeURIComponent(vehicleNumber),
        { method: "POST" }
    );

    const message = await response.text();

    showMessage(message);

    await refreshDashboard();
}

// Display messages
function showMessage(message) {
    document.getElementById("message").textContent = message;
}

// Format date and time
function formatDateTime(dateTime) {
    if (!dateTime) {
        return "-";
    }

    return new Date(dateTime).toLocaleString("en-IN", {
        day: "2-digit",
        month: "short",
        year: "numeric",
        hour: "2-digit",
        minute: "2-digit",
        hour12: true
    });
}


// Load parking history
async function loadParkingHistory() {
    const response = await fetch("/api/parking/history");
    allParkingHistory = await response.json();

    displayParkingHistory(allParkingHistory);
}

// Display parking history
function displayParkingHistory(history) {
    const container = document.getElementById("parkingHistory");
    container.innerHTML = "";

    if (history.length === 0) {
        container.textContent = "No parking records found.";
        return;
    }

    const table = document.createElement("table");

    const headers = [
        "Vehicle Number",
        "Slot",
        "Entry Time",
        "Exit Time",
        "Parking Fee"
    ];

    const headerRow = document.createElement("tr");

    headers.forEach(header => {
        const th = document.createElement("th");
        th.textContent = header;
        headerRow.appendChild(th);
    });

    table.appendChild(headerRow);

    history.forEach(record => {
        const row = document.createElement("tr");

        const values = [
            record.vehicleNumber,
            record.slotId,
            formatDateTime(record.entryTime),
            record.exitTime
                ? formatDateTime(record.exitTime)
                : "Currently Parked",
            record.parkingFee == null ? "-" : "Rs. " + record.parkingFee
        ];

        values.forEach((value, index) => {
            const td = document.createElement("td");
            td.textContent = value;

            if (index === 3 && !record.exitTime) {
                td.classList.add("currently-parked");
            }

            if (index === 4 && record.parkingFee != null) {
                td.classList.add("parking-fee");
            }

            row.appendChild(td);
        });

        table.appendChild(row);
    });

    container.appendChild(table);
}

// Search parking history by vehicle number
function filterParkingHistory() {
    const searchValue = document
        .getElementById("historySearch")
        .value.trim()
        .toUpperCase();

    const filteredHistory = allParkingHistory.filter(record =>
        record.vehicleNumber.toUpperCase().includes(searchValue)
    );

    displayParkingHistory(filteredHistory);
}

// Clear parking history search
function clearHistorySearch() {
    document.getElementById("historySearch").value = "";
    displayParkingHistory(allParkingHistory);
}


// Refresh all dashboard sections
async function refreshDashboard() {
    await loadParkingSummary();
    await loadParkingSlots();
    await loadParkingHistory();
}

// Load dashboard when page opens
document.addEventListener("DOMContentLoaded", refreshDashboard);
