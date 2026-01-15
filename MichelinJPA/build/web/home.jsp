<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!doctype html>
<html lang="en">

<head>
    <title>Restaurante España</title>
    <!-- Required meta tags -->
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />

    <!-- Bootstrap CSS v5.2.1 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"
        integrity="sha384-T3c6CoIi6uLrA9TneNEoa7RxnatzjcDSCmG1MXxSR1GAsXEV/Dwwykc2MPK8M2HN" crossorigin="anonymous" />
</head>

<body>
    <div class="container shadow">
        <header>
            <div class="row justify-content-between align-items-center p-3">
                <div class="col-4 text-start ps-3 ">
                    <img src="img/logo.svg" alt="" width="50%" class="img-fluid">
                </div>
                <div class="col-4 text-center pt-3">
                    <button class="bg-danger border-0 text-white p-2 rounded">
                        Restaurantes
                    </button>
                </div>
                <div class="col-4 text-end pt-3 pe-3">
                    <!-- Botón 1 estrella -->
                    <a href="Controller?op=filtrarPorEstrellas&estrellas=1" class="shadow p-2 me-2 text-decoration-none">
                        <img src="img/star.svg" alt="estrella" width="20" class="me-1">
                    </a>
                    <a href="Controller?op=filtrarPorEstrellas&estrellas=2" class="shadow p-2 me-2 text-decoration-none">
                        <img src="img/star.svg" alt="estrella" width="20" class="me-1">
                        <img src="img/star.svg" alt="estrella" width="20" class="me-1">
                    </a>
                    <a href="Controller?op=filtrarPorEstrellas&estrellas=3" class="shadow p-2 text-decoration-none">
                        <img src="img/star.svg" alt="estrella" width="20" class="me-1">
                        <img src="img/star.svg" alt="estrella" width="20" class="me-1">
                        <img src="img/star.svg" alt="estrella" width="20" class="me-1">
                    </a>
    	        </div>
            </div>
             <!-- Barra de busqueda -->
    		<div class="row justify-content-center mt-3">
    			<div class="col-12 col-md-6">
        			<form action="Controller?op=buscar" method="post" class="d-flex">
            		<!-- Le digo al controller que  caso es-->          		
            		<input class="form-control me-2" type="search" name="search" placeholder="Buscar Continente, pais o restaurante" aria-label="Buscar">        
            		<button class="btn btn-danger" type="submit">Buscar</button>
        			</form>
    			</div>
			</div>
        </header>
        <main>
            <h5 class="text-center mt-4">Continentes</h5>
			<div class="row row-cols-2 row-cols-md-3 row-cols-lg-5 g-3 px-2 pt-4 overflow-auto flex-nowrap justify-content-center">
    			<c:forEach items="${continentes}" var="continente">
            			<a href="Controller?op=filtrarPaises&idcontinente=${continente.id}" class="card btn p-0" style="min-width:200px;">
                			<img src="${continente.imagen}" class="card-img-top" alt="${continente.nombre}">
                			<div class="card-body text-center">
                    			${continente.nombre}
                			</div>
            			</button>
    			</c:forEach>
			</div>
            <h5 class="text-center mt-4">Países</h5>
			<div class="d-flex overflow-auto gap-3 py-2">
    			<c:forEach items="${paises}" var="pais">
            			<a href="Controller?op=filtrarRestaurantes&idpais=${pais.id}" class="card btn p-0 d-flex flex-column h-100" style="min-width:150px;">
                			<img src="${pais.bandera}" class="card-img-top w-100" alt="${pais.nombre}">
                			<div class="card-body text-center">
                    			${pais.nombre}
                			</div>
            			</a>
    			</c:forEach>
			</div>
            <h5 class="text-center mt-4">Restaurantes</h5>
			<div class="row justify-content-center">
    			<c:forEach items="${restaurantes}" var="restaurante">
        			<div class="col-md-4 col-lg-3 mb-4 d-flex">
            			<div class="card flex-fill">
               				<img src="${restaurante.imagen}" class="card-img-top" alt="${restaurante.nombre}">
               				  <div class="d-flex align-items-center mt-3 ms-3">
    								<c:forEach begin="1" end="${restaurante.estrellas}" step="1">
        								<img src="img/star.svg" alt="estrella" width="20" class="me-1">
    								</c:forEach>
							  </div>
                    	<h5 class="card-title text-start ps-3 pt-2">${restaurante.nombre}</h5>
                    	<h5 class="card-body text-start">${restaurante.ubicacion}</h5>
                    	<h5 class="card-body text-start">Precio: ${restaurante.precio}, Tipo: ${restaurante.tipo }</h5>
            		</div>
        			</div>
    			</c:forEach>
			</div>
            <div class="row justify-content-center align-items-center mt-4 mb-4">
                <img src="img/michelin.svg" alt="" class="img-fluid w-25">
            </div>
            <div class="row justify-content-center align-items-center">
                <div class="col-12 text-center">
                    &copy; 2025 Restaurantes España Diego Fernandez Municio
                </div>
            </div>
        </footer>
    </div>
    <!-- Bootstrap JavaScript Libraries -->
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.8/dist/umd/popper.min.js"
        integrity="sha384-I7E8VVD/ismYTF4hNIPjVp/Zjvgyol6VFvRkX/vR+Vc4jQkC+hVqc2pM8ODewa9r"
        crossorigin="anonymous"></script>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.min.js"
        integrity="sha384-BBtl+eGJRgqQAUMxJ7pMwbEyER4l1g+O15P+16Ep7Q9Q+zqX6gSbd85u4mG4QzX+"
        crossorigin="anonymous"></script>
</body>

</html>