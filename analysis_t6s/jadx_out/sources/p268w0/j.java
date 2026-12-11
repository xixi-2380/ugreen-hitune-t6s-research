package p268w0;

import M5.b;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0949g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements InterfaceC0949g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0960s f38018a;

    public j(EmojiCompatInitializer emojiCompatInitializer, AbstractC0960s abstractC0960s) {
        this.f38018a = abstractC0960s;
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void c(C c) {
        (Build.VERSION.SDK_INT >= 28 ? a.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new b(8), 500L);
        this.f38018a.c(this);
    }
}
