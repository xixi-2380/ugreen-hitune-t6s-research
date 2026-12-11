package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d4 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f4 f21825b;
    public InterfaceC1203d3 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TreeMultiset f21826d;

    public d4(TreeMultiset treeMultiset, int i3) {
        this.f21824a = i3;
        switch (i3) {
            case 1:
                this.f21826d = treeMultiset;
                this.f21825b = treeMultiset.lastNode();
                this.c = null;
                break;
            default:
                this.f21826d = treeMultiset;
                this.f21825b = treeMultiset.firstNode();
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f21824a) {
            case 0:
                if (this.f21825b == null) {
                    return false;
                }
                if (!this.f21826d.range.tooHigh(this.f21825b.f21840a)) {
                    return true;
                }
                this.f21825b = null;
                return false;
            default:
                if (this.f21825b == null) {
                    return false;
                }
                if (!this.f21826d.range.tooLow(this.f21825b.f21840a)) {
                    return true;
                }
                this.f21825b = null;
                return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f21824a) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                f4 f4Var = this.f21825b;
                Objects.requireNonNull(f4Var);
                TreeMultiset treeMultiset = this.f21826d;
                InterfaceC1203d3 interfaceC1203d3WrapEntry = treeMultiset.wrapEntry(f4Var);
                this.c = interfaceC1203d3WrapEntry;
                f4 f4Var2 = this.f21825b.f21847i;
                Objects.requireNonNull(f4Var2);
                if (f4Var2 == treeMultiset.header) {
                    this.f21825b = null;
                } else {
                    f4 f4Var3 = this.f21825b.f21847i;
                    Objects.requireNonNull(f4Var3);
                    this.f21825b = f4Var3;
                }
                return interfaceC1203d3WrapEntry;
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Objects.requireNonNull(this.f21825b);
                f4 f4Var4 = this.f21825b;
                TreeMultiset treeMultiset2 = this.f21826d;
                InterfaceC1203d3 interfaceC1203d3WrapEntry2 = treeMultiset2.wrapEntry(f4Var4);
                this.c = interfaceC1203d3WrapEntry2;
                f4 f4Var5 = this.f21825b.f21846h;
                Objects.requireNonNull(f4Var5);
                if (f4Var5 == treeMultiset2.header) {
                    this.f21825b = null;
                } else {
                    f4 f4Var6 = this.f21825b.f21846h;
                    Objects.requireNonNull(f4Var6);
                    this.f21825b = f4Var6;
                }
                return interfaceC1203d3WrapEntry2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f21824a) {
            case 0:
                com.google.common.base.y.q("no calls to next() since the last call to remove()", this.c != null);
                this.f21826d.setCount(this.c.getElement(), 0);
                this.c = null;
                break;
            default:
                com.google.common.base.y.q("no calls to next() since the last call to remove()", this.c != null);
                this.f21826d.setCount(this.c.getElement(), 0);
                this.c = null;
                break;
        }
    }
}
