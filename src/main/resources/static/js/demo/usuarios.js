// Call the dataTables jQuery plugin
$(document).ready(function () {
  cargarUsuarios();
  $('#usuarios').DataTable();
  actualizarEmailUsuario();
});

function actualizarEmailUsuario() {
  document.getElementById('txt-email-usuario').innerText = localStorage.email;  
}

async function cargarUsuarios() {

  const request = await fetch('usuarios', {
    method: 'GET',
    headers: {
      'Accept': 'application/json',
      'Content-Type': 'application/json',
      'Authorization': localStorage.token
    }
  });
  const usuarios = await request.json();

  if (!Array.isArray(usuarios)) {
    console.error('La respuesta de /usuarios no es un array:', usuarios);
    document.querySelector('#usuarios tbody').outerHTML = '<tr><td colspan="5">No hay datos de usuarios disponibles</td></tr>';
    return;
  }

  let listadoHtml = '';
  for (let usuario of usuarios) {
    let botoneliminar = `<a href="#" onclick="eliminarUsuario(${usuario.id})" class="btn btn-danger btn-circle btn-sm"><i class="fas fa-trash"></i></a>`;
    let usuarioHTML = `<tr>
    <td>${usuario.id ? usuario.id : 'No registrado'}</td>
      <td>${usuario.nombre ? usuario.nombre : 'No registrado'}</td>
      <td>${usuario.email ? usuario.email : 'No registrado'}</td>
      <td>${usuario.password ? usuario.password : 'No registrado'}</td>
      <td>${usuario.telefono ? usuario.telefono : 'No registrado'}</td>
      <td>${botoneliminar}</td>
    </tr>`;
    listadoHtml += usuarioHTML;
  }


  document.querySelector('#usuarios tbody').outerHTML = listadoHtml;

}
async function eliminarUsuario(id){

  if(!confirm('¿Desea eliminar este usuario?')){
    return;
  }

  const request = await fetch(`usuario/${id}`, {
    method: 'DELETE',
    headers: {
      'Accept': 'application/json',
      'Content-Type': 'application/json',
      'Authorization': localStorage.token
    }
  });
  location.reload();
}
