window.addEventListener("load", async () => {
  Notiflix.Loading.pulse("Please Wait...", {
    clickToClose: false,
    svgColor: "#0284c7",
  });

  await loadCategories();
});

async function loadCategories() {
  Notiflix.Loading.pulse("Please Wait...", {
    clickToClose: false,
    svgColor: "#0284c7",
  });

  try {
    const response = await fetch("api/books");

    if (response.ok) {
      const data = await response.json();
      const categorySelect = document.getElementById("newBookCategory");

      data.categories.forEach((category) => {
        const option = document.createElement("option");
        option.value = category.id;
        option.innerHTML = category.value;
        categorySelect.appendChild(option);
      });
    } else {
      Notiflix.Notify.failure("Something went wrong... Please try again", {
        position: "center-top",
      });
    }
  } catch (error) {
    Notiflix.Notify.failure(error.message, {
      position: "center-top",
    });
  } finally {
    Notiflix.Loading.remove(1000);
  }
}
