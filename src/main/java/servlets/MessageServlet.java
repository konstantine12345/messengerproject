package servlets;

import jakarta.persistence.EntityManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Message;
import model.User;
import service.DatabaseService;
import tools.jackson.databind.ObjectMapper;

import javax.xml.crypto.Data;
import javax.xml.stream.events.EndElement;
import java.io.IOException;
import java.util.List;

@WebServlet("/messenger")
public class MessageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ObjectMapper mapper = new ObjectMapper();
        resp.setContentType("application/json");
        String username = req.getParameter("username");
        String password =  req.getParameter("password");
        EntityManager entityManager = DatabaseService.getInstance().getEntityManager();
        List<User> users = entityManager.createQuery(
                "SELECT u FROM User u WHERE u.username = :username AND u.password = :password", User.class).setParameter("username", username).setParameter("password",password).getResultList();

        if (users.isEmpty()) {
            resp.setStatus(403);
            return;
        }
        List<Message> messages = entityManager.createQuery(
                "SELECT m FROM Message m WHERE m.username = :username", Message.class).setParameter("username", username).getResultList();

        mapper.writeValue(resp.getOutputStream(),messages);




    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String msg = req.getParameter("message");
        EntityManager  entityManager = DatabaseService.getInstance().getEntityManager();
        List<User> users = entityManager.createQuery(
                "SELECT u FROM User u WHERE u.username = :username", User.class).setParameter("username", username).getResultList();

        if (users.isEmpty()) {
            resp.setStatus(403);
            return;
        }

        entityManager.getTransaction().begin();

        Message message = new Message();
        message.setUsername(username);
        message.setMsg(msg);

        entityManager.persist(message);
        entityManager.getTransaction().commit();
        resp.sendRedirect("/index.html?status=sent");
        resp.setStatus(200);
    }
}
