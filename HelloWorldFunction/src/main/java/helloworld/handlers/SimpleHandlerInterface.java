package helloworld.handlers;

import com.amazonaws.services.lambda.runtime.Context;

import java.util.Map;

public interface SimpleHandlerInterface {
	String handleRequest(Map<String, String> event, Context context);
}
