package com.joygem.ai.config;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/joygem/ai/config/CloseRecordingState;", "", TmpConstant.PROPERTY_VALUE, "", "(Ljava/lang/String;II)V", "getValue", "()I", "ACTIVELY_CLOSE_RECORDING", "PASSIVELY_CLOSE_RECORDING", "Companion", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum CloseRecordingState {
    ACTIVELY_CLOSE_RECORDING(0),
    PASSIVELY_CLOSE_RECORDING(1);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/joygem/ai/config/CloseRecordingState$Companion;", "", "()V", "fromValue", "Lcom/joygem/ai/config/CloseRecordingState;", TmpConstant.PROPERTY_VALUE, "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CloseRecordingState fromValue(int value) {
            Object next;
            Iterator<E> it = CloseRecordingState.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((CloseRecordingState) next).getValue() != value);
            CloseRecordingState closeRecordingState = (CloseRecordingState) next;
            if (closeRecordingState != null) {
                return closeRecordingState;
            }
            throw new IllegalArgumentException(B.b(value, "无效的枚举值: "));
        }

        private Companion() {
        }
    }

    CloseRecordingState(int i3) {
        this.value = i3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
