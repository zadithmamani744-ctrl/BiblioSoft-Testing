const API_URL = '../api/libros.php';
const $ = (id) => document.getElementById(id);
const formulario = $('formLibro');
let libros = [];

function mostrarMensaje(texto, tipo = 'error') {
  const mensaje = $('mensaje'); mensaje.textContent = texto; mensaje.className = `message ${tipo === 'success' ? 'success' : ''}`;
}
function actualizarConexion(online, texto) {
  const estado = $('estadoConexion'); estado.className = `connection ${online ? 'online' : 'offline'}`; estado.querySelector('span:last-child').textContent = texto;
}
async function solicitar(url = API_URL, opciones = {}) {
  const respuesta = await fetch(url, { ...opciones, headers: { 'Content-Type': 'application/json', ...(opciones.headers || {}) } });
  const datos = await respuesta.json();
  if (!respuesta.ok || !datos.ok) throw new Error(datos.mensaje || 'No se pudo completar la operación.');
  return datos;
}
function renderizar() {
  const consulta = $('buscar').value.trim().toLocaleLowerCase('es');
  const categoria = $('filtroCategoria').value;
  const visibles = libros.filter(libro => (!consulta || libro.titulo.toLocaleLowerCase('es').includes(consulta) || libro.autor.toLocaleLowerCase('es').includes(consulta)) && (!categoria || libro.categoria === categoria));
  const lista = $('listaLibros'); lista.replaceChildren();
  if (!visibles.length) { const vacio = document.createElement('div'); vacio.className = 'empty'; vacio.id = 'sinResultados'; vacio.innerHTML = '<strong>No encontramos libros</strong>Prueba con otra búsqueda o categoría.'; lista.appendChild(vacio); }
  visibles.forEach(libro => {
    const item = document.createElement('article'); item.className = 'book'; item.dataset.id = libro.id;
    const portada = document.createElement('div'); portada.className = 'cover'; portada.setAttribute('aria-hidden','true'); portada.textContent = '📖';
    const info = document.createElement('div'); info.className = 'book-info';
    const titulo = document.createElement('strong'); titulo.className = 'book-title'; titulo.textContent = libro.titulo;
    const autor = document.createElement('small'); autor.className = 'book-author'; autor.textContent = `Por ${libro.autor}`;
    const tag = document.createElement('span'); tag.className = 'tag'; tag.textContent = libro.categoria;
    const eliminar = document.createElement('button'); eliminar.className = 'delete'; eliminar.type = 'button'; eliminar.dataset.delete = libro.id; eliminar.textContent = 'Eliminar'; eliminar.setAttribute('aria-label', `Eliminar ${libro.titulo}`);
    info.append(titulo, autor, tag); item.append(portada, info, eliminar); lista.appendChild(item);
  });
  $('totalLibros').textContent = libros.length; $('totalCategorias').textContent = new Set(libros.map(l => l.categoria)).size; $('totalVisibles').textContent = visibles.length; $('contadorEtiqueta').textContent = `${libros.length} ${libros.length === 1 ? 'libro' : 'libros'}`;
}
async function cargarLibros() {
  try { const datos = await solicitar(); libros = datos.libros; renderizar(); actualizarConexion(true, 'Conectado a MySQL · datos guardados en la base de datos'); }
  catch (error) { actualizarConexion(false, error.message); $('listaLibros').innerHTML = '<div class="empty"><strong>No se pudo cargar la biblioteca</strong>Verifica que Apache y MySQL estén encendidos y que la base bibliosoft_db exista.</div>'; }
}
formulario.addEventListener('submit', async event => {
  event.preventDefault(); const titulo = $('titulo').value.trim(), autor = $('autor').value.trim(), categoria = $('categoria').value;
  if (!titulo || !autor || !categoria) { mostrarMensaje('Completa todos los campos para registrar el libro.'); return; }
  const boton = $('btnRegistrar'); boton.disabled = true;
  try { const datos = await solicitar(API_URL, { method:'POST', body:JSON.stringify({titulo,autor,categoria}) }); formulario.reset(); $('buscar').value=''; $('filtroCategoria').value=''; await cargarLibros(); mostrarMensaje(datos.mensaje, 'success'); }
  catch (error) { mostrarMensaje(error.message); }
  finally { boton.disabled = false; }
});
$('buscar').addEventListener('input', renderizar); $('filtroCategoria').addEventListener('change', renderizar);
$('listaLibros').addEventListener('click', async event => {
  const boton = event.target.closest('button[data-delete]'); if (!boton) return;
  boton.disabled = true;
  try { const datos = await solicitar(API_URL, {method:'DELETE', body:JSON.stringify({id:Number(boton.dataset.delete)})}); await cargarLibros(); mostrarMensaje(datos.mensaje, 'success'); }
  catch (error) { mostrarMensaje(error.message); boton.disabled = false; }
});
cargarLibros();
