package io.netty.handler.codec.http2;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class HpackDynamicTable {
    private long capacity = -1;
    int head;
    HpackHeaderField[] hpackHeaderFields;
    private long size;
    int tail;

    public HpackDynamicTable(long j) {
        setCapacity(j);
    }

    public void add(HpackHeaderField hpackHeaderField) {
        long j;
        long size = hpackHeaderField.size();
        if (size > this.capacity) {
            clear();
            return;
        }
        while (true) {
            long j2 = this.capacity;
            j = this.size;
            if (j2 - j >= size) {
                break;
            } else {
                remove();
            }
        }
        HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
        int i3 = this.head;
        this.head = i3 + 1;
        hpackHeaderFieldArr[i3] = hpackHeaderField;
        this.size = j + ((long) hpackHeaderField.size());
        if (this.head == this.hpackHeaderFields.length) {
            this.head = 0;
        }
    }

    public long capacity() {
        return this.capacity;
    }

    public void clear() {
        while (true) {
            int i3 = this.tail;
            if (i3 == this.head) {
                this.head = 0;
                this.tail = 0;
                this.size = 0L;
                return;
            } else {
                HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
                int i10 = i3 + 1;
                this.tail = i10;
                hpackHeaderFieldArr[i3] = null;
                if (i10 == hpackHeaderFieldArr.length) {
                    this.tail = 0;
                }
            }
        }
    }

    public HpackHeaderField getEntry(int i3) {
        if (i3 <= 0 || i3 > length()) {
            throw new IndexOutOfBoundsException();
        }
        int i10 = this.head - i3;
        if (i10 >= 0) {
            return this.hpackHeaderFields[i10];
        }
        HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
        return hpackHeaderFieldArr[i10 + hpackHeaderFieldArr.length];
    }

    public int length() {
        int i3 = this.head;
        int i10 = this.tail;
        return i3 < i10 ? (this.hpackHeaderFields.length - i10) + i3 : i3 - i10;
    }

    public HpackHeaderField remove() {
        HpackHeaderField hpackHeaderField = this.hpackHeaderFields[this.tail];
        if (hpackHeaderField == null) {
            return null;
        }
        this.size -= (long) hpackHeaderField.size();
        HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
        int i3 = this.tail;
        int i10 = i3 + 1;
        this.tail = i10;
        hpackHeaderFieldArr[i3] = null;
        if (i10 == hpackHeaderFieldArr.length) {
            this.tail = 0;
        }
        return hpackHeaderField;
    }

    public void setCapacity(long j) {
        if (j < 0 || j > 4294967295L) {
            throw new IllegalArgumentException(o.i(j, "capacity is invalid: "));
        }
        if (this.capacity == j) {
            return;
        }
        this.capacity = j;
        if (j == 0) {
            clear();
        } else {
            while (this.size > j) {
                remove();
            }
        }
        int i3 = (int) (j / 32);
        if (j % 32 != 0) {
            i3++;
        }
        HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
        if (hpackHeaderFieldArr == null || hpackHeaderFieldArr.length != i3) {
            HpackHeaderField[] hpackHeaderFieldArr2 = new HpackHeaderField[i3];
            int length = length();
            int i10 = this.tail;
            for (int i11 = 0; i11 < length; i11++) {
                HpackHeaderField[] hpackHeaderFieldArr3 = this.hpackHeaderFields;
                int i12 = i10 + 1;
                hpackHeaderFieldArr2[i11] = hpackHeaderFieldArr3[i10];
                i10 = i12 == hpackHeaderFieldArr3.length ? 0 : i12;
            }
            this.tail = 0;
            this.head = length;
            this.hpackHeaderFields = hpackHeaderFieldArr2;
        }
    }

    public long size() {
        return this.size;
    }
}
