package servlet;

import dao.ProductoDAO;
import modelo.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/ProductoServlet")
public class ProductoServlet extends HttpServlet {

    ProductoDAO dao = new ProductoDAO();

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");

        double precio =
                Double.parseDouble(
                        request.getParameter("precio"));

        int stock =
                Integer.parseInt(
                        request.getParameter("stock"));

        Producto p =
                new Producto(nombre, precio, stock);

        dao.insertar(p);

        request.setAttribute(
                "mensaje",
                "Producto registrado correctamente");

        request.getRequestDispatcher(
                "mensaje.jsp")
                .forward(request, response);
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<Producto> lista = dao.listar();

        request.setAttribute(
                "productos",
                lista);

        request.getRequestDispatcher(
                "listar.jsp")
                .forward(request, response);
    }
}