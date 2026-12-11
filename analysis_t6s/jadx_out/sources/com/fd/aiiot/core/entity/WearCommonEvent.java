package com.fd.aiiot.core.entity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class WearCommonEvent {
    private String eventContent;
    private String eventIdentifier;
    private String trackId;

    public String getEventContent() {
        return this.eventContent;
    }

    public String getEventIdentifier() {
        return this.eventIdentifier;
    }

    public String getTrackId() {
        String str = this.trackId;
        return str == null ? "" : str;
    }

    public void setEventContent(String str) {
        this.eventContent = str;
    }

    public void setEventIdentifier(String str) {
        this.eventIdentifier = str;
    }

    public void setTrackId(String str) {
        this.trackId = str;
    }
}
