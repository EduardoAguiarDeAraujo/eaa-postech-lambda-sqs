package br.eng.eaa.lambda;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.UUID;

@Named("paymentprocess")
public class PaymentProcessLambda implements RequestHandler<InputModel, OutputModel> {

    @Inject
    private QueueService queueService;

    @Override
    public OutputModel handleRequest(InputModel input, Context context) {

        String codigoTransacao = UUID.randomUUID().toString();
        var response = queueService.sendMessage(input.getDescricao() + " - " + input.getValor() + " - " + codigoTransacao);

        OutputModel output = new OutputModel();
        output.setIdentificador(codigoTransacao);
        output.setPaymentData(input.getDescricao() + " - " + input.getValor());
        output.setMessageId(response.messageId());

        return output;
    }
}
