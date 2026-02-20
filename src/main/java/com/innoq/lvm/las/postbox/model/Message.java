package com.innoq.lvm.las.postbox.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Message(
    @JsonProperty("userId") String userId,
    @JsonProperty("entryId") int entryId,
    @JsonProperty("datum") String date,
    @JsonProperty("text") String text,
    @JsonProperty("bezug") String reference,
    @JsonProperty("bezugId") int referenceId,
    @JsonProperty("bezugURI") String referenceUri,
    @JsonProperty("partnerId") int partnerId
) {
    public Message withReferenceUri(String uri) {
        return new Message(userId, entryId, date, text, reference, referenceId, uri, partnerId);
    }
}
