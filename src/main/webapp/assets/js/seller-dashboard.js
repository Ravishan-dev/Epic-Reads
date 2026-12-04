(function () {
  "use strict";

  const sections = document.querySelectorAll(".seller-section");
  const navLinks = document.querySelectorAll("[data-section]");
  const pageTitle = document.getElementById("pageTitle");
  const titles = {
    overview: "Good morning, Alex ✦",
    orders: "Manage your orders",
    inventory: "Your book listings",
    account: "Your account",
  };

  function showSection(name) {
    sections.forEach((section) =>
      section.classList.toggle("active", section.id === name),
    );
    document
      .querySelectorAll(".seller-nav-link[data-section]")
      .forEach((link) =>
        link.classList.toggle("active", link.dataset.section === name),
      );
    if (pageTitle) pageTitle.textContent = titles[name] || titles.overview;
    window.scrollTo({ top: 0, behavior: "smooth" });
  }

  navLinks.forEach((link) =>
    link.addEventListener("click", (event) => {
      if (link.tagName === "A") event.preventDefault();
      showSection(link.dataset.section);
      document.getElementById("sellerSidebar").classList.remove("open");
    }),
  );

  document
    .querySelectorAll("[data-section-target]")
    .forEach((link) =>
      link.addEventListener("click", () =>
        showSection(link.dataset.sectionTarget),
      ),
    );
  document
    .getElementById("sidebarToggle")
    .addEventListener("click", () =>
      document.getElementById("sellerSidebar").classList.toggle("open"),
    );

  const orderSearch = document.getElementById("orderSearch");
  let orderFilter = "all";
  function filterOrders() {
    const query = orderSearch.value.toLowerCase();
    document.querySelectorAll("#ordersTable tr").forEach((row) => {
      row.hidden =
        (orderFilter !== "all" && row.dataset.status !== orderFilter) ||
        !row.textContent.toLowerCase().includes(query);
    });
  }
  orderSearch.addEventListener("input", filterOrders);
  document.querySelectorAll("[data-order-filter]").forEach((tab) =>
    tab.addEventListener("click", () => {
      document
        .querySelectorAll("[data-order-filter]")
        .forEach((item) => item.classList.remove("active"));
      tab.classList.add("active");
      orderFilter = tab.dataset.orderFilter;
      filterOrders();
    }),
  );

  const bookSearch = document.getElementById("bookSearch");
  bookSearch.addEventListener("input", () => {
    const query = bookSearch.value.toLowerCase();
    document
      .querySelectorAll(".inventory-item")
      .forEach((item) =>
        item.classList.toggle("d-none", !item.dataset.book.includes(query)),
      );
  });

  const modal = new bootstrap.Modal(document.getElementById("addBookModal"));
  document
    .querySelectorAll("[data-open-add-book]")
    .forEach((button) => button.addEventListener("click", () => modal.show()));
  document.getElementById("saveBook").addEventListener("click", () => {
    modal.hide();
  });

  document
    .getElementById("addBookModal")
    .addEventListener("hidden.bs.modal", () => {
      document
        .querySelectorAll(
          "#newBookTitle, #newBookAuthor, #newBookIsbn, #newBookPrice, #newBookDescription, #newBookStock",
        )
        .forEach((input) => {
          input.value = "";
        });
    });
  const accountInputs = document.querySelectorAll(".account-input");
  const accountActions = document.getElementById("accountActions");
  document.getElementById("editAccount").addEventListener("click", () => {
    accountInputs.forEach((input) => {
      input.disabled = false;
    });
    accountActions.classList.remove("d-none");
    document.getElementById("sellerName").focus();
  });
  document.getElementById("cancelAccount").addEventListener("click", () => {
    accountInputs.forEach((input) => {
      input.disabled = true;
    });
    accountActions.classList.add("d-none");
  });
  document.getElementById("accountForm").addEventListener("submit", (event) => {
    event.preventDefault();
    accountInputs.forEach((input) => {
      input.disabled = true;
    });
    accountActions.classList.add("d-none");
  });
})();
