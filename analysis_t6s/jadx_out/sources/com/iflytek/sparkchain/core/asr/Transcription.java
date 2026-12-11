package com.iflytek.sparkchain.core.asr;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Transcription {
    private int index;
    private List<Segment> segments;

    public int getIndex() {
        return this.index;
    }

    public List<Segment> getSegments() {
        return this.segments;
    }

    public void setIndex(int i3) {
        this.index = i3;
    }

    public void setSegments(List<Segment> list) {
        this.segments = list;
    }
}
