// Call the dataTables jQuery plugin
$(document).ready(function () {
    //onReady
});
async function iniciarSesion() {

    // Obtener los elementos del formulario
    const emailInput = document.getElementById('txtEmail');
    const passwordInput = document.getElementById('txtPassword');

    // Validar que todos los campos existen
    if (!emailInput || !passwordInput ) {
        alert('Error: Algún campo del formulario no se encontró. Verifica los IDs en el HTML.');
        return;
    }

    let datos = {};
    datos.email = emailInput.value;
    datos.password = passwordInput.value;
    
    const request = await fetch('login', {
        method: 'POST',
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(datos)
    });
    const respuesta = await request.text();
    if(respuesta != "FAIL"){
        localStorage.token = respuesta;
        localStorage.email = datos.email;
        window.location.href = "usuarios.html";
    } else {
        alert(respuesta);
    }

}
