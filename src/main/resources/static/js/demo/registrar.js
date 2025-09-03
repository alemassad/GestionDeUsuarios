// Call the dataTables jQuery plugin
$(document).ready(function () {
    //onReady
});
async function registrarUsuarios() {


    // Obtener los elementos del formulario
    const nombreInput = document.getElementById('txtxNombre');
    const emailInput = document.getElementById('txtxEmail');
    const passwordInput = document.getElementById('txtContraseña');
    const telefonoInput = document.getElementById('txtTelefono');
    const repetirPasswordInput = document.getElementById('txtRepetirContraseña');

    // Validar que todos los campos existen
    if (!nombreInput || !emailInput || !passwordInput || !telefonoInput || !repetirPasswordInput) {
        alert('Error: Algún campo del formulario no se encontró. Verifica los IDs en el HTML.');
        return;
    }

    let datos = {};
    datos.nombre = nombreInput.value;
    datos.email = emailInput.value;
    datos.password = passwordInput.value;
    datos.telefono = telefonoInput.value;

    let repetirPassword = repetirPasswordInput.value;
    if (datos.password !== repetirPassword) {
        alert('Las contraseñas no coinciden');
        return;
    }

    const request = await fetch('usuarios', {
        method: 'POST',
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(datos)
    });
    alert("La cuenta fue creada con éxito. Ya puede iniciar sesión");
    window.location.href = 'login.html';

}
