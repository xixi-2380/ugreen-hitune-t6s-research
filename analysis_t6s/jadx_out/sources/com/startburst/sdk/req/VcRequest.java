package com.startburst.sdk.req;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class VcRequest {
    private String contextId;
    private String customPrompt;
    private boolean debugEnable;
    private int dialogId;
    private boolean emotion;
    private OpusExtraInfo extraInfo;
    private String language;
    private String role;
    private String sampleText;
    private boolean tts;
    private String ttsAudioFormat;
    private int ttsBinaryBurstSize;
    private int ttsSampleRate;
    private String ttsSpeakerId;
    private String ttsSpeakerType;
    private String type;
    private String format = "raw";
    private int sampleRate = 16000;
    private int channel = 1;
    private String codec = "raw";

    public int getChannel() {
        return this.channel;
    }

    public String getCodec() {
        return this.codec;
    }

    public String getContextId() {
        return this.contextId;
    }

    public String getCustomPrompt() {
        return this.customPrompt;
    }

    public int getDialogId() {
        return this.dialogId;
    }

    public OpusExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public String getFormat() {
        return this.format;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getRole() {
        return this.role;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public String getSampleText() {
        return this.sampleText;
    }

    public String getTtsAudioFormat() {
        return this.ttsAudioFormat;
    }

    public int getTtsBinaryBurstSize() {
        return this.ttsBinaryBurstSize;
    }

    public int getTtsSampleRate() {
        return this.ttsSampleRate;
    }

    public String getTtsSpeakerId() {
        return this.ttsSpeakerId;
    }

    public String getTtsSpeakerType() {
        return this.ttsSpeakerType;
    }

    public String getType() {
        return this.type;
    }

    public boolean isDebugEnable() {
        return this.debugEnable;
    }

    public boolean isEmotion() {
        return this.emotion;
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

    public void setContextId(String str) {
        this.contextId = str;
    }

    public void setCustomPrompt(String str) {
        this.customPrompt = str;
    }

    public void setDebugEnable(boolean z10) {
        this.debugEnable = z10;
    }

    public void setDialogId(int i3) {
        this.dialogId = i3;
    }

    public void setEmotion(boolean z10) {
        this.emotion = z10;
    }

    public void setExtraInfo(OpusExtraInfo opusExtraInfo) {
        this.extraInfo = opusExtraInfo;
    }

    public void setFormat(String str) {
        this.format = str;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setRole(String str) {
        this.role = str;
    }

    public void setSampleRate(int i3) {
        this.sampleRate = i3;
    }

    public void setSampleText(String str) {
        this.sampleText = str;
    }

    public void setTts(boolean z10) {
        this.tts = z10;
    }

    public void setTtsAudioFormat(String str) {
        this.ttsAudioFormat = str;
    }

    public void setTtsBinaryBurstSize(int i3) {
        this.ttsBinaryBurstSize = i3;
    }

    public void setTtsSampleRate(int i3) {
        this.ttsSampleRate = i3;
    }

    public void setTtsSpeakerId(String str) {
        this.ttsSpeakerId = str;
    }

    public void setTtsSpeakerType(String str) {
        this.ttsSpeakerType = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
