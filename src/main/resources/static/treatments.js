console.log("treatments.js er indlæst!");
document.addEventListener("DOMContentLoaded", loadTreatments);

async function loadTreatments() {
    const treatmentList = document.getElementById("treatment-list");
    const message = document.getElementById("message");

    try {
        const response = await fetch("/api/treatments");

        if (!response.ok) {
            throw new Error("Kunne ikke hente behandlingerne");
        }

        const treatments = await response.json();


        if (treatments.length === 0) {
            message.textContent =
                "Der er ingen behandlinger at vise lige nu.";
            return;
        }

        treatments.forEach(treatment => {
            const card = document.createElement("div");

            const name = document.createElement("h2");
            name.textContent = treatment.name;

            const description = document.createElement("p");
            description.textContent = treatment.description;

            const price = document.createElement("p");
            price.textContent = `Pris: ${treatment.price} kr.`;

            const duration = document.createElement("p");
            duration.textContent =
                `Varighed: ${treatment.duration} minutter`;

            const detailsLink = document.createElement("a");
            detailsLink.textContent = "Læs mere";
            detailsLink.href = `/behandlinger/${treatment.id}`;

            card.appendChild(name);
            card.appendChild(description);
            card.appendChild(price);
            card.appendChild(duration);
            treatmentList.appendChild(card);
            card.appendChild(detailsLink);
        });

    } catch (error) {
        message.textContent =
            "Behandlingerne kunne ikke hentes, prøv igen.";
    }
}
