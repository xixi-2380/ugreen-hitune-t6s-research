package io.mimi.hte;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lio/mimi/hte/TestStatusType;", "", "", TmpConstant.PROPERTY_VALUE, "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "io/mimi/hte/f", "UNKNOWN", "READY", "RUNNING", "STOPPED", "FINISHED", "FAILED", "INACTIVE_SOFT", "INACTIVE_HARD", "TOO_FAST", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum TestStatusType {
    UNKNOWN(0),
    READY(1),
    RUNNING(2),
    STOPPED(3),
    FINISHED(4),
    FAILED(5),
    INACTIVE_SOFT(6),
    INACTIVE_HARD(7),
    TOO_FAST(8);

    public static final f Companion = new f();
    private final int value;

    TestStatusType(int i3) {
        this.value = i3;
    }

    public final int getValue() {
        return this.value;
    }
}
