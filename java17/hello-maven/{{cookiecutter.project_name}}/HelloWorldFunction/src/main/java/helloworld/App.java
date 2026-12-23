package helloworld;

import java.util.HashMap;
import java.util.Map;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;

/**
 * Handler for requests to Lambda function.
 */
public class App implements RequestHandler<APIGatewayProxyRequestEvent, APIGatewayProxyResponseEvent> {

    public APIGatewayProxyResponseEvent handleRequest(final APIGatewayProxyRequestEvent input, final Context context) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("X-Custom-Header", "application/json");

        APIGatewayProxyResponseEvent response = new APIGatewayProxyResponseEvent()
                .withHeaders(headers);
        String output = String.format("{ \"message\": \"hello world\", \"location\": \"%s\" }", getSourceIp(input));
        return response
                .withStatusCode(200)
                .withBody(output);
    }

    private String getSourceIp(APIGatewayProxyRequestEvent input) {
        if (input == null || input.getRequestContext() == null
                || input.getRequestContext().getIdentity() == null
                || input.getRequestContext().getIdentity().getSourceIp() == null) {
            return "unknown";
        }
        return input.getRequestContext().getIdentity().getSourceIp();
    }
}
