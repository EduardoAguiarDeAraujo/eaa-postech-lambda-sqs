package br.eng.eaa.lambda;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.Message;
import software.amazon.awssdk.services.sqs.model.SendMessageResponse;

import java.util.List;

@ApplicationScoped
public class QueueService {

    @Inject
    SqsClient sqsClient;

    @ConfigProperty(name = "sqs.queue.url")
    private String queueUrl;

//    public QueueService() {
//        this.sqsClient = SqsClient.builder().region(Region.US_EAST_1).build();
//    }

    public SendMessageResponse sendMessage(String messageBody) {
        SendMessageResponse response = sqsClient.sendMessage(m -> m.queueUrl(queueUrl).messageBody(messageBody));
        return response;
    }

    public Message receiveMessage() {
        List<Message> messages = sqsClient.receiveMessage(r -> r.queueUrl(queueUrl)).messages();
        if (messages.size() > 0) {
            sqsClient.deleteMessage(d -> d.queueUrl(queueUrl).receiptHandle(messages.get(0).receiptHandle()));
            return messages.get(0);
        }
        return null;
    }

}
