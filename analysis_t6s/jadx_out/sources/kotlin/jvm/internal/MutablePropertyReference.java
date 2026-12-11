package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC1948h;
import kotlin.reflect.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MutablePropertyReference extends PropertyReference implements kotlin.reflect.o {
    public MutablePropertyReference() {
    }

    @Override // kotlin.jvm.internal.PropertyReference, kotlin.reflect.y
    public abstract /* synthetic */ r getGetter();

    @Override // kotlin.reflect.o
    public abstract /* synthetic */ InterfaceC1948h getSetter();

    public MutablePropertyReference(Object obj) {
        super(obj);
    }

    public MutablePropertyReference(Object obj, Class cls, String str, String str2, int i3) {
        super(obj, cls, str, str2, i3);
    }
}
