async function sellerLogin() {
  Notiflix.Loading.pulse("Wait...", {
    clickToClose: false,
    svgColor: "#0284c7",
  });

  const email = document.getElementById("loginEmail");
  const password = document.getElementById("loginPassword");
  const rememberme = document.getElementById("rememberMe");

  const seller = {
    companyEmail: email.value,
    password: password.value,
    rememberme: rememberme.checked,
  };

  try {
    const response = await fetch("api/seller/login", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(seller),
    });

    if (response.ok) {
      const data = await response.json();
      if (data.status) {
        // UI-only flag used to expose the seller dashboard link after login.
        localStorage.setItem("sellerSession", "true");
        Notiflix.Report.success("EPICREADS", data.message, "Okay", () => {
          window.location = "seller-dashboard.html";
        });
      } else {
        Notiflix.Notify.failure(data.message, {
          posision: "center-top",
        });
      }
    } else {
      Notiflix.Notiflix.failure("Login Failed", {
        posision: "center-top",
      });
    }
  } catch (e) {
    Notiflix.Notify.failure(e.message, {
      posision: "center-top",
    });
  } finally {
    Notiflix.Loading.remove(1000);
  }
}
