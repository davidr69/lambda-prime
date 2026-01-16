package helloworld.handlers;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.events.SNSEvent;

public interface SnsHandlerInterface {
	String handleRequest(SNSEvent event, Context context);
}
