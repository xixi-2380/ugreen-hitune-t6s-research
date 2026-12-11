package com.startburst.sdk.req;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class WsAsrReq {
    public static final String TYPE_DATA = "data";
    public static final String TYPE_START = "start";
    public static final String TYPE_STOP = "stop";
    private String data;
    private boolean enableTranslateImprove;
    private int endWindowSize;
    private OpusExtraInfo extraInfo;
    private String fileId;
    private String language;
    private boolean summary;
    private String targetLanguage;
    private String text;
    private boolean translate;
    private boolean tts;
    private String ttsAudioFormat;
    private String ttsSpeaker;
    private float ttsSpeed;
    private String ttsType;
    private String type;
    private String format = "raw";
    private int sampleRate = 16000;
    private int channel = 1;
    private String codec = "raw";
    private boolean speakerSeparate = false;

    public int getChannel() {
        return this.channel;
    }

    public String getCodec() {
        return this.codec;
    }

    public String getData() {
        return this.data;
    }

    public int getEndWindowSize() {
        return this.endWindowSize;
    }

    public OpusExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public String getFileId() {
        return this.fileId;
    }

    public String getFormat() {
        return this.format;
    }

    public String getLanguage() {
        return this.language;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public String getTargetLanguage() {
        return this.targetLanguage;
    }

    public String getText() {
        return this.text;
    }

    public String getTtsAudioFormat() {
        return this.ttsAudioFormat;
    }

    public String getTtsSpeaker() {
        return this.ttsSpeaker;
    }

    public float getTtsSpeed() {
        return this.ttsSpeed;
    }

    public String getTtsType() {
        return this.ttsType;
    }

    public String getType() {
        return this.type;
    }

    public boolean isEnableTranslateImprove() {
        return this.enableTranslateImprove;
    }

    public boolean isSpeakerSeparate() {
        return this.speakerSeparate;
    }

    public boolean isSummary() {
        return this.summary;
    }

    public boolean isTranslate() {
        return this.translate;
    }

    public boolean isTts() {
        return this.tts;
    }

    public void setChannel(int i3) {
        this.channel = i3;
    }

    public void setCodec(String str) {
        this.codec = str;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setEnableTranslateImprove(boolean z10) {
        this.enableTranslateImprove = z10;
    }

    public void setEndWindowSize(int i3) {
        this.endWindowSize = i3;
    }

    public void setExtraInfo(OpusExtraInfo opusExtraInfo) {
        this.extraInfo = opusExtraInfo;
    }

    public void setFileId(String str) {
        this.fileId = str;
    }

    public void setFormat(String str) {
        this.format = str;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setSampleRate(int i3) {
        this.sampleRate = i3;
    }

    public void setSpeakerSeparate(boolean z10) {
        this.speakerSeparate = z10;
    }

    public void setSummary(boolean z10) {
        this.summary = z10;
    }

    public void setTargetLanguage(String str) {
        this.targetLanguage = str;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setTranslate(boolean z10) {
        this.translate = z10;
    }

    public void setTts(boolean z10) {
        this.tts = z10;
    }

    public void setTtsAudioFormat(String str) {
        this.ttsAudioFormat = str;
    }

    public void setTtsSpeaker(String str) {
        this.ttsSpeaker = str;
    }

    public void setTtsSpeed(float f10) {
        this.ttsSpeed = f10;
    }

    public void setTtsType(String str) {
        this.ttsType = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
