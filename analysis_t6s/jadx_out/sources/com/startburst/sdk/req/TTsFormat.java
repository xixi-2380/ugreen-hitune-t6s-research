package com.startburst.sdk.req;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public enum TTsFormat {
    MP3("mp3"),
    OGG("ogg_opus"),
    PCM("pcm");

    private final String type;

    TTsFormat(String str) {
        this.type = str;
    }

    public String getType() {
        return this.type;
    }
}
