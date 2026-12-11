package com.joygem.ai.cmd.up;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/joygem/ai/cmd/up/DeviceButtonEvent;", "", TmpConstant.PROPERTY_VALUE, "", "(Ljava/lang/String;II)V", "getValue", "()I", "AI_CHAT_CLOSED", "REQUEST_LIVE_RECORDING", "REQUEST_CALL_RECORDING", "REQUEST_PHONE_RECORDING", "AI_CHAT_STARTED", "PHONE_NOT_ON_CALL", "Companion", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum DeviceButtonEvent {
    AI_CHAT_CLOSED(0),
    REQUEST_LIVE_RECORDING(1),
    REQUEST_CALL_RECORDING(2),
    REQUEST_PHONE_RECORDING(3),
    AI_CHAT_STARTED(4),
    PHONE_NOT_ON_CALL(5);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/joygem/ai/cmd/up/DeviceButtonEvent$Companion;", "", "()V", "fromValue", "Lcom/joygem/ai/cmd/up/DeviceButtonEvent;", TmpConstant.PROPERTY_VALUE, "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:11:0x0018  */
        public final DeviceButtonEvent fromValue(int value) {
            for (DeviceButtonEvent deviceButtonEvent : DeviceButtonEvent.values()) {
                if (deviceButtonEvent.getValue() == value) {
                    if (deviceButtonEvent != null) {
                        return deviceButtonEvent;
                    }
                    throw new IllegalArgumentException(B.b(value, "无效的枚举值: "));
                }
            }
            deviceButtonEvent = null;
            if (deviceButtonEvent != null) {
                return deviceButtonEvent;
            }
            throw new IllegalArgumentException(B.b(value, "无效的枚举值: "));
        }

        private Companion() {
        }
    }

    DeviceButtonEvent(int i3) {
        this.value = i3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
