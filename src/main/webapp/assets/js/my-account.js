window.addEventListener("load", async () => {
  Notiflix.Loading.pulse("Please Wait...", {
    clickToClose: false,
    svgColor: "#0284c7",
  });

  await loadCities();
  await fetchUserData();
});

async function updateProfile() {
  Notiflix.Loading.pulse("Please wait...", {
    clickToClose: false,
    svgColor: "#0284c7",
  });

  const firstName = document.getElementById("firstName");
  const lastName = document.getElementById("lastName");
  const email = document.getElementById("email");
  const mobile = document.getElementById("phone");
  const lineOne = document.getElementById("lineOne");
  const lineTwo = document.getElementById("lineTwo");
  const cityId = document.getElementById("accountCity");
  const postalCode = document.getElementById("postalCode");

  const user = {
    firstName: firstName.value,
    lastName: lastName.value,
    email: email.value,
    mobile: mobile.value,
    lineOne: lineOne.value,
    lineTwo: lineTwo.value,
    cityId: cityId.value,
    postalCode: postalCode.value,
  };

  try {
    const response = await fetch("api/profiles/update-profile", {
      method: "PUT",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(user),
    });

    if (response.ok) {
      const data = await response.json();
      if (data.status) {
        Notiflix.Report.success("EPIC READS", data.message, "Okay", () => {
          window.location = "my-account.html";
        });
      } else {
        Notiflix.Notify.failure(data.message, {
          posision: "center-top",
        });
      }
    } else {
      Notiflix.Notify.failure("Profile update failed", {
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
