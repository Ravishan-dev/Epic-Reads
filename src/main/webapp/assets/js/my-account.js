window.addEventListener("load", async () => {
  Notiflix.Loading.pulse("Please Wait...", {
    clickToClose: false,
    svgColor: "#0284c7",
  });

  await loadCities();
  await fetchUserData();
});

async function fetchUserData() {
  try {
    const response = await fetch("api/profiles/user-profile");

    if (response.ok) {
      const data = await response.json();
      console.log(data);
      document.getElementById("firstName").value = data.user.firstName;
      document.getElementById("lastName").value = data.user.lastName;
      document.getElementById("email").value = data.user.email;
      document.getElementById("phone").value = data.user.mobile
        ? data.user.mobile
        : "";
      document.getElementById("lineOne").value = data.user.lineOne
        ? data.user.lineOne
        : "";
      document.getElementById("lineTwo").value = data.user.lineTwo
        ? data.user.lineTwo
        : "";
      document.getElementById("accountCity").value = data.user.cityId
        ? data.user.cityId
        : 0;
      document.getElementById("postalCode").value = data.user.postalCode
        ? data.user.postalCode
        : "";
    } else {
      Notiflix.Notify.failure("Data Loading Failed", {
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

async function loadCities() {
  try {
    const response = await fetch("api/data/cities", {
      signal: AbortSignal.timeout(15000),
    });

    if (response.ok) {
      const data = await response.json();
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
