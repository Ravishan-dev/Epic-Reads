async function createSellerAccount() {
  Notiflix.Loading.pulse("Wait...", {
    clickToClose: false,
    svgColor: "#0284c7",
  });

  const cName = document.getElementById("companyName");
  const cEmail = document.getElementById("companyEmail");
  const cMobile = document.getElementById("companyMobile");
  const password = document.getElementById("registerPassword");
  const confirm = document.getElementById("confirmRegisterPassword");

  const seller = {
    companyName: cName.value,
    companyEmail: cEmail.value,
    companyMobile: cMobile.value,
    password: password.value,
    confirm: confirm.value,
  };

  try {
    const response = await fetch("api/seller/sign-up", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(seller),
    });

    if (response.ok) {
      const data = await response.json();
      if (data.status) {
        Notiflix.Report.success("EPIC READS", data.message, "Okay", () => {
          window.location = "seller-login.html";
        });
      } else {
        Notiflix.Notify.failure(data.message, {
          position: "center-top",
        });
      }
    } else {
      Notiflix.Notify.failure("Account Creation Faild", {
        position: "center-top",
      });
    }
  } catch (e) {
    Notiflix.Notify.failure(e.message, {
      position: "center-top",
    });
  } finally {
    Notiflix.Loading.remove(1000);
  }
}
