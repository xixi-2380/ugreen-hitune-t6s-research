package com.joygem.ai.cmd;

import androidx.media3.common.d;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.joygem.ai.JoyGemCallRecordOperate;
import com.joygem.ai.JoyGemChatOperate;
import com.joygem.ai.JoyGemDeviceOperate;
import com.joygem.ai.JoyGemOperate;
import com.joygem.ai.ReceivedSdkDataCallBack;
import com.joygem.ai.callback.CallRecordAsrTranslateCallback;
import com.joygem.ai.callback.VoiceChatCallback;
import com.joygem.ai.cmd.callback.GetBTConnectStateCallback;
import com.joygem.ai.cmd.callback.GetCustomEQCallback;
import com.joygem.ai.cmd.callback.GetDeviceBatteryLevelCallback;
import com.joygem.ai.cmd.callback.GetDeviceDNCallback;
import com.joygem.ai.cmd.callback.GetDeviceMacCallback;
import com.joygem.ai.cmd.callback.GetDeviceOSVersionCallback;
import com.joygem.ai.cmd.callback.GetEQModeCallback;
import com.joygem.ai.cmd.callback.GetNoiseModeCallback;
import com.joygem.ai.cmd.callback.GetVADModelCallback;
import com.joygem.ai.cmd.callback.SetCustomEQCallback;
import com.joygem.ai.cmd.callback.SetEQModeCallback;
import com.joygem.ai.cmd.callback.SetFindHeadSetCallback;
import com.joygem.ai.cmd.callback.SetNoiseModeCallback;
import com.joygem.ai.cmd.callback.SetVADModelCallback;
import com.joygem.ai.cmd.down.AckDataParser;
import com.joygem.ai.cmd.down.AckResponse;
import com.joygem.ai.cmd.down.DownstreamCommand;
import com.joygem.ai.cmd.event.ChatEvent;
import com.joygem.ai.cmd.event.JoyGemChatEvent;
import com.joygem.ai.cmd.listener.DeviceInfoListener;
import com.joygem.ai.cmd.up.BleResponse;
import com.joygem.ai.cmd.up.DeviceButtonEvent;
import com.joygem.ai.cmd.up.FeatureFlags;
import com.joygem.ai.cmd.up.UpStreamDataParser;
import com.joygem.ai.config.JoyGemErrorCode;
import com.joygem.ai.utils.DataFormatUtils;
import com.startburst.sdk.StartBurstSdk;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.h;
import kotlin.text.g;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J%\u0010(\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b2\u00103J\u001d\u00107\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u0002042\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u001d\u0010<\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u0002092\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00062\b\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\b@\u0010AJ\u001d\u0010E\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020B2\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ\u0015\u0010I\u001a\u00020\u00062\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JJ\u0015\u0010M\u001a\u00020\u00062\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010NJ\r\u0010P\u001a\u00020O¢\u0006\u0004\bP\u0010QJ\r\u0010R\u001a\u00020O¢\u0006\u0004\bR\u0010QJ\r\u0010S\u001a\u00020O¢\u0006\u0004\bS\u0010QJ\u0015\u0010V\u001a\u00020\u00062\u0006\u0010U\u001a\u00020T¢\u0006\u0004\bV\u0010WJ\u001d\u0010Z\u001a\u00020\u00062\u0006\u0010H\u001a\u00020G2\u0006\u0010Y\u001a\u00020X¢\u0006\u0004\bZ\u0010[J\r\u0010\\\u001a\u00020#¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\u00062\b\u0010H\u001a\u0004\u0018\u00010G¢\u0006\u0004\b^\u0010JJ\u0017\u0010_\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020#H\u0002¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020#H\u0002¢\u0006\u0004\ba\u0010`J\u0017\u0010d\u001a\u00020\u00062\u0006\u0010c\u001a\u00020bH\u0002¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u00020\u00062\u0006\u0010c\u001a\u00020fH\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010j\u001a\u00020\u00062\u0006\u0010c\u001a\u00020iH\u0002¢\u0006\u0004\bj\u0010kJ\u0017\u0010m\u001a\u00020\u00062\u0006\u0010c\u001a\u00020lH\u0002¢\u0006\u0004\bm\u0010nJ\u0017\u0010q\u001a\u00020o2\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\bq\u0010rJ\u0017\u0010t\u001a\u00020\u00062\u0006\u0010c\u001a\u00020sH\u0002¢\u0006\u0004\bt\u0010uR\u0018\u0010w\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010|R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010}R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010~R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u007fR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0012\u0010\u0080\u0001R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0016\u0010\u0081\u0001R\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0010\u0082\u0001R\u0019\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b6\u0010\u0083\u0001R\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b'\u0010\u0084\u0001R\u0019\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b;\u0010\u0085\u0001R\u0019\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bD\u0010\u0086\u0001R\u0019\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bU\u0010\u0087\u0001R\u0019\u0010\u0088\u0001\u001a\u00020o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0019\u0010\u008a\u0001\u001a\u00020o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0089\u0001R\u0019\u0010\u008b\u0001\u001a\u00020o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0089\u0001R\u0019\u0010\u008c\u0001\u001a\u00020o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0089\u0001R\u0019\u0010\u008d\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0019\u0010\u008f\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008e\u0001R\u0019\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b-\u0010\u0090\u0001R\u0019\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b1\u0010\u0091\u0001R\u0019\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b?\u0010\u0092\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0019\u0010\u0096\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u008e\u0001¨\u0006\u0097\u0001"}, d2 = {"Lcom/joygem/ai/cmd/JoyGemDeviceControlOperate;", "", "<init>", "()V", "Lcom/joygem/ai/cmd/callback/GetDeviceMacCallback;", "getDeviceMacCallback", "Lkotlin/m;", "getMacAddress", "(Lcom/joygem/ai/cmd/callback/GetDeviceMacCallback;)V", "Lcom/joygem/ai/cmd/callback/GetBTConnectStateCallback;", "getBTConnectStateCallback", "getBtConnectState", "(Lcom/joygem/ai/cmd/callback/GetBTConnectStateCallback;)V", "Lcom/joygem/ai/cmd/callback/GetDeviceBatteryLevelCallback;", "getDeviceBatteryLevelCallback", "getBatteryLevel", "(Lcom/joygem/ai/cmd/callback/GetDeviceBatteryLevelCallback;)V", "Lcom/joygem/ai/cmd/callback/GetDeviceOSVersionCallback;", "getDeviceOSVersionCallback", "getOsVersion", "(Lcom/joygem/ai/cmd/callback/GetDeviceOSVersionCallback;)V", "Lcom/joygem/ai/cmd/callback/GetVADModelCallback;", "getVADModelCallback", "getVADModel", "(Lcom/joygem/ai/cmd/callback/GetVADModelCallback;)V", "Lcom/joygem/ai/cmd/down/DownstreamCommand$AIChat;", "aiChat", "controlAIChat", "(Lcom/joygem/ai/cmd/down/DownstreamCommand$AIChat;)V", "Lcom/joygem/ai/cmd/down/DownstreamCommand$VadMode;", RtspHeaders.Values.MODE, "Lcom/joygem/ai/cmd/callback/SetVADModelCallback;", "setVADModelCallback", "setVadModel", "(Lcom/joygem/ai/cmd/down/DownstreamCommand$VadMode;Lcom/joygem/ai/cmd/callback/SetVADModelCallback;)V", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "gain", "Lcom/joygem/ai/cmd/callback/SetCustomEQCallback;", "setCustomEQCallback", "setCustomEq", "(IILcom/joygem/ai/cmd/callback/SetCustomEQCallback;)V", "resetCustomEq", "(Lcom/joygem/ai/cmd/callback/SetCustomEQCallback;)V", "Lcom/joygem/ai/cmd/callback/GetCustomEQCallback;", "getCustomEQCallback", "getCustomEQ", "(Lcom/joygem/ai/cmd/callback/GetCustomEQCallback;)V", "Lcom/joygem/ai/cmd/callback/GetEQModeCallback;", "getEQModeCallback", "getEQMode", "(Lcom/joygem/ai/cmd/callback/GetEQModeCallback;)V", "Lcom/joygem/ai/cmd/down/DownstreamCommand$EqMode;", "Lcom/joygem/ai/cmd/callback/SetEQModeCallback;", "setEQModeCallback", "setEQMode", "(Lcom/joygem/ai/cmd/down/DownstreamCommand$EqMode;Lcom/joygem/ai/cmd/callback/SetEQModeCallback;)V", "Lcom/joygem/ai/cmd/down/DownstreamCommand$NoiseMode;", "Lcom/joygem/ai/cmd/callback/SetNoiseModeCallback;", "setNoiseModeCallback", "setNoiseMode", "(Lcom/joygem/ai/cmd/down/DownstreamCommand$NoiseMode;Lcom/joygem/ai/cmd/callback/SetNoiseModeCallback;)V", "Lcom/joygem/ai/cmd/callback/GetNoiseModeCallback;", "getNoiseModeCallback", "getNoiseMode", "(Lcom/joygem/ai/cmd/callback/GetNoiseModeCallback;)V", "Lcom/joygem/ai/cmd/down/DownstreamCommand$FindHeadSetMode;", "Lcom/joygem/ai/cmd/callback/SetFindHeadSetCallback;", "setFindHeadSetCallback", "findHeadset", "(Lcom/joygem/ai/cmd/down/DownstreamCommand$FindHeadSetMode;Lcom/joygem/ai/cmd/callback/SetFindHeadSetCallback;)V", "", "data", "sendAITranslationOpusData", "([B)V", "Lcom/joygem/ai/cmd/listener/DeviceInfoListener;", "deviceInfoListener", "addDeviceInfoListener", "(Lcom/joygem/ai/cmd/listener/DeviceInfoListener;)V", "", "isSupportChatEvent", "()Z", "isSupportCallRecordingStereo", "isSupportSubtitleTranslation", "Lcom/joygem/ai/cmd/callback/GetDeviceDNCallback;", "getDeviceDNCallback", "getDeviceDN", "(Lcom/joygem/ai/cmd/callback/GetDeviceDNCallback;)V", "Ljava/util/UUID;", "notifyUUID", "parseNotifyData", "([BLjava/util/UUID;)V", "getCurrentTWSMode", "()I", "sendDataToDevice", "operateNoiseMode", "(I)V", "operateEQMode", "Lcom/joygem/ai/cmd/up/BleResponse$PairingStatus;", "result", "operatePairingStatus", "(Lcom/joygem/ai/cmd/up/BleResponse$PairingStatus;)V", "Lcom/joygem/ai/cmd/up/BleResponse$RecordingMode;", "operateRecordingMode", "(Lcom/joygem/ai/cmd/up/BleResponse$RecordingMode;)V", "Lcom/joygem/ai/cmd/up/BleResponse$MacAddress;", "operateMacAddress", "(Lcom/joygem/ai/cmd/up/BleResponse$MacAddress;)V", "Lcom/joygem/ai/cmd/up/BleResponse$BatteryStatus;", "operateBatteryLevel", "(Lcom/joygem/ai/cmd/up/BleResponse$BatteryStatus;)V", "", "raw", "formatMacAddress", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/joygem/ai/cmd/up/BleResponse$ChatDialogEvent;", "operateDialogEvent", "(Lcom/joygem/ai/cmd/up/BleResponse$ChatDialogEvent;)V", "Lcom/joygem/ai/cmd/up/UpStreamDataParser;", "upStreamDataParser", "Lcom/joygem/ai/cmd/up/UpStreamDataParser;", "Lcom/joygem/ai/cmd/down/AckDataParser;", "ackDataParser", "Lcom/joygem/ai/cmd/down/AckDataParser;", "Lcom/joygem/ai/cmd/listener/DeviceInfoListener;", "Lcom/joygem/ai/cmd/callback/GetDeviceMacCallback;", "Lcom/joygem/ai/cmd/callback/GetDeviceBatteryLevelCallback;", "Lcom/joygem/ai/cmd/callback/GetBTConnectStateCallback;", "Lcom/joygem/ai/cmd/callback/GetDeviceOSVersionCallback;", "Lcom/joygem/ai/cmd/callback/GetVADModelCallback;", "Lcom/joygem/ai/cmd/callback/SetVADModelCallback;", "Lcom/joygem/ai/cmd/callback/SetEQModeCallback;", "Lcom/joygem/ai/cmd/callback/SetCustomEQCallback;", "Lcom/joygem/ai/cmd/callback/SetNoiseModeCallback;", "Lcom/joygem/ai/cmd/callback/SetFindHeadSetCallback;", "Lcom/joygem/ai/cmd/callback/GetDeviceDNCallback;", "btMac", "Ljava/lang/String;", "bleMac", "hardwareVersion", "softwareVersion", "batteryLeft", "I", "batteryRight", "Lcom/joygem/ai/cmd/callback/GetCustomEQCallback;", "Lcom/joygem/ai/cmd/callback/GetEQModeCallback;", "Lcom/joygem/ai/cmd/callback/GetNoiseModeCallback;", "Lcom/joygem/ai/cmd/up/FeatureFlags;", "features", "Lcom/joygem/ai/cmd/up/FeatureFlags;", "currentTWSMode", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JoyGemDeviceControlOperate {
    private static int batteryLeft;
    private static int batteryRight;
    private static int currentTWSMode;
    private static DeviceInfoListener deviceInfoListener;
    private static FeatureFlags features;
    private static GetBTConnectStateCallback getBTConnectStateCallback;
    private static GetCustomEQCallback getCustomEQCallback;
    private static GetDeviceBatteryLevelCallback getDeviceBatteryLevelCallback;
    private static GetDeviceDNCallback getDeviceDNCallback;
    private static GetDeviceMacCallback getDeviceMacCallback;
    private static GetDeviceOSVersionCallback getDeviceOSVersionCallback;
    private static GetEQModeCallback getEQModeCallback;
    private static GetNoiseModeCallback getNoiseModeCallback;
    private static GetVADModelCallback getVADModelCallback;
    private static SetCustomEQCallback setCustomEQCallback;
    private static SetEQModeCallback setEQModeCallback;
    private static SetFindHeadSetCallback setFindHeadSetCallback;
    private static SetNoiseModeCallback setNoiseModeCallback;
    private static SetVADModelCallback setVADModelCallback;
    public static final JoyGemDeviceControlOperate INSTANCE = new JoyGemDeviceControlOperate();
    private static UpStreamDataParser upStreamDataParser = new UpStreamDataParser();
    private static AckDataParser ackDataParser = new AckDataParser();
    private static String btMac = "";
    private static String bleMac = "";
    private static String hardwareVersion = "";
    private static String softwareVersion = "";

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatEvent.values().length];
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_RSP_WAITING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_RSP_TIMEOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_PLAYING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_PLAY_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_IDLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_RECORDING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_DIALOG_BEGIN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_DIALOG_END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_RECORD_TIMEOUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_START_WITH_DIALOG_ID.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_NULL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_SERVICE_AUTH_BEGIN.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_SERVICE_AUTH_SUCCESS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_SERVICE_AUTH_FAILED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_SERVICE_AUTH_TIMEOUT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_SERVICE_CONNECT_BEGIN.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_SERVICE_CONNECT_SUCCESS.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_SERVICE_CONNECT_FAIL.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_SERVICE_CONNECT_TIMEOUT.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_SERVICE_DISCONNECTED.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_ANSWER_TIME.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[ChatEvent.STB_DIALOG_EVENT_ASK_FAIL.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private JoyGemDeviceControlOperate() {
    }

    private final String formatMacAddress(String raw) {
        return s.I0(q.y0(raw), ":", null, null, null, 62);
    }

    public static /* synthetic */ void getBatteryLevel$default(JoyGemDeviceControlOperate joyGemDeviceControlOperate, GetDeviceBatteryLevelCallback getDeviceBatteryLevelCallback2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            getDeviceBatteryLevelCallback2 = null;
        }
        joyGemDeviceControlOperate.getBatteryLevel(getDeviceBatteryLevelCallback2);
    }

    public static /* synthetic */ void getBtConnectState$default(JoyGemDeviceControlOperate joyGemDeviceControlOperate, GetBTConnectStateCallback getBTConnectStateCallback2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            getBTConnectStateCallback2 = null;
        }
        joyGemDeviceControlOperate.getBtConnectState(getBTConnectStateCallback2);
    }

    public static /* synthetic */ void getMacAddress$default(JoyGemDeviceControlOperate joyGemDeviceControlOperate, GetDeviceMacCallback getDeviceMacCallback2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            getDeviceMacCallback2 = null;
        }
        joyGemDeviceControlOperate.getMacAddress(getDeviceMacCallback2);
    }

    public static /* synthetic */ void getOsVersion$default(JoyGemDeviceControlOperate joyGemDeviceControlOperate, GetDeviceOSVersionCallback getDeviceOSVersionCallback2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            getDeviceOSVersionCallback2 = null;
        }
        joyGemDeviceControlOperate.getOsVersion(getDeviceOSVersionCallback2);
    }

    public static /* synthetic */ void getVADModel$default(JoyGemDeviceControlOperate joyGemDeviceControlOperate, GetVADModelCallback getVADModelCallback2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            getVADModelCallback2 = null;
        }
        joyGemDeviceControlOperate.getVADModel(getVADModelCallback2);
    }

    private final void operateBatteryLevel(BleResponse.BatteryStatus result) {
        int left = result.getLeft();
        int right = result.getRight();
        if (101 <= left && left < 255) {
            left = 100;
        }
        if (101 <= right && right < 255) {
            right = 100;
        }
        if (left == 255) {
            left = -1;
        }
        if (right == 255) {
            right = -1;
        }
        JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
        StringBuilder sbL = d.l(left, right, "电量：左：", " 右：", " case：");
        sbL.append(result.getCaseBattery());
        sbL.append(' ');
        joyGemOperate.showLog(sbL.toString());
        batteryLeft = left;
        batteryRight = right;
        DeviceInfoListener deviceInfoListener2 = deviceInfoListener;
        if (deviceInfoListener2 != null) {
            deviceInfoListener2.onDeviceBatteryLevel(left, right);
        }
        GetDeviceBatteryLevelCallback getDeviceBatteryLevelCallback2 = getDeviceBatteryLevelCallback;
        if (getDeviceBatteryLevelCallback2 != null) {
            if (getDeviceBatteryLevelCallback2 != null) {
                getDeviceBatteryLevelCallback2.onDeviceBatteryLevel(batteryLeft, batteryRight);
            }
            getDeviceBatteryLevelCallback = null;
        }
    }

    private final void operateDialogEvent(BleResponse.ChatDialogEvent result) {
        JoyGemOperate.INSTANCE.showLog("对话事件：" + result.getChatEvent().getDescription() + " (值: " + result.getChatEvent().getValue() + ')');
        switch (WhenMappings.$EnumSwitchMapping$0[result.getChatEvent().ordinal()]) {
            case 1:
                VoiceChatCallback voiceChatCallback = JoyGemChatOperate.INSTANCE.getVoiceChatCallback();
                if (voiceChatCallback != null) {
                    voiceChatCallback.onChatControlEvent(JoyGemChatEvent.RSP_WAITING);
                }
                break;
            case 2:
                VoiceChatCallback voiceChatCallback2 = JoyGemChatOperate.INSTANCE.getVoiceChatCallback();
                if (voiceChatCallback2 != null) {
                    voiceChatCallback2.onChatControlEvent(JoyGemChatEvent.RSP_TIMEOUT);
                }
                break;
            case 3:
                VoiceChatCallback voiceChatCallback3 = JoyGemChatOperate.INSTANCE.getVoiceChatCallback();
                if (voiceChatCallback3 != null) {
                    voiceChatCallback3.onChatControlEvent(JoyGemChatEvent.PLAYING);
                }
                break;
            case 4:
                VoiceChatCallback voiceChatCallback4 = JoyGemChatOperate.INSTANCE.getVoiceChatCallback();
                if (voiceChatCallback4 != null) {
                    voiceChatCallback4.onChatControlEvent(JoyGemChatEvent.PLAY_END);
                }
                break;
            case 5:
                VoiceChatCallback voiceChatCallback5 = JoyGemChatOperate.INSTANCE.getVoiceChatCallback();
                if (voiceChatCallback5 != null) {
                    voiceChatCallback5.onChatControlEvent(JoyGemChatEvent.IDLE);
                }
                break;
            case 6:
                VoiceChatCallback voiceChatCallback6 = JoyGemChatOperate.INSTANCE.getVoiceChatCallback();
                if (voiceChatCallback6 != null) {
                    voiceChatCallback6.onChatControlEvent(JoyGemChatEvent.RECORDING);
                }
                break;
            case 7:
                VoiceChatCallback voiceChatCallback7 = JoyGemChatOperate.INSTANCE.getVoiceChatCallback();
                if (voiceChatCallback7 != null) {
                    voiceChatCallback7.onChatControlEvent(JoyGemChatEvent.DIALOG_BEGIN);
                }
                break;
            case 8:
                VoiceChatCallback voiceChatCallback8 = JoyGemChatOperate.INSTANCE.getVoiceChatCallback();
                if (voiceChatCallback8 != null) {
                    voiceChatCallback8.onChatControlEvent(JoyGemChatEvent.DIALOG_END);
                }
                break;
            case 9:
                VoiceChatCallback voiceChatCallback9 = JoyGemChatOperate.INSTANCE.getVoiceChatCallback();
                if (voiceChatCallback9 != null) {
                    voiceChatCallback9.onChatControlEvent(JoyGemChatEvent.RECORD_TIMEOUT);
                }
                break;
            case 10:
                VoiceChatCallback voiceChatCallback10 = JoyGemChatOperate.INSTANCE.getVoiceChatCallback();
                if (voiceChatCallback10 != null) {
                    voiceChatCallback10.onChatControlEvent(JoyGemChatEvent.START_WITH_DIALOG_ID);
                }
                break;
        }
    }

    private final void operateEQMode(int mode) {
        DownstreamCommand.EqMode eqMode;
        if (mode == 1) {
            eqMode = DownstreamCommand.EqMode.ROCK;
        } else if (mode == 2) {
            eqMode = DownstreamCommand.EqMode.POP;
        } else if (mode == 3) {
            eqMode = DownstreamCommand.EqMode.CLASSIC;
        } else if (mode != 4) {
            eqMode = mode != 5 ? DownstreamCommand.EqMode.NORMAL : DownstreamCommand.EqMode.CUSTOM;
        } else {
            eqMode = DownstreamCommand.EqMode.JAZZ;
        }
        DeviceInfoListener deviceInfoListener2 = deviceInfoListener;
        if (deviceInfoListener2 != null) {
            deviceInfoListener2.onDeviceEQMode(eqMode);
        }
        GetEQModeCallback getEQModeCallback2 = getEQModeCallback;
        if (getEQModeCallback2 != null) {
            getEQModeCallback2.onEQMode(eqMode);
        }
    }

    private final void operateMacAddress(BleResponse.MacAddress result) {
        btMac = formatMacAddress(result.getBtAddress());
        bleMac = formatMacAddress(result.getBleAddress());
        JoyGemOperate.INSTANCE.showLog("mac地址 BLE：" + bleMac + "  BT：" + btMac);
        GetDeviceMacCallback getDeviceMacCallback2 = getDeviceMacCallback;
        if (getDeviceMacCallback2 != null) {
            if (getDeviceMacCallback2 != null) {
                getDeviceMacCallback2.onDeviceMac(bleMac, btMac);
            }
            getDeviceMacCallback = null;
        }
    }

    private final void operateNoiseMode(int mode) {
        DownstreamCommand.NoiseMode noiseMode;
        if (mode != 2) {
            noiseMode = mode != 3 ? DownstreamCommand.NoiseMode.OFF : DownstreamCommand.NoiseMode.TRANSPARENCY;
        } else {
            noiseMode = DownstreamCommand.NoiseMode.ACTIVE;
        }
        DeviceInfoListener deviceInfoListener2 = deviceInfoListener;
        if (deviceInfoListener2 != null) {
            deviceInfoListener2.onDeviceNoiseMode(noiseMode);
        }
        GetNoiseModeCallback getNoiseModeCallback2 = getNoiseModeCallback;
        if (getNoiseModeCallback2 != null) {
            getNoiseModeCallback2.onNoiseMode(noiseMode);
        }
    }

    private final void operatePairingStatus(BleResponse.PairingStatus result) {
        JoyGemOperate.INSTANCE.showLog("连接状态：" + result.getTwsMode() + " phoneConnected: " + result.getPhoneConnected());
        currentTWSMode = result.getTwsMode();
        DeviceInfoListener deviceInfoListener2 = deviceInfoListener;
        if (deviceInfoListener2 != null) {
            deviceInfoListener2.onBtConnected(result.getPhoneConnected(), result.getTwsMode());
        }
        GetBTConnectStateCallback getBTConnectStateCallback2 = getBTConnectStateCallback;
        if (getBTConnectStateCallback2 != null) {
            if (getBTConnectStateCallback2 != null) {
                getBTConnectStateCallback2.onBtConnected(result.getPhoneConnected(), result.getTwsMode());
            }
            getBTConnectStateCallback = null;
        }
    }

    private final void operateRecordingMode(BleResponse.RecordingMode result) {
        int mode = result.getMode();
        DeviceButtonEvent deviceButtonEvent = DeviceButtonEvent.AI_CHAT_CLOSED;
        if (mode == deviceButtonEvent.getValue()) {
            JoyGemOperate.INSTANCE.showLog("AI功能已关闭");
            DeviceInfoListener deviceInfoListener2 = deviceInfoListener;
            if (deviceInfoListener2 != null) {
                deviceInfoListener2.onDeviceButtonEvent(deviceButtonEvent);
            }
            JoyGemChatOperate joyGemChatOperate = JoyGemChatOperate.INSTANCE;
            if (joyGemChatOperate.isVoiceChatStart()) {
                joyGemChatOperate.stopVoiceChat();
                return;
            }
            return;
        }
        DeviceButtonEvent deviceButtonEvent2 = DeviceButtonEvent.AI_CHAT_STARTED;
        if (mode == deviceButtonEvent2.getValue()) {
            JoyGemOperate.INSTANCE.showLog("通知AI对话，设备端已开启...");
            DeviceInfoListener deviceInfoListener3 = deviceInfoListener;
            if (deviceInfoListener3 != null) {
                deviceInfoListener3.onDeviceButtonEvent(deviceButtonEvent2);
                return;
            }
            return;
        }
        DeviceButtonEvent deviceButtonEvent3 = DeviceButtonEvent.REQUEST_LIVE_RECORDING;
        if (mode == deviceButtonEvent3.getValue()) {
            JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
            if (joyGemOperate.isRecording()) {
                joyGemOperate.showLog("正在手机录音，不能开启：现场录音");
                return;
            }
            joyGemOperate.showLog("请求开启现场录音");
            DeviceInfoListener deviceInfoListener4 = deviceInfoListener;
            if (deviceInfoListener4 != null) {
                deviceInfoListener4.onDeviceButtonEvent(deviceButtonEvent3);
                return;
            }
            return;
        }
        DeviceButtonEvent deviceButtonEvent4 = DeviceButtonEvent.REQUEST_CALL_RECORDING;
        if (mode == deviceButtonEvent4.getValue()) {
            JoyGemOperate joyGemOperate2 = JoyGemOperate.INSTANCE;
            if (joyGemOperate2.isRecording()) {
                joyGemOperate2.showLog("正在手机录音，不能开启：通话录音!");
                return;
            }
            joyGemOperate2.showLog("请求开启通话录音");
            DeviceInfoListener deviceInfoListener5 = deviceInfoListener;
            if (deviceInfoListener5 != null) {
                deviceInfoListener5.onDeviceButtonEvent(deviceButtonEvent4);
                return;
            }
            return;
        }
        DeviceButtonEvent deviceButtonEvent5 = DeviceButtonEvent.REQUEST_PHONE_RECORDING;
        if (mode != deviceButtonEvent5.getValue()) {
            if (mode == DeviceButtonEvent.PHONE_NOT_ON_CALL.getValue()) {
                JoyGemOperate.INSTANCE.showLog("手机未处于通话状态");
                CallRecordAsrTranslateCallback callRecordAsrTranslateCallback = JoyGemCallRecordOperate.INSTANCE.getCallRecordAsrTranslateCallback();
                if (callRecordAsrTranslateCallback != null) {
                    callRecordAsrTranslateCallback.notOnCall();
                    return;
                }
                return;
            }
            return;
        }
        if (JoyGemDeviceOperate.INSTANCE.isRecording()) {
            JoyGemOperate.INSTANCE.showLog("正在设备录音，不能开启：手机录音!");
            return;
        }
        JoyGemOperate.INSTANCE.showLog("请求开启手机录音");
        DeviceInfoListener deviceInfoListener6 = deviceInfoListener;
        if (deviceInfoListener6 != null) {
            deviceInfoListener6.onDeviceButtonEvent(deviceButtonEvent5);
        }
    }

    public final void addDeviceInfoListener(DeviceInfoListener deviceInfoListener2) {
        h.g(deviceInfoListener2, "deviceInfoListener");
        deviceInfoListener = deviceInfoListener2;
    }

    public final void controlAIChat(DownstreamCommand.AIChat aiChat) {
        h.g(aiChat, "aiChat");
        if (aiChat.getValue() == DownstreamCommand.AIChat.CLOSE_REPEAT.getValue()) {
            JoyGemChatOperate.INSTANCE.stopVoiceChat();
        } else {
            sendDataToDevice(DownstreamCommand.INSTANCE.controlAIChat(aiChat));
        }
    }

    public final void findHeadset(DownstreamCommand.FindHeadSetMode mode, SetFindHeadSetCallback setFindHeadSetCallback2) {
        h.g(mode, "mode");
        h.g(setFindHeadSetCallback2, "setFindHeadSetCallback");
        setFindHeadSetCallback = setFindHeadSetCallback2;
        sendDataToDevice(DownstreamCommand.INSTANCE.findHeadset(mode.getValue()));
    }

    public final void getBatteryLevel(GetDeviceBatteryLevelCallback getDeviceBatteryLevelCallback2) {
        getDeviceBatteryLevelCallback = getDeviceBatteryLevelCallback2;
        sendDataToDevice(DownstreamCommand.INSTANCE.querySettings(DownstreamCommand.SettingsType.BATTERY_LEVEL));
    }

    public final void getBtConnectState(GetBTConnectStateCallback getBTConnectStateCallback2) {
        getBTConnectStateCallback = getBTConnectStateCallback2;
        sendDataToDevice(DownstreamCommand.INSTANCE.querySettings(DownstreamCommand.SettingsType.PAIRING_MODE));
    }

    public final int getCurrentTWSMode() {
        return currentTWSMode;
    }

    public final void getCustomEQ(GetCustomEQCallback getCustomEQCallback2) {
        getCustomEQCallback = getCustomEQCallback2;
        sendDataToDevice(DownstreamCommand.INSTANCE.querySettings(DownstreamCommand.SettingsType.CUSTOM_EQ_DATA));
    }

    public final void getDeviceDN(GetDeviceDNCallback getDeviceDNCallback2) {
        h.g(getDeviceDNCallback2, "getDeviceDNCallback");
        String deviceName = StartBurstSdk.getInstance().getApi().getDeviceName();
        h.d(deviceName);
        getDeviceDNCallback2.onGetDeviceDNCallback(true, 0, "", deviceName);
    }

    public final void getEQMode(GetEQModeCallback getEQModeCallback2) {
        getEQModeCallback = getEQModeCallback2;
        sendDataToDevice(DownstreamCommand.INSTANCE.querySettings(DownstreamCommand.SettingsType.EQ_MODE));
    }

    public final void getMacAddress(GetDeviceMacCallback getDeviceMacCallback2) {
        getDeviceMacCallback = getDeviceMacCallback2;
        sendDataToDevice(DownstreamCommand.INSTANCE.getDeviceInfo(DownstreamCommand.DeviceInfoType.MAC_ADDRESS));
    }

    public final void getNoiseMode(GetNoiseModeCallback getNoiseModeCallback2) {
        getNoiseModeCallback = getNoiseModeCallback2;
        sendDataToDevice(DownstreamCommand.INSTANCE.querySettings(DownstreamCommand.SettingsType.NOISE_CANCELLATION_SETTING));
    }

    public final void getOsVersion(GetDeviceOSVersionCallback getDeviceOSVersionCallback2) {
        getDeviceOSVersionCallback = getDeviceOSVersionCallback2;
        sendDataToDevice(DownstreamCommand.INSTANCE.getDeviceInfo(DownstreamCommand.DeviceInfoType.SOFTWARE_VERSION));
    }

    public final void getVADModel(GetVADModelCallback getVADModelCallback2) {
        getVADModelCallback = getVADModelCallback2;
        sendDataToDevice(DownstreamCommand.INSTANCE.querySettings(DownstreamCommand.SettingsType.VAD_MODE));
    }

    public final boolean isSupportCallRecordingStereo() {
        FeatureFlags featureFlags = features;
        if (featureFlags == null) {
            return false;
        }
        h.d(featureFlags);
        return featureFlags.getCallRecordingStereo();
    }

    public final boolean isSupportChatEvent() {
        FeatureFlags featureFlags = features;
        if (featureFlags == null) {
            return false;
        }
        h.d(featureFlags);
        return featureFlags.getAiDialogEventReport();
    }

    public final boolean isSupportSubtitleTranslation() {
        FeatureFlags featureFlags = features;
        if (featureFlags == null) {
            return false;
        }
        h.d(featureFlags);
        return featureFlags.getSubtitleTranslation();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0128  */
    public final void parseNotifyData(byte[] data, UUID notifyUUID) {
        Object obj;
        h.g(data, "data");
        h.g(notifyUUID, "notifyUUID");
        JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
        if (!notifyUUID.equals(joyGemOperate.getUpNotifyUUID())) {
            if (notifyUUID.equals(joyGemOperate.getDownNotifyUUID())) {
                AckDataParser ackDataParser2 = ackDataParser;
                obj = ackDataParser2 != null ? ackDataParser2.parse(data) : null;
                joyGemOperate.showLog("解析 ACK 数据：" + obj);
                if (obj instanceof AckResponse.AckVadSwitch) {
                    StringBuilder sb2 = new StringBuilder("设置VAD: ");
                    AckResponse.AckVadSwitch ackVadSwitch = (AckResponse.AckVadSwitch) obj;
                    sb2.append((int) ackVadSwitch.getResult());
                    joyGemOperate.showLog(sb2.toString());
                    if (ackVadSwitch.getResult() != 0) {
                        SetVADModelCallback setVADModelCallback2 = setVADModelCallback;
                        if (setVADModelCallback2 != null) {
                            setVADModelCallback2.onSetVAD(false, 6000, "操作失败");
                            return;
                        }
                        return;
                    }
                    SetVADModelCallback setVADModelCallback3 = setVADModelCallback;
                    if (setVADModelCallback3 != null) {
                        setVADModelCallback3.onSetVAD(ackVadSwitch.getResult() == 0, 0, "设置成功");
                        return;
                    }
                    return;
                }
                if (obj instanceof AckResponse.AckCustomEQ) {
                    StringBuilder sb3 = new StringBuilder("设置CustomEQ: ");
                    AckResponse.AckCustomEQ ackCustomEQ = (AckResponse.AckCustomEQ) obj;
                    sb3.append((int) ackCustomEQ.getResult());
                    joyGemOperate.showLog(sb3.toString());
                    if (ackCustomEQ.getResult() != 0) {
                        SetCustomEQCallback setCustomEQCallback2 = setCustomEQCallback;
                        if (setCustomEQCallback2 != null) {
                            setCustomEQCallback2.onSetCustomEQCallback(false, 6000, "操作失败");
                            return;
                        }
                        return;
                    }
                    SetCustomEQCallback setCustomEQCallback3 = setCustomEQCallback;
                    if (setCustomEQCallback3 != null) {
                        setCustomEQCallback3.onSetCustomEQCallback(ackCustomEQ.getResult() == 0, 0, "设置成功");
                        return;
                    }
                    return;
                }
                if (obj instanceof AckResponse.AckEQMode) {
                    StringBuilder sb4 = new StringBuilder("设置EQMode: ");
                    AckResponse.AckEQMode ackEQMode = (AckResponse.AckEQMode) obj;
                    sb4.append((int) ackEQMode.getResult());
                    joyGemOperate.showLog(sb4.toString());
                    if (ackEQMode.getResult() != 0) {
                        SetEQModeCallback setEQModeCallback2 = setEQModeCallback;
                        if (setEQModeCallback2 != null) {
                            setEQModeCallback2.onSetEQModeCallback(false, 6000, "操作失败");
                            return;
                        }
                        return;
                    }
                    SetEQModeCallback setEQModeCallback3 = setEQModeCallback;
                    if (setEQModeCallback3 != null) {
                        setEQModeCallback3.onSetEQModeCallback(ackEQMode.getResult() == 0, 0, "设置成功");
                        return;
                    }
                    return;
                }
                if (obj instanceof AckResponse.AckNoiseMode) {
                    StringBuilder sb5 = new StringBuilder("设置NoiseMode: ");
                    AckResponse.AckNoiseMode ackNoiseMode = (AckResponse.AckNoiseMode) obj;
                    sb5.append((int) ackNoiseMode.getResult());
                    joyGemOperate.showLog(sb5.toString());
                    if (ackNoiseMode.getResult() != 0) {
                        SetNoiseModeCallback setNoiseModeCallback2 = setNoiseModeCallback;
                        if (setNoiseModeCallback2 != null) {
                            setNoiseModeCallback2.onSetNoiseModeCallback(false, 6000, "操作失败");
                            return;
                        }
                        return;
                    }
                    SetNoiseModeCallback setNoiseModeCallback3 = setNoiseModeCallback;
                    if (setNoiseModeCallback3 != null) {
                        setNoiseModeCallback3.onSetNoiseModeCallback(ackNoiseMode.getResult() == 0, 0, "设置成功");
                        return;
                    }
                    return;
                }
                if (obj instanceof AckResponse.DeviceInfo) {
                    joyGemOperate.showLog("设备信息: " + obj);
                    GetDeviceDNCallback getDeviceDNCallback2 = getDeviceDNCallback;
                    if (getDeviceDNCallback2 != null) {
                        getDeviceDNCallback2.onGetDeviceDNCallback(false, -101, "查询失败", ((AckResponse.DeviceInfo) obj).getInfo());
                        return;
                    }
                    return;
                }
                if (obj instanceof AckResponse.AckFindHeadSet) {
                    StringBuilder sb6 = new StringBuilder("查找耳机: ");
                    AckResponse.AckFindHeadSet ackFindHeadSet = (AckResponse.AckFindHeadSet) obj;
                    sb6.append((int) ackFindHeadSet.getResult());
                    joyGemOperate.showLog(sb6.toString());
                    if (ackFindHeadSet.getResult() != 0) {
                        SetFindHeadSetCallback setFindHeadSetCallback2 = setFindHeadSetCallback;
                        if (setFindHeadSetCallback2 != null) {
                            setFindHeadSetCallback2.onSetFindHeadSetCallback(false, 6000, "操作失败");
                            return;
                        }
                        return;
                    }
                    SetFindHeadSetCallback setFindHeadSetCallback3 = setFindHeadSetCallback;
                    if (setFindHeadSetCallback3 != null) {
                        setFindHeadSetCallback3.onSetFindHeadSetCallback(ackFindHeadSet.getResult() == 0, 0, "发送成功");
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        UpStreamDataParser upStreamDataParser2 = upStreamDataParser;
        obj = upStreamDataParser2 != null ? upStreamDataParser2.parse(data) : null;
        joyGemOperate.showLog("解析数据：" + obj);
        if (obj instanceof BleResponse.MacAddress) {
            operateMacAddress((BleResponse.MacAddress) obj);
            return;
        }
        if (obj instanceof BleResponse.BatteryStatus) {
            operateBatteryLevel((BleResponse.BatteryStatus) obj);
            return;
        }
        if (obj instanceof BleResponse.ButtonConfig) {
            StringBuilder sb7 = new StringBuilder("按钮配置： L:");
            BleResponse.ButtonConfig buttonConfig = (BleResponse.ButtonConfig) obj;
            sb7.append(buttonConfig.getLeft());
            sb7.append(" R:");
            sb7.append(buttonConfig.getRight());
            joyGemOperate.showLog(sb7.toString());
            return;
        }
        if (obj instanceof BleResponse.ClientId) {
            joyGemOperate.showLog("clientId：" + ((BleResponse.ClientId) obj).getId());
            return;
        }
        if (obj instanceof BleResponse.CustomEQ) {
            StringBuilder sb8 = new StringBuilder("CustomEQ eqGains：");
            BleResponse.CustomEQ customEQ = (BleResponse.CustomEQ) obj;
            sb8.append(customEQ.getGains());
            joyGemOperate.showLog(sb8.toString());
            DeviceInfoListener deviceInfoListener2 = deviceInfoListener;
            if (deviceInfoListener2 != null) {
                deviceInfoListener2.onDeviceCustomEQ(customEQ.getGains());
            }
            GetCustomEQCallback getCustomEQCallback2 = getCustomEQCallback;
            if (getCustomEQCallback2 != null) {
                getCustomEQCallback2.onCustomEQ(customEQ.getGains());
                return;
            }
            return;
        }
        if (obj instanceof BleResponse.EQMode) {
            StringBuilder sb9 = new StringBuilder("eqMode：");
            BleResponse.EQMode eQMode = (BleResponse.EQMode) obj;
            sb9.append(eQMode.getMode());
            joyGemOperate.showLog(sb9.toString());
            operateEQMode(eQMode.getMode());
            return;
        }
        if (obj instanceof BleResponse.NoiseControl) {
            StringBuilder sb10 = new StringBuilder("降噪：");
            BleResponse.NoiseControl noiseControl = (BleResponse.NoiseControl) obj;
            sb10.append(noiseControl.getMode());
            joyGemOperate.showLog(sb10.toString());
            operateNoiseMode(noiseControl.getMode());
            return;
        }
        if (obj instanceof BleResponse.PairingStatus) {
            operatePairingStatus((BleResponse.PairingStatus) obj);
            return;
        }
        if (obj instanceof BleResponse.ProductModel) {
            BleResponse.ProductModel productModel = (BleResponse.ProductModel) obj;
            FeatureFlags features2 = productModel.getFeatures();
            features = features2;
            if (features2 != null) {
                h.d(features2);
                if (features2.getCallRecordingStereo()) {
                    joyGemOperate.setCallRecordChannel(2);
                } else {
                    joyGemOperate.setCallRecordChannel(1);
                }
            } else {
                joyGemOperate.setCallRecordChannel(1);
            }
            joyGemOperate.showLog("产品型号：" + productModel.getModelCode());
            return;
        }
        if (obj instanceof BleResponse.RecordingMode) {
            StringBuilder sb11 = new StringBuilder("录音模式：");
            BleResponse.RecordingMode recordingMode = (BleResponse.RecordingMode) obj;
            sb11.append(recordingMode.getMode());
            joyGemOperate.showLog(sb11.toString());
            operateRecordingMode(recordingMode);
            return;
        }
        if (obj instanceof BleResponse.HardwareVersion) {
            StringBuilder sb12 = new StringBuilder("硬件版本：");
            BleResponse.HardwareVersion hardwareVersion2 = (BleResponse.HardwareVersion) obj;
            sb12.append(hardwareVersion2.getVersion());
            joyGemOperate.showLog(sb12.toString());
            hardwareVersion = hardwareVersion2.getVersion();
            return;
        }
        if (obj instanceof BleResponse.SoftwareVersion) {
            StringBuilder sb13 = new StringBuilder("软件版本：");
            BleResponse.SoftwareVersion softwareVersion2 = (BleResponse.SoftwareVersion) obj;
            sb13.append(softwareVersion2.getVersion());
            joyGemOperate.showLog(sb13.toString());
            String strExtractVersion = DataFormatUtils.INSTANCE.extractVersion(softwareVersion2.getVersion());
            h.d(strExtractVersion);
            softwareVersion = strExtractVersion;
            GetDeviceOSVersionCallback getDeviceOSVersionCallback2 = getDeviceOSVersionCallback;
            if (getDeviceOSVersionCallback2 != null) {
                getDeviceOSVersionCallback2.onDeviceVersion(strExtractVersion);
                return;
            }
            return;
        }
        if (obj instanceof BleResponse.VadSwitch) {
            StringBuilder sb14 = new StringBuilder("VAD开关状态：");
            BleResponse.VadSwitch vadSwitch = (BleResponse.VadSwitch) obj;
            sb14.append((int) vadSwitch.getStatus());
            joyGemOperate.showLog(sb14.toString());
            DownstreamCommand.VadMode vadMode = DownstreamCommand.VadMode.OFF;
            if (vadSwitch.getStatus() == 1) {
                vadMode = DownstreamCommand.VadMode.ON;
            }
            GetVADModelCallback getVADModelCallback2 = getVADModelCallback;
            if (getVADModelCallback2 != null) {
                getVADModelCallback2.onVADModel(vadMode);
                return;
            }
            return;
        }
        if (obj instanceof BleResponse.ChatDialogEvent) {
            operateDialogEvent((BleResponse.ChatDialogEvent) obj);
            return;
        }
        if (!(obj instanceof BleResponse.DeviceDnDs)) {
            if (obj instanceof BleResponse.ParseError) {
                joyGemOperate.showLog("竟加命令解析：" + ((BleResponse.ParseError) obj).getMessage());
                return;
            }
            return;
        }
        StringBuilder sb15 = new StringBuilder("设备DN：");
        BleResponse.DeviceDnDs deviceDnDs = (BleResponse.DeviceDnDs) obj;
        sb15.append(deviceDnDs.getDn());
        joyGemOperate.showLog(sb15.toString());
        GetDeviceDNCallback getDeviceDNCallback3 = getDeviceDNCallback;
        if (getDeviceDNCallback3 != null) {
            getDeviceDNCallback3.onGetDeviceDNCallback(true, 0, "查询成功", deviceDnDs.getDn());
        }
    }

    public final void resetCustomEq(SetCustomEQCallback setCustomEQCallback2) {
        h.g(setCustomEQCallback2, "setCustomEQCallback");
        setCustomEQCallback = setCustomEQCallback2;
        if (currentTWSMode == 0) {
            setCustomEQCallback2.onSetCustomEQCallback(false, JoyGemErrorCode.NOT_TWS_STATE, "未处于双耳模式，无法设置！");
        } else {
            sendDataToDevice(DownstreamCommand.INSTANCE.setCustomEq(10, 0));
        }
    }

    public final void sendAITranslationOpusData(byte[] data) {
        h.g(data, "data");
        sendDataToDevice(DownstreamCommand.INSTANCE.sendAITranslationOpusData(data));
    }

    public final void sendDataToDevice(byte[] data) {
        if (data == null || data.length == 0) {
            JoyGemOperate.INSTANCE.showLog(" sendDataToDevice 私有协议：data为空，不发送！");
            return;
        }
        JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
        joyGemOperate.showLog("sendDataToDevice 私有协议发送给设备：".concat(g.d(data)));
        ReceivedSdkDataCallBack receivedSdkDataCallBack = JoyGemDeviceOperate.INSTANCE.getReceivedSdkDataCallBack();
        if (receivedSdkDataCallBack != null) {
            receivedSdkDataCallBack.onReceivedData(data, joyGemOperate.getServiceUUID(), joyGemOperate.getDownWriteUUID());
        }
    }

    public final void setCustomEq(int index, int gain, SetCustomEQCallback setCustomEQCallback2) {
        h.g(setCustomEQCallback2, "setCustomEQCallback");
        setCustomEQCallback = setCustomEQCallback2;
        if (currentTWSMode == 0) {
            setCustomEQCallback2.onSetCustomEQCallback(false, JoyGemErrorCode.NOT_TWS_STATE, "未处于双耳模式，无法设置！");
        } else {
            sendDataToDevice(DownstreamCommand.INSTANCE.setCustomEq(index, gain));
        }
    }

    public final void setEQMode(DownstreamCommand.EqMode mode, SetEQModeCallback setEQModeCallback2) {
        h.g(mode, "mode");
        h.g(setEQModeCallback2, "setEQModeCallback");
        setEQModeCallback = setEQModeCallback2;
        if (currentTWSMode == 0) {
            setEQModeCallback2.onSetEQModeCallback(false, JoyGemErrorCode.NOT_TWS_STATE, "未处于双耳模式，无法设置！");
        } else {
            sendDataToDevice(DownstreamCommand.INSTANCE.setEqMode(mode));
        }
    }

    public final void setNoiseMode(DownstreamCommand.NoiseMode mode, SetNoiseModeCallback setNoiseModeCallback2) {
        h.g(mode, "mode");
        h.g(setNoiseModeCallback2, "setNoiseModeCallback");
        setNoiseModeCallback = setNoiseModeCallback2;
        if (currentTWSMode == 0) {
            setNoiseModeCallback2.onSetNoiseModeCallback(false, JoyGemErrorCode.NOT_TWS_STATE, "未处于双耳模式，无法设置！");
        } else {
            sendDataToDevice(DownstreamCommand.INSTANCE.setNoiseMode(mode));
        }
    }

    public final void setVadModel(DownstreamCommand.VadMode mode, SetVADModelCallback setVADModelCallback2) {
        h.g(mode, "mode");
        h.g(setVADModelCallback2, "setVADModelCallback");
        setVADModelCallback = setVADModelCallback2;
        FeatureFlags featureFlags = features;
        if (featureFlags != null) {
            h.d(featureFlags);
            if (featureFlags.getVadSwitch()) {
                sendDataToDevice(DownstreamCommand.INSTANCE.setVadModel(mode));
                return;
            }
        }
        setVADModelCallback2.onSetVAD(false, 6004, "此设备不支持VAD设置！");
    }
}
