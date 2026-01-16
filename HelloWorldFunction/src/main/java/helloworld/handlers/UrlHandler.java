package helloworld.handlers;

import java.util.HashMap;
import java.util.Map;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.LambdaLogger;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import com.google.gson.Gson;

import com.google.gson.GsonBuilder;
import com.google.inject.Inject;
import helloworld.model.PrimeRequest;
import helloworld.model.PrimeResponse;
import helloworld.service.PrimeCalcInterface;

public class UrlHandler implements UrlHandlerInterface {
	private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

	private final PrimeCalcInterface primeCalcInterface;

	@Inject
	public UrlHandler(PrimeCalcInterface primeCalcInterface) {
		this.primeCalcInterface = primeCalcInterface;
	}

	public APIGatewayProxyResponseEvent handleRequest(final APIGatewayProxyRequestEvent input, final Context context) {
		LambdaLogger logger = context.getLogger();

		Map<String, String> headers = new HashMap<>();
		headers.put("Content-Type", "application/json");
		headers.put("X-Custom-Header", "application/json");

		APIGatewayProxyResponseEvent response = new APIGatewayProxyResponseEvent()
				.withHeaders(headers);

		String body = input.getBody();
		if(body == null) {
			logger.log("Error; body is empty");
			return response.withStatusCode(400).withBody(makeError("must supply parameters"));
		}
		logger.log(body);

		PrimeRequest req;
		try {
			req = new Gson().fromJson(body, PrimeRequest.class);
		} catch(Exception e) {
			logger.log("Error unmarshalling");
			return response.withStatusCode(400).withBody(makeError(e.getMessage()));
		}

		PrimeResponse resp = new PrimeResponse();
		try {
			resp.setPrime(primeCalcInterface.isPrime(req.getNumber()));
		} catch(RuntimeException e) {
			logger.log("Error finding factors: " + e.getMessage());
			return response
					.withStatusCode(400)
					.withBody(makeError(e.getMessage()));
		}

		return response
				.withStatusCode(200)
				.withBody(new Gson().toJson(resp, PrimeResponse.class));
	}

	private String makeError(String msg) {
		return String.format("{'error':'%s'}", msg);
	}
}
