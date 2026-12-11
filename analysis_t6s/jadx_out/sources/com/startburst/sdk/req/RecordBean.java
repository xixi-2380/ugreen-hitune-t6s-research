package com.startburst.sdk.req;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class RecordBean {
    private String asrText;
    private String audioPath;
    private boolean audioPlaying;
    private LanguageType fromLan;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f26049id;
    private boolean open;
    private boolean recording;
    private boolean summarying;
    private String summeryText;
    private LanguageType target;
    private long time;
    private String translateText;
    private boolean translateing;

    public String getAsrText() {
        return this.asrText;
    }

    public String getAudioPath() {
        return this.audioPath;
    }

    public LanguageType getFromLan() {
        if (this.fromLan == null) {
            this.fromLan = LanguageType.ZH_CN;
        }
        return this.fromLan;
    }

    public String getId() {
        return this.f26049id;
    }

    public String getSummeryText() {
        return this.summeryText;
    }

    public LanguageType getTarget() {
        if (this.target == null) {
            this.target = LanguageType.EN_US;
        }
        return this.target;
    }

    public long getTime() {
        return this.time;
    }

    public String getTranslateText() {
        return this.translateText;
    }

    public boolean isAudioPlaying() {
        return this.audioPlaying;
    }

    public boolean isOpen() {
        return this.open;
    }

    public boolean isRecording() {
        return this.recording;
    }

    public boolean isSummarying() {
        return this.summarying;
    }

    public boolean isTranslateing() {
        return this.translateing;
    }

    public void setAsrText(String str) {
        this.asrText = str;
    }

    public void setAudioPath(String str) {
        this.audioPath = str;
    }

    public void setAudioPlaying(boolean z10) {
        this.audioPlaying = z10;
    }

    public void setFromLan(LanguageType languageType) {
        this.fromLan = languageType;
    }

    public void setId(String str) {
        this.f26049id = str;
    }

    public void setOpen(boolean z10) {
        this.open = z10;
    }

    public void setRecording(boolean z10) {
        this.recording = z10;
    }

    public void setSummarying(boolean z10) {
        this.summarying = z10;
    }

    public void setSummeryText(String str) {
        this.summeryText = str;
    }

    public void setTarget(LanguageType languageType) {
        this.target = languageType;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public void setTranslateText(String str) {
        this.translateText = str;
    }

    public void setTranslateing(boolean z10) {
        this.translateing = z10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RecordBean{id='");
        sb2.append(this.f26049id);
        sb2.append("', asrText='");
        sb2.append(this.asrText);
        sb2.append("', summeryText='");
        sb2.append(this.summeryText);
        sb2.append("', translateText='");
        sb2.append(this.translateText);
        sb2.append("', recording=");
        sb2.append(this.recording);
        sb2.append(", summarying=");
        sb2.append(this.summarying);
        sb2.append(", translateing=");
        sb2.append(this.translateing);
        sb2.append(", open=");
        sb2.append(this.open);
        sb2.append(", audioPlaying=");
        sb2.append(this.audioPlaying);
        sb2.append(", fromLan=");
        sb2.append(this.fromLan);
        sb2.append(", target=");
        sb2.append(this.target);
        sb2.append(", audioPath='");
        return d1.p(this.audioPath, "'}", sb2);
    }
}
