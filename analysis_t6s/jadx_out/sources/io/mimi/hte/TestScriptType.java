package io.mimi.hte;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lio/mimi/hte/TestScriptType;", "", TmpConstant.PROPERTY_VALUE, "", "(Ljava/lang/String;II)V", "getValue", "()I", "MT", "MT_PRACTICE", "VOLUME_ADJUST", "PTT", "PTT_PRACTICE", "PTT_6_OCT", "TONE_NOISE_ADJUST", "XF_MT", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum TestScriptType {
    MT(0),
    MT_PRACTICE(1),
    VOLUME_ADJUST(2),
    PTT(3),
    PTT_PRACTICE(4),
    PTT_6_OCT(7),
    TONE_NOISE_ADJUST(5),
    XF_MT(6);

    private final int value;

    TestScriptType(int i3) {
        this.value = i3;
    }

    public final int getValue() {
        return this.value;
    }
}
