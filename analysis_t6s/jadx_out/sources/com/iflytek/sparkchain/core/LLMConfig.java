package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class LLMConfig {
    private String mAuditing;
    private String mChatID;
    private String mDomain;
    private boolean mShowRefLabel;
    private String mTools;
    private String mUid;
    private String mUrl;
    private float mTemperature = -1.0f;
    private int mTopK = -1;
    private int mMaxToken = -1;
    private AiRequest.Builder paramBuilder = null;
    private int mHandleId = -1;

    private LLMConfig() {
    }

    public static LLMConfig builder() {
        return new LLMConfig();
    }

    public LLMConfig auditing(String str) {
        this.mAuditing = str;
        return this;
    }

    public LLMConfig chatID(String str) {
        this.mChatID = str;
        return this;
    }

    public LLMConfig domain(String str) {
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

    public float getTemperature() {
        return this.mTemperature;
    }

    public String getTools() {
        return this.mTools;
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

    public boolean isShowRefLabel() {
        return this.mShowRefLabel;
    }

    public LLMConfig maxToken(int i3) {
        this.mMaxToken = i3;
        return this;
    }

    public LLMConfig param(String str, double d10) {
        if (this.paramBuilder == null) {
            AiRequest.Builder builder = AiRequest.builder();
            this.paramBuilder = builder;
            this.mHandleId = builder.build().getHandle();
        }
        this.paramBuilder.param(str, d10);
        return this;
    }

    public LLMConfig showRefLabel(boolean z10) {
        this.mShowRefLabel = z10;
        return this;
    }

    public LLMConfig temperature(float f10) {
        this.mTemperature = f10;
        return this;
    }

    public LLMConfig tools(String str) {
        this.mTools = str;
        return this;
    }

    public LLMConfig topK(int i3) {
        this.mTopK = i3;
        return this;
    }

    public LLMConfig uid(String str) {
        this.mUid = str;
        return this;
    }

    public LLMConfig url(String str) {
        this.mUrl = str;
        return this;
    }

    public LLMConfig param(String str, int i3) {
        if (this.paramBuilder == null) {
            AiRequest.Builder builder = AiRequest.builder();
            this.paramBuilder = builder;
            this.mHandleId = builder.build().getHandle();
        }
        this.paramBuilder.param(str, i3);
        return this;
    }

    public LLMConfig param(String str, String str2) {
        if (this.paramBuilder == null) {
            AiRequest.Builder builder = AiRequest.builder();
            this.paramBuilder = builder;
            this.mHandleId = builder.build().getHandle();
        }
        this.paramBuilder.param(str, str2);
        return this;
    }

    public LLMConfig param(String str, boolean z10) {
        if (this.paramBuilder == null) {
            AiRequest.Builder builder = AiRequest.builder();
            this.paramBuilder = builder;
            this.mHandleId = builder.build().getHandle();
        }
        this.paramBuilder.param(str, z10);
        return this;
    }
}
