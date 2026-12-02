package murach.controller.email;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import murach.data.UserIO;
import murach.model.download.User;

@WebServlet("/emailList")
public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String url = "/email/index.jsp";

        // get current action
        String action = request.getParameter("action");
        if (action == null) {
            action = "join";  // default action
        }

        // perform action and set URL to appropriate page
        if (action.equals("join")) {
            url = "/email/index.jsp";
        } else if (action.equals("add")) {
            // get parameters from the request
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            // store data in User object and save to file
            User user = new User(firstName, lastName, email);
            String path = getServletContext().getRealPath("/WEB-INF/EmailList.txt");
            UserIO.add(user, path);

            // set User object in session scope
            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            // set current date in request scope (Ex 8-1)
            Date currentDate = new Date();
            request.setAttribute("currentDate", currentDate);

            // read ArrayList of User objects and store in session scope (Ex 8-1)
            ArrayList<User> users = UserIO.getUsers(path);
            session.setAttribute("users", users);

            url = "/email/thanks.jsp";
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
