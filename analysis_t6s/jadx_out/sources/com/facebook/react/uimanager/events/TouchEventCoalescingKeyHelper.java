package com.facebook.react.uimanager.events;

import android.util.SparseIntArray;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/facebook/react/uimanager/events/TouchEventCoalescingKeyHelper;", "", "<init>", "()V", "", "downTime", "Lkotlin/m;", "addCoalescingKey", "(J)V", "incrementCoalescingKey", "", "getCoalescingKey", "(J)S", "removeCoalescingKey", "", "hasCoalescingKey", "(J)Z", "Landroid/util/SparseIntArray;", "downTimeToCoalescingKey", "Landroid/util/SparseIntArray;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TouchEventCoalescingKeyHelper {
    private final SparseIntArray downTimeToCoalescingKey = new SparseIntArray();

    public final void addCoalescingKey(long downTime) {
        this.downTimeToCoalescingKey.put((int) downTime, 0);
    }

    public final short getCoalescingKey(long downTime) {
        int i3 = this.downTimeToCoalescingKey.get((int) downTime, -1);
        if (i3 != -1) {
            return (short) (i3 & 65535);
        }
        throw new RuntimeException("Tried to get non-existent cookie");
    }

    public final boolean hasCoalescingKey(long downTime) {
        return this.downTimeToCoalescingKey.get((int) downTime, -1) != -1;
    }

    public final void incrementCoalescingKey(long downTime) {
        int i3 = (int) downTime;
        int i10 = this.downTimeToCoalescingKey.get(i3, -1);
        if (i10 == -1) {
            throw new RuntimeException("Tried to increment non-existent cookie");
        }
        this.downTimeToCoalescingKey.put(i3, i10 + 1);
    }

    public final void removeCoalescingKey(long downTime) {
        this.downTimeToCoalescingKey.delete((int) downTime);
    }
}
