package com.startburst.sdk.api;

import com.startburst.sdk.req.LanguageType;
import com.startburst.sdk.req.TTsFormat;
import com.startburst.sdk.req.TTsType;
import com.startburst.sdk.req.VcData;
import com.startburst.sdk.req.VcSpeeker;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface IStartBurstPhoneApi {
    public static final int ASR_RESULT_SPLIT = 1;

    void cancleSplitRequest();

    void connect(String str, String str2, String str3, String str4);

    List<VcData> getChatCache();

    void getVcSpeekerList(ISpeekerListCallback iSpeekerListCallback);

    String getVoiceCloneText();

    boolean hasAuthentication();

    void register(String str, String str2, byte[] bArr, byte[] bArr2, IRegisterCallback iRegisterCallback);

    void release();

    void setConnectionCallback(IConnectionCallback iConnectionCallback);

    void setVcSpeeker(VcSpeeker vcSpeeker);

    void setiVoiceCloneCallback(IVoiceCloneCallback iVoiceCloneCallback);

    void setupVoiceChatCallback(IVoiceChatCallback iVoiceChatCallback);

    @Deprecated
    void startPhoneRecordAsr();

    void startPhoneRecordAsr(IAsrCallback iAsrCallback);

    void startPhoneRecordAsr(boolean z10, LanguageType languageType, LanguageType languageType2, IAsrCallback iAsrCallback);

    void startPhoneRecordAsr(boolean z10, LanguageType languageType, LanguageType languageType2, boolean z11, TTsFormat tTsFormat, TTsType tTsType, String str, float f10, IAsrCallback iAsrCallback);

    void startPhoneVoiceChat();

    void startVoiceClone();

    void stopPhoneRecordAsr();

    void stopPhoneVoiceChat();

    void stopVoiceClone();

    void summaryBytextWithSplit(String str, ISplitRequestCallback iSplitRequestCallback);

    void translateBytextWithSplit(String str, LanguageType languageType, LanguageType languageType2, ISplitRequestCallback iSplitRequestCallback);
}
