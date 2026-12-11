package p268w0;

import M5.e;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import androidx.collection.g;
import androidx.emoji2.text.flatbuffer.b;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p192p2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static final Object j = new Object();
    public static volatile i k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f38010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f38011b;
    public volatile int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f38012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f38013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f38014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f38015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f38016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f38017i;

    public i(p pVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f38010a = reentrantReadWriteLock;
        this.c = 3;
        h hVar = (h) pVar.f3203b;
        this.f38014f = hVar;
        int i3 = pVar.f3202a;
        this.f38016h = i3;
        this.f38017i = (c) pVar.c;
        this.f38012d = new Handler(Looper.getMainLooper());
        this.f38011b = new g(0);
        this.f38015g = new c();
        e eVar = new e(this);
        this.f38013e = eVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i3 == 0) {
            try {
                this.c = 0;
            } catch (Throwable th) {
                this.f38010a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                hVar.a(new d(eVar));
            } catch (Throwable th2) {
                e(th2);
            }
        }
    }

    public static i a() {
        i iVar;
        synchronized (j) {
            try {
                iVar = k;
                if (!(iVar != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    public static boolean c() {
        return k != null;
    }

    public final int b() {
        this.f38010a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.f38010a.readLock().unlock();
        }
    }

    public final void d() {
        if (!(this.f38016h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f38010a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.f38010a.writeLock().unlock();
                return;
            }
            this.c = 0;
            this.f38010a.writeLock().unlock();
            e eVar = this.f38013e;
            i iVar = eVar.f38008a;
            try {
                iVar.f38014f.a(new d(eVar));
            } catch (Throwable th) {
                iVar.e(th);
            }
        } catch (Throwable th2) {
            this.f38010a.writeLock().unlock();
            throw th2;
        }
    }

    public final void e(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f38010a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.f38011b);
            this.f38011b.clear();
            this.f38010a.writeLock().unlock();
            this.f38012d.post(new e(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.f38010a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x009f A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:32:0x005a, B:35:0x005f, B:37:0x0063, B:39:0x0070, B:46:0x008f, B:48:0x0099, B:50:0x009c, B:52:0x009f, B:54:0x00af, B:55:0x00b2), top: B:89:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00af A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:32:0x005a, B:35:0x005f, B:37:0x0063, B:39:0x0070, B:46:0x008f, B:48:0x0099, B:50:0x009c, B:52:0x009f, B:54:0x00af, B:55:0x00b2), top: B:89:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x0100  */
    /* JADX WARN: Code duplicated, block: B:96:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    public final CharSequence f(int i3, int i10, CharSequence charSequence) throws Throwable {
        Throwable th;
        CharSequence charSequence2;
        int i11;
        int i12;
        u[] uVarArr;
        int spanStart;
        if (!(b() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        com.bumptech.glide.e.e(i3 <= i10, "start should be <= than end");
        w wVar = null;
        if (charSequence == null) {
            return null;
        }
        com.bumptech.glide.e.e(i3 <= charSequence.length(), "start should be < than charSequence length");
        com.bumptech.glide.e.e(i10 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i3 == i10) {
            return charSequence;
        }
        p082g1.c cVar = this.f38013e.f38009b;
        cVar.getClass();
        boolean z10 = charSequence instanceof s;
        if (z10) {
            ((s) charSequence).a();
        }
        if (z10) {
            wVar = new w((Spannable) charSequence);
            if (wVar != null) {
                for (u uVar : uVarArr) {
                    spanStart = wVar.f38045b.getSpanStart(uVar);
                    int spanEnd = wVar.f38045b.getSpanEnd(uVar);
                    if (spanStart != i10) {
                        wVar.removeSpan(uVar);
                    }
                    i3 = Math.min(spanStart, i3);
                    i10 = Math.max(spanEnd, i10);
                }
            }
            i11 = i3;
            i12 = i10;
            if (i11 != i12) {
                charSequence2 = charSequence;
                if (!z10) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z10) {
                    return charSequence2;
                }
            }
            ((s) charSequence2).b();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    wVar = new w((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z10) {
                        throw th;
                    }
                    ((s) charSequence2).b();
                    throw th;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i3 - 1, i10 + 1, u.class) <= i10) {
                wVar = new w();
                wVar.f38044a = false;
                wVar.f38045b = new SpannableString(charSequence);
            }
            if (wVar != null && (uVarArr = (u[]) wVar.f38045b.getSpans(i3, i10, u.class)) != null && uVarArr.length > 0) {
                while (i < r5) {
                    spanStart = wVar.f38045b.getSpanStart(uVar);
                    int spanEnd2 = wVar.f38045b.getSpanEnd(uVar);
                    if (spanStart != i10) {
                        wVar.removeSpan(uVar);
                    }
                    i3 = Math.min(spanStart, i3);
                    i10 = Math.max(spanEnd2, i10);
                }
            }
            i11 = i3;
            i12 = i10;
            if (i11 != i12 || i11 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z10) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                try {
                    w wVar2 = (w) cVar.i(charSequence2, i11, i12, Integer.MAX_VALUE, false, new z(22, wVar, (c) cVar.f30464a));
                    if (wVar2 != null) {
                        Spannable spannable = wVar2.f38045b;
                        if (z10) {
                            ((s) charSequence2).b();
                        }
                        return spannable;
                    }
                    if (!z10) {
                        return charSequence2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    if (!z10) {
                        throw th;
                    }
                    ((s) charSequence2).b();
                    throw th;
                }
            }
            ((s) charSequence2).b();
            return charSequence2;
        } catch (Throwable th4) {
            th = th4;
            charSequence2 = charSequence;
        }
        if (!z10) {
            throw th;
        }
        ((s) charSequence2).b();
        throw th;
    }

    public final void g(g gVar) {
        com.bumptech.glide.e.g(gVar, "initCallback cannot be null");
        this.f38010a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.f38012d.post(new e(Arrays.asList(gVar), this.c, (Throwable) null));
            } else {
                this.f38011b.add(gVar);
            }
        } finally {
            this.f38010a.writeLock().unlock();
        }
    }

    public final void h(EditorInfo editorInfo) {
        if (b() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        e eVar = this.f38013e;
        eVar.getClass();
        Bundle bundle = editorInfo.extras;
        b bVar = (b) eVar.c.f34681a;
        int iA = bVar.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) bVar.f12731d).getInt(iA + bVar.f12729a) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
