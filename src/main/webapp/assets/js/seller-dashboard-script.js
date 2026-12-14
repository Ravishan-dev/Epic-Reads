window.addEventListener("load", async () => {
  Notiflix.Loading.pulse("Please Wait...", {
    clickToClose: false,
    svgColor: "#0284c7",
  });

  await loadCategories();
});

async function saveBook() {
  Notiflix.Loading.pulse("Please Wait...", {
    clickToClose: false,
    svgColor: "#0284c7",
  });

  const title = document.getElementById("newBookTitle");
  const author = document.getElementById("newBookAuthor");
  const isbn = document.getElementById("newBookIsbn");
  const price = document.getElementById("newBookPrice");
  const category = document.getElementById("newBookCategory");
  const description = document.getElementById("newBookDescription");
  const qty = document.getElementById("newBookStock");

  const book = {
    tittle: title.value,
    author: author.value,
    isbn: isbn.value,
    description: description.value,
    Qty: qty.value,
    price: price.value,
    categoryId: category.value,
  };

  try {
    const response = await fetch("api/books/save-book", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(book),
    });

    if (response.ok) {
      const data = await response.json();

      if (data.status) {
        Notiflix.Report.success("EPIC READS", data.message, "Okay", () => {
          window.location.href = "seller-dashboard.html";
        });
      } else {
        Notiflix.Notiflix.failure(data.message, {
          position: "center-top",
        });
      }
    } else {
      Notiflix.Notify.failure("Something went wrong Internal Server Error", {
        position: "center-top",
      });

      console.log(response);
    }
  } catch (error) {
    Notiflix.Notify.failure("Something went wrong" + error.message, {
      position: "center-top",
    });
  } finally {
    Notiflix.Loading.remove(1000);
  }
}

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
