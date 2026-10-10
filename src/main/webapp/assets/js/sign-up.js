async function signup() {
  Notiflix.Loading.pulse("Wait...", {
    clickToClose: false,
    svgColor: "#0284c7",
  });

  const first = document.getElementById("first");
  const last = document.getElementById("last");
  const email = document.getElementById("email");
  const password = document.getElementById("password");
  const confirm = document.getElementById("confirm");
  const terms = document.getElementById("terms");

  const user = {
    firstName: first.value,
    lastName: last.value,
    email: email.value,
    password: password.value,
    confirm: confirm.value,
    terms: terms.checked,
  };

  try {
    const response = await fetch("api/users/sign-up", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(user),
    });

    if (response.ok) {
      const data = await response.json();
      if (data.status) {
        Notiflix.Report.success("EPIC READS", data.message, "Okay", () => {
          window.location = "login.html";
        });
      } else {
        Notiflix.Notify.failure(data.message, {
          position: "center-top",
        });
      }
    } else {
      Notiflix.Notify.failure("Account Creation Failed", {
        position: "center-top",
      });
    }
  } catch (e) {
    alert("Sign Up Failed Please Try Again" + e);
  } finally {
    Notiflix.Loading.remove(1000);
  }
}
