package software.ulpgc.katas.adapters;

import com.google.gson.Gson;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import software.ulpgc.katas.domain.model.User;
import software.ulpgc.katas.domain.service.UserService;

import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class UserEndpoint {

    private final UserService service;
    private final Gson gson;

    public UserEndpoint(UserService service, Gson gson) {
        this.service = service;
        this.gson = gson;
    }

    public void register(JavalinConfig config) {

        config.routes.get("/users", context ->
                respond(context, 200, service.report()));

        config.routes.get("/users/{name}", this::findByName);
    }

    private void findByName(Context context) {

        String name = context.pathParam("name").trim();

        if (name.isBlank()) {
            respond(context, 400,
                    Map.of("error", "Name is required"));
            return;
        }

        var user = service.findByName(name);

        if (user.isEmpty()) {
            respond(context, 404,
                    Map.of("error", "User not found"));
            return;
        }
        respond(context, 200, user.get());
    }

    private void respond(Context context,
                         int status, Object body) {

        context.status(status);
        context.contentType("application/json");
        context.result(gson.toJson(body));
    }
}
