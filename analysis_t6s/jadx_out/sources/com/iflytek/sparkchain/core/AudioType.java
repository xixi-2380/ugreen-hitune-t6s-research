package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public enum AudioType {
    MP3("mp3"),
    WAV("wav"),
    AAC("aac"),
    PCM("pcm");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22541a;

    AudioType(String str) {
        this.f22541a = str;
    }

    public String getValue() {
        return this.f22541a;
    }
}
