package io.mimi.hte;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lio/mimi/hte/EarSideType;", "", TmpConstant.PROPERTY_VALUE, "", "(Ljava/lang/String;II)V", "getValue", "()I", "LEFT", "RIGHT", "BOTH", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum EarSideType {
    LEFT(0),
    RIGHT(1),
    BOTH(2);

    private final int value;

    EarSideType(int i3) {
        this.value = i3;
    }

    public final int getValue() {
        return this.value;
    }
}
