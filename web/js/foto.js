const formFoto = document.getElementById("formFoto");

const entradaFoto = document.getElementById("foto");

const botonFoto = document.getElementById("btnSubirFoto");

const mensajeFoto = document.getElementById("mensajeFoto");

const imagen = document.getElementById("imagenEstudiante");

const sinFoto = document.getElementById("sinFoto");

const formularioEstudiante = document.querySelector(
        'form[action$="/EstudianteServlet"]'
);

let subiendoFoto = false;

formFoto.addEventListener("submit", async function (evento) {

    evento.preventDefault();

    const archivo = entradaFoto.files[0];

    if (!archivo) {

        mensajeFoto.textContent = "Seleccione una fotografía.";
        return;
    }

    if (archivo.size > 2 * 1024 * 1024) {

        mensajeFoto.textContent = "La imagen supera los 2 MB.";
        return;
    }

    const datos = new FormData(formFoto);

    subiendoFoto = true;

    botonFoto.disabled = true;
    entradaFoto.disabled = true;

    mensajeFoto.textContent = "Subiendo fotografía...";

    try {

        const respuesta = await fetch(formFoto.action, {

            method: "POST",
            body: datos
        });

        if (respuesta.redirected) {

            mensajeFoto.textContent = "La sesión ha terminado.";
            return;
        }

        const mensaje = await respuesta.text();

        if (!respuesta.ok) {

            mensajeFoto.textContent = mensaje;
            mensajeFoto.style.color = "#b42318";

            return;
        }

        imagen.src = formFoto.action
                + "?opcion=temporal&t=" + Date.now();

        imagen.hidden = false;

        sinFoto.hidden = true;

        mensajeFoto.textContent = mensaje;
        mensajeFoto.style.color = "#354B29";

        formFoto.reset();

    } catch (error) {

        mensajeFoto.textContent =
                "No se pudo subir la fotografía.";

    } finally {

        subiendoFoto = false;

        botonFoto.disabled = false;
        entradaFoto.disabled = false;
    }
});

formularioEstudiante.addEventListener("submit", function (evento) {

    if (subiendoFoto || entradaFoto.files.length > 0) {

        evento.preventDefault();

        mensajeFoto.textContent =
                "Termine de subir la fotografía antes de guardar.";

        mensajeFoto.style.color = "#b42318";

        mensajeFoto.scrollIntoView();
    }
});