package com.google.common.reflect;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class o extends r {
    public final /* synthetic */ int c;

    public /* synthetic */ o(int i3) {
        this.c = i3;
    }

    @Override // com.google.common.reflect.r
    public final Iterable c(Object obj) {
        switch (this.c) {
            case 0:
                return ((TypeToken) obj).getGenericInterfaces();
            default:
                return Arrays.asList(((Class) obj).getInterfaces());
        }
    }

    @Override // com.google.common.reflect.r
    public final Class d(Object obj) {
        switch (this.c) {
            case 0:
                return ((TypeToken) obj).getRawType();
            default:
                return (Class) obj;
        }
    }

    @Override // com.google.common.reflect.r
    public final Object e(Object obj) {
        switch (this.c) {
            case 0:
                return ((TypeToken) obj).getGenericSuperclass();
            default:
                return ((Class) obj).getSuperclass();
        }
    }
}
