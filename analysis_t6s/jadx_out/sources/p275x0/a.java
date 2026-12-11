package p275x0;

import android.text.Editable;
import p268w0.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f38344a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f38345b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new s(cls, charSequence) : super.newEditable(charSequence);
    }
}
