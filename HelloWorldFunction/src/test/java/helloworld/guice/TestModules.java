package helloworld.guice;

import com.google.inject.AbstractModule;
import helloworld.handlers.*;
import helloworld.service.PrimeCalcInterface;
import helloworld.mocks.MockPrimeCalc;

public class TestModules extends AbstractModule {
	protected void configure() {
		bind(SimpleHandlerInterface.class).to(SimpleHandler.class);
		bind(PrimeCalcInterface.class).to(MockPrimeCalc.class);
		bind(UrlHandlerInterface.class).to(UrlHandler.class);
		bind(SnsHandlerInterface.class).to(SnsHandler.class);
	}
}
