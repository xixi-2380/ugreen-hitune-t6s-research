package com.ugreen.rnmodule.ear.model;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.hermes.intl.Constants;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.j;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¨\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000b\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0010\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020\u0015¢\u0006\u0004\b\u0013\u0010\u0016\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020\u0017¢\u0006\u0004\b\u0013\u0010\u0018\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020\u0019¢\u0006\u0004\b\u0013\u0010\u001a\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020\u001b¢\u0006\u0004\b\u0013\u0010\u001c\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020\u001d¢\u0006\u0004\b\u0013\u0010\u001e\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020\u001f¢\u0006\u0004\b\u0013\u0010 \u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020!¢\u0006\u0004\b\u0013\u0010\"\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020#¢\u0006\u0004\b\u0013\u0010$\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020%¢\u0006\u0004\b\u0013\u0010&\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020'¢\u0006\u0004\b\u0013\u0010(\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020)¢\u0006\u0004\b\u0013\u0010*\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020+¢\u0006\u0004\b\u0013\u0010,\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020-¢\u0006\u0004\b\u0013\u0010.\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020/¢\u0006\u0004\b\u0013\u00100\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u000201¢\u0006\u0004\b\u0013\u00102\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u000203¢\u0006\u0004\b\u0013\u00104\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u000205¢\u0006\u0004\b\u0013\u00106\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u000207¢\u0006\u0004\b\u0013\u00108\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u000209¢\u0006\u0004\b\u0013\u0010:\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020;¢\u0006\u0004\b\u0013\u0010<\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020=¢\u0006\u0004\b\u0013\u0010>\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020?¢\u0006\u0004\b\u0013\u0010@\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020A¢\u0006\u0004\b\u0013\u0010B\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020C¢\u0006\u0004\b\u0013\u0010D\u001a3\u0010\u0013\u001a\u00020\u0000\"\u0004\b\u0000\u0010E*\b\u0012\u0004\u0012\u00028\u00000F2\u0014\u0010H\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000G¢\u0006\u0004\b\u0013\u0010I\u001a3\u0010K\u001a\u00020\u0000\"\u0004\b\u0000\u0010E*\b\u0012\u0004\u0012\u00028\u00000F2\u0014\u0010J\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u000f0G¢\u0006\u0004\bK\u0010I\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020L¢\u0006\u0004\b\u0013\u0010M\u001a3\u0010\u0013\u001a\u00020\u0000\"\u0004\b\u0000\u0010E*\b\u0012\u0004\u0012\u00028\u00000N2\u0014\u0010H\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000G¢\u0006\u0004\b\u0013\u0010O\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020P¢\u0006\u0004\b\u0013\u0010Q\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020R¢\u0006\u0004\b\u0013\u0010S\u001a\u0017\u0010U\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00020R0T¢\u0006\u0004\bU\u0010V\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020W¢\u0006\u0004\b\u0013\u0010X\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020Y¢\u0006\u0004\b\u0013\u0010Z\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020[¢\u0006\u0004\b\u0013\u0010\\\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020]¢\u0006\u0004\b\u0013\u0010^\u001a\u0017\u0010_\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00020]0T¢\u0006\u0004\b_\u0010V\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020`¢\u0006\u0004\b\u0013\u0010a\u001a\u0017\u0010b\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00020`0T¢\u0006\u0004\bb\u0010V\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020c¢\u0006\u0004\b\u0013\u0010d\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020e¢\u0006\u0004\b\u0013\u0010f\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020g¢\u0006\u0004\b\u0013\u0010h¨\u0006i"}, d2 = {"Lcom/facebook/react/bridge/WritableMap;", "", "key", TmpConstant.PROPERTY_VALUE, "Lkotlin/m;", "putStringNullable", "(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;)V", "", "putIntNullable", "(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/Integer;)V", "", "putBooleanNullable", "(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/Boolean;)V", "putMapNullable", "(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V", "Lcom/facebook/react/bridge/WritableArray;", "putArrayNullable", "(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Lcom/facebook/react/bridge/WritableArray;)V", "Lcom/ugreen/rnmodule/ear/model/DeviceInstructionsData;", "toWritableMap", "(Lcom/ugreen/rnmodule/ear/model/DeviceInstructionsData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/OtaCheckData;", "(Lcom/ugreen/rnmodule/ear/model/OtaCheckData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/OtaDownloadData;", "(Lcom/ugreen/rnmodule/ear/model/OtaDownloadData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/RecordingStopData;", "(Lcom/ugreen/rnmodule/ear/model/RecordingStopData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/StreamUpdate;", "(Lcom/ugreen/rnmodule/ear/model/StreamUpdate;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/RecordingError;", "(Lcom/ugreen/rnmodule/ear/model/RecordingError;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/ChooseImageData;", "(Lcom/ugreen/rnmodule/ear/model/ChooseImageData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/RemoteControlModeData;", "(Lcom/ugreen/rnmodule/ear/model/RemoteControlModeData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/FeatureSupportData;", "(Lcom/ugreen/rnmodule/ear/model/FeatureSupportData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/BatteryData;", "(Lcom/ugreen/rnmodule/ear/model/BatteryData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/WallpaperData;", "(Lcom/ugreen/rnmodule/ear/model/WallpaperData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/LyricColorData;", "(Lcom/ugreen/rnmodule/ear/model/LyricColorData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/RemoteControlPresetData;", "(Lcom/ugreen/rnmodule/ear/model/RemoteControlPresetData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/CaseInfoChangedPayload;", "(Lcom/ugreen/rnmodule/ear/model/CaseInfoChangedPayload;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/CheckPermissionData;", "(Lcom/ugreen/rnmodule/ear/model/CheckPermissionData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/MultiplePermissionsResultItem;", "(Lcom/ugreen/rnmodule/ear/model/MultiplePermissionsResultItem;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/MultiplePermissionsData;", "(Lcom/ugreen/rnmodule/ear/model/MultiplePermissionsData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/SimpleSuccess;", "(Lcom/ugreen/rnmodule/ear/model/SimpleSuccess;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/ServiceStateData;", "(Lcom/ugreen/rnmodule/ear/model/ServiceStateData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/PermissionChangedPayload;", "(Lcom/ugreen/rnmodule/ear/model/PermissionChangedPayload;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/ConnectionStatusData;", "(Lcom/ugreen/rnmodule/ear/model/ConnectionStatusData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/PhoneBluetoothEnableData;", "(Lcom/ugreen/rnmodule/ear/model/PhoneBluetoothEnableData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/MtuData;", "(Lcom/ugreen/rnmodule/ear/model/MtuData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/LocationInfoData;", "(Lcom/ugreen/rnmodule/ear/model/LocationInfoData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/AvailableStorageSpaceData;", "(Lcom/ugreen/rnmodule/ear/model/AvailableStorageSpaceData;)Lcom/facebook/react/bridge/WritableMap;", "T", "Lcom/ugreen/rnmodule/ear/model/StandardResponse;", "Lkotlin/Function1;", "mapper", "(Lcom/ugreen/rnmodule/ear/model/StandardResponse;Lkotlin/jvm/functions/Function1;)Lcom/facebook/react/bridge/WritableMap;", "arrayMapper", "toWritableMapWithArrayData", "Lcom/ugreen/rnmodule/ear/model/ErrorPayload;", "(Lcom/ugreen/rnmodule/ear/model/ErrorPayload;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/ApiBooleanResult;", "(Lcom/ugreen/rnmodule/ear/model/ApiBooleanResult;Lkotlin/jvm/functions/Function1;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/LanguageSourceData;", "(Lcom/ugreen/rnmodule/ear/model/LanguageSourceData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/BridgeLanguagePackData;", "(Lcom/ugreen/rnmodule/ear/model/BridgeLanguagePackData;)Lcom/facebook/react/bridge/WritableMap;", "", "toWritableArray", "(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;", "Lcom/ugreen/rnmodule/ear/model/LanguagePackDownloadEventData;", "(Lcom/ugreen/rnmodule/ear/model/LanguagePackDownloadEventData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/ApiNoiseLanguageItem;", "(Lcom/ugreen/rnmodule/ear/model/ApiNoiseLanguageItem;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/ApiNoiseImageItem;", "(Lcom/ugreen/rnmodule/ear/model/ApiNoiseImageItem;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/ApiWhiteNoiseDto;", "(Lcom/ugreen/rnmodule/ear/model/ApiWhiteNoiseDto;)Lcom/facebook/react/bridge/WritableMap;", "toWhiteNoiseWritableArray", "Lcom/ugreen/rnmodule/ear/model/WhiteNoiseItemDownloadData;", "(Lcom/ugreen/rnmodule/ear/model/WhiteNoiseItemDownloadData;)Lcom/facebook/react/bridge/WritableMap;", "toDownloadDataWritableArray", "Lcom/ugreen/rnmodule/ear/model/NativeDownloadTaskData;", "(Lcom/ugreen/rnmodule/ear/model/NativeDownloadTaskData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/CancelDownloadTaskData;", "(Lcom/ugreen/rnmodule/ear/model/CancelDownloadTaskData;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/model/NativeDownloadEventData;", "(Lcom/ugreen/rnmodule/ear/model/NativeDownloadEventData;)Lcom/facebook/react/bridge/WritableMap;", "rnmodule_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EarMappersKt {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BluetoothConnectionState.values().length];
            try {
                iArr[BluetoothConnectionState.DISCONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BluetoothConnectionState.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BluetoothConnectionState.CONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final void putArrayNullable(WritableMap writableMap, String str, WritableArray writableArray) {
        if (writableArray != null) {
            writableMap.putArray(str, writableArray);
        }
    }

    private static final void putBooleanNullable(WritableMap writableMap, String str, Boolean bool) {
        if (bool != null) {
            writableMap.putBoolean(str, bool.booleanValue());
        }
    }

    private static final void putIntNullable(WritableMap writableMap, String str, Integer num) {
        if (num != null) {
            writableMap.putInt(str, num.intValue());
        }
    }

    private static final void putMapNullable(WritableMap writableMap, String str, WritableMap writableMap2) {
        if (writableMap2 != null) {
            writableMap.putMap(str, writableMap2);
        }
    }

    private static final void putStringNullable(WritableMap writableMap, String str, String str2) {
        if (str2 != null) {
            writableMap.putString(str, str2);
        }
    }

    public static final WritableArray toDownloadDataWritableArray(List<WhiteNoiseItemDownloadData> list) {
        h.g(list, "<this>");
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushMap(toWritableMap((WhiteNoiseItemDownloadData) it.next()));
        }
        return writableArrayCreateArray;
    }

    public static final WritableArray toWhiteNoiseWritableArray(List<ApiWhiteNoiseDto> list) {
        h.g(list, "<this>");
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushMap(toWritableMap((ApiWhiteNoiseDto) it.next()));
        }
        return writableArrayCreateArray;
    }

    public static final WritableArray toWritableArray(List<BridgeLanguagePackData> list) {
        h.g(list, "<this>");
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushMap(toWritableMap((BridgeLanguagePackData) it.next()));
        }
        return writableArrayCreateArray;
    }

    public static final WritableMap toWritableMap(DeviceInstructionsData deviceInstructionsData) {
        h.g(deviceInstructionsData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("url", deviceInstructionsData.getUrl());
        writableMapCreateMap.putInt("contentType", deviceInstructionsData.getContentType());
        return writableMapCreateMap;
    }

    public static final <T> WritableMap toWritableMapWithArrayData(StandardResponse<T> standardResponse, Function1 arrayMapper) {
        h.g(standardResponse, "<this>");
        h.g(arrayMapper, "arrayMapper");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(TmpConstant.PAYLOAD_CODE, standardResponse.getCode());
        writableMapCreateMap.putString("message", standardResponse.getMessage());
        T data = standardResponse.getData();
        putArrayNullable(writableMapCreateMap, "data", data != null ? (WritableArray) arrayMapper.invoke(data) : null);
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(OtaCheckData otaCheckData) {
        h.g(otaCheckData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("hasUpdate", otaCheckData.getHasUpdate());
        putStringNullable(writableMapCreateMap, "latestVersion", otaCheckData.getLatestVersion());
        putStringNullable(writableMapCreateMap, "downloadUrl", otaCheckData.getDownloadUrl());
        putIntNullable(writableMapCreateMap, "fileSize", otaCheckData.getFileSize());
        putStringNullable(writableMapCreateMap, "md5", otaCheckData.getMd5());
        putStringNullable(writableMapCreateMap, "updateContent", otaCheckData.getUpdateContent());
        putBooleanNullable(writableMapCreateMap, "forceUpdate", otaCheckData.getForceUpdate());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(OtaDownloadData otaDownloadData) {
        h.g(otaDownloadData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("filePath", otaDownloadData.getFilePath());
        writableMapCreateMap.putInt("fileSize", otaDownloadData.getFileSize());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(RecordingStopData recordingStopData) {
        h.g(recordingStopData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("filePath", recordingStopData.getFilePath());
        writableMapCreateMap.putInt("fileSize", recordingStopData.getFileSize());
        writableMapCreateMap.putInt("fileDuration", recordingStopData.getFileSize());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(StreamUpdate streamUpdate) {
        h.g(streamUpdate, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(MapBundleKey.MapObjKey.OBJ_SL_INDEX, streamUpdate.getIndex());
        writableMapCreateMap.putString("text", streamUpdate.getText());
        writableMapCreateMap.putBoolean("isComplete", streamUpdate.isComplete());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(RecordingError recordingError) {
        h.g(recordingError, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(TmpConstant.PAYLOAD_CODE, recordingError.getCode());
        writableMapCreateMap.putString("message", recordingError.getMessage());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(ChooseImageData chooseImageData) {
        h.g(chooseImageData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("imageData", chooseImageData.getImageData());
        writableMapCreateMap.putInt("width", chooseImageData.getWidth());
        writableMapCreateMap.putInt("height", chooseImageData.getHeight());
        writableMapCreateMap.putInt("fileSize", chooseImageData.getFileSize());
        writableMapCreateMap.putString("filePath", chooseImageData.getFilePath());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(RemoteControlModeData remoteControlModeData) {
        h.g(remoteControlModeData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(RtspHeaders.Values.MODE, remoteControlModeData.getMode());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(FeatureSupportData featureSupportData) {
        h.g(featureSupportData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("supported", featureSupportData.getSupported());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(BatteryData batteryData) {
        h.g(batteryData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(az.f24045Z, batteryData.getBattery());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(WallpaperData wallpaperData) {
        h.g(wallpaperData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("wallpaperId", wallpaperData.getWallpaperId());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(LyricColorData lyricColorData) {
        h.g(lyricColorData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(ViewProps.COLOR, lyricColorData.getColor());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(RemoteControlPresetData remoteControlPresetData) {
        h.g(remoteControlPresetData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("preset", remoteControlPresetData.getPreset());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(CaseInfoChangedPayload caseInfoChangedPayload) {
        h.g(caseInfoChangedPayload, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        putIntNullable(writableMapCreateMap, "wallpaperId", caseInfoChangedPayload.getWallpaperId());
        putIntNullable(writableMapCreateMap, az.f24045Z, caseInfoChangedPayload.getBattery());
        writableMapCreateMap.putString(ViewProps.COLOR, caseInfoChangedPayload.getColor());
        writableMapCreateMap.putInt("preset", caseInfoChangedPayload.getPreset());
        writableMapCreateMap.putString(RtspHeaders.Values.MODE, caseInfoChangedPayload.getMode());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(CheckPermissionData checkPermissionData) {
        h.g(checkPermissionData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("status", checkPermissionData.getStatus().getValue());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(MultiplePermissionsResultItem multiplePermissionsResultItem) {
        h.g(multiplePermissionsResultItem, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("type", multiplePermissionsResultItem.getType());
        writableMapCreateMap.putString("status", multiplePermissionsResultItem.getStatus().getValue());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(MultiplePermissionsData multiplePermissionsData) {
        h.g(multiplePermissionsData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<T> it = multiplePermissionsData.getResults().iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushMap(toWritableMap((MultiplePermissionsResultItem) it.next()));
        }
        writableMapCreateMap.putArray("results", writableArrayCreateArray);
        writableMapCreateMap.putBoolean("allGranted", multiplePermissionsData.getAllGranted());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(SimpleSuccess simpleSuccess) {
        h.g(simpleSuccess, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("success", simpleSuccess.getSuccess());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(ServiceStateData serviceStateData) {
        h.g(serviceStateData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean(ViewProps.ENABLED, serviceStateData.getEnabled());
        writableMapCreateMap.putBoolean("authorized", serviceStateData.getAuthorized());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(PermissionChangedPayload permissionChangedPayload) {
        h.g(permissionChangedPayload, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("type", permissionChangedPayload.getType());
        writableMapCreateMap.putBoolean("granted", permissionChangedPayload.getGranted());
        writableMapCreateMap.putBoolean("showAlert", permissionChangedPayload.getShowAlert());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(ConnectionStatusData connectionStatusData) {
        int i3;
        h.g(connectionStatusData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        BluetoothConnectionState bleConnectState = connectionStatusData.getBleConnectState();
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i10 = iArr[bleConnectState.ordinal()];
        int i11 = 0;
        if (i10 == 1) {
            i3 = 0;
        } else if (i10 == 2) {
            i3 = 1;
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i3 = 2;
        }
        writableMapCreateMap.putInt("bleConnectState", i3);
        int i12 = iArr[connectionStatusData.getBtConnectState().ordinal()];
        if (i12 != 1) {
            if (i12 == 2) {
                i11 = 1;
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i11 = 2;
            }
        }
        writableMapCreateMap.putInt("btConnectState", i11);
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(PhoneBluetoothEnableData phoneBluetoothEnableData) {
        h.g(phoneBluetoothEnableData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("phoneBluetoothEnable", phoneBluetoothEnableData.getPhoneBluetoothEnable());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(MtuData mtuData) {
        h.g(mtuData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("mtu", mtuData.getMtu());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(LocationInfoData locationInfoData) {
        h.g(locationInfoData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("longitude", locationInfoData.getLongitude());
        writableMapCreateMap.putString("latitude", locationInfoData.getLatitude());
        writableMapCreateMap.putString("address", locationInfoData.getAddress());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(AvailableStorageSpaceData availableStorageSpaceData) {
        h.g(availableStorageSpaceData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("availableBytes", availableStorageSpaceData.getAvailableBytes());
        return writableMapCreateMap;
    }

    public static final <T> WritableMap toWritableMap(StandardResponse<T> standardResponse, Function1 mapper) {
        h.g(standardResponse, "<this>");
        h.g(mapper, "mapper");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(TmpConstant.PAYLOAD_CODE, standardResponse.getCode());
        writableMapCreateMap.putString("message", standardResponse.getMessage());
        T data = standardResponse.getData();
        putMapNullable(writableMapCreateMap, "data", data != null ? (WritableMap) mapper.invoke(data) : null);
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(ErrorPayload errorPayload) {
        h.g(errorPayload, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(TmpConstant.PAYLOAD_CODE, "");
        writableMapCreateMap.putString("message", errorPayload.getMessage());
        return writableMapCreateMap;
    }

    public static final <T> WritableMap toWritableMap(ApiBooleanResult<T> apiBooleanResult, Function1 mapper) {
        h.g(apiBooleanResult, "<this>");
        h.g(mapper, "mapper");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("success", apiBooleanResult.getSuccess());
        T data = apiBooleanResult.getData();
        putMapNullable(writableMapCreateMap, "data", data != null ? (WritableMap) mapper.invoke(data) : null);
        ErrorPayload error = apiBooleanResult.getError();
        putMapNullable(writableMapCreateMap, j.ai, error != null ? toWritableMap(error) : null);
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(LanguageSourceData languageSourceData) {
        h.g(languageSourceData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("softwareSerialNo", languageSourceData.getSoftwareSerialNo());
        writableMapCreateMap.putString("softwareName", languageSourceData.getSoftwareName());
        writableMapCreateMap.putDouble("fileSize", languageSourceData.getFileSize());
        writableMapCreateMap.putString("fileMd5", languageSourceData.getFileMd5());
        writableMapCreateMap.putString("eTag", languageSourceData.getETag());
        writableMapCreateMap.putString("fileUrl", languageSourceData.getFileUrl());
        writableMapCreateMap.putString("resourceType", languageSourceData.getResourceType());
        writableMapCreateMap.putDouble("versionCode", languageSourceData.getVersionCode());
        writableMapCreateMap.putString("versionName", languageSourceData.getVersionName());
        writableMapCreateMap.putInt("upgradeMode", languageSourceData.getUpgradeMode());
        writableMapCreateMap.putDouble("downloadSize", languageSourceData.getDownloadSize());
        writableMapCreateMap.putInt("state", languageSourceData.getState());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(BridgeLanguagePackData bridgeLanguagePackData) {
        h.g(bridgeLanguagePackData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("userId", bridgeLanguagePackData.getUserId());
        writableMapCreateMap.putString("deviceUniqueCode", bridgeLanguagePackData.getDeviceUniqueCode());
        writableMapCreateMap.putString("softwarePackageSerialNo", bridgeLanguagePackData.getSoftwarePackageSerialNo());
        writableMapCreateMap.putString("name", bridgeLanguagePackData.getName());
        writableMapCreateMap.putInt("state", bridgeLanguagePackData.getState());
        writableMapCreateMap.putInt(ReactProgressBarViewManager.PROP_PROGRESS, bridgeLanguagePackData.getProgress());
        writableMapCreateMap.putBoolean("isUpdate", bridgeLanguagePackData.isUpdate());
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<T> it = bridgeLanguagePackData.getSoftwareDtoList().iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushMap(toWritableMap((LanguageSourceData) it.next()));
        }
        writableMapCreateMap.putArray("softwareDtoList", writableArrayCreateArray);
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(LanguagePackDownloadEventData languagePackDownloadEventData) {
        h.g(languagePackDownloadEventData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(ReactProgressBarViewManager.PROP_PROGRESS, languagePackDownloadEventData.getProgress());
        writableMapCreateMap.putString("softwarePackageSerialNo", languagePackDownloadEventData.getSoftwarePackageSerialNo());
        writableMapCreateMap.putString("name", languagePackDownloadEventData.getName());
        writableMapCreateMap.putString("userId", languagePackDownloadEventData.getUserId());
        writableMapCreateMap.putString("deviceUniqueCode", languagePackDownloadEventData.getDeviceUniqueCode());
        writableMapCreateMap.putInt("state", languagePackDownloadEventData.getState());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(ApiNoiseLanguageItem apiNoiseLanguageItem) {
        h.g(apiNoiseLanguageItem, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("languageCode", apiNoiseLanguageItem.getLanguageCode());
        writableMapCreateMap.putString("name", apiNoiseLanguageItem.getName());
        writableMapCreateMap.putString("remark", apiNoiseLanguageItem.getRemark());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(ApiNoiseImageItem apiNoiseImageItem) {
        h.g(apiNoiseImageItem, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("imageType", apiNoiseImageItem.getImageType());
        writableMapCreateMap.putString("imageUrl", apiNoiseImageItem.getImageUrl());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(ApiWhiteNoiseDto apiWhiteNoiseDto) {
        h.g(apiWhiteNoiseDto, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("id", apiWhiteNoiseDto.getId());
        writableMapCreateMap.putString("serialNo", apiWhiteNoiseDto.getSerialNo());
        writableMapCreateMap.putString("name", apiWhiteNoiseDto.getName());
        writableMapCreateMap.putString("remark", apiWhiteNoiseDto.getRemark());
        writableMapCreateMap.putInt("status", apiWhiteNoiseDto.getStatus());
        writableMapCreateMap.putInt(Constants.SORT, apiWhiteNoiseDto.getSort());
        writableMapCreateMap.putInt("type", apiWhiteNoiseDto.getType());
        writableMapCreateMap.putString("audioFile", apiWhiteNoiseDto.getAudioFile());
        writableMapCreateMap.putInt("isRecommend", apiWhiteNoiseDto.isRecommend());
        writableMapCreateMap.putInt("recommendSort", apiWhiteNoiseDto.getRecommendSort());
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<T> it = apiWhiteNoiseDto.getWhiteNoiseLanguageDtoList().iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushMap(toWritableMap((ApiNoiseLanguageItem) it.next()));
        }
        writableMapCreateMap.putArray("whiteNoiseLanguageDtoList", writableArrayCreateArray);
        WritableArray writableArrayCreateArray2 = Arguments.createArray();
        Iterator<T> it2 = apiWhiteNoiseDto.getWhiteNoiseImageDtoList().iterator();
        while (it2.hasNext()) {
            writableArrayCreateArray2.pushMap(toWritableMap((ApiNoiseImageItem) it2.next()));
        }
        writableMapCreateMap.putArray("whiteNoiseImageDtoList", writableArrayCreateArray2);
        writableMapCreateMap.putDouble("createTime", apiWhiteNoiseDto.getCreateTime());
        writableMapCreateMap.putDouble("updateTime", apiWhiteNoiseDto.getUpdateTime());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(WhiteNoiseItemDownloadData whiteNoiseItemDownloadData) {
        h.g(whiteNoiseItemDownloadData, "<this>");
        WritableMap writableMap = toWritableMap(whiteNoiseItemDownloadData.getItem());
        writableMap.putString("filePath", whiteNoiseItemDownloadData.getFilePath());
        return writableMap;
    }

    public static final WritableMap toWritableMap(NativeDownloadTaskData nativeDownloadTaskData) {
        h.g(nativeDownloadTaskData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("filePath", nativeDownloadTaskData.getFilePath());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(CancelDownloadTaskData cancelDownloadTaskData) {
        h.g(cancelDownloadTaskData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("success", cancelDownloadTaskData.getSuccess());
        writableMapCreateMap.putString("url", cancelDownloadTaskData.getUrl());
        return writableMapCreateMap;
    }

    public static final WritableMap toWritableMap(NativeDownloadEventData nativeDownloadEventData) {
        h.g(nativeDownloadEventData, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("requestId", nativeDownloadEventData.getRequestId());
        writableMapCreateMap.putDouble("contentLength", nativeDownloadEventData.getContentLength());
        writableMapCreateMap.putDouble("bytesWritten", nativeDownloadEventData.getBytesWritten());
        writableMapCreateMap.putInt("status", nativeDownloadEventData.getStatus());
        return writableMapCreateMap;
    }
}
