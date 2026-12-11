package androidx.media3.common;

import androidx.appcompat.widget.d1;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PriorityTaskManager$PriorityTooLowException extends IOException {
    public PriorityTaskManager$PriorityTooLowException(int i3, int i10) {
        super(d1.l(i3, i10, "Priority too low [priority=", ", highest=", "]"));
    }
}
