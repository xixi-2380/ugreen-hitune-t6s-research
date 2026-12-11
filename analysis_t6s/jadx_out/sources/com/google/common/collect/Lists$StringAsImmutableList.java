package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Lists$StringAsImmutableList extends ImmutableList<Character> {
    private final String string;

    public Lists$StringAsImmutableList(String str) {
        this.string = str;
    }

    @Override // com.google.common.collect.ImmutableList, java.util.List
    public int indexOf(Object obj) {
        if (obj instanceof Character) {
            return this.string.indexOf(((Character) obj).charValue());
        }
        return -1;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableList, java.util.List
    public int lastIndexOf(Object obj) {
        if (obj instanceof Character) {
            return this.string.lastIndexOf(((Character) obj).charValue());
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.string.length();
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // java.util.List
    public Character get(int i3) {
        com.google.common.base.y.k(i3, size());
        return Character.valueOf(this.string.charAt(i3));
    }

    @Override // com.google.common.collect.ImmutableList, java.util.List
    public ImmutableList<Character> subList(int i3, int i10) {
        com.google.common.base.y.n(i3, i10, size());
        String strSubstring = this.string.substring(i3, i10);
        strSubstring.getClass();
        return new Lists$StringAsImmutableList(strSubstring);
    }
}
