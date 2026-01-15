package controller;

import entities.Continente;
import entities.Pais;
import entities.Restaurante;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import util.JPAUtil;

/**
 * Servlet implementation class Controller
 */
@WebServlet("/Controller")
public class Controller extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public Controller() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
     * response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        String op = request.getParameter("op");
        //Estos dos objetos son para sacra los datos en las otras dos pantallas.
        List<Continente> continentes = null;
        List<Pais> paises = null;
        Restaurante restaurante = null;
        List<Restaurante> restaurantesFiltrados;
        Query q;

        // Singleton
        EntityManager em = (EntityManager) session.getAttribute("em");
        if (em == null) {
            // Create the EntityManager
            em = JPAUtil.getEntityManagerFactory().createEntityManager();
            session.setAttribute("em", em);
        }

        switch (op) {
            case "inicio": {
                //Asi es como se hace cuabdo quiero meter varios objetos en la misma sesion
                // Obtener todos los datos primero
                q = em.createQuery("select c from Continente c");
                continentes = q.getResultList();
                q = em.createQuery("select p from Pais p");
                paises = q.getResultList();

                // Guardar en sesión (o request)
                session.setAttribute("continentes", continentes);
                session.setAttribute("paises", paises);

                // Solo un forward al final
                request.getRequestDispatcher("home.jsp").forward(request, response);
                break;
            }
            case "filtrarPaises":
                String idcontinente = request.getParameter("idcontinente");
                Short idcontinenteShort = Short.parseShort(idcontinente);
                // Obtener solo los países de ese continente
                continentes = (List<Continente>) session.getAttribute("continentes");
                Continente continenteSelected = continentes.stream().filter(continente -> continente.getId() == idcontinenteShort).findFirst().orElse(null);

                // Guardar en sesión
                session.setAttribute("paises", continenteSelected.getPaisList());

                request.getRequestDispatcher("home.jsp").forward(request, response);
                break;

            case "filtrarRestaurantes":

                String idpais = request.getParameter("idpais");
                Short idpaisShort = Short.parseShort(idpais);
                // Obtener solo los países de ese continente
                paises = (List<Pais>) session.getAttribute("paises");
                Pais paisSelected = paises.stream().filter(pais -> pais.getId() == idpaisShort).findFirst().orElse(null);

                // Guardamos en sesión solo los restaurantes filtrados
                session.setAttribute("restaurantes", paisSelected.getRestauranteList());

                request.getRequestDispatcher("home.jsp").forward(request, response);
                break;
            case "filtrarPorEstrellas":
                String estrellasStr = request.getParameter("estrellas");
                Short estrellasShort = Short.parseShort(estrellasStr);
                int estrellas = Integer.parseInt(estrellasStr);

                q = em.createNamedQuery("Restaurante.findByEstrellas");
                q.setParameter("estrellas", estrellasShort);
                // Obtener solo los restaurantes con ese número de estrellas
                restaurantesFiltrados = q.getResultList();

                session.setAttribute("restaurantes", restaurantesFiltrados);

                request.getRequestDispatcher("home.jsp").forward(request, response);
                break;
            case "buscar":
                String search = request.getParameter("search").toUpperCase();
                q = em.createQuery("select r from Restaurante r where upper(r.nombre) like :search or upper(r.ubicacion) like :search");
                q.setParameter("search", "%"+search+"%");
                // Obtener solo los restaurantes con ese número de estrellas
                restaurantesFiltrados = q.getResultList();

                session.setAttribute("restaurantes", restaurantesFiltrados);

                request.getRequestDispatcher("home.jsp").forward(request, response);
                break;
            default:
                throw new IllegalArgumentException("Unexpected value: " + op);
        }
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
     * response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // TODO Auto-generated method stub
        doGet(request, response);
    }

}
