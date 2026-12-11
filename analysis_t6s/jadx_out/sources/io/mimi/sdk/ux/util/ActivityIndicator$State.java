package io.mimi.sdk.ux.util;

import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u001b\u0010\n\u001a\u00020\u00058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"io/mimi/sdk/ux/util/ActivityIndicator$State", "", "Lio/mimi/sdk/ux/util/ActivityIndicator$State;", "<init>", "(Ljava/lang/String;I)V", "", "isContinuous$delegate", "Lkotlin/Lazy;", "isContinuous$libux_release", "()Z", "isContinuous", "RUNNING", "SUCCESS", "FAILURE", "libux_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum ActivityIndicator$State {
    RUNNING,
    SUCCESS,
    FAILURE;


    /* JADX INFO: renamed from: isContinuous$delegate, reason: from kotlin metadata */
    private final Lazy isContinuous = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.ux.util.ActivityIndicator$State$isContinuous$2
        {
            super(0);
        }

        @Override // p051dc.a
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0 == ActivityIndicator$State.RUNNING);
        }
    });

    ActivityIndicator$State() {
    }

    public final boolean isContinuous$libux_release() {
        return ((Boolean) this.isContinuous.getValue()).booleanValue();
    }
}
