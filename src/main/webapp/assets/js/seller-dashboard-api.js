window.addEventListener("load", async () => {
  Notiflix.Loading.pulse("Wait...", {
    clickToClose: false,
    svgColor: "#0284c7",
  });

  try {
    await loadSellerDashboard();
  } catch (e) {
    Notiflix.Notify.failure(e.message, {
      position: "center-top",
    });
  } finally {
    Notiflix.Loading.remove(1000);
  }
});

async function loadSellerDashboard() {
  try {
    const repsponse = await fetch("api/seller/dashboard");

    if (!repsponse.ok) {
      window.location = "seller-login.html";
    } else {
      const data = await repsponse.json();
      if (!data.status) {
        Notiflix.Notify.failure(data.message, {
          position: "center-top",
        });
      }
    }
  } catch (e) {
    Notiflix.Notify.failure("Data Loading Failed", e.message, {
      position: "center-top",
    });
  }
}
