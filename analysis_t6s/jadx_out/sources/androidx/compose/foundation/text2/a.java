package androidx.compose.foundation.text2;

import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements androidx.compose.foundation.text2.input.d, kotlin.jvm.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.text2.input.d f9532a;

    public a(androidx.compose.foundation.text2.input.d dVar) {
        this.f9532a = dVar;
    }

    public final boolean a(int i3) {
        return ((a) this.f9532a).a(i3);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof androidx.compose.foundation.text2.input.d) && (obj instanceof kotlin.jvm.internal.e)) {
            return getFunctionDelegate().equals(((kotlin.jvm.internal.e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.e
    public final kotlin.a getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.f9532a, androidx.compose.foundation.text2.input.d.class, "onImeAction", "onImeAction-KlQnJC8(I)Z", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
