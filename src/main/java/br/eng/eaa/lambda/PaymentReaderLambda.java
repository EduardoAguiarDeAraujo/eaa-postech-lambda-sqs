package br.eng.eaa.lambda;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.LambdaLogger;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import software.amazon.awssdk.services.sqs.model.Message;

@Named("paymentreader")
public class PaymentReaderLambda implements RequestHandler<Object, OutputProcessamento> {

    @Inject
    private QueueService queueService;

    @Override
    public OutputProcessamento handleRequest(Object o, Context context) {

        LambdaLogger logger = context.getLogger();

        Message message = queueService.receiveMessage();
        if (message == null) {
            return null;
        }

        logger.log("Message received: " +  message.body());
        var processed = message.body();
        logger.log("Message processed: " + processed);

        var msgSpliter = processed.split(" - ");
        var descricao = msgSpliter[0];
        var valor = Integer.parseInt(msgSpliter[1]);
        var codigoTransacao = msgSpliter[2];

        return new OutputProcessamento(descricao, valor, codigoTransacao);

    }
}
