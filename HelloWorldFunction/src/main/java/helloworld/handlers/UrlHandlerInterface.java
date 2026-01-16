package helloworld.handlers;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;

public interface UrlHandlerInterface {
	APIGatewayProxyResponseEvent handleRequest(APIGatewayProxyRequestEvent input, Context context);
}
