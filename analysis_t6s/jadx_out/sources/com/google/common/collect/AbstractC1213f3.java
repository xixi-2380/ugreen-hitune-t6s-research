package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1213f3 implements InterfaceC1203d3 {
    public boolean equals(Object obj) {
        if (obj instanceof InterfaceC1203d3) {
            InterfaceC1203d3 interfaceC1203d3 = (InterfaceC1203d3) obj;
            if (getCount() == interfaceC1203d3.getCount() && com.google.common.base.y.u(getElement(), interfaceC1203d3.getElement())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Object element = getElement();
        return (element == null ? 0 : element.hashCode()) ^ getCount();
    }

    @Override // com.google.common.collect.InterfaceC1203d3
    public String toString() {
        String strValueOf = String.valueOf(getElement());
        int count = getCount();
        return count == 1 ? strValueOf : D0.c.j(count, strValueOf, " x ");
    }
}
