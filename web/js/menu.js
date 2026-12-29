function alternarMenu(boton) {

    const submenu = document.getElementById(
        boton.getAttribute("aria-controls")
    );

    const indicador = boton.querySelector(".indicador-menu");

    submenu.hidden = !submenu.hidden;

    indicador.textContent = submenu.hidden ? "+" : "−";

    boton.setAttribute("aria-expanded", !submenu.hidden);
}