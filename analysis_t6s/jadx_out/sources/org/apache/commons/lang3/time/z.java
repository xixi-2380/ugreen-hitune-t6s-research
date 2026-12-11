package org.apache.commons.lang3.time;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f36501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36502b;

    public z(Object... objArr) {
        this.f36501a = objArr;
        this.f36502b = Arrays.hashCode(objArr) + 31;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z.class == obj.getClass()) {
            return Arrays.deepEquals(this.f36501a, ((z) obj).f36501a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f36502b;
    }
}
