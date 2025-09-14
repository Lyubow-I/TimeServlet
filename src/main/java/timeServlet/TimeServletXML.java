package timeServlet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.ZonedDateTime;
import java.time.ZoneId;
public class TimeServletXML extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Получаем путь запроса
        String path = request.getServletPath();

        // Определяем часовой пояс в зависимости от URL
        ZoneId zoneId;

        switch (path) {
            case "/minsk":
                zoneId = ZoneId.of("Europe/Minsk");
                break;
            case "/washington":
                zoneId = ZoneId.of("America/Washington");
                break;
            case "/beijing":
                zoneId = ZoneId.of("Asia/Shanghai");
                break;
            default:
                // Если URL не распознан, возвращаем ошибку 404
                response.sendError(404, "Страница не найдена");
                return;
        }

        // Получаем текущее время в нужном часовом поясе
        ZonedDateTime time = ZonedDateTime.now(zoneId);

        // Устанавливаем тип контента
        response.setContentType("text/plain; charset=UTF-8");

        // Формируем ответ
        String cityName = path.substring(1).toUpperCase();
        String responseMessage = "Текущее время в " + cityName + ": " + time;

        // Отправляем ответ клиенту
        response.getWriter().write(responseMessage);
    }
}
