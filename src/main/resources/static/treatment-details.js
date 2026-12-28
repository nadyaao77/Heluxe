document.addEventListener("DOMContentLoaded", loadTreatmentDetails);

async function loadTreatmentDetails() {
    const treatmentDetails = document.getElementById("treatment-details");
    const message = document.getElementById("message");
    const treatmentName = document.getElementById("treatment-name");

    const treatmentId = window.location.pathname.split("/").pop();

    try {
        const response = await fetch(`/api/treatments/${treatmentId}`);

        if (response.status === 404) {
            message.textContent = "Behandlingen kunne ikke findes.";
            treatmentName.textContent = "Behandlingen blev ikke fundet";
            return;
        }

        if (!response.ok) {
            throw new Error("Kunne ikke hente behandlingen");
        }

        const treatment = await response.json();

        treatmentName.textContent = treatment.name;

        const price = document.createElement("p");
        price.textContent = `Pris: ${treatment.price} kr.`;

        const duration = document.createElement("p");
        duration.textContent = `Varighed: ${treatment.duration} minutter`;

        const description = document.createElement("p");
        description.textContent = treatment.detailedDescription;

        treatmentDetails.appendChild(price);
        treatmentDetails.appendChild(duration);
        treatmentDetails.appendChild(description);

    } catch (error) {
        message.textContent = "Behandlingen kunne ikke hentes. Prøv igen senere.";
    }
}