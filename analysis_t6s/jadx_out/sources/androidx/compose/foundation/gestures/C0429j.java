package androidx.compose.foundation.gestures;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlinx.coroutines.InterfaceC2121j;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0429j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f8531a = new androidx.compose.runtime.collection.d(new C0432m[16]);

    public final void a(CancellationException cancellationException) {
        androidx.compose.runtime.collection.d dVar = this.f8531a;
        int i3 = dVar.c;
        InterfaceC2121j[] interfaceC2121jArr = new InterfaceC2121j[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            interfaceC2121jArr[i10] = ((C0432m) dVar.f10719a[i10]).f8536b;
        }
        for (int i11 = 0; i11 < i3; i11++) {
            interfaceC2121jArr[i11].h(cancellationException);
        }
        if (!dVar.j()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    public final void b() {
        androidx.compose.runtime.collection.d dVar = this.f8531a;
        int i3 = 0;
        int i10 = new p119ic.i(0, dVar.c - 1, 1).f31154b;
        if (i10 >= 0) {
            while (true) {
                ((C0432m) dVar.f10719a[i3]).f8536b.resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
                if (i3 == i10) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        dVar.f();
    }
}
