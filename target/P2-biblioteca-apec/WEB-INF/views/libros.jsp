<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestion de Libros - Biblioteca APEC</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container-fluid">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/dashboard-bibliotecario">Biblioteca APEC</a>
            <div class="collapse navbar-collapse">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/dashboard-bibliotecario">Volver al Panel</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/logout">Cerrar Sesion</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container mt-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2>Gestion de Libros</h2>
            <button type="button" class="btn btn-success" data-bs-toggle="modal" data-bs-target="#modalLibro" onclick="limpiarFormulario()">
                Agregar Libro
            </button>
        </div>

        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                ${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <c:if test="${not empty exito}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                ${exito}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <div class="card">
            <div class="card-body">
                <table class="table table-striped table-hover">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Titulo</th>
                            <th>ISBN</th>
                            <th>AÑO PUBLICACION</th>
                            <th>Estado</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="libro" items="${libros}">
                            <tr>
                                <td>${libro.id}</td>
                                <td>${libro.descripcion}</td>
                                <td>${libro.isbn}</td>
                                <td>${libro.anioPublicacion}</td>
                                <td>
                                    <c:if test="${libro.estado}">
                                        <span class="badge bg-success">Activo</span>
                                    </c:if>
                                    <c:if test="${!libro.estado}">
                                        <span class="badge bg-danger">Inactivo</span>
                                    </c:if>
                                </td>
                                <td>
                                    <button class="btn btn-sm btn-warning" data-bs-toggle="modal" data-bs-target="#modalLibro"
                                            onclick="editarLibro(${libro.id}, '${libro.descripcion}', '${libro.isbn}', ${libro.autorId}, ${libro.editoraId}, ${libro.anioPublicacion}, ${libro.cienciaId}, ${libro.idiomaId}, ${libro.estado})">
                                        Editar
                                    </button>
                                    <a href="${pageContext.request.contextPath}/libros?action=eliminar&id=${libro.id}"
                                       class="btn btn-sm btn-danger"
                                       onclick="return confirm('Esta seguro de eliminar este libro?')">Eliminar</a>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty libros}">
                            <tr>
                                <td colspan="6" class="text-center">No hay libros registrados</td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <div class="modal fade" id="modalLibro" tabindex="-1">
        <div class="modal-dialog modal-lg">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="modalTitulo">Agregar Libro</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <form id="formLibro" action="${pageContext.request.contextPath}/libros" method="post">
                    <div class="modal-body">
                        <input type="hidden" name="action" id="action" value="crear">
                        <input type="hidden" name="id" id="id">

                        <div class="row">
                            <div class="col-md-8 mb-3">
                                <label for="descripcion" class="form-label">Titulo del Libro</label>
                                <input type="text" class="form-control" id="descripcion" name="descripcion" required>
                            </div>

                            <div class="col-md-4 mb-3">
                                <label for="isbn" class="form-label">ISBN</label>
                                <input type="text" class="form-control" id="isbn" name="isbn" required>
                            </div>
                        </div>

                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label for="autorId" class="form-label">Autor</label>
                                <select class="form-select" id="autorId" name="autorId" required>
                                    <option value="">Seleccione autor</option>
                                    <c:forEach var="autor" items="${autores}">
                                        <option value="${autor.id}">${autor.nombre}</option>
                                    </c:forEach>
                                </select>
                            </div>

                            <div class="col-md-6 mb-3">
                                <label for="editoraId" class="form-label">Editora</label>
                                <select class="form-select" id="editoraId" name="editoraId" required>
                                    <option value="">Seleccione editora</option>
                                    <c:forEach var="editora" items="${editoras}">
                                        <option value="${editora.id}">${editora.descripcion}</option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>

                        <div class="row">
                            <div class="col-md-4 mb-3">
                                <label for="cienciaId" class="form-label">Ciencia</label>
                                <select class="form-select" id="cienciaId" name="cienciaId" required>
                                    <option value="">Seleccione ciencia</option>
                                    <c:forEach var="ciencia" items="${ciencias}">
                                        <option value="${ciencia.id}">${ciencia.nombre}</option>
                                    </c:forEach>
                                </select>
                            </div>

                            <div class="col-md-4 mb-3">
                                <label for="idiomaId" class="form-label">Idioma</label>
                                <select class="form-select" id="idiomaId" name="idiomaId" required>
                                    <option value="">Seleccione idioma</option>
                                    <c:forEach var="idioma" items="${idiomas}">
                                        <option value="${idioma.id}">${idioma.descripcion}</option>
                                    </c:forEach>
                                </select>
                            </div>

                            <div class="col-md-4 mb-3">
                                <label for="anioPublicacion" class="form-label">Anio de Publicacion</label>
                                <input type="number" class="form-control" id="anioPublicacion" name="anioPublicacion" min="1900" max="2100" required>
                            </div>
                        </div>

                        <div class="mb-3" id="estadoGroup" style="display:none;">
                            <label for="estado" class="form-label">Estado</label>
                            <select class="form-select" id="estado" name="estado">
                                <option value="true">Activo</option>
                                <option value="false">Inactivo</option>
                            </select>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                        <button type="submit" class="btn btn-primary">Guardar</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        function limpiarFormulario() {
            document.getElementById('formLibro').reset();
            document.getElementById('action').value = 'crear';
            document.getElementById('modalTitulo').textContent = 'Agregar Libro';
            document.getElementById('estadoGroup').style.display = 'none';
        }

        function editarLibro(id, descripcion, isbn, autorId, editoraId, anioPublicacion, cienciaId, idiomaId, estado) {
            document.getElementById('action').value = 'actualizar';
            document.getElementById('id').value = id;
            document.getElementById('descripcion').value = descripcion;
            document.getElementById('isbn').value = isbn;
            document.getElementById('autorId').value = autorId;
            document.getElementById('editoraId').value = editoraId;
            document.getElementById('anioPublicacion').value = anioPublicacion;
            document.getElementById('cienciaId').value = cienciaId;
            document.getElementById('idiomaId').value = idiomaId;
            document.getElementById('estado').value = estado;
            document.getElementById('modalTitulo').textContent = 'Editar Libro';
            document.getElementById('estadoGroup').style.display = 'block';
        }
    </script>
</body>
</html>
