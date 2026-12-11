package org.apache.commons.lang3.mutable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class MutableInt extends Number implements Comparable<MutableInt> {
    private static final long serialVersionUID = 512176391864L;
    private int value;

    public MutableInt() {
    }

    public void add(int i3) {
        this.value += i3;
    }

    public int addAndGet(int i3) {
        int i10 = this.value + i3;
        this.value = i10;
        return i10;
    }

    public void decrement() {
        this.value--;
    }

    public int decrementAndGet() {
        int i3 = this.value - 1;
        this.value = i3;
        return i3;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableInt) && this.value == ((MutableInt) obj).intValue();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.value;
    }

    public int getAndAdd(int i3) {
        int i10 = this.value;
        this.value = i3 + i10;
        return i10;
    }

    public int getAndDecrement() {
        int i3 = this.value;
        this.value = i3 - 1;
        return i3;
    }

    public int getAndIncrement() {
        int i3 = this.value;
        this.value = i3 + 1;
        return i3;
    }

    public int hashCode() {
        return this.value;
    }

    public void increment() {
        this.value++;
    }

    public int incrementAndGet() {
        int i3 = this.value + 1;
        this.value = i3;
        return i3;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    public void subtract(int i3) {
        this.value -= i3;
    }

    public Integer toInteger() {
        return Integer.valueOf(intValue());
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public MutableInt(int i3) {
        this.value = i3;
    }

    public void add(Number number) {
        this.value = number.intValue() + this.value;
    }

    public int addAndGet(Number number) {
        int iIntValue = number.intValue() + this.value;
        this.value = iIntValue;
        return iIntValue;
    }

    @Override // java.lang.Comparable
    public int compareTo(MutableInt mutableInt) {
        int i3 = this.value;
        int i10 = mutableInt.value;
        if (i3 == i10) {
            return 0;
        }
        return i3 < i10 ? -1 : 1;
    }

    /* JADX INFO: renamed from: getValue, reason: merged with bridge method [inline-methods] */
    public Integer m927getValue() {
        return Integer.valueOf(this.value);
    }

    public void setValue(int i3) {
        this.value = i3;
    }

    public void subtract(Number number) {
        this.value -= number.intValue();
    }

    public int getAndAdd(Number number) {
        int i3 = this.value;
        this.value = number.intValue() + i3;
        return i3;
    }

    public void setValue(Number number) {
        this.value = number.intValue();
    }

    public MutableInt(Number number) {
        this.value = number.intValue();
    }

    public MutableInt(String str) {
        this.value = Integer.parseInt(str);
    }
}
