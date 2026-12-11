package io.mimi.hte;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lio/mimi/hte/ToneNoiseAdjustmentInteractionMode;", "", "Lio/mimi/hte/e;", "", TmpConstant.PROPERTY_VALUE, "<init>", "(Ljava/lang/String;II)V", "rawValue", "()I", "I", "getValue", "NONE", "TONE", "NOISE", "BOTH", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum ToneNoiseAdjustmentInteractionMode implements e {
    NONE(0),
    TONE(1),
    NOISE(2),
    BOTH(3);

    private final int value;

    ToneNoiseAdjustmentInteractionMode(int i3) {
        this.value = i3;
    }

    public final int getValue() {
        return this.value;
    }

    @Override // io.mimi.hte.e
    public int rawValue() {
        return this.value;
    }
}
