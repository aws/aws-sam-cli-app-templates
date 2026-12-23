package helloworld;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import java.util.HashMap;
import java.util.Map;
import org.junit.Test;

public class AppTest {
  @Test
  public void successfulResponse() {
    App app = new App();
    GatewayResponse result = (GatewayResponse) app.handleRequest(null, null);
    assertEquals(200, result.getStatusCode());
    assertEquals("application/json", result.getHeaders().get("Content-Type"));
    String content = result.getBody();
    assertNotNull(content);
    assertTrue(content.contains("\"message\""));
    assertTrue(content.contains("\"hello world\""));
    assertTrue(content.contains("\"location\": \"unknown\""));
  }

  @Test
  public void usesSourceIpFromRequestContext() {
    Map<String, Object> identity = new HashMap<>();
    identity.put("sourceIp", "203.0.113.10");
    Map<String, Object> requestContext = new HashMap<>();
    requestContext.put("identity", identity);
    Map<String, Object> request = new HashMap<>();
    request.put("requestContext", requestContext);

    GatewayResponse result = (GatewayResponse) new App().handleRequest(request, null);
    assertEquals(200, result.getStatusCode());
    assertTrue(result.getBody().contains("\"location\": \"203.0.113.10\""));
  }
}
