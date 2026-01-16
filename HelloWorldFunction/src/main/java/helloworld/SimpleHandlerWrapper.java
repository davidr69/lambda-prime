package helloworld;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.LambdaLogger;
import com.amazonaws.services.lambda.runtime.RequestHandler;

import java.util.Map;

import com.google.inject.Guice;
import com.google.inject.Injector;

import helloworld.guice.Modules;
import helloworld.handlers.SimpleHandlerInterface;

public class SimpleHandlerWrapper implements RequestHandler<Map<String,String>, String> {

	@Override
	public String handleRequest(Map<String, String> event, Context context) {
		LambdaLogger logger = context.getLogger();
		logger.log("Entered function");

		Injector injector = Guice.createInjector(new Modules());
		return injector.getInstance(SimpleHandlerInterface.class).handleRequest(event, context);
	}
}
