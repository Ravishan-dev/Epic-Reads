window.addEventListener("load", async () => {
  Notiflix.Loading.pulse("Please Wait...", {
    clickToClose: false,
    svgColor: "#0284c7",
  });

  await loadCities();
});

async function loadCities() {
  try {
    const response = await fetch("api/data/cities", {
      signal: AbortSignal.timeout(15000),
    });

    if (response.ok) {
      const data = await response.json();
      console.log(data);
      const citySelect = document.getElementById("accountCity");

      data.cities.forEach((city) => {
        const option = document.createElement("option");
        option.value = city.id;
        option.innerHTML = city.name;
        citySelect.appendChild(option);
      });
    } else {
      Notiflix.Notify.failure("Data loading failed", {
        posision: "center-top",
      });
    }
  } catch (error) {
    Notiflix.Notify.failure(error.message, {
      posision: "center-top",
    });
  } finally {
    Notiflix.Loading.remove(1000);
  }
}
