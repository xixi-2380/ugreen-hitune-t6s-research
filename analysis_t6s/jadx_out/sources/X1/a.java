package X1;

import B4.C0165e;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements N1.h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p192p2.d f5593f = new p192p2.d(6);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0165e f5594g = new C0165e(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5596b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f5598e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p192p2.d f5597d = f5593f;
    public final C0165e c = f5594g;

    public a(Context context, ArrayList arrayList, com.bumptech.glide.load.engine.bitmap_recycle.a aVar, com.bumptech.glide.load.engine.bitmap_recycle.f fVar) {
        this.f5595a = context.getApplicationContext();
        this.f5596b = arrayList;
        this.f5598e = new b(0, aVar, fVar);
    }

    public static int d(M1.b bVar, int i3, int i10) {
        int iMin = Math.min(bVar.f3292g / i10, bVar.f3291f / i3);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            StringBuilder sbL = androidx.media3.common.d.l(iMax, i3, "Downsampling GIF, sampleSize: ", ", target dimens: [", "x");
            sbL.append(i10);
            sbL.append("], actual dimens: [");
            sbL.append(bVar.f3291f);
            sbL.append("x");
            sbL.append(bVar.f3292g);
            sbL.append("]");
            Log.v("BufferGifDecoder", sbL.toString());
        }
        return iMax;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:25:0x005b
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // N1.h
    public final com.bumptech.glide.load.engine.A a(java.lang.Object r8, int r9, int r10, N1.g r11) {
        /*
            r7 = this;
            r2 = r8
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            B4.e r8 = r7.c
            monitor-enter(r8)
            java.lang.Object r0 = r8.f234b     // Catch: java.lang.Throwable -> L56
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch: java.lang.Throwable -> L56
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L56
            M1.c r0 = (M1.c) r0     // Catch: java.lang.Throwable -> L56
            if (r0 != 0) goto L17
            M1.c r0 = new M1.c     // Catch: java.lang.Throwable -> L19
            r0.<init>()     // Catch: java.lang.Throwable -> L19
        L17:
            r5 = r0
            goto L1d
        L19:
            r0 = move-exception
            r9 = r0
            r1 = r7
            goto L59
        L1d:
            r0 = 0
            r5.f3296b = r0     // Catch: java.lang.Throwable -> L56
            byte[] r0 = r5.f3295a     // Catch: java.lang.Throwable -> L56
            r1 = 0
            java.util.Arrays.fill(r0, r1)     // Catch: java.lang.Throwable -> L56
            M1.b r0 = new M1.b     // Catch: java.lang.Throwable -> L56
            r0.<init>()     // Catch: java.lang.Throwable -> L56
            r5.c = r0     // Catch: java.lang.Throwable -> L56
            r5.f3297d = r1     // Catch: java.lang.Throwable -> L56
            java.nio.ByteBuffer r0 = r2.asReadOnlyBuffer()     // Catch: java.lang.Throwable -> L56
            r5.f3296b = r0     // Catch: java.lang.Throwable -> L56
            r0.position(r1)     // Catch: java.lang.Throwable -> L56
            java.nio.ByteBuffer r0 = r5.f3296b     // Catch: java.lang.Throwable -> L56
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.lang.Throwable -> L56
            r0.order(r1)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r8)
            r1 = r7
            r3 = r9
            r4 = r10
            r6 = r11
            V1.d r8 = r1.c(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4e
            B4.e r9 = r1.c
            r9.O(r5)
            return r8
        L4e:
            r0 = move-exception
            r8 = r0
            B4.e r9 = r1.c
            r9.O(r5)
            throw r8
        L56:
            r0 = move-exception
            r1 = r7
        L58:
            r9 = r0
        L59:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L5b
            throw r9
        L5b:
            r0 = move-exception
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: X1.a.a(java.lang.Object, int, int, N1.g):com.bumptech.glide.load.engine.A");
    }

    @Override // N1.h
    public final boolean b(Object obj, N1.g gVar) {
        return !((Boolean) gVar.c(i.f5632b)).booleanValue() && G2.a.y(this.f5596b, (ByteBuffer) obj) == ImageHeaderParser$ImageType.GIF;
    }

    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:568)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:594)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    public final V1.d c(ByteBuffer byteBuffer, int i3, int i10, M1.c cVar, N1.g gVar) {
        StringBuilder sb2;
        int i11 = p071f2.h.f30298b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            M1.b bVarB = cVar.b();
            V1.d dVar = null;
            if (bVarB.c > 0 && bVarB.f3288b == 0) {
                Bitmap.Config config = gVar.c(i.f5631a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iD = d(bVarB, i3, i10);
                p192p2.d dVar2 = this.f5597d;
                b bVar = this.f5598e;
                dVar2.getClass();
                M1.d dVar3 = new M1.d(bVar, bVarB, byteBuffer, iD);
                dVar3.c(config);
                dVar3.k = (dVar3.k + 1) % dVar3.f3306l.c;
                Bitmap bitmapB = dVar3.b();
                if (bitmapB == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb2 = new StringBuilder("Decoded GIF from stream in ");
                    }
                    return null;
                }
                dVar = new V1.d(new d(new c(new h(com.bumptech.glide.b.a(this.f5595a), dVar3, i3, i10, bitmapB), 0)), 1);
                if (!Log.isLoggable("BufferGifDecoder", 2)) {
                    return dVar;
                }
                sb2 = new StringBuilder("Decoded GIF from stream in ");
                sb2.append(p071f2.h.a(jElapsedRealtimeNanos));
                Log.v("BufferGifDecoder", sb2.toString());
                return dVar;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                sb2 = new StringBuilder("Decoded GIF from stream in ");
                sb2.append(p071f2.h.a(jElapsedRealtimeNanos));
                Log.v("BufferGifDecoder", sb2.toString());
                return dVar;
            }
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + p071f2.h.a(jElapsedRealtimeNanos));
            }
            throw th;
        }
    }
}
