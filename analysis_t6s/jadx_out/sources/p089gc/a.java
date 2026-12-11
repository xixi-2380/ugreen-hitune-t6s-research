package p089gc;

import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements c {
    private Object value;

    public a(Object obj) {
        this.value = obj;
    }

    public boolean beforeChange(y property, Object obj, Object obj2) {
        h.g(property, "property");
        return true;
    }

    @Override // p089gc.b
    public Object getValue(Object obj, y property) {
        h.g(property, "property");
        return this.value;
    }

    @Override // p089gc.c
    public void setValue(Object obj, y property, Object obj2) {
        h.g(property, "property");
        Object obj3 = this.value;
        if (beforeChange(property, obj3, obj2)) {
            this.value = obj2;
            afterChange(property, obj3, obj2);
        }
    }

    public String toString() {
        return o.r(new StringBuilder("ObservableProperty(value="), this.value, ')');
    }

    public void afterChange(y yVar, Object obj, Object obj2) {
    }
}
