package com.ugreen.common.dbmigr;

import F9.M;
import F9.X;
import F9.Y;
import F9.c0;
import F9.j0;
import F9.k0;
import F9.m0;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.ui.platform.c1;
import com.ugreen.aiaudio.contract.InterfaceC1475w;
import com.ugreen.db.room.base.dao.datamanager.C1520s;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.user.PersonalCenterActivity;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.G;
import kotlin.jvm.functions.Function1;
import kotlin.text.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27569a;

    public /* synthetic */ e(int i3) {
        this.f27569a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object it) {
        int i3 = 1;
        switch (this.f27569a) {
            case 0:
                kotlin.jvm.internal.h.g(it, "it");
                return it.toString();
            case 1:
                Byte b10 = (Byte) it;
                b10.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b10}, 1));
            case 2:
                kotlin.jvm.internal.h.g((String) it, "it");
                return new AtomicLong(0L);
            case 3:
                com.ugreen.device.manager.i it2 = (com.ugreen.device.manager.i) it;
                kotlin.jvm.internal.h.g(it2, "it");
                return Boolean.valueOf(it2.equals(com.ugreen.device.manager.f.f28184a) || (it2 instanceof com.ugreen.device.manager.h));
            case 4:
                kotlin.jvm.internal.h.g((k0) it, "it");
                return kotlin.m.f33901a;
            case 5:
                kotlin.jvm.internal.h.g((j0) it, "it");
                return kotlin.m.f33901a;
            case 6:
                kotlin.jvm.internal.h.g((M) it, "it");
                return kotlin.m.f33901a;
            case 7:
                kotlin.jvm.internal.h.g((m0) it, "it");
                return kotlin.m.f33901a;
            case 8:
                Y binding = (Y) it;
                kotlin.jvm.internal.h.g(binding, "binding");
                return kotlin.m.f33901a;
            case 9:
                X binding2 = (X) it;
                kotlin.jvm.internal.h.g(binding2, "binding");
                return kotlin.m.f33901a;
            case 10:
                c0 binding3 = (c0) it;
                kotlin.jvm.internal.h.g(binding3, "binding");
                AppCompatImageView appCompatImageView = binding3.c;
                if (appCompatImageView.isAttachedToWindow()) {
                    appCompatImageView.addOnAttachStateChangeListener(new c1(binding3, i3, appCompatImageView));
                } else {
                    com.ugreen.common.utils.g.l(appCompatImageView);
                }
                return kotlin.m.f33901a;
            case 11:
                C1520s it3 = (C1520s) it;
                kotlin.jvm.internal.h.g(it3, "it");
                return Long.valueOf(it3.f27970b);
            case 12:
                return Boolean.valueOf(((Long) it).longValue() > 0);
            case 13:
                Byte b11 = (Byte) it;
                b11.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b11}, 1));
            case 14:
                ((Integer) it).getClass();
                return kotlin.m.f33901a;
            case 15:
                int i10 = PersonalCenterActivity.f28925m;
                kotlin.jvm.internal.h.g((String) it, "it");
                return Integer.valueOf(R.string.str_language_russian);
            case 16:
                int i11 = PersonalCenterActivity.f28925m;
                kotlin.jvm.internal.h.g((String) it, "it");
                return Integer.valueOf(R.string.str_language_japanese);
            case 17:
                int i12 = PersonalCenterActivity.f28925m;
                kotlin.jvm.internal.h.g((String) it, "it");
                return Integer.valueOf(R.string.str_language_spanish);
            case 18:
                int i13 = PersonalCenterActivity.f28925m;
                kotlin.jvm.internal.h.g((String) it, "it");
                return Integer.valueOf(R.string.str_language_turkey);
            case 19:
                int i14 = PersonalCenterActivity.f28925m;
                kotlin.jvm.internal.h.g((String) it, "it");
                return Integer.valueOf(R.string.str_language_thai);
            case 20:
                int i15 = PersonalCenterActivity.f28925m;
                kotlin.jvm.internal.h.g((String) it, "it");
                return Integer.valueOf(R.string.str_language_viet_nam);
            case 21:
                int i16 = PersonalCenterActivity.f28925m;
                kotlin.jvm.internal.h.g((String) it, "it");
                return Integer.valueOf(R.string.str_language_indonesian);
            case 22:
                int i17 = PersonalCenterActivity.f28925m;
                kotlin.jvm.internal.h.g((String) it, "it");
                return Integer.valueOf(R.string.str_language_cn);
            case 23:
                int i18 = PersonalCenterActivity.f28925m;
                kotlin.jvm.internal.h.g((String) it, "it");
                return Integer.valueOf(R.string.str_language_en);
            case 24:
                String newToken = (String) it;
                kotlin.jvm.internal.h.g(newToken, "newToken");
                ConcurrentHashMap concurrentHashMap = com.ugreen.net.a.f29380d;
                if (concurrentHashMap != null) {
                    concurrentHashMap.put("Authorization", newToken);
                }
                return kotlin.m.f33901a;
            case 25:
                kotlin.jvm.internal.h.g((InterfaceC1475w) it, "it");
                return kotlin.m.f33901a;
            case 26:
                kotlin.text.m match = (kotlin.text.m) it;
                kotlin.jvm.internal.h.g(match, "match");
                return ((G) ((n) match).a()).get(1) + "██";
            case 27:
                kotlin.text.m match2 = (kotlin.text.m) it;
                kotlin.jvm.internal.h.g(match2, "match");
                return ((G) ((n) match2).a()).get(1) + "██";
            case 28:
                kotlin.text.m match3 = (kotlin.text.m) it;
                kotlin.jvm.internal.h.g(match3, "match");
                return ((G) ((n) match3).a()).get(1) + "██";
            default:
                kotlin.text.m match4 = (kotlin.text.m) it;
                kotlin.jvm.internal.h.g(match4, "match");
                return ((G) ((n) match4).a()).get(1) + "██";
        }
    }
}
