package helloworld;

import com.amazonaws.services.lambda.runtime.Context;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.inject.Guice;
import com.google.inject.Injector;
import helloworld.guice.TestModules;
import helloworld.handlers.SimpleHandlerInterface;
import org.junit.Before;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static helloworld.ContextUtil.getContext;
import static org.junit.Assert.*;

public class SimpleHandlerTest {
	private Gson gson;

	private Injector injector;

	@Before
	public void init() {
		gson = new GsonBuilder().setPrettyPrinting().create();
		injector = Guice.createInjector(new TestModules());
	}

	@Test
	public void happyPath() {
		Map<String, String> data = new HashMap<>();
		data.put("number", "23");
		Context context = getContext();
		String resp = injector.getInstance(SimpleHandlerInterface.class).handleRequest(data, context);
		Map<String,String> map = gson.fromJson(resp, Map.class);
		assertEquals(map.get("number"), "23");
		assertNull(map.get("error"));
	}

	@Test
	public void missingParam() {
		Map<String, String> data = new HashMap<>();
		data.put("lumber", "25");
		Context context = getContext();
		String resp = injector.getInstance(SimpleHandlerInterface.class).handleRequest(data, context);
		Map<String,String> map = gson.fromJson(resp, Map.class);
		assertNotNull(map.get("error"));
	}
}
