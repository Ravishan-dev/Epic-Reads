async function signup() {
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
        alert("Account Created Please Log In");
        window.location = "login.html";
      } else {
        console.log(user);
        alert(data.message);
      }
    } else {
      console.log("Response Not OK");
      alert("Account Creation Failed");
    }
  } catch (e) {
    alert("Sign Up Failed Please Try Again" + e);
  }
}
