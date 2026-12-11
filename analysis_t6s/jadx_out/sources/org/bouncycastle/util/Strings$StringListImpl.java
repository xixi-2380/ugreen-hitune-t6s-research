package org.bouncycastle.util;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
class Strings$StringListImpl extends ArrayList<String> implements Iterable {
    private Strings$StringListImpl() {
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ String get(int i3) {
        return (String) super.get(i3);
    }

    public String[] toStringArray() {
        int size = size();
        String[] strArr = new String[size];
        for (int i3 = 0; i3 != size; i3++) {
            strArr[i3] = get(i3);
        }
        return strArr;
    }

    public /* synthetic */ Strings$StringListImpl(g gVar) {
        this();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i3, String str) {
        super.add(i3, str);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public String set(int i3, String str) {
        return (String) super.set(i3, str);
    }

    public String[] toStringArray(int i3, int i10) {
        String[] strArr = new String[i10 - i3];
        for (int i11 = i3; i11 != size() && i11 != i10; i11++) {
            strArr[i11 - i3] = get(i11);
        }
        return strArr;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(String str) {
        return super.add(str);
    }
}
