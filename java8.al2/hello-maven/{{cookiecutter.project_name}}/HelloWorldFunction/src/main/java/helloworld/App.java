package helloworld;

import java.util.HashMap;
import java.util.Map;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;

/**
 * Handler for requests to Lambda function.
 */
public class App implements RequestHandler<Object, Object> {

    public Object handleRequest(final Object input, final Context context) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("X-Custom-Header", "application/json");
        String output = String.format("{ \"message\": \"hello world\", \"location\": \"%s\" }", getSourceIp(input));
        return new GatewayResponse(output, headers, 200);
    }

    private String getSourceIp(Object input) {
        if (!(input instanceof Map)) {
            return "unknown";
        }
        Object requestContext = ((Map<?, ?>) input).get("requestContext");
        if (!(requestContext instanceof Map)) {
            return "unknown";
        }
        Object identity = ((Map<?, ?>) requestContext).get("identity");
        if (!(identity instanceof Map)) {
            return "unknown";
        }
        Object sourceIp = ((Map<?, ?>) identity).get("sourceIp");
        return sourceIp instanceof String ? (String) sourceIp : "unknown";
    }
}
