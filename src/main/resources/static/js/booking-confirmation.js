
document.addEventListener("DOMContentLoaded", async function () {

    try {
        const response = await fetch("/api/bookings/confirmation");

        if (!response.ok) {
            return;
        }

        const booking = await response.json();

        const start = new Date(booking.startTime);
        const end = new Date(booking.endTime);

        document.getElementById("booking-id").textContent =
            "#" + booking.id;

        document.getElementById("customer-name").textContent =
            booking.customerName;

        document.getElementById("treatment-name").textContent =
            booking.treatmentName;

        document.getElementById("booking-date").textContent =
            start.toLocaleDateString("da-DK", {
                day: "numeric",
                month: "long",
                year: "numeric"
            });

        document.getElementById("booking-time").textContent =
            formatTime(start) + " – " + formatTime(end);

        document.getElementById("booking-duration").textContent =
            booking.durationAtBooking + " min.";

        document.getElementById("booking-price").textContent =
            new Intl.NumberFormat("da-DK", {
                style: "currency",
                currency: "DKK"
            }).format(booking.priceAtBooking);

        document.getElementById("error-message").hidden = true;

        document.getElementById("confirmation-card").hidden = false;

    } catch (error) {
        console.error("Kunne ikke hente bookingbekræftelse:", error);
    }
});

function formatTime(date) {
    return date.toLocaleTimeString("da-DK", {
        hour: "2-digit",
        minute: "2-digit"
    });
}
