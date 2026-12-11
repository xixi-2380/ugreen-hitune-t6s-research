package com.startburst.sdk.api;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface IStartBurstConfig {
    void enableVoiceClone(boolean z10);

    void isDebug(boolean z10);

    void setAppId(String str);

    void setCallRecordChannel(int i3);

    void setContext(Context context);

    void setCustomPrompt(String str);

    void setDebugConfig(HashMap<String, String> map);

    void setEnableCangMsg(boolean z10);

    void setEnableEarbudsSwitchSync(boolean z10);

    void setEnableEmotionSync(boolean z10);
}
