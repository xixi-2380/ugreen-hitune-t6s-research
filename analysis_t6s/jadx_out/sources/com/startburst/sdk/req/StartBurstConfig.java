package com.startburst.sdk.req;

import android.content.Context;
import com.startburst.sdk.api.IStartBurstConfig;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class StartBurstConfig implements IStartBurstConfig {
    public static HashMap<String, String> debugConfig;
    public String appId;
    public int callRecordChannel;
    public Context context;
    public String customPrompt;
    public boolean enableCangMsg;
    public boolean enableEarbudsSwitchSync;
    public boolean enableEmotionSync;
    public boolean isDebug;
    public boolean withVoiceClone;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {
        private String appId;
        private int callRecordChannel = 1;
        private Context context;
        private String customPrompt;
        private HashMap<String, String> debugConfig;
        private boolean enableCangMsg;
        private boolean enableEarbudsSwitchSync;
        private boolean enableEmotionSync;
        private boolean isDebug;
        private boolean withVoiceClone;

        public Builder(Context context) {
            this.context = context;
        }

        public StartBurstConfig build() {
            return new StartBurstConfig(this);
        }

        public Builder enableEarbudsSwitchSync(boolean z10) {
            this.enableEarbudsSwitchSync = z10;
            return this;
        }

        public Builder enableEmotionSyncToDevice(boolean z10) {
            this.enableEmotionSync = z10;
            return this;
        }

        public Builder enableTextSyncToDevice(boolean z10) {
            this.enableCangMsg = z10;
            return this;
        }

        public Builder setAppId(String str) {
            this.appId = str;
            return this;
        }

        public Builder setCallRecordChannel(int i3) {
            this.callRecordChannel = i3;
            return this;
        }

        public Builder setCustomPrompt(String str) {
            this.customPrompt = str;
            return this;
        }

        public Builder setDebugConfig(HashMap<String, String> map) {
            this.debugConfig = map;
            return this;
        }

        public Builder setWithVoiceClone(boolean z10) {
            this.withVoiceClone = z10;
            return this;
        }

        public Builder withDebug(boolean z10) {
            this.isDebug = z10;
            return this;
        }
    }

    public StartBurstConfig(Builder builder) {
        this.callRecordChannel = 1;
        this.enableCangMsg = builder.enableCangMsg;
        this.enableEarbudsSwitchSync = builder.enableEarbudsSwitchSync;
        this.enableEmotionSync = builder.enableEmotionSync;
        this.isDebug = builder.isDebug;
        this.appId = builder.appId;
        this.customPrompt = builder.customPrompt;
        debugConfig = builder.debugConfig;
        this.withVoiceClone = builder.withVoiceClone;
        this.callRecordChannel = builder.callRecordChannel;
        this.context = builder.context;
    }

    @Override // com.startburst.sdk.api.IStartBurstConfig
    public void enableVoiceClone(boolean z10) {
    }

    @Override // com.startburst.sdk.api.IStartBurstConfig
    public void isDebug(boolean z10) {
    }

    @Override // com.startburst.sdk.api.IStartBurstConfig
    public void setAppId(String str) {
    }

    @Override // com.startburst.sdk.api.IStartBurstConfig
    public void setCallRecordChannel(int i3) {
    }

    @Override // com.startburst.sdk.api.IStartBurstConfig
    public void setContext(Context context) {
    }

    @Override // com.startburst.sdk.api.IStartBurstConfig
    public void setCustomPrompt(String str) {
    }

    @Override // com.startburst.sdk.api.IStartBurstConfig
    public void setDebugConfig(HashMap<String, String> map) {
    }

    @Override // com.startburst.sdk.api.IStartBurstConfig
    public void setEnableCangMsg(boolean z10) {
    }

    @Override // com.startburst.sdk.api.IStartBurstConfig
    public void setEnableEarbudsSwitchSync(boolean z10) {
    }

    @Override // com.startburst.sdk.api.IStartBurstConfig
    public void setEnableEmotionSync(boolean z10) {
    }
}
