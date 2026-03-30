document.getElementById('btnIngresar').addEventListener('click', () => {
    const user = document.getElementById('usuario').value;
    const pass = document.getElementById('clave').value;
    const mensajeError = document.getElementById('mensajeError');

    // URL según requerimiento [cite: 34]
    fetch(`http://localhost:8081/tp/login.php?user=${user}&pass=${pass}`)
        .then(response => response.json())
        .then(data => {
            if (data.respuesta === "OK") { // [cite: 33]
                window.location.href = "lista.html"; // [cite: 40]
            } else {
                mensajeError.innerText = data.mje; // [cite: 39]
            }
        })
        .catch(() => mensajeError.innerText = "Error de conexión con el servidor");
});