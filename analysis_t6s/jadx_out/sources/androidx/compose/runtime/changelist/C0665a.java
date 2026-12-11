package androidx.compose.runtime.changelist;

/* JADX INFO: renamed from: androidx.compose.runtime.changelist.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0665a extends F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f10698a = new E();

    @Override // androidx.compose.runtime.changelist.F
    public final String a(String str) {
        StringBuilder sbW = androidx.compose.foundation.text.o.w("ChangeList instance containing ");
        E e10 = this.f10698a;
        sbW.append(e10.f10692b);
        sbW.append(" operations");
        if (sbW.length() > 0) {
            sbW.append(":\n");
            sbW.append(e10.a(str));
        }
        String string = sbW.toString();
        kotlin.jvm.internal.h.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
