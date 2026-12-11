package p019b6;

import Nb.p;
import android.os.DeadObjectException;
import com.polidea.rxandroidble3.exceptions.BleException;
import com.ugreen.aiaudio.vendor.joygem.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements Comparable {
    public abstract void a(p pVar, s sVar);

    public abstract BleException b(DeadObjectException deadObjectException);

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((c) obj).getClass();
        return 0;
    }
}
