package ageServlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/check-age")
public class AgeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String ageParam = request.getParameter("age");

        try {
            int age = Integer.parseInt(ageParam);

            if (age < 0) {
                response.getWriter().write("Возраст не может быть отрицательным");
                return;
            }

            String result = (age >= 18) ? "Совершеннолетний" : "Несовершеннолетний";
            response.setContentType("text/plain");
            response.getWriter().write("Ваш возраст: " + age + "\nСтатус: " + result);
        } catch (NumberFormatException e) {
            response.sendError(400, "Некорректный формат возраста");
        }
    }
}

