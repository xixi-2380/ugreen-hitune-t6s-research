package com.luck.picture.lib.basic;

import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import com.luck.picture.lib.R;
import com.luck.picture.lib.utils.ActivityCompatHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class FragmentInjectManager {
    public static void injectFragment(M m2, String str, H h10) {
        if (ActivityCompatHelper.checkFragmentNonExits(m2, str)) {
            AbstractC0924k0 supportFragmentManager = m2.getSupportFragmentManager();
            supportFragmentManager.getClass();
            C0903a c0903a = new C0903a(supportFragmentManager);
            c0903a.d(R.id.fragment_container, h10, str, 1);
            c0903a.c(str);
            c0903a.j(true, true);
        }
    }

    public static void injectSystemRoomFragment(AbstractC0924k0 abstractC0924k0, String str, H h10) {
        abstractC0924k0.getClass();
        C0903a c0903a = new C0903a(abstractC0924k0);
        c0903a.d(android.R.id.content, h10, str, 1);
        c0903a.c(str);
        c0903a.j(true, true);
    }
}
