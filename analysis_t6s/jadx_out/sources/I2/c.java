package I2;

import com.facebook.drawee.components.DraweeEventTracker$Event;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f2617b = new c();
    public static final boolean c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayBlockingQueue f2618a = new ArrayBlockingQueue(20);

    public final void a(DraweeEventTracker$Event draweeEventTracker$Event) {
        if (!c) {
            return;
        }
        int i3 = 5;
        while (true) {
            ArrayBlockingQueue arrayBlockingQueue = this.f2618a;
            if (arrayBlockingQueue.offer(draweeEventTracker$Event) || i3 <= 0) {
                return;
            }
            arrayBlockingQueue.poll();
            i3--;
        }
    }

    public final String toString() {
        return this.f2618a.toString();
    }
}
