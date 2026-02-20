package com.innoq.lvm.las.postbox.controller;

import com.innoq.lvm.las.postbox.model.Message;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestClient;
import org.springframework.web.servlet.ModelAndView;

@Controller
@CrossOrigin
@RequestMapping("/m50000")
public class MessagesController {

    private static final Logger log = LoggerFactory.getLogger(MessagesController.class);

    @Value("${lasRestServiceUrl}")
    private String lasRestServiceUrl;

    @Value("${lasRocaUrl}")
    private String lasRocaUrl;

    private final RestClient restClient = RestClient.create();

    @GetMapping("/messages")
    public ModelAndView index() {
        Message[] messages = getMessagesFromService();
        return new ModelAndView("messages/index", "messages", messages);
    }

    @GetMapping("/messages/{messageId}")
    public ModelAndView show(@PathVariable long messageId) {
        Message message = getMessageFromServiceByMessageId(messageId);
        return new ModelAndView("messages/show", "message", message);
    }

    private Message[] getMessagesFromService() {
        log.info("Fetching messages from {}", lasRestServiceUrl);
        Message[] messages = restClient.get()
            .uri(lasRestServiceUrl + "/briefkasten/m50000/")
            .retrieve()
            .body(Message[].class);

        if (messages == null) return new Message[0];

        return java.util.Arrays.stream(messages)
            .map(m -> m.withReferenceUri(
                lasRocaUrl + "/partners/" + m.partnerId() + "/contracts/" + m.referenceId()))
            .toArray(Message[]::new);
    }

    private Message getMessageFromServiceByMessageId(long messageId) {
        log.info("Fetching message {} from {}", messageId, lasRestServiceUrl);
        return restClient.get()
            .uri(lasRestServiceUrl + "/briefkasten/m50000/" + messageId)
            .retrieve()
            .body(Message.class);
    }
}
