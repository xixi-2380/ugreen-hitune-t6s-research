package coil.util;

import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0949g;
import kotlin.Result;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements InterfaceC0949g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2122k f14458a;

    public e(C2122k c2122k) {
        this.f14458a = c2122k;
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onStart(C c) {
        this.f14458a.resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
    }
}
