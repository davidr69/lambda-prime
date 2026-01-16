package helloworld;

import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import com.google.gson.GsonBuilder;
import com.google.inject.Guice;
import com.google.inject.Injector;
import helloworld.guice.TestModules;
import helloworld.handlers.UrlHandlerInterface;
import org.junit.Before;
import org.junit.Test;

import com.google.gson.Gson;
import helloworld.model.PrimeResponse;

import static helloworld.ContextUtil.getContext;
import static org.junit.Assert.*;

public class UrlHandlerTest {
	private Gson gson;

	private Injector injector;

	@Before
	public void init() {
		gson = new GsonBuilder().setPrettyPrinting().create();
		injector = Guice.createInjector(new TestModules());
	}

	@Test
	public void happyPath() {
		APIGatewayProxyRequestEvent requestEvent = new APIGatewayProxyRequestEvent();
		requestEvent.setBody("{\"number\":23}");
		APIGatewayProxyResponseEvent response = injector.getInstance(UrlHandlerInterface.class).handleRequest(requestEvent, getContext());
		assertEquals(200, response.getStatusCode().intValue());
		assertEquals("application/json", response.getHeaders().get("Content-Type"));
		String content = response.getBody();
		assertNotNull(content);

		PrimeResponse resp = gson.fromJson(content, PrimeResponse.class);
		assertNotNull(resp);
	}

	@Test
	public void missingParam() {
		APIGatewayProxyRequestEvent requestEvent = new APIGatewayProxyRequestEvent();
		requestEvent.setBody("{\"lumber\":25}");
		APIGatewayProxyResponseEvent response = injector.getInstance(UrlHandlerInterface.class).handleRequest(requestEvent, getContext());
		assertEquals(400, response.getStatusCode().intValue());
		String content = response.getBody();

		Error error = gson.fromJson(content, Error.class);
		assertNotNull(error);
		assertTrue(error.error.length() > 0);
	}

	@Test
	public void no_body() {
		APIGatewayProxyRequestEvent requestEvent = new APIGatewayProxyRequestEvent();
		APIGatewayProxyResponseEvent response = injector.getInstance(UrlHandlerInterface.class).handleRequest(requestEvent, getContext());
		String content = response.getBody();

		Error error = gson.fromJson(content, Error.class);
		assertNotNull(error);
		assertTrue(error.error.length() > 0);
	}
}

class Error {
	String error;
}