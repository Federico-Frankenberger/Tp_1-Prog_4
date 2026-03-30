const API_URL = "http://localhost:8081/tp/lista.php";

// Cargar al iniciar
document.addEventListener('DOMContentLoaded', cargarTodos);

document.getElementById('btnBuscar').addEventListener('click', () => {
    const filtro = document.getElementById('inputBusqueda').value;
    fetch(`${API_URL}?action=BUSCAR&usuario=${filtro}`) 
        .then(res => res.json())
        .then(data => {
            if (data.length === 0) alert("No se obtuvieron resultados");
            renderizar(data);
        });
});

document.getElementById('btnVerTodos').addEventListener('click', cargarTodos);

function cargarTodos() {
    fetch(`${API_URL}?action=BUSCAR`) 
        .then(res => res.json())
        .then(data => renderizar(data));
}

function cambiarEstado(id, estado) {
    // Acción de bloquear/desbloquear 
    fetch(`${API_URL}?action=BLOQUEAR&idUser=${id}&estado=${estado}`)
        .then(res => res.json())
        .then(data => {
            if (data.respuesta === "OK") {
                cargarTodos();
            } else {
                alert("Error: " + data.mje); 
            }
        });
}

function renderizar(usuarios) {
    const cuerpo = document.getElementById('tablaCuerpo');
    cuerpo.innerHTML = "";
    usuarios.forEach(u => {
        const clase = u.bloqueado === 'Y' ? 'fila-bloqueada' : 'fila-activa'; 
        cuerpo.innerHTML += `
            <tr class="${clase}">
                <td>${u.id}</td><td>${u.usuario}</td><td>${u.bloqueado}</td>
                <td>${u.apellido}</td><td>${u.nombre}</td>
                <td><button onclick="cambiarEstado(${u.id}, 'Y')">Bloquear</button></td>
                <td><button onclick="cambiarEstado(${u.id}, 'N')">Desbloquear</button></td>
            </tr>`;
    });
}