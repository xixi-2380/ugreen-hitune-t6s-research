package com.startburst.sdk.api;

import com.doubaosdk.doubaoagentsdk.callback.BtMsgCallback;
import com.doubaosdk.doubaoagentsdk.callback.IFileSaveCallback;
import com.doubaosdk.doubaoagentsdk.callback.OnBtInitStateListener;
import com.startburst.sdk.req.LanguageType;
import com.startburst.sdk.req.TTsFormat;
import com.startburst.sdk.req.TTsType;
import com.startburst.sdk.req.VcData;
import com.startburst.sdk.req.VcSpeeker;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface IStartBurstDeviceApi {
    public static final int ASR_RESULT_SPLIT = 1;

    void cancelTextToImage(String str);

    void cancleFileTask();

    void cancleSummaryBytext();

    void cancleTranslateSplit();

    void enableSpeakerSeparate(boolean z10);

    List<VcData> getChatCache();

    String getDeviceName();

    void getVcSpeekerList(ISpeekerListCallback iSpeekerListCallback);

    boolean hasAuthentication();

    void initBtHandler(OnBtInitStateListener onBtInitStateListener);

    boolean isConnected();

    void queryByTaskId(String str, ITextToImageCallback iTextToImageCallback);

    void release();

    void setAsrResultType(int i3);

    void setAudioSaveCallback(IFileSaveCallback iFileSaveCallback);

    void setBtMsgCallBack(BtMsgCallback btMsgCallback);

    void setConnectionCallback(IConnectionCallback iConnectionCallback);

    void setDeviceAsrCallback(IAsrCallback iAsrCallback);

    void setDeviceTranslateLanguage(LanguageType languageType, LanguageType languageType2);

    void setOnDeviceRecordStateListener(OnDeviceRecordStateListener onDeviceRecordStateListener);

    void setVcSpeeker(VcSpeeker vcSpeeker);

    void setVoiceChatLanguage(LanguageType languageType);

    void setupVoiceChatCallback(IVoiceChatCallback iVoiceChatCallback);

    void startA2DPTranslate(LanguageType languageType, LanguageType languageType2);

    void startDeviceRecord(int i3);

    void startDeviceRecord(int i3, String str);

    void startDeviceRecord(int i3, boolean z10, LanguageType languageType, LanguageType languageType2, boolean z11, TTsFormat tTsFormat, TTsType tTsType, float f10, String str);

    void startPlayTtsAudio(int i3);

    @Deprecated
    void startRecordAsr();

    void startRecordAsr(IAsrCallback iAsrCallback);

    void startRecordAsr(boolean z10, LanguageType languageType, LanguageType languageType2, float f10, IAsrCallback iAsrCallback);

    void startRecordAsr(boolean z10, LanguageType languageType, LanguageType languageType2, boolean z11, TTsFormat tTsFormat, TTsType tTsType, String str, float f10, IAsrCallback iAsrCallback);

    void startTextToImage(String str, int i3, int i10, int i11, ITextToImageCallback iTextToImageCallback);

    void stopA2DPTranslate();

    void stopDeviceRecord(int i3);

    void stopPlayTtsAudio(int i3);

    void stopRecordAsr();

    void stopVoiceChat(int i3);

    void summaryByText(String str, LanguageType languageType, ITextSummaryCallback iTextSummaryCallback);

    void summaryBytextWithSplit(String str, ISplitRequestCallback iSplitRequestCallback);

    void translateByText(String str, LanguageType languageType, LanguageType languageType2, ITextSummaryCallback iTextSummaryCallback);

    void translateBytextWithSplit(String str, LanguageType languageType, LanguageType languageType2, ISplitRequestCallback iSplitRequestCallback);
}
