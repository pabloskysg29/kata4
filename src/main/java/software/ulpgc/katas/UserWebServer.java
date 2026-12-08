package software.ulpgc.katas;

import com.google.gson.Gson;
import io.javalin.Javalin;
import software.ulpgc.katas.adapters.JsonRandomUserReader;
import software.ulpgc.katas.adapters.UserEndpoint;
import software.ulpgc.katas.domain.model.User;
import software.ulpgc.katas.domain.service.UserService;

public class UserWebServer {

    public static void main(String[] args) throws Exception {

        var reader = new JsonRandomUserReader(
                "https://randomuser.me/api/?results=20&nat=us,gb"
        );

        var users = reader.read();

        var service = new UserService(users);

        var endpoint = new UserEndpoint(service, new Gson());

        Javalin.create(endpoint::register).start(8081);
    }
}
