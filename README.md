# prime lambda

### Determines whether a number is prime.

The functionality of these Lambda functions is not very interesting.
The purpose of this codebase is to demonstrate multiple types of
handlers for invoking.

Although multiple handler types have been implemented, they can all
share the same package:

![lambda_functions.png](images%2Flambda_functions.png)

## URL handler

This handler requires the function to be defined with a URL handler:

![function_url.png](images%2Ffunction_url.png)

Once selected, the Lambda function can be invoked as follows:

```shell
$ curl -d '{"number":23}' -H 'content-type: application/json' 'https://mz2bf3ecawsmtdj72kfdt7q74y0dvlvg.lambda-url.us-east-1.on.aws/'
```

## SNS handler

## Map

# Deploy:

From the code root (HelloWorldFunction):

```shell
$ gradle buildZip
```

This produces a zip file in build/distributions. To upload:

```shell
$ cd build/distributions
$ aws lambda update-function-code --function-name prime-lambda --zip-file fileb://HelloWorldFunction.zip
```

A response similar to this should be displayed:
![upload.png](images%2Fupload.png)
