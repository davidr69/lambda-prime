package helloworld.invoker;

import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;
import software.amazon.awssdk.services.lambda.LambdaClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.lambda.model.InvokeRequest;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.lambda.model.InvokeResponse;
import software.amazon.awssdk.services.lambda.model.LambdaException;

/*public interface RemoteLambda {
	//@LambdaFunction(functionName="CountCats")
	CountCatsOutput countCats(CountCatsInput input);
}*/

public class RemoteLambda {
	public void foo() {
		LambdaClient lambdaClient = LambdaClient.builder().build();
		InvokeRequest invokeRequest = InvokeRequest.builder()
				.functionName("prime-lamba-simple").build();
		InvokeResponse invokeResponse = lambdaClient.invoke(invokeRequest);
	}
}
