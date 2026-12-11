package com.ugreen.rnmodule.ear.model;

import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.facebook.hermes.intl.Constants;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewProps;
import com.quick.qt.analytics.pro.az;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¶\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\t\u001a\u001b\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\f\u001a\u0016\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0002*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a\u0012\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0011*\u00020\u000eH\u0002\u001a\n\u0010\u0012\u001a\u00020\u0013*\u00020\u0002\u001a\f\u0010\u0014\u001a\u00020\u0015*\u0004\u0018\u00010\u0002\u001a\n\u0010\u0016\u001a\u00020\u0017*\u00020\u0002\u001a\n\u0010\u0018\u001a\u00020\u0019*\u00020\u0002\u001a\n\u0010\u001a\u001a\u00020\u001b*\u00020\u0002\u001a\n\u0010\u001c\u001a\u00020\u001d*\u00020\u0002\u001a\n\u0010\u001e\u001a\u00020\u001f*\u00020\u0002\u001a\n\u0010 \u001a\u00020!*\u00020\u0002\u001a\f\u0010\"\u001a\u00020#*\u0004\u0018\u00010\u0002\u001a\n\u0010$\u001a\u00020%*\u00020\u0002\u001a\n\u0010&\u001a\u00020'*\u00020\u0002\u001a\n\u0010(\u001a\u00020)*\u00020\u0002\u001a\n\u0010*\u001a\u00020+*\u00020\u0002\u001a\n\u0010,\u001a\u00020-*\u00020\u0002\u001a\n\u0010.\u001a\u00020/*\u00020\u0002\u001a\n\u00100\u001a\u000201*\u00020\u0002\u001a\n\u00102\u001a\u000203*\u00020\u0002\u001a\n\u00104\u001a\u000205*\u00020\u0002\u001a\n\u00106\u001a\u000207*\u00020\u0002\u001a\n\u00108\u001a\u000209*\u00020\u0002\u001a\n\u0010:\u001a\u00020;*\u00020\u0002\u001a\n\u0010<\u001a\u00020=*\u00020\u0002\u001a\n\u0010>\u001a\u00020?*\u00020\u0002\u001a\n\u0010@\u001a\u00020A*\u00020\u0002\u001a\n\u0010B\u001a\u00020C*\u00020\u0002\u001a\f\u0010D\u001a\u00020E*\u0004\u0018\u00010\u0002\u001a\n\u0010F\u001a\u00020G*\u00020\u0002\u001a\n\u0010H\u001a\u00020I*\u00020\u0002\u001a\n\u0010J\u001a\u00020K*\u00020\u0002\u001a\n\u0010L\u001a\u00020M*\u00020\u0002\u001a\n\u0010N\u001a\u00020O*\u00020\u0002\u001a\n\u0010P\u001a\u00020Q*\u00020\u0002\u001a\n\u0010R\u001a\u00020S*\u00020\u0002\u001a\n\u0010T\u001a\u00020U*\u00020\u0002\u001a\n\u0010V\u001a\u00020W*\u00020\u0002\u001a\n\u0010X\u001a\u00020Y*\u00020\u0002\u001a\n\u0010Z\u001a\u00020[*\u00020\u0002\u001a\n\u0010\\\u001a\u00020]*\u00020\u0002\u001a\n\u0010^\u001a\u00020_*\u00020\u0002\u001a\n\u0010`\u001a\u00020a*\u00020\u0002\u001a\n\u0010b\u001a\u00020c*\u00020\u0002\u001a\n\u0010d\u001a\u00020e*\u00020\u0002\u001a\n\u0010f\u001a\u00020g*\u00020\u0002\u001a\n\u0010h\u001a\u00020i*\u00020\u0002\u001a\n\u0010j\u001a\u00020k*\u00020\u0002\u001a\n\u0010l\u001a\u00020m*\u00020\u0002\u001a\f\u0010n\u001a\u00020o*\u0004\u0018\u00010\u0002\u001a\f\u0010p\u001a\u00020q*\u0004\u0018\u00010\u0002\u001a\f\u0010r\u001a\u00020s*\u0004\u0018\u00010\u0002\u001a\f\u0010t\u001a\u00020u*\u0004\u0018\u00010\u0002\u001a\n\u0010v\u001a\u00020w*\u00020\u0002\u001a\n\u0010x\u001a\u00020y*\u00020\u0002\u001a\n\u0010z\u001a\u00020{*\u00020\u0002\u001a\n\u0010|\u001a\u00020}*\u00020\u0002\u001a\n\u0010~\u001a\u00020\u007f*\u00020\u0002\u001a\f\u0010\u0080\u0001\u001a\u00030\u0081\u0001*\u00020\u0002\u001a\u0014\u0010\u0082\u0001\u001a\t\u0012\u0005\u0012\u00030\u0083\u00010\u0011*\u00020\u000eH\u0002\u001a\u000e\u0010\u0084\u0001\u001a\u00030\u0083\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0085\u0001\u001a\u00030\u0086\u0001*\u00020\u0002\u001a\u0012\u0010\u0087\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010\u0011*\u00020\u000e\u001a\f\u0010\u0089\u0001\u001a\u00030\u0088\u0001*\u00020\u0002\u001a\u0014\u0010\u008a\u0001\u001a\t\u0012\u0005\u0012\u00030\u008b\u00010\u0011*\u00020\u000eH\u0002\u001a\u000e\u0010\u008c\u0001\u001a\u00030\u008b\u0001*\u00020\u0002H\u0002\u001a\u0014\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010\u0011*\u00020\u000eH\u0002\u001a\u000e\u0010\u008f\u0001\u001a\u00030\u008e\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0090\u0001\u001a\u00030\u0091\u0001*\u00020\u0002\u001a\u0016\u0010\u0092\u0001\u001a\u00030\u0093\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¨\u0006\u0094\u0001"}, d2 = {"getStringOrNull", "", "Lcom/facebook/react/bridge/ReadableMap;", "key", "getIntOrNull", "", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/lang/Integer;", "getDoubleOrNull", "", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/lang/Double;", "getBooleanOrNull", "", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/lang/Boolean;", "getArrayOrNull", "Lcom/facebook/react/bridge/ReadableArray;", "getMapOrNull", "toStringList", "", "toRenameParams", "Lcom/ugreen/rnmodule/ear/model/RenameParams;", "toDeleteDeviceParams", "Lcom/ugreen/rnmodule/ear/model/DeleteDeviceParams;", "toUpdateDeviceInfoParams", "Lcom/ugreen/rnmodule/ear/model/UpdateDeviceInfoParams;", "toGetInstructionsParams", "Lcom/ugreen/rnmodule/ear/model/GetInstructionsParams;", "toOtaCheckParams", "Lcom/ugreen/rnmodule/ear/model/OtaCheckParams;", "toOtaDownloadParams", "Lcom/ugreen/rnmodule/ear/model/OtaDownloadParams;", "toOtaCompleteParams", "Lcom/ugreen/rnmodule/ear/model/OtaCompleteParams;", "toOtaStartParams", "Lcom/ugreen/rnmodule/ear/model/OtaStartParams;", "toOtaReleaseParams", "Lcom/ugreen/rnmodule/ear/model/OtaReleaseParams;", "toAiInitParams", "Lcom/ugreen/rnmodule/ear/model/AiInitParams;", "toAiStartRecordingParams", "Lcom/ugreen/rnmodule/ear/model/AiStartRecordingParams;", "toAiChatParams", "Lcom/ugreen/rnmodule/ear/model/AiChatParams;", "toAiStopRecordingParams", "Lcom/ugreen/rnmodule/ear/model/AiStopRecordingParams;", "toAiTranslateParams", "Lcom/ugreen/rnmodule/ear/model/AiTranslateParams;", "toDeleteWavFileParams", "Lcom/ugreen/rnmodule/ear/model/DeleteWavFile;", "toTTSParams", "Lcom/ugreen/rnmodule/ear/model/TTSParams;", "toAiSummaryParams", "Lcom/ugreen/rnmodule/ear/model/AiSummaryParams;", "toAiCancelSummaryParams", "Lcom/ugreen/rnmodule/ear/model/AiCancelSummaryParams;", "toAiTranscribeParams", "Lcom/ugreen/rnmodule/ear/model/AiTranscribeParams;", "toAiLanguageListParams", "Lcom/ugreen/rnmodule/ear/model/AiLanguageListParams;", "toAiModelCodeValidityParams", "Lcom/ugreen/rnmodule/ear/model/AiModelCodeValidityParams;", "toAiSummaryTemplateListParams", "Lcom/ugreen/rnmodule/ear/model/AiSummaryTemplateListParams;", "toAiDeviceUsageMonthlyParams", "Lcom/ugreen/rnmodule/ear/model/AiDeviceUsageMonthlyParams;", "toCaseConnectParams", "Lcom/ugreen/rnmodule/ear/model/CaseConnectParams;", "toCaseSetWallpaperParams", "Lcom/ugreen/rnmodule/ear/model/CaseSetWallpaperParams;", "toCaseChooseImageParams", "Lcom/ugreen/rnmodule/ear/model/CaseChooseImageParams;", "toCaseSetRemoteControlModeParams", "Lcom/ugreen/rnmodule/ear/model/CaseSetRemoteControlModeParams;", "toCaseSetRemoteControlPresetParams", "Lcom/ugreen/rnmodule/ear/model/CaseSetRemoteControlPresetParams;", "toCaseCheckFeatureSupportParams", "Lcom/ugreen/rnmodule/ear/model/CaseCheckFeatureSupportParams;", "toCaseSetLyricColorParams", "Lcom/ugreen/rnmodule/ear/model/CaseSetLyricColorParams;", "toCaseCheckUpdateParams", "Lcom/ugreen/rnmodule/ear/model/CaseCheckUpdateParams;", "toCaseDownloadParams", "Lcom/ugreen/rnmodule/ear/model/CaseDownloadParams;", "toCaseStartUpgradeParams", "Lcom/ugreen/rnmodule/ear/model/CaseStartUpgradeParams;", "toCheckPermissionParams", "Lcom/ugreen/rnmodule/ear/model/CheckPermissionParams;", "toRequestPermissionParams", "Lcom/ugreen/rnmodule/ear/model/RequestPermissionParams;", "toRequestMultiplePermissionsParams", "Lcom/ugreen/rnmodule/ear/model/RequestMultiplePermissionsParams;", "toOpenSystemSettingsParams", "Lcom/ugreen/rnmodule/ear/model/OpenSystemSettingsParams;", "toLogParams", "Lcom/ugreen/rnmodule/ear/model/LogParams;", "toLogUploadParams", "Lcom/ugreen/rnmodule/ear/model/LogUploadParams;", "toShareFileParams", "Lcom/ugreen/rnmodule/ear/model/ShareFileParams;", "toShareTextParams", "Lcom/ugreen/rnmodule/ear/model/ShareTextParams;", "toShareTextAsFileParams", "Lcom/ugreen/rnmodule/ear/model/ShareTextAsFileParams;", "toShareAudioWithTextParams", "Lcom/ugreen/rnmodule/ear/model/ShareAudioWithTextParams;", "toDeleteFileParams", "Lcom/ugreen/rnmodule/ear/model/DeleteFileParams;", "toBtConnectParams", "Lcom/ugreen/rnmodule/ear/model/BtConnectParams;", "toSendDataParams", "Lcom/ugreen/rnmodule/ear/model/SendDataParams;", "toBtDisconnectParams", "Lcom/ugreen/rnmodule/ear/model/BtDisconnectParams;", "toBtUnpairParams", "Lcom/ugreen/rnmodule/ear/model/BtUnpairParams;", "toBtGetStatusParams", "Lcom/ugreen/rnmodule/ear/model/BtGetStatusParams;", "toBtGetMtuParams", "Lcom/ugreen/rnmodule/ear/model/BtGetMtuParams;", "toNavigationPageParams", "Lcom/ugreen/rnmodule/ear/model/NavigationPageParams;", "toGetLocationInfoParams", "Lcom/ugreen/rnmodule/ear/model/GetLocationInfoParams;", "toGetLanguagePackParams", "Lcom/ugreen/rnmodule/ear/model/GetLanguagePackParams;", "toStartDownloadParams", "Lcom/ugreen/rnmodule/ear/model/StartDownloadParams;", "toPauseDownloadParams", "Lcom/ugreen/rnmodule/ear/model/PauseDownloadParams;", "toLanguagePackDetailParams", "Lcom/ugreen/rnmodule/ear/model/LanguagePackDetailParams;", "toLanguageResourceParamsList", "Lcom/ugreen/rnmodule/ear/model/LanguageResourceParams;", "toLanguageResourceParams", "toNativeDownloadTaskParams", "Lcom/ugreen/rnmodule/ear/model/NativeDownloadTaskParams;", "toApiWhiteNoiseDtoList", "Lcom/ugreen/rnmodule/ear/model/ApiWhiteNoiseDto;", "toApiWhiteNoiseDto", "toApiNoiseLanguageItemList", "Lcom/ugreen/rnmodule/ear/model/ApiNoiseLanguageItem;", "toApiNoiseLanguageItem", "toApiNoiseImageItemList", "Lcom/ugreen/rnmodule/ear/model/ApiNoiseImageItem;", "toApiNoiseImageItem", "toWhiteNoiseItemDownloadData", "Lcom/ugreen/rnmodule/ear/model/WhiteNoiseItemDownloadData;", "getLongSafe", "", "rnmodule_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ParamParsersKt {
    private static final ReadableArray getArrayOrNull(ReadableMap readableMap, String str) {
        if (!readableMap.hasKey(str) || readableMap.isNull(str)) {
            return null;
        }
        return readableMap.getArray(str);
    }

    private static final Boolean getBooleanOrNull(ReadableMap readableMap, String str) {
        if (!readableMap.hasKey(str) || readableMap.isNull(str)) {
            return null;
        }
        return Boolean.valueOf(readableMap.getBoolean(str));
    }

    private static final Double getDoubleOrNull(ReadableMap readableMap, String str) {
        if (!readableMap.hasKey(str) || readableMap.isNull(str)) {
            return null;
        }
        return Double.valueOf(readableMap.getDouble(str));
    }

    private static final Integer getIntOrNull(ReadableMap readableMap, String str) {
        if (!readableMap.hasKey(str) || readableMap.isNull(str)) {
            return null;
        }
        return Integer.valueOf(readableMap.getInt(str));
    }

    private static final long getLongSafe(ReadableMap readableMap, String str) {
        if (!readableMap.hasKey(str) || readableMap.isNull(str)) {
            return 0L;
        }
        return (long) readableMap.getDouble(str);
    }

    private static final ReadableMap getMapOrNull(ReadableMap readableMap, String str) {
        if (!readableMap.hasKey(str) || readableMap.isNull(str)) {
            return null;
        }
        return readableMap.getMap(str);
    }

    private static final String getStringOrNull(ReadableMap readableMap, String str) {
        if (!readableMap.hasKey(str) || readableMap.isNull(str)) {
            return null;
        }
        return readableMap.getString(str);
    }

    public static final AiCancelSummaryParams toAiCancelSummaryParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("recordId");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("summaryTemplateId");
        return new AiCancelSummaryParams(string, string2 != null ? string2 : "");
    }

    public static final AiChatParams toAiChatParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        return new AiChatParams(readableMap.getBoolean("onceChat"));
    }

    public static final AiDeviceUsageMonthlyParams toAiDeviceUsageMonthlyParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        Integer intOrNull = getIntOrNull(readableMap, "type");
        int iIntValue = intOrNull != null ? intOrNull.intValue() : -1;
        String string = readableMap.getString("deviceUniqueCode");
        if (string == null) {
            string = "";
        }
        return new AiDeviceUsageMonthlyParams(iIntValue, string);
    }

    public static final AiInitParams toAiInitParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        Integer intOrNull = getIntOrNull(readableMap, "type");
        int iIntValue = intOrNull != null ? intOrNull.intValue() : -1;
        String string = readableMap.getString("deviceUniqueCode");
        if (string == null) {
            string = "";
        }
        Integer intOrNull2 = getIntOrNull(readableMap, "timeout");
        return new AiInitParams(iIntValue, string, intOrNull2 != null ? intOrNull2.intValue() : 5000);
    }

    public static final AiLanguageListParams toAiLanguageListParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        Integer intOrNull = getIntOrNull(readableMap, "type");
        int iIntValue = intOrNull != null ? intOrNull.intValue() : -1;
        Integer intOrNull2 = getIntOrNull(readableMap, "aiFunction");
        return new AiLanguageListParams(iIntValue, intOrNull2 != null ? intOrNull2.intValue() : 1);
    }

    public static final AiModelCodeValidityParams toAiModelCodeValidityParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        Integer intOrNull = getIntOrNull(readableMap, "type");
        int iIntValue = intOrNull != null ? intOrNull.intValue() : -1;
        String string = readableMap.getString("languageCode");
        if (string == null) {
            string = "";
        }
        return new AiModelCodeValidityParams(iIntValue, string, getStringOrNull(readableMap, "productSerialNo"));
    }

    public static final AiStartRecordingParams toAiStartRecordingParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        Integer intOrNull = getIntOrNull(readableMap, "recordingType");
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
        Integer intOrNull2 = getIntOrNull(readableMap, "type");
        return new AiStartRecordingParams(iIntValue, intOrNull2 != null ? intOrNull2.intValue() : 0, getStringOrNull(readableMap, "from"), getStringOrNull(readableMap, "to"), getIntOrNull(readableMap, "timeout"));
    }

    public static final AiStopRecordingParams toAiStopRecordingParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        Integer intOrNull = getIntOrNull(readableMap, "recordingType");
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
        Integer intOrNull2 = getIntOrNull(readableMap, "type");
        return new AiStopRecordingParams(iIntValue, intOrNull2 != null ? intOrNull2.intValue() : 0, getIntOrNull(readableMap, "timeout"));
    }

    public static final AiSummaryParams toAiSummaryParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("recordId");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("summaryTemplateId");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = readableMap.getString(az.f24034N);
        if (string3 == null) {
            string3 = "";
        }
        String stringOrNull = getStringOrNull(readableMap, "targetLanguage");
        String string4 = readableMap.getString("text");
        if (string4 == null) {
            string4 = "";
        }
        Integer intOrNull = getIntOrNull(readableMap, "type");
        return new AiSummaryParams(string, string2, string3, stringOrNull, string4, intOrNull != null ? intOrNull.intValue() : -1);
    }

    public static final AiSummaryTemplateListParams toAiSummaryTemplateListParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        Integer intOrNull = getIntOrNull(readableMap, "type");
        return new AiSummaryTemplateListParams(intOrNull != null ? intOrNull.intValue() : -1, getStringOrNull(readableMap, "productSerialNo"));
    }

    public static final AiTranscribeParams toAiTranscribeParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("filePath");
        if (string == null) {
            string = "";
        }
        return new AiTranscribeParams(string, getStringOrNull(readableMap, "from"), getStringOrNull(readableMap, "to"));
    }

    public static final AiTranslateParams toAiTranslateParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("text");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("from");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = readableMap.getString("to");
        return new AiTranslateParams(string, string2, string3 != null ? string3 : "", getIntOrNull(readableMap, "timeout"));
    }

    private static final ApiNoiseImageItem toApiNoiseImageItem(ReadableMap readableMap) {
        Integer intOrNull = getIntOrNull(readableMap, "imageType");
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
        String string = readableMap.getString("imageUrl");
        if (string == null) {
            string = "";
        }
        return new ApiNoiseImageItem(iIntValue, string);
    }

    private static final List<ApiNoiseImageItem> toApiNoiseImageItemList(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            ReadableMap map = readableArray.getMap(i3);
            if (map != null) {
                arrayList.add(toApiNoiseImageItem(map));
            }
        }
        return arrayList;
    }

    private static final ApiNoiseLanguageItem toApiNoiseLanguageItem(ReadableMap readableMap) {
        String string = readableMap.getString("languageCode");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("name");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = readableMap.getString("remark");
        return new ApiNoiseLanguageItem(string, string2, string3 != null ? string3 : "");
    }

    private static final List<ApiNoiseLanguageItem> toApiNoiseLanguageItemList(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            ReadableMap map = readableArray.getMap(i3);
            if (map != null) {
                arrayList.add(toApiNoiseLanguageItem(map));
            }
        }
        return arrayList;
    }

    public static final ApiWhiteNoiseDto toApiWhiteNoiseDto(ReadableMap readableMap) {
        List apiNoiseLanguageItemList;
        List apiNoiseImageItemList;
        h.g(readableMap, "<this>");
        long longSafe = getLongSafe(readableMap, "id");
        String string = readableMap.getString("serialNo");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("name");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = readableMap.getString("remark");
        if (string3 == null) {
            string3 = "";
        }
        Integer intOrNull = getIntOrNull(readableMap, "status");
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
        Integer intOrNull2 = getIntOrNull(readableMap, Constants.SORT);
        int iIntValue2 = intOrNull2 != null ? intOrNull2.intValue() : 0;
        Integer intOrNull3 = getIntOrNull(readableMap, "type");
        int iIntValue3 = intOrNull3 != null ? intOrNull3.intValue() : 0;
        String string4 = readableMap.getString("audioFile");
        String str = string4 != null ? string4 : "";
        Integer intOrNull4 = getIntOrNull(readableMap, "isRecommend");
        int iIntValue4 = intOrNull4 != null ? intOrNull4.intValue() : 0;
        Integer intOrNull5 = getIntOrNull(readableMap, "recommendSort");
        int iIntValue5 = intOrNull5 != null ? intOrNull5.intValue() : 0;
        ReadableArray arrayOrNull = getArrayOrNull(readableMap, "whiteNoiseLanguageDtoList");
        if (arrayOrNull == null || (apiNoiseLanguageItemList = toApiNoiseLanguageItemList(arrayOrNull)) == null) {
            apiNoiseLanguageItemList = EmptyList.INSTANCE;
        }
        List list = apiNoiseLanguageItemList;
        ReadableArray arrayOrNull2 = getArrayOrNull(readableMap, "whiteNoiseImageDtoList");
        if (arrayOrNull2 == null || (apiNoiseImageItemList = toApiNoiseImageItemList(arrayOrNull2)) == null) {
            apiNoiseImageItemList = EmptyList.INSTANCE;
        }
        return new ApiWhiteNoiseDto(longSafe, string, string2, string3, iIntValue, iIntValue2, iIntValue3, str, iIntValue4, iIntValue5, list, apiNoiseImageItemList, getLongSafe(readableMap, "createTime"), getLongSafe(readableMap, "updateTime"));
    }

    public static final List<ApiWhiteNoiseDto> toApiWhiteNoiseDtoList(ReadableArray readableArray) {
        h.g(readableArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            ReadableMap map = readableArray.getMap(i3);
            if (map != null) {
                arrayList.add(toApiWhiteNoiseDto(map));
            }
        }
        return arrayList;
    }

    public static final BtConnectParams toBtConnectParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        return new BtConnectParams(getBooleanOrNull(readableMap, "isBtConnect"), getStringOrNull(readableMap, "deviceUniqueCode"), getStringOrNull(readableMap, "deviceType"), getStringOrNull(readableMap, "productSerialNo"), getIntOrNull(readableMap, "timeout"));
    }

    public static final BtDisconnectParams toBtDisconnectParams(ReadableMap readableMap) {
        return new BtDisconnectParams(readableMap != null ? getStringOrNull(readableMap, "deviceUniqueCode") : null, readableMap != null ? getStringOrNull(readableMap, "deviceType") : null);
    }

    public static final BtGetMtuParams toBtGetMtuParams(ReadableMap readableMap) {
        return new BtGetMtuParams(readableMap != null ? getBooleanOrNull(readableMap, "isBtConnect") : null, readableMap != null ? getStringOrNull(readableMap, "deviceType") : null, readableMap != null ? getStringOrNull(readableMap, "deviceUniqueCode") : null, readableMap != null ? getStringOrNull(readableMap, "productSerialNo") : null);
    }

    public static final BtGetStatusParams toBtGetStatusParams(ReadableMap readableMap) {
        return new BtGetStatusParams(readableMap != null ? getStringOrNull(readableMap, "deviceId") : null, readableMap != null ? getStringOrNull(readableMap, "macAddress") : null);
    }

    public static final BtUnpairParams toBtUnpairParams(ReadableMap readableMap) {
        return new BtUnpairParams(readableMap != null ? getStringOrNull(readableMap, "deviceId") : null, readableMap != null ? getStringOrNull(readableMap, "macAddress") : null, readableMap != null ? getIntOrNull(readableMap, "devicesType") : null);
    }

    public static final CaseCheckFeatureSupportParams toCaseCheckFeatureSupportParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("feature");
        if (string == null) {
            string = "";
        }
        return new CaseCheckFeatureSupportParams(string);
    }

    public static final CaseCheckUpdateParams toCaseCheckUpdateParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("currentVersion");
        if (string == null) {
            string = "";
        }
        return new CaseCheckUpdateParams(string);
    }

    public static final CaseChooseImageParams toCaseChooseImageParams(ReadableMap readableMap) {
        return new CaseChooseImageParams(readableMap != null ? getIntOrNull(readableMap, "width") : null, readableMap != null ? getIntOrNull(readableMap, "height") : null, readableMap != null ? getDoubleOrNull(readableMap, "quality") : null);
    }

    public static final CaseConnectParams toCaseConnectParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("boxMacAddress");
        if (string == null) {
            string = "";
        }
        Integer intOrNull = getIntOrNull(readableMap, "type");
        return new CaseConnectParams(string, intOrNull != null ? intOrNull.intValue() : 0);
    }

    public static final CaseDownloadParams toCaseDownloadParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("downloadUrl");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("version");
        return new CaseDownloadParams(string, string2 != null ? string2 : "", getStringOrNull(readableMap, "md5"));
    }

    public static final CaseSetLyricColorParams toCaseSetLyricColorParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString(ViewProps.COLOR);
        if (string == null) {
            string = "#FFFFFF";
        }
        return new CaseSetLyricColorParams(string);
    }

    public static final CaseSetRemoteControlModeParams toCaseSetRemoteControlModeParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        Integer intOrNull = getIntOrNull(readableMap, RtspHeaders.Values.MODE);
        return new CaseSetRemoteControlModeParams(intOrNull != null ? intOrNull.intValue() : 0);
    }

    public static final CaseSetRemoteControlPresetParams toCaseSetRemoteControlPresetParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        Integer intOrNull = getIntOrNull(readableMap, "preset");
        return new CaseSetRemoteControlPresetParams(intOrNull != null ? intOrNull.intValue() : 0);
    }

    public static final CaseSetWallpaperParams toCaseSetWallpaperParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String stringOrNull = getStringOrNull(readableMap, "wallpaper");
        Integer intOrNull = getIntOrNull(readableMap, "wallpaperID");
        return new CaseSetWallpaperParams(stringOrNull, intOrNull != null ? intOrNull.intValue() : 0);
    }

    public static final CaseStartUpgradeParams toCaseStartUpgradeParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("filePath");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("md5");
        return new CaseStartUpgradeParams(string, string2 != null ? string2 : "");
    }

    public static final CheckPermissionParams toCheckPermissionParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("type");
        if (string == null) {
            string = "";
        }
        return new CheckPermissionParams(string);
    }

    public static final DeleteDeviceParams toDeleteDeviceParams(ReadableMap readableMap) {
        return new DeleteDeviceParams(readableMap != null ? getStringOrNull(readableMap, "deviceUniqueCode") : null);
    }

    public static final DeleteFileParams toDeleteFileParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("filePath");
        if (string == null) {
            string = "";
        }
        return new DeleteFileParams(string);
    }

    public static final DeleteWavFile toDeleteWavFileParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("filePath");
        if (string == null) {
            string = "";
        }
        return new DeleteWavFile(string);
    }

    public static final GetInstructionsParams toGetInstructionsParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("deviceName");
        if (string == null) {
            string = "";
        }
        return new GetInstructionsParams(string, getStringOrNull(readableMap, "deviceId"));
    }

    public static final GetLanguagePackParams toGetLanguagePackParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("userId");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("deviceUniqueCode");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = readableMap.getString("softwarePackageSerialNo");
        return new GetLanguagePackParams(string, string2, string3 != null ? string3 : "");
    }

    public static final GetLocationInfoParams toGetLocationInfoParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("deviceUniqueCode");
        if (string == null) {
            string = "";
        }
        return new GetLocationInfoParams(string);
    }

    public static final LanguagePackDetailParams toLanguagePackDetailParams(ReadableMap readableMap) {
        List languageResourceParamsList;
        h.g(readableMap, "<this>");
        String string = readableMap.getString("softwarePackageSerialNo");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("name");
        String str = string2 != null ? string2 : "";
        ReadableArray arrayOrNull = getArrayOrNull(readableMap, "softwareDtoList");
        if (arrayOrNull == null || (languageResourceParamsList = toLanguageResourceParamsList(arrayOrNull)) == null) {
            languageResourceParamsList = EmptyList.INSTANCE;
        }
        return new LanguagePackDetailParams(string, str, languageResourceParamsList);
    }

    private static final LanguageResourceParams toLanguageResourceParams(ReadableMap readableMap) {
        String string;
        String string2 = readableMap.getString("softwareSerialNo");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = readableMap.getString("softwareName");
        if (string3 == null) {
            string3 = "";
        }
        long longSafe = getLongSafe(readableMap, "fileSize");
        String string4 = readableMap.getString("fileMd5");
        if (string4 == null) {
            string4 = "";
        }
        String string5 = readableMap.getString("eTag");
        if (string5 == null) {
            string5 = "";
        }
        String string6 = readableMap.getString("fileUrl");
        if (string6 == null) {
            string6 = "";
        }
        Integer intOrNull = getIntOrNull(readableMap, "resourceType");
        if (intOrNull == null || (string = intOrNull.toString()) == null) {
            string = "";
        }
        long longSafe2 = getLongSafe(readableMap, "versionCode");
        String string7 = readableMap.getString("versionName");
        String str = string7 != null ? string7 : "";
        Integer intOrNull2 = getIntOrNull(readableMap, "upgradeMode");
        return new LanguageResourceParams(string2, string3, longSafe, string4, string5, string6, string, longSafe2, str, Integer.valueOf(intOrNull2 != null ? intOrNull2.intValue() : 1));
    }

    private static final List<LanguageResourceParams> toLanguageResourceParamsList(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            ReadableMap map = readableArray.getMap(i3);
            if (map != null) {
                arrayList.add(toLanguageResourceParams(map));
            }
        }
        return arrayList;
    }

    public static final LogParams toLogParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("type");
        if (string == null) {
            string = "info";
        }
        String string2 = readableMap.getString("message");
        if (string2 == null) {
            string2 = "";
        }
        return new LogParams(string, string2);
    }

    public static final LogUploadParams toLogUploadParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        return new LogUploadParams(Long.valueOf(readableMap.getLong(AUserTrack.UTKEY_START_TIME)), Long.valueOf(readableMap.getLong(AUserTrack.UTKEY_END_TIME)));
    }

    public static final NativeDownloadTaskParams toNativeDownloadTaskParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String stringOrNull = getStringOrNull(readableMap, "url");
        if (stringOrNull == null) {
            stringOrNull = "";
        }
        String stringOrNull2 = getStringOrNull(readableMap, "appName");
        if (stringOrNull2 == null) {
            stringOrNull2 = "";
        }
        String stringOrNull3 = getStringOrNull(readableMap, "userId");
        if (stringOrNull3 == null) {
            stringOrNull3 = "";
        }
        String stringOrNull4 = getStringOrNull(readableMap, "fileDir");
        if (stringOrNull4 == null) {
            stringOrNull4 = "";
        }
        String stringOrNull5 = getStringOrNull(readableMap, "fileName");
        if (stringOrNull5 == null) {
            stringOrNull5 = "";
        }
        String stringOrNull6 = getStringOrNull(readableMap, "requestId");
        return new NativeDownloadTaskParams(stringOrNull, stringOrNull2, stringOrNull3, stringOrNull4, stringOrNull5, stringOrNull6 == null ? "" : stringOrNull6);
    }

    public static final NavigationPageParams toNavigationPageParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("pageType");
        if (string == null) {
            string = "";
        }
        return new NavigationPageParams(string, getMapOrNull(readableMap, "data"));
    }

    public static final OpenSystemSettingsParams toOpenSystemSettingsParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("type");
        if (string == null) {
            string = "general";
        }
        return new OpenSystemSettingsParams(string);
    }

    public static final OtaCheckParams toOtaCheckParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("currentVersion");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("deviceModel");
        return new OtaCheckParams(string, string2 != null ? string2 : "", getStringOrNull(readableMap, Constants.LOCALE));
    }

    public static final OtaCompleteParams toOtaCompleteParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        return new OtaCompleteParams(readableMap.getBoolean("status"), readableMap.getInt("statusCode"));
    }

    public static final OtaDownloadParams toOtaDownloadParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("downloadUrl");
        if (string == null) {
            string = "";
        }
        return new OtaDownloadParams(string, getStringOrNull(readableMap, "md5"));
    }

    public static final OtaReleaseParams toOtaReleaseParams(ReadableMap readableMap) {
        return new OtaReleaseParams(readableMap != null ? getStringOrNull(readableMap, "macAddress") : null, readableMap != null ? getStringOrNull(readableMap, "deviceId") : null);
    }

    public static final OtaStartParams toOtaStartParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("md5");
        if (string == null) {
            string = "";
        }
        String str = string;
        String stringOrNull = getStringOrNull(readableMap, "filePath");
        String stringOrNull2 = getStringOrNull(readableMap, "productName");
        String stringOrNull3 = getStringOrNull(readableMap, "version");
        Integer intOrNull = getIntOrNull(readableMap, "otaUpgradeType");
        return new OtaStartParams(str, stringOrNull, stringOrNull2, stringOrNull3, intOrNull != null ? intOrNull.intValue() : 0);
    }

    public static final PauseDownloadParams toPauseDownloadParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("userId");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("deviceUniqueCode");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = readableMap.getString("softwarePackageSerialNo");
        return new PauseDownloadParams(string, string2, string3 != null ? string3 : "");
    }

    public static final RenameParams toRenameParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("name");
        if (string == null) {
            string = "";
        }
        return new RenameParams(string, getStringOrNull(readableMap, "deviceUniqueCode"));
    }

    public static final RequestMultiplePermissionsParams toRequestMultiplePermissionsParams(ReadableMap readableMap) {
        List stringList;
        h.g(readableMap, "<this>");
        ReadableArray arrayOrNull = getArrayOrNull(readableMap, "types");
        if (arrayOrNull == null || (stringList = toStringList(arrayOrNull)) == null) {
            stringList = EmptyList.INSTANCE;
        }
        return new RequestMultiplePermissionsParams(stringList, getStringOrNull(readableMap, "rationale"));
    }

    public static final RequestPermissionParams toRequestPermissionParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("type");
        if (string == null) {
            string = "";
        }
        return new RequestPermissionParams(string);
    }

    public static final SendDataParams toSendDataParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        return new SendDataParams(getBooleanOrNull(readableMap, "isBtConnect"), getStringOrNull(readableMap, "deviceUniqueCode"), getStringOrNull(readableMap, "deviceType"), getStringOrNull(readableMap, "productSerialNo"), getStringOrNull(readableMap, "data"));
    }

    public static final ShareAudioWithTextParams toShareAudioWithTextParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("name");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("sourceFilePath");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = readableMap.getString("text");
        return new ShareAudioWithTextParams(string, string2, string3 != null ? string3 : "");
    }

    public static final ShareFileParams toShareFileParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("fileName");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("filePath");
        return new ShareFileParams(string, string2 != null ? string2 : "");
    }

    public static final ShareTextAsFileParams toShareTextAsFileParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("fileName");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("text");
        return new ShareTextAsFileParams(string, string2 != null ? string2 : "");
    }

    public static final ShareTextParams toShareTextParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("text");
        if (string == null) {
            string = "";
        }
        return new ShareTextParams(string);
    }

    public static final StartDownloadParams toStartDownloadParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        String string = readableMap.getString("userId");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString("deviceUniqueCode");
        String str = string2 != null ? string2 : "";
        ReadableMap mapOrNull = getMapOrNull(readableMap, "packageData");
        return new StartDownloadParams(string, str, mapOrNull != null ? toLanguagePackDetailParams(mapOrNull) : null);
    }

    private static final List<String> toStringList(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList(readableArray.size());
        int size = readableArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            String string = readableArray.getString(i3);
            if (string != null) {
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    public static final TTSParams toTTSParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        int i3 = readableMap.getInt("type");
        String string = readableMap.getString("text");
        if (string == null) {
            string = "";
        }
        String string2 = readableMap.getString(az.f24034N);
        if (string2 == null) {
            string2 = "cn";
        }
        return new TTSParams(i3, string, string2);
    }

    public static final UpdateDeviceInfoParams toUpdateDeviceInfoParams(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        return new UpdateDeviceInfoParams(getStringOrNull(readableMap, "boxMac"), getStringOrNull(readableMap, "firmware"), getStringOrNull(readableMap, "model"));
    }

    public static final WhiteNoiseItemDownloadData toWhiteNoiseItemDownloadData(ReadableMap readableMap) {
        h.g(readableMap, "<this>");
        ApiWhiteNoiseDto apiWhiteNoiseDto = toApiWhiteNoiseDto(readableMap);
        String string = readableMap.getString("filePath");
        if (string == null) {
            string = "";
        }
        return new WhiteNoiseItemDownloadData(apiWhiteNoiseDto, string);
    }
}
