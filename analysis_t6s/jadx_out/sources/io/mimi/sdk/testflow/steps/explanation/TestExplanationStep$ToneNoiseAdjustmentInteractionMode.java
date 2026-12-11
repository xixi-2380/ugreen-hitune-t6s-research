package io.mimi.sdk.testflow.steps.explanation;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"io/mimi/sdk/testflow/steps/explanation/TestExplanationStep$ToneNoiseAdjustmentInteractionMode", "", "Lio/mimi/sdk/testflow/steps/explanation/TestExplanationStep$ToneNoiseAdjustmentInteractionMode;", "Lio/mimi/hte/e;", "", TmpConstant.PROPERTY_VALUE, "<init>", "(Ljava/lang/String;II)V", "rawValue", "()I", "I", "getValue", "NONE", "TONE", "NOISE", "BOTH", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
enum TestExplanationStep$ToneNoiseAdjustmentInteractionMode implements io.mimi.hte.e {
    NONE(0),
    TONE(1),
    NOISE(2),
    BOTH(3);

    private final int value;

    TestExplanationStep$ToneNoiseAdjustmentInteractionMode(int i3) {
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
