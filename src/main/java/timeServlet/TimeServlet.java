package timeServlet;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.ZonedDateTime;
import java.time.ZoneId;

@WebServlet({"/minsk", "/washington", "/beijing"})//
public class TimeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String path = request.getServletPath();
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
                response.sendError(404);
                return;
        }

        ZonedDateTime time = ZonedDateTime.now(zoneId);
        response.setContentType("text/plain");
        response.getWriter().write("Текущее время в " + path.substring(1) + ": " + time);
    }
}
