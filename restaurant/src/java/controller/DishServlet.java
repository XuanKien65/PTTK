/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DishDAO;
import model.Dish;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpSession; 
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "DishServlet", urlPatterns = {"/add-dish"})
public class DishServlet extends HttpServlet {
    
    private DishDAO dishDAO;

    @Override
    public void init() {
        dishDAO = new DishDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        
        if (session.getAttribute("successMessage") != null) {
            request.setAttribute("successMessage", session.getAttribute("successMessage"));
            session.removeAttribute("successMessage");
        }
       
        if (session.getAttribute("errorMessage") != null) {
            request.setAttribute("errorMessage", session.getAttribute("errorMessage"));
            session.removeAttribute("errorMessage");
        }

        try {
            List<Dish> dishList = dishDAO.getAllDishes();
            request.setAttribute("dishList", dishList);
            RequestDispatcher dispatcher = request.getRequestDispatcher("add-dish.jsp");
            dispatcher.forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Không thể tải danh sách món ăn");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        String name = request.getParameter("name");

        try {
            if (dishDAO.checkDishExists(name)) {

                session.setAttribute("errorMessage", "\"" + name + "\" existed! Please retry");

            } else {
                float price = Float.parseFloat(request.getParameter("price"));
                String description = request.getParameter("description");
                String category = null;

                Dish dish = new Dish(name, price, description, category);
                dish.setTblDish(1);

                boolean success = dishDAO.addDish(dish);

                if (success) {
                    session.setAttribute("successMessage", "Successfully added \"" + name );
                } else {
                    session.setAttribute("errorMessage", "Failed to add new dish, please retry");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("errorMessage", "Database errors when adding dishes");
        }

        response.sendRedirect("add-dish");
    }
}