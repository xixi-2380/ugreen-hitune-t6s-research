package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.ugreen.rnmodule.ear.model.PhoneBluetoothEnableData;
import com.ugreen.rnmodule.ear.model.PhoneBluetoothName;
import com.ugreen.rnmodule.ear.model.RecordingStopData;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1689d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29589a;

    public /* synthetic */ C1689d(int i3) {
        this.f29589a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29589a) {
            case 0:
                return UGRNAIAssistantModule.startTranslate$lambda$6((kotlin.m) obj);
            case 1:
                return UGRNAIAssistantModule.startTranslate$lambda$8((kotlin.m) obj);
            case 2:
                return UGRNAIAssistantModule.startAIChat$lambda$3((kotlin.m) obj);
            case 3:
                return UGRNAIAssistantModule.startAIChat$lambda$4((kotlin.m) obj);
            case 4:
                return UGRNAIAssistantModule.stopAIChat$lambda$5((kotlin.m) obj);
            case 5:
                RecordingStopData data = (RecordingStopData) obj;
                kotlin.jvm.internal.h.g(data, "data");
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("filePath", data.getFilePath());
                writableMapCreateMap.putInt("fileSize", data.getFileSize());
                writableMapCreateMap.putInt("fileDuration", data.getFileDuration());
                return writableMapCreateMap;
            case 6:
                return UGRNAIShareModule.shareText$lambda$7$lambda$5((kotlin.m) obj);
            case 7:
                return UGRNAIShareModule.shareTextAsFile$lambda$8((kotlin.m) obj);
            case 8:
                return UGRNAIShareModule.shareText$lambda$4((kotlin.m) obj);
            case 9:
                return UGRNAIShareModule.shareAudioWithText$lambda$15$lambda$13((kotlin.m) obj);
            case 10:
                return UGRNAIShareModule.shareAudioWithText$lambda$15$lambda$14((kotlin.m) obj);
            case 11:
                return UGRNAIShareModule.shareText$lambda$7$lambda$6((kotlin.m) obj);
            case 12:
                return UGRNAIShareModule.shareFile$lambda$0((kotlin.m) obj);
            case 13:
                return UGRNAIShareModule.shareAudioWithText$lambda$12((kotlin.m) obj);
            case 14:
                return UGRNAIShareModule.shareTextAsFile$lambda$11$lambda$9((kotlin.m) obj);
            case 15:
                return UGRNAIShareModule.shareTextAsFile$lambda$11$lambda$10((kotlin.m) obj);
            case 16:
                return UGRNAIShareModule.shareFile$lambda$3$lambda$1((kotlin.m) obj);
            case 17:
                return UGRNAIShareModule.shareFile$lambda$3$lambda$2((kotlin.m) obj);
            case 18:
                return UGRNAiBridge.goDownload$lambda$3((String) obj);
            case 19:
                return UGRNAiBridge.goDownload$lambda$4((String) obj);
            case 20:
                return UGRNAiBridge.pauseDownload$lambda$9((String) obj);
            case 21:
                return UGRNAiBridge.pauseDownload$lambda$10((String) obj);
            case 22:
                return UGRNAiBridge.startDownload$lambda$6((String) obj);
            case 23:
                return UGRNBluetoothBridge.getPhoneBluetoothEnable$lambda$21((PhoneBluetoothEnableData) obj);
            case 24:
                return UGRNBluetoothBridge.stopScan$lambda$7((kotlin.m) obj);
            case 25:
                return UGRNBluetoothBridge.connect$lambda$0((kotlin.m) obj);
            case 26:
                return UGRNBluetoothBridge.sendHexData$lambda$8((kotlin.m) obj);
            case 27:
                return UGRNBluetoothBridge.disconnect$lambda$1((kotlin.m) obj);
            case 28:
                return UGRNBluetoothBridge.getPhoneBluetoothName$lambda$23((PhoneBluetoothName) obj);
            default:
                return UGRNBluetoothBridge.startScan$lambda$4((kotlin.m) obj);
        }
    }
}
