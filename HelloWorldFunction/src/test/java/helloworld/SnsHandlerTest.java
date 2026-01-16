package helloworld;

import com.amazonaws.services.lambda.runtime.events.SNSEvent;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.inject.Guice;
import com.google.inject.Injector;
import helloworld.guice.TestModules;
import helloworld.handlers.SnsHandlerInterface;
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static helloworld.ContextUtil.getContext;

public class SnsHandlerTest {
	private Gson gson;

	private Injector injector;

	@Before
	public void init() {
		gson = new GsonBuilder().setPrettyPrinting().create();
		injector = Guice.createInjector(new TestModules());
	}

	@Test
	public void happyPath() {
		SNSEvent.SNS sns = new SNSEvent.SNS();
		sns.setMessage("{'number':'23'}");

		SNSEvent.SNSRecord record = new SNSEvent.SNSRecord();
		record.setSns(sns);

		List<SNSEvent.SNSRecord> list = new ArrayList<>();
		list.add(record);

		SNSEvent event = new SNSEvent();
		event.setRecords(list);

		String resp = injector.getInstance(SnsHandlerInterface.class).handleRequest(event, getContext());

		assertTrue(resp.equals("yes") || resp.equals("no"));
	}

	@Test
	public void noMessage() {
		SNSEvent.SNS sns = new SNSEvent.SNS();

		SNSEvent.SNSRecord record = new SNSEvent.SNSRecord();
		record.setSns(sns);

		List<SNSEvent.SNSRecord> list = new ArrayList<>();
		list.add(record);

		SNSEvent event = new SNSEvent();
		event.setRecords(list);

		String resp = injector.getInstance(SnsHandlerInterface.class).handleRequest(event, getContext());

		assertTrue(resp.startsWith("Cannot invoke"));
	}
}
