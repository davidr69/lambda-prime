package helloworld;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.SNSEvent;
import com.google.inject.Guice;
import com.google.inject.Injector;
import helloworld.guice.Modules;
import helloworld.handlers.SnsHandlerInterface;

public class SnsHandlerWrapper implements RequestHandler<SNSEvent, String> {

	@Override
	public String handleRequest(SNSEvent event, Context context) {
		Injector injector = Guice.createInjector(new Modules());
		return injector.getInstance(SnsHandlerInterface.class).handleRequest(event, context);
	}
}
