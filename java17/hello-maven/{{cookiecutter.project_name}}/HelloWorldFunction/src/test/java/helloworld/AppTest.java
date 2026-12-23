package helloworld;

import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class AppTest {
  @Test
  public void successfulResponse() {
    App app = new App();
    APIGatewayProxyResponseEvent result = app.handleRequest(null, null);
    assertEquals(200, result.getStatusCode().intValue());
    assertEquals("application/json", result.getHeaders().get("Content-Type"));
    String content = result.getBody();
    assertNotNull(content);
    assertTrue(content.contains("\"message\""));
    assertTrue(content.contains("\"hello world\""));
    assertTrue(content.contains("\"location\": \"unknown\""));
  }

  @Test
  public void usesSourceIpFromRequestContext() {
    APIGatewayProxyRequestEvent.RequestIdentity identity = new APIGatewayProxyRequestEvent.RequestIdentity()
        .withSourceIp("203.0.113.10");
    APIGatewayProxyRequestEvent.ProxyRequestContext requestContext = new APIGatewayProxyRequestEvent.ProxyRequestContext()
        .withIdentity(identity);
    APIGatewayProxyRequestEvent request = new APIGatewayProxyRequestEvent().withRequestContext(requestContext);

    APIGatewayProxyResponseEvent result = new App().handleRequest(request, null);
    assertEquals(200, result.getStatusCode().intValue());
    assertTrue(result.getBody().contains("\"location\": \"203.0.113.10\""));
  }
}
