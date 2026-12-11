package com.google.common.collect;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.common.collect.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1290v1 extends Y0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f21973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21974e;

    @Override // com.google.common.collect.Z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C1290v1 a(Object obj) {
        obj.getClass();
        if (this.f21973d != null) {
            int iChooseTableSize = ImmutableSet.chooseTableSize(this.f21783b);
            Object[] objArr = this.f21973d;
            if (iChooseTableSize <= objArr.length) {
                int length = objArr.length - 1;
                int iHashCode = obj.hashCode();
                int iD0 = AbstractC1187a2.d0(iHashCode);
                while (true) {
                    int i3 = iD0 & length;
                    Object[] objArr2 = this.f21973d;
                    Object obj2 = objArr2[i3];
                    if (obj2 == null) {
                        objArr2[i3] = obj;
                        this.f21974e += iHashCode;
                        d(obj);
                        return this;
                    }
                    if (obj2.equals(obj)) {
                        return this;
                    }
                    iD0 = i3 + 1;
                }
            }
        }
        this.f21973d = null;
        d(obj);
        return this;
    }

    @Override // com.google.common.collect.Z0
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public ImmutableSet b() {
        ImmutableSet immutableSetConstruct;
        int i3 = this.f21783b;
        if (i3 == 0) {
            return ImmutableSet.of();
        }
        if (i3 == 1) {
            Object obj = this.f21782a[0];
            Objects.requireNonNull(obj);
            return ImmutableSet.of(obj);
        }
        if (this.f21973d == null || ImmutableSet.chooseTableSize(i3) != this.f21973d.length) {
            immutableSetConstruct = ImmutableSet.construct(this.f21783b, this.f21782a);
            this.f21783b = immutableSetConstruct.size();
        } else {
            Object[] objArrCopyOf = ImmutableSet.shouldTrim(this.f21783b, this.f21782a.length) ? Arrays.copyOf(this.f21782a, this.f21783b) : this.f21782a;
            int i10 = this.f21974e;
            Object[] objArr = this.f21973d;
            immutableSetConstruct = new RegularImmutableSet(objArrCopyOf, i10, objArr, objArr.length - 1, this.f21783b);
        }
        this.c = true;
        this.f21973d = null;
        return immutableSetConstruct;
    }

    public C1290v1 i(C1290v1 c1290v1) {
        if (this.f21973d == null) {
            e(c1290v1.f21782a, c1290v1.f21783b);
            return this;
        }
        for (int i3 = 0; i3 < c1290v1.f21783b; i3++) {
            Object obj = c1290v1.f21782a[i3];
            Objects.requireNonNull(obj);
            a(obj);
        }
        return this;
    }
}
