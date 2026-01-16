package helloworld.guice;

import com.google.inject.AbstractModule;
import helloworld.handlers.*;
import helloworld.service.PrimeCalc;
import helloworld.service.PrimeCalcInterface;

public class Modules extends AbstractModule {
	@Override
	protected void configure() {
		bind(PrimeCalcInterface.class).to(PrimeCalc.class);
		bind(SimpleHandlerInterface.class).to(SimpleHandler.class);
		bind(SnsHandlerInterface.class).to(SnsHandler.class);
		bind(UrlHandlerInterface.class).to(UrlHandler.class);
	}
}
