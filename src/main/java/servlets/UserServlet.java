package servlets;

import jakarta.persistence.EntityManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;
import org.hibernate.event.spi.EntityCopyObserver;
import service.DatabaseService;

import java.io.IOException;
import java.util.List;

@WebServlet("/messenger")
public class UserServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        EntityManager entityManager = DatabaseService.getInstance().getEntityManager();


        List<User> users = entityManager.createQuery("Select u from User u where u.username =:username",User.class).setParameter("username",username).getResultList();

        if (!users.isEmpty()){
            resp.setStatus(403);
            return;
        }
        entityManager.getTransaction().begin();
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        entityManager.persist(user);
        entityManager.getTransaction().commit();
        resp.sendRedirect("/index.html?status=registered");
        resp.setStatus(200);
    }
}

