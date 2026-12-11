package com.joygem.ai.cmd.up;

import com.joygem.ai.cmd.event.ChatEvent;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010\"\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0006H\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010&\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010,\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010.\u001a\u00020/2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u00100\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u00100\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0006H\u0002J\u0010\u00101\u001a\u0002022\u0006\u0010\u000f\u001a\u00020\u0010H\u0002¨\u00063"}, d2 = {"Lcom/joygem/ai/cmd/up/UpStreamDataParser;", "", "()V", "errorResult", "Lcom/joygem/ai/cmd/up/BleResponse$ParseError;", "command", "", "message", "", "parse", "Lcom/joygem/ai/cmd/up/BleResponse;", "data", "", "parseBatteryStatus", "Lcom/joygem/ai/cmd/up/BleResponse$BatteryStatus;", "buffer", "Ljava/nio/ByteBuffer;", "parseButtonConfig", "Lcom/joygem/ai/cmd/up/BleResponse$ButtonConfig;", "parseClientId", "Lcom/joygem/ai/cmd/up/BleResponse$ClientId;", "parseCustomEQ", "Lcom/joygem/ai/cmd/up/BleResponse$CustomEQ;", "parseDeviceDnDs", "Lcom/joygem/ai/cmd/up/BleResponse$DeviceDnDs;", "parseDialogEvent", "Lcom/joygem/ai/cmd/up/BleResponse$ChatDialogEvent;", "parseEQMode", "Lcom/joygem/ai/cmd/up/BleResponse$EQMode;", "parseFeatureFlags", "Lcom/joygem/ai/cmd/up/FeatureFlags;", "flags", "parseHardwareVersion", "Lcom/joygem/ai/cmd/up/BleResponse$HardwareVersion;", "parseHexString", "length", "parseMacAddress", "Lcom/joygem/ai/cmd/up/BleResponse$MacAddress;", "parseNoiseControl", "Lcom/joygem/ai/cmd/up/BleResponse$NoiseControl;", "parsePairingStatus", "Lcom/joygem/ai/cmd/up/BleResponse$PairingStatus;", "parseProductModel", "Lcom/joygem/ai/cmd/up/BleResponse$ProductModel;", "parseRecordingMode", "Lcom/joygem/ai/cmd/up/BleResponse$RecordingMode;", "parseSoftwareVersion", "Lcom/joygem/ai/cmd/up/BleResponse$SoftwareVersion;", "parseString", "parseVadSwitch", "Lcom/joygem/ai/cmd/up/BleResponse$VadSwitch;", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UpStreamDataParser {
    private final BleResponse.ParseError errorResult(int command, String message) {
        return new BleResponse.ParseError(command, message);
    }

    private final BleResponse.BatteryStatus parseBatteryStatus(ByteBuffer buffer) {
        return new BleResponse.BatteryStatus(buffer.get() & 255, buffer.get() & 255, buffer.get() & 255);
    }

    private final BleResponse.ButtonConfig parseButtonConfig(ByteBuffer buffer) {
        ArrayList arrayList = new ArrayList(4);
        for (int i3 = 0; i3 < 4; i3++) {
            arrayList.add(Integer.valueOf(buffer.get() & 255));
        }
        ArrayList arrayList2 = new ArrayList(4);
        for (int i10 = 0; i10 < 4; i10++) {
            arrayList2.add(Integer.valueOf(buffer.get() & 255));
        }
        return new BleResponse.ButtonConfig(arrayList, arrayList2);
    }

    private final BleResponse.ClientId parseClientId(ByteBuffer buffer) {
        return new BleResponse.ClientId(parseString(buffer));
    }

    private final BleResponse.CustomEQ parseCustomEQ(ByteBuffer buffer) {
        ArrayList arrayList = new ArrayList(10);
        for (int i3 = 0; i3 < 10; i3++) {
            arrayList.add(Integer.valueOf(buffer.get()));
        }
        return new BleResponse.CustomEQ(arrayList);
    }

    private final BleResponse.DeviceDnDs parseDeviceDnDs(ByteBuffer buffer) {
        buffer.position(4);
        return new BleResponse.DeviceDnDs(parseHexString(buffer, 6), parseHexString(buffer, 43), parseString(buffer, 17), parseString(buffer, 12));
    }

    private final BleResponse.ChatDialogEvent parseDialogEvent(ByteBuffer buffer) {
        return new BleResponse.ChatDialogEvent(ChatEvent.INSTANCE.fromValue(buffer.get() & 255));
    }

    private final BleResponse.EQMode parseEQMode(ByteBuffer buffer) {
        return new BleResponse.EQMode(buffer.get() & 255);
    }

    private final FeatureFlags parseFeatureFlags(int flags) {
        boolean z10 = false;
        boolean z11 = true;
        boolean z12 = (flags & 1) != 0;
        if ((flags & 2) != 0) {
            z10 = true;
        }
        if ((flags & 4) == 0) {
            z11 = z10;
        }
        if ((flags & 8) != 0) {
            z10 = z11;
        }
        if ((flags & 16) == 0) {
            z11 = z10;
        }
        if ((flags & 32) != 0) {
            z10 = z11;
        }
        if ((flags & 64) == 0) {
            z11 = z10;
        }
        if ((flags & 128) != 0) {
            z10 = z11;
        }
        if ((flags & 256) == 0) {
            z11 = z10;
        }
        if ((flags & 512) != 0) {
            z10 = true;
        }
        return new FeatureFlags(z12, z10, z11, z10, z11, z10, z11, z10, z11, z10, (flags & 1024) != 0);
    }

    private final BleResponse.HardwareVersion parseHardwareVersion(ByteBuffer buffer) {
        return new BleResponse.HardwareVersion(parseString(buffer));
    }

    private final String parseHexString(ByteBuffer buffer, int length) {
        byte[] bArr = new byte[length];
        buffer.get(bArr);
        return p.D0(bArr, "", new Function1() { // from class: com.joygem.ai.cmd.up.UpStreamDataParser.parseHexString.2
            public final CharSequence invoke(byte b10) {
                return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).byteValue());
            }
        });
    }

    private final BleResponse.MacAddress parseMacAddress(ByteBuffer buffer) {
        return new BleResponse.MacAddress(parseHexString(buffer, 6), parseHexString(buffer, 6));
    }

    private final BleResponse.NoiseControl parseNoiseControl(ByteBuffer buffer) {
        return new BleResponse.NoiseControl(buffer.get() & 255);
    }

    private final BleResponse.PairingStatus parsePairingStatus(ByteBuffer buffer) {
        return new BleResponse.PairingStatus(buffer.get() & 255, (buffer.get() & 255) == 1);
    }

    private final BleResponse.ProductModel parseProductModel(ByteBuffer buffer) {
        if ((buffer.get() & 255) == 241) {
            return new BleResponse.ProductModel("F1", parseFeatureFlags(buffer.getInt()));
        }
        throw new IllegalArgumentException("无效型号前缀");
    }

    private final BleResponse.RecordingMode parseRecordingMode(ByteBuffer buffer) {
        return new BleResponse.RecordingMode(buffer.get() & 255);
    }

    private final BleResponse.SoftwareVersion parseSoftwareVersion(ByteBuffer buffer) {
        return new BleResponse.SoftwareVersion(parseString(buffer));
    }

    private final String parseString(ByteBuffer buffer, int length) {
        byte[] bArr = new byte[length];
        buffer.get(bArr);
        ArrayList arrayList = new ArrayList(length);
        for (int i3 = 0; i3 < length; i3++) {
            byte b10 = bArr[i3];
            arrayList.add(Character.valueOf((b10 < 32 || b10 > 126) ? '?' : (char) b10));
        }
        return s.I0(arrayList, "", null, null, null, 62);
    }

    private final BleResponse.VadSwitch parseVadSwitch(ByteBuffer buffer) {
        return new BleResponse.VadSwitch(buffer.get());
    }

    public final BleResponse parse(byte[] data) {
        h.g(data, "data");
        if (data.length < 4) {
            return errorResult(-1, "数据长度不足");
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(data).order(ByteOrder.BIG_ENDIAN);
        int i3 = byteBufferOrder.getShort() & 65535;
        if (data.length < (65535 & byteBufferOrder.getShort()) + 4) {
            return errorResult(i3, "数据长度不匹配");
        }
        try {
            switch (i3) {
                case 43648:
                    return parseMacAddress(byteBufferOrder);
                case 43649:
                    return parseClientId(byteBufferOrder);
                case 43650:
                    return parseProductModel(byteBufferOrder);
                case 43651:
                    return parseHardwareVersion(byteBufferOrder);
                case 43652:
                    return parseSoftwareVersion(byteBufferOrder);
                case 43653:
                    return parseBatteryStatus(byteBufferOrder);
                case 43654:
                    return parseEQMode(byteBufferOrder);
                case 43655:
                    return parseCustomEQ(byteBufferOrder);
                case 43656:
                    return parseNoiseControl(byteBufferOrder);
                case 43657:
                case 43662:
                case 43663:
                default:
                    return errorResult(i3, "未知指令");
                case 43658:
                    return parseButtonConfig(byteBufferOrder);
                case 43659:
                    return parsePairingStatus(byteBufferOrder);
                case 43660:
                    return parseRecordingMode(byteBufferOrder);
                case 43661:
                    return parseDeviceDnDs(byteBufferOrder);
                case 43664:
                    return parseVadSwitch(byteBufferOrder);
                case 43665:
                    return errorResult(91, "通知APP,耳机主从切换");
                case 43666:
                    return parseDialogEvent(byteBufferOrder);
            }
        } catch (Exception e10) {
            return errorResult(i3, "竟加命令解析: " + e10.getMessage());
        }
    }

    private final String parseString(ByteBuffer buffer) {
        String string = c.f35002d.decode(buffer.slice()).toString();
        h.f(string, "toString(...)");
        return string;
    }
}
