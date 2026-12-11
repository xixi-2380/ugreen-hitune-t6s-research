package com.ugreen.rnmodule.ear;

import com.ugreen.rnmodule.ear.model.AvailableStorageSpaceData;
import com.ugreen.rnmodule.ear.model.CancelDownloadTaskData;
import com.ugreen.rnmodule.ear.model.LocationInfoData;
import com.ugreen.rnmodule.ear.model.NativeDownloadTaskData;
import com.ugreen.rnmodule.ear.model.OtaDownloadData;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29615a;

    public /* synthetic */ u(int i3) {
        this.f29615a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29615a) {
            case 0:
                return UGRNBluetoothBridge.startScan$lambda$5((kotlin.m) obj);
            case 1:
                return UGRNBluetoothBridge.disconnectBt$lambda$2((kotlin.m) obj);
            case 2:
                return UGRNBluetoothBridge.stopScan$lambda$6((kotlin.m) obj);
            case 3:
                return UGRNDeviceModule.rename$lambda$0((kotlin.m) obj);
            case 4:
                return UGRNDeviceModule.deleteDevice$lambda$1((kotlin.m) obj);
            case 5:
                return UGRNDeviceModule.addDevice$lambda$3(((Boolean) obj).booleanValue());
            case 6:
                return UGRNDownloadModule.downloadFile$lambda$0((NativeDownloadTaskData) obj);
            case 7:
                return UGRNDownloadModule.cancelDownload$lambda$1((CancelDownloadTaskData) obj);
            case 8:
                return UGRNDownloadModule.cancelDownload$lambda$3$lambda$2((CancelDownloadTaskData) obj);
            case 9:
                return UGRNDownloadModule.cancelDownload$lambda$5$lambda$4((CancelDownloadTaskData) obj);
            case 10:
                return UGRNEarphoneOtaModule.downloadFirmware$lambda$6((kotlin.m) obj);
            case 11:
                return UGRNEarphoneOtaModule.downloadFirmware$lambda$5$lambda$4((OtaDownloadData) obj);
            case 12:
                return UGRNEarphoneOtaModule.checkUpdate$lambda$1((kotlin.m) obj);
            case 13:
                return UGRNEarphoneOtaModule.startUpgrade$lambda$7((kotlin.m) obj);
            case 14:
                return UGRNEarphoneOtaModule.releaseOta$lambda$9$lambda$8((kotlin.m) obj);
            case 15:
                return UGRNInstanceMessageModule.postMessage$lambda$1(((Boolean) obj).booleanValue());
            case 16:
                return UGRNInstanceMessageModule.registerApp$lambda$0(((Boolean) obj).booleanValue());
            case 17:
                return UGRNMimiModule.resolveError$lambda$12((kotlin.m) obj);
            case 18:
                return UGRNMimiModule.resolveSuccess$lambda$10((Map) obj);
            case 19:
                return UGRNNavigationBridge.navigationPage$lambda$3((kotlin.m) obj);
            case 20:
                return UGRNNavigationBridge.navigationPage$lambda$4((kotlin.m) obj);
            case 21:
                return UGRNNavigationBridge.navigationPage$lambda$5((kotlin.m) obj);
            case 22:
                return UGRNNavigationBridge.navigationPage$lambda$6((kotlin.m) obj);
            case 23:
                return UGRNNavigationBridge.goBack$lambda$2((kotlin.m) obj);
            case 24:
                return UGRNTrackingModule.successResponse$lambda$2((kotlin.m) obj);
            case 25:
                return UGRNTrackingModule.errorResponse$lambda$3((kotlin.m) obj);
            case 26:
                return UGRNUniversalModule.getLocationInfo$lambda$1$lambda$0((LocationInfoData) obj);
            case 27:
                return UGRNUniversalModule.getAvailableStorageSpace$lambda$2((AvailableStorageSpaceData) obj);
            case 28:
                return UGRNUniversalModule.getAvailableStorageSpace$lambda$3((AvailableStorageSpaceData) obj);
            default:
                return UGRNWhiteNoiseModule.saveLatestWhiteNoiseList$lambda$0((String) obj);
        }
    }
}
