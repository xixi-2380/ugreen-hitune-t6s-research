package com.iflytek.sparkchain.media;

import com.iflytek.sparkchain.core.ConstStr;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum AudioType implements ConstStr {
    MP3("mp3"),
    WAV("wav"),
    AAC("aac"),
    PCM("pcm");

    private final String value;

    AudioType(String str) {
        this.value = str;
    }

    @Override // com.iflytek.sparkchain.core.ConstStr
    public String getValue() {
        return this.value;
    }
}
