import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

@WebService(
    name = "HelloWorldServer",
    targetNamespace = "http://server/" // Keep this namespace consistent with the server and client.
)
public interface HelloWorldServerInterface {

    @WebMethod
    String sayHello(); // The remote operation called by the client.
}

