async function getWeather() {
    const city = document.getElementById("cityInput").value || "Hyderabad";
    const day = document.getElementById("dayInput").value || 1;

    const response = await fetch(`http://localhost:8080/weather/forcast?city=${city}&day=${day}`);
    const data = await response.json();

    // Current Weather
    document.getElementById("location").textContent =
        `${data.response.city}, ${data.response.region}, ${data.response.country}`;
    document.getElementById("temperature").textContent = `${data.response.temprature} °C`;
    document.getElementById("condition").textContent = data.response.condition;
    document.getElementById("extra").textContent =
        `Humidity: 80% | Wind: 10 km/h`; // Update if API provides

    // Daily Forecast
    const forecastContainer = document.getElementById("forecastContainer");
    forecastContainer.innerHTML = "";

    data.dayTemp.forEach(day => {
        const card = document.createElement("div");
        card.classList.add("forecast-card");

        card.innerHTML = `
            <h4>${day.date}</h4>
            <p class="temp">Max: ${day.maxtemp}°C</p>
            <p class="temp">Min: ${day.mintemp}°C</p>
            <p>Avg: ${day.avgtemp}°C</p>
        `;

        forecastContainer.appendChild(card);
    });
}
