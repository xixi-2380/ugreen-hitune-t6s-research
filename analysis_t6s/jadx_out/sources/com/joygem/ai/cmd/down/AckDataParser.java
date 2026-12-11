package com.joygem.ai.cmd.down;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u001c\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¨\u0006\u001e"}, d2 = {"Lcom/joygem/ai/cmd/down/AckDataParser;", "", "()V", "errorResult", "Lcom/joygem/ai/cmd/down/AckResponse$ParseError;", "command", "", "message", "", "parse", "Lcom/joygem/ai/cmd/down/AckResponse;", "data", "", "parseAckAITranslationControl", "buffer", "Ljava/nio/ByteBuffer;", "parseAckAITranslationOpus", "parseAckCustomEQ", "Lcom/joygem/ai/cmd/down/AckResponse$AckCustomEQ;", "parseAckEQMode", "Lcom/joygem/ai/cmd/down/AckResponse$AckEQMode;", "parseAckFindHeadSet", "Lcom/joygem/ai/cmd/down/AckResponse$AckFindHeadSet;", "parseAckNoiseMode", "Lcom/joygem/ai/cmd/down/AckResponse$AckNoiseMode;", "parseAckVadSwitch", "Lcom/joygem/ai/cmd/down/AckResponse$AckVadSwitch;", "parseDeviceInfo", "parseHexString", "length", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AckDataParser {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DownstreamCommand.DeviceInfoType.values().length];
            try {
                iArr[DownstreamCommand.DeviceInfoType.MAC_ADDRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DownstreamCommand.DeviceInfoType.CLIENT_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DownstreamCommand.DeviceInfoType.PRODUCT_MODEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DownstreamCommand.DeviceInfoType.HARDWARE_REVISION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DownstreamCommand.DeviceInfoType.SOFTWARE_VERSION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DownstreamCommand.DeviceInfoType.DS_AND_DN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DownstreamCommand.DeviceInfoType.TWS_STATUS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final AckResponse.ParseError errorResult(int command, String message) {
        return new AckResponse.ParseError(command, message);
    }

    private final AckResponse parseAckAITranslationControl(ByteBuffer buffer) {
        return new AckResponse.AckAITranslationControl(buffer.get());
    }

    private final AckResponse parseAckAITranslationOpus(ByteBuffer buffer) {
        return new AckResponse.AckAITranslationOpus(buffer.get());
    }

    private final AckResponse.AckCustomEQ parseAckCustomEQ(ByteBuffer buffer) {
        return new AckResponse.AckCustomEQ(buffer.get());
    }

    private final AckResponse.AckEQMode parseAckEQMode(ByteBuffer buffer) {
        return new AckResponse.AckEQMode(buffer.get());
    }

    private final AckResponse.AckFindHeadSet parseAckFindHeadSet(ByteBuffer buffer) {
        return new AckResponse.AckFindHeadSet(buffer.get());
    }

    private final AckResponse.AckNoiseMode parseAckNoiseMode(ByteBuffer buffer) {
        return new AckResponse.AckNoiseMode(buffer.get());
    }

    private final AckResponse.AckVadSwitch parseAckVadSwitch(ByteBuffer buffer) {
        return new AckResponse.AckVadSwitch(buffer.get());
    }

    private final AckResponse parseDeviceInfo(ByteBuffer buffer) {
        switch (WhenMappings.$EnumSwitchMapping$0[DownstreamCommand.DeviceInfoType.INSTANCE.fromValue(buffer.get()).ordinal()]) {
            case 1:
                return new AckResponse.DeviceInfo(DownstreamCommand.DeviceInfoType.MAC_ADDRESS, parseHexString(buffer, 6));
            case 2:
                return new AckResponse.DeviceInfo(DownstreamCommand.DeviceInfoType.CLIENT_ID, parseHexString(buffer, buffer.remaining()));
            case 3:
                return new AckResponse.DeviceInfo(DownstreamCommand.DeviceInfoType.PRODUCT_MODEL, parseHexString(buffer, buffer.remaining()));
            case 4:
                return new AckResponse.DeviceInfo(DownstreamCommand.DeviceInfoType.HARDWARE_REVISION, parseHexString(buffer, buffer.remaining()));
            case 5:
                return new AckResponse.DeviceInfo(DownstreamCommand.DeviceInfoType.SOFTWARE_VERSION, parseHexString(buffer, buffer.remaining()));
            case 6:
                return new AckResponse.DeviceInfo(DownstreamCommand.DeviceInfoType.DS_AND_DN, parseHexString(buffer, buffer.remaining()));
            case 7:
                return new AckResponse.DeviceInfo(DownstreamCommand.DeviceInfoType.TWS_STATUS, String.valueOf((int) buffer.get()));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String parseHexString(ByteBuffer buffer, int length) {
        byte[] bArr = new byte[length];
        buffer.get(bArr);
        return p.D0(bArr, "", new Function1() { // from class: com.joygem.ai.cmd.down.AckDataParser.parseHexString.2
            public final CharSequence invoke(byte b10) {
                return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).byteValue());
            }
        });
    }

    public final AckResponse parse(byte[] data) {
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
                case 43521:
                    return parseDeviceInfo(byteBufferOrder);
                case 43523:
                    return parseAckEQMode(byteBufferOrder);
                case 43524:
                    return parseAckCustomEQ(byteBufferOrder);
                case 43525:
                    return parseAckNoiseMode(byteBufferOrder);
                case 43526:
                    return parseAckFindHeadSet(byteBufferOrder);
                case 43530:
                    return parseAckVadSwitch(byteBufferOrder);
                case 43552:
                    return parseAckAITranslationOpus(byteBufferOrder);
                case 43553:
                    return parseAckAITranslationControl(byteBufferOrder);
                default:
                    return errorResult(i3, "未知指令");
            }
        } catch (Exception e10) {
            return errorResult(i3, "竟加命令解析: " + e10.getMessage());
        }
    }
}
