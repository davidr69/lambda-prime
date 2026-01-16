package helloworld.handlers;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.LambdaLogger;
import com.amazonaws.services.lambda.runtime.events.SNSEvent;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.inject.Inject;
import helloworld.model.PrimeRequest;
import helloworld.service.PrimeCalcInterface;

import java.util.List;

public class SnsHandler implements SnsHandlerInterface {
	private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
	private String message;
	private final PrimeCalcInterface primeCalcInterface;

	@Inject
	public SnsHandler(PrimeCalcInterface primeCalcInterface) {
		this.primeCalcInterface = primeCalcInterface;
	}

	@Override
	public String handleRequest(SNSEvent event, Context context) {
		LambdaLogger logger = context.getLogger();
		logger.log("Processing SNS event");

		List<SNSEvent.SNSRecord> records = event.getRecords();
		logger.log("I think I got the records");
		if(records == null) {
			logger.log("No records?");
			return "No records!!!";
		}
		logger.log("Record count: " + records.size());
		records.forEach( e -> {
			SNSEvent.SNS sns = e.getSNS();
			try {
				Integer num = parseMessage(sns.getMessage()).getNumber();
				boolean isPrime = primeCalcInterface.isPrime(num);
				message = isPrime ? "yes" : "no";
			} catch(Exception ex) {
				message = ex.getMessage();
			}
		});
		return message;
	}

	private PrimeRequest parseMessage(String json) throws RuntimeException {
		PrimeRequest req;
		try {
			req = gson.fromJson(json, PrimeRequest.class);
		} catch(Exception e) {
			throw new RuntimeException(e.getMessage());
		}
		if(req.getNumber() < 1) {
			throw new RuntimeException("Invalid number");
		}
		return req;
	}
}
