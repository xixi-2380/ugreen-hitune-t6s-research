package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ChatParam {
    private String mAuditing;
    private String mChatID;
    private String mDomain;
    private String mUid;
    private String mUrl;
    private float mTemperature = -1.0f;
    private int mTopK = -1;
    private int mMaxToken = -1;
    private AiRequest.Builder paramBuilder = AiRequest.builder();

    private ChatParam() {
    }

    public static ChatParam builder() {
        return new ChatParam();
    }

    public ChatParam auditing(String str) {
        this.mAuditing = str;
        return this;
    }

    public ChatParam chatID(String str) {
        this.mChatID = str;
        return this;
    }

    public ChatParam domain(String str) {
        this.mDomain = str;
        return this;
    }

    public String getAuditing() {
        return this.mAuditing;
    }

    public String getChatID() {
        return this.mChatID;
    }

    public String getDomain() {
        return this.mDomain;
    }

    public int getMaxToken() {
        return this.mMaxToken;
    }

    public long getParamListHandle() {
        return this.paramBuilder.build().getHandle();
    }

    public float getTemperature() {
        return this.mTemperature;
    }

    public int getTopK() {
        return this.mTopK;
    }

    public String getUid() {
        return this.mUid;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public ChatParam maxToken(int i3) {
        this.mMaxToken = i3;
        return this;
    }

    public ChatParam param(String str, double d10) {
        this.paramBuilder.param(str, d10);
        return this;
    }

    public ChatParam temperature(float f10) {
        this.mTemperature = f10;
        return this;
    }

    public ChatParam topK(int i3) {
        this.mTopK = i3;
        return this;
    }

    public ChatParam uid(String str) {
        this.mUid = str;
        return this;
    }

    public ChatParam url(String str) {
        this.mUrl = str;
        return this;
    }

    public ChatParam param(String str, int i3) {
        this.paramBuilder.param(str, i3);
        return this;
    }

    public ChatParam param(String str, String str2) {
        this.paramBuilder.param(str, str2);
        return this;
    }

    public ChatParam param(String str, boolean z10) {
        this.paramBuilder.param(str, z10);
        return this;
    }
}
