package helloworld.handlers;

import com.amazonaws.services.lambda.runtime.Context;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.inject.Inject;
import helloworld.service.PrimeCalcInterface;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;

public class SimpleHandler implements SimpleHandlerInterface {
	private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

	private final PrimeCalcInterface primeCalcInterface;

	@Inject
	public SimpleHandler(PrimeCalcInterface primeCalcInterface) {
		this.primeCalcInterface = primeCalcInterface;
	}

	public String handleRequest(Map<String, String> event, Context context) {
		Logger logger = LogManager.getLogger(SimpleHandler.class);
//		LambdaLogger logger = context.getLogger();
		context.getLogger().log("Context logger in request");
		logger.info("Simple handler");

		Map<String,String> resp = new HashMap<>();

		String number = event.get("number");
		if(number == null) {
			logger.error("No key named 'number' exists");
			resp.put("error", "No key named 'number' exists");
			return gson.toJson(resp);
		}

		int value;
		try {
			value = Integer.parseInt(number);
		} catch(Exception e) {
			logger.error("Error getting value: " + e.getMessage());
			resp.put("error", e.getMessage());
			return gson.toJson(resp);
		}

		boolean bool;
		try {
			bool = primeCalcInterface.isPrime(value);
		} catch(RuntimeException e) {
			logger.error("Error calculating factors");
			resp.put("error", e.getMessage());
			return gson.toJson(resp);
		}

		resp.put("prime", bool ? "true" : "false");
		resp.put("number", number);

		logger.info("Remaining seconds: " + context.getRemainingTimeInMillis() / 1000);
		try {
			Thread.sleep(10000);
		} catch(InterruptedException e) {
			logger.error("What happened?");
		}
		logger.info("Exiting with seconds: " + context.getRemainingTimeInMillis() / 1000);

		return gson.toJson(resp);
	}
}
