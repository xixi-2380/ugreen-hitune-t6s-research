package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface Y extends InterfaceC0662b0, Q0 {
    @Override // androidx.compose.runtime.Q0
    default Object getValue() {
        return Float.valueOf(((E0) this).k());
    }

    @Override // androidx.compose.runtime.InterfaceC0662b0
    default void setValue(Object obj) {
        ((E0) this).l(((Number) obj).floatValue());
    }
}
