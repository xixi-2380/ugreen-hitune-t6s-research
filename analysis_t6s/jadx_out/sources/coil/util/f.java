package coil.util;

import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.B;
import androidx.p011lifecycle.Lifecycle$State;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.C2122k;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, androidx.lifecycle.B, coil.util.e] */
    public static final Object a(AbstractC0960s abstractC0960s, ContinuationImpl continuationImpl) throws Throwable {
        Lifecycles$awaitStarted$1 lifecycles$awaitStarted$1;
        AbstractC0960s abstractC0960s2;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        AbstractC0960s abstractC0960s3;
        B b10;
        B b11;
        if (continuationImpl instanceof Lifecycles$awaitStarted$1) {
            lifecycles$awaitStarted$1 = (Lifecycles$awaitStarted$1) continuationImpl;
            int i3 = lifecycles$awaitStarted$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                lifecycles$awaitStarted$1.label = i3 - Integer.MIN_VALUE;
            } else {
                lifecycles$awaitStarted$1 = new Lifecycles$awaitStarted$1(continuationImpl);
            }
        } else {
            lifecycles$awaitStarted$1 = new Lifecycles$awaitStarted$1(continuationImpl);
        }
        Object obj = lifecycles$awaitStarted$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = lifecycles$awaitStarted$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i10 == 0) {
            kotlin.f.b(obj);
            if (!abstractC0960s.b().isAtLeast(Lifecycle$State.STARTED)) {
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                try {
                    lifecycles$awaitStarted$1.L$0 = abstractC0960s;
                    lifecycles$awaitStarted$1.L$1 = ref$ObjectRef2;
                    lifecycles$awaitStarted$1.label = 1;
                    C2122k c2122k = new C2122k(1, J.c.J(lifecycles$awaitStarted$1));
                    c2122k.r();
                    ?? eVar = new e(c2122k);
                    ref$ObjectRef2.element = eVar;
                    abstractC0960s.a(eVar);
                    if (c2122k.q() == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    abstractC0960s3 = abstractC0960s;
                    ref$ObjectRef = ref$ObjectRef2;
                    b11 = (B) ref$ObjectRef.element;
                    if (b11 != null) {
                        abstractC0960s3.c(b11);
                    }
                } catch (Throwable th2) {
                    abstractC0960s2 = abstractC0960s;
                    ref$ObjectRef = ref$ObjectRef2;
                    th = th2;
                    b10 = (B) ref$ObjectRef.element;
                    if (b10 != null) {
                        abstractC0960s2.c(b10);
                    }
                    throw th;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) lifecycles$awaitStarted$1.L$1;
            abstractC0960s2 = (AbstractC0960s) lifecycles$awaitStarted$1.L$0;
            try {
                kotlin.f.b(obj);
                abstractC0960s3 = abstractC0960s2;
                b11 = (B) ref$ObjectRef.element;
                if (b11 != null) {
                    abstractC0960s3.c(b11);
                }
            } catch (Throwable th3) {
                th = th3;
                b10 = (B) ref$ObjectRef.element;
                if (b10 != null) {
                    abstractC0960s2.c(b10);
                }
                throw th;
            }
        }
        return mVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        if (coil.decode.w.a(r9, r1, kotlin.jvm.internal.h.b(r7, r2) ? r0.getWidth() : coil.util.k.e(r7.f14449a, r8), kotlin.jvm.internal.h.b(r7, r2) ? r0.getHeight() : coil.util.k.e(r7.f14450b, r8), r8) == 1.0d) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap b(android.graphics.drawable.Drawable r5, android.graphics.Bitmap.Config r6, coil.p039size.f r7, coil.p039size.Scale r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.util.f.b(android.graphics.drawable.Drawable, android.graphics.Bitmap$Config, coil.size.f, coil.size.Scale, boolean):android.graphics.Bitmap");
    }

    public static final void c(FileSystem fileSystem, Path path) throws IOException {
        try {
            IOException iOException = null;
            for (Path path2 : fileSystem.list(path)) {
                try {
                    if (fileSystem.metadata(path2).getIsDirectory()) {
                        c(fileSystem, path2);
                    }
                    fileSystem.delete(path2);
                } catch (IOException e10) {
                    if (iOException == null) {
                        iOException = e10;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final List d(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? Collections.unmodifiableList(new ArrayList(list)) : Collections.singletonList(s.C0(list));
        }
        return EmptyList.INSTANCE;
    }

    public static final Map e(Map map) {
        int size = map.size();
        if (size == 0) {
            return E.J();
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) s.B0(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }
}
