package io.netty.channel;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class WriteBufferWaterMark {
    private static final int DEFAULT_HIGH_WATER_MARK = 65536;
    private final int high;
    private final int low;
    private static final int DEFAULT_LOW_WATER_MARK = 32768;
    public static final WriteBufferWaterMark DEFAULT = new WriteBufferWaterMark(DEFAULT_LOW_WATER_MARK, 65536, false);

    public WriteBufferWaterMark(int i3, int i10) {
        this(i3, i10, true);
    }

    public int high() {
        return this.high;
    }

    public int low() {
        return this.low;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(55);
        sb2.append("WriteBufferWaterMark(low: ");
        sb2.append(this.low);
        sb2.append(", high: ");
        return o.p(sb2, this.high, ")");
    }

    public WriteBufferWaterMark(int i3, int i10, boolean z10) {
        if (z10) {
            if (i3 < 0) {
                throw new IllegalArgumentException("write buffer's low water mark must be >= 0");
            }
            if (i10 < i3) {
                throw new IllegalArgumentException(d1.k(i3, i10, "write buffer's high water mark cannot be less than  low water mark (", "): "));
            }
        }
        this.low = i3;
        this.high = i10;
    }
}
