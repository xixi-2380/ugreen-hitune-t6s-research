package androidx.compose.material3;

import java.util.LinkedHashMap;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class G1 implements androidx.compose.foundation.interaction.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f9872b = new LinkedHashMap();
    public final F1 c;

    public G1(androidx.compose.foundation.interaction.m mVar, long j) {
        this.f9871a = j;
        this.c = new F1(((androidx.compose.foundation.interaction.n) mVar).f8573a, this);
    }

    @Override // androidx.compose.foundation.interaction.l
    public final InterfaceC2082i a() {
        return this.c;
    }
}
