package androidx.media3.decoder;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class DecoderInputBuffer$InsufficientCapacityException extends IllegalStateException {
    public final int currentCapacity;
    public final int requiredCapacity;

    public DecoderInputBuffer$InsufficientCapacityException(int i3, int i10) {
        super(d1.l(i3, i10, "Buffer too small (", " < ", ")"));
        this.currentCapacity = i3;
        this.requiredCapacity = i10;
    }
}
