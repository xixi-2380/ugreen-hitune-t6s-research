package com.facebook.react.modules.debug;

import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u00022\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\t\u001a\u00020\u00012\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u00022\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\f\u001a\u00020\u000b2\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u00022\u0006\u0010\u0005\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "eventArray", AUserTrack.UTKEY_START_TIME, AUserTrack.UTKEY_END_TIME, "", "hasEventBetweenTimestamps", "(Ljava/util/ArrayList;JJ)Z", "getLastEventBetweenTimestamps", "(Ljava/util/ArrayList;JJ)J", "Lkotlin/m;", "cleanUp", "(Ljava/util/ArrayList;J)V", "ReactAndroid_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DidJSUpdateUiDuringFrameDetectorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void cleanUp(ArrayList<Long> arrayList, long j) {
        int size = arrayList.size();
        int i3 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            if (arrayList.get(i10).longValue() < j) {
                i3++;
            }
        }
        if (i3 > 0) {
            int i11 = size - i3;
            for (int i12 = 0; i12 < i11; i12++) {
                arrayList.set(i12, arrayList.get(i12 + i3));
            }
            s.A0(i3, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long getLastEventBetweenTimestamps(ArrayList<Long> arrayList, long j, long j2) {
        Iterator<Long> it = arrayList.iterator();
        h.f(it, "iterator(...)");
        long j3 = -1;
        while (it.hasNext()) {
            Long next = it.next();
            h.f(next, "next(...)");
            long jLongValue = next.longValue();
            if (j <= jLongValue && jLongValue < j2) {
                j3 = jLongValue;
            } else if (jLongValue >= j2) {
                break;
            }
        }
        return j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hasEventBetweenTimestamps(ArrayList<Long> arrayList, long j, long j2) {
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (j <= jLongValue && jLongValue < j2) {
                return true;
            }
        }
        return false;
    }
}
