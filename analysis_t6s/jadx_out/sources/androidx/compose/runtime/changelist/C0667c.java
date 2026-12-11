package androidx.compose.runtime.changelist;

/* JADX INFO: renamed from: androidx.compose.runtime.changelist.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0667c extends F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f10708a = new E();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f10709b = new E();

    @Override // androidx.compose.runtime.changelist.F
    public final String a(String str) {
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder("FixupList instance containing ");
        E e10 = this.f10708a;
        sb3.append(e10.f10692b);
        sb3.append(" operations");
        sb2.append(sb3.toString());
        if (sb2.length() > 0) {
            sb2.append(":\n" + e10.a(str));
        }
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
