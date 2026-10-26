window.addEventListener("load", async () => {
  Notiflix.Loading.pulse("Wait...", {
    clickToClose: false,
    svgColor: "#0284c7",
  });
  try {
    await loadCategories();
  } finally {
    Notiflix.Loading.remove(1000);
  }
});

async function addBook() {
  Notiflix.Loading.pulse("Wait...", {
    clickToClose: false,
    svgColor: "#0284c7",
  });

  const tittle = document.getElementById("bookTitle");
  const isbn = document.getElementById("bookIsbn");
  const dec = document.getElementById("bookDescription");
  const author = document.getElementById("bookAuthor");
  const price = document.getElementById("bookPrice");
  const qty = document.getElementById("bookQty");
  const category = document.getElementById("bookCategory");

  const book = {
    tittle: tittle.value,
    isbn: isbn.value,
    description: dec.value,
    author: author.value,
    price: price.value,
    Qty: qty.value,
    categoryId: category.value,
  };

  try {
    const response = await fetch("api/books/add-book", {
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
          window.location = "index.html";
        });
      } else {
        Notiflix.Notify.failure(data.message, {
          posision: "center-top",
        });
      }
    } else {
      Notiflix.Notiflix.failure("Book Entry Failed!! Please Try Again", {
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

async function loadCategories() {
  try {
    const response = await fetch("api/books/load-categories", {
      method: "GET",
      headers: {
        "Content-Type": "application/json",
      },
    });

    if (response.ok) {
      const data = await response.json();
      const categorySelect = document.getElementById("bookCategory");
      data.categories.forEach((category) => {
        const option = document.createElement("option");
        option.value = category.id;
        option.innerHTML = category.value;
        categorySelect.appendChild(option);
      });
    } else {
      Notiflix.Notify.failure("categorys Loading Failed", {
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
