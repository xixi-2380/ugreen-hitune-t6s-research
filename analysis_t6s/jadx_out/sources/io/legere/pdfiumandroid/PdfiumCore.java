package io.legere.pdfiumandroid;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Surface;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.quick.qt.analytics.pro.j;
import io.legere.pdfiumandroid.util.Config;
import io.legere.pdfiumandroid.util.ConfigKt;
import io.legere.pdfiumandroid.util.InitLock;
import io.legere.pdfiumandroid.util.PdfiumNativeSourceBridge;
import io.legere.pdfiumandroid.util.Size;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.sync.a;
import kotlinx.coroutines.sync.d;
import p119ic.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 y2\u00020\u0001:\u0001yB\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000b\u0010\u0013J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0014J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0015¢\u0006\u0004\b\u000b\u0010\u0016J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001c\u0010\u001bJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0018\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b&\u0010%J\u001f\u0010(\u001a\u00020'2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b,\u0010+J\u001f\u0010-\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b-\u0010.J1\u00101\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!2\u0006\u0010/\u001a\u00020!2\u0006\u00100\u001a\u00020!H\u0007¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002032\u0006\u0010\u0018\u001a\u00020\nH\u0007¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b6\u0010.J\u001f\u00107\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b7\u0010.J]\u0010A\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\n2\b\u00109\u001a\u0004\u0018\u0001082\u0006\u0010\"\u001a\u00020!2\u0006\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020!2\u0006\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u00020!2\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010@\u001a\u00020>H\u0007¢\u0006\u0004\bA\u0010BJ)\u0010D\u001a\u0004\u0018\u00010'2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!2\u0006\u0010C\u001a\u00020!H\u0007¢\u0006\u0004\bD\u0010EJ1\u0010H\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!2\u0006\u0010F\u001a\u00020'2\u0006\u0010G\u001a\u00020!H\u0007¢\u0006\u0004\bH\u0010IJO\u0010O\u001a\u00020'2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!2\u0006\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020!2\u0006\u0010J\u001a\u00020!2\u0006\u0010K\u001a\u00020!2\u0006\u0010L\u001a\u00020!2\u0006\u0010N\u001a\u00020MH\u0007¢\u0006\u0004\bO\u0010PJ/\u0010R\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!2\u0006\u0010Q\u001a\u00020!2\u0006\u00100\u001a\u00020!H\u0007¢\u0006\u0004\bR\u0010SJ-\u0010&\u001a\b\u0012\u0004\u0012\u00020#0V2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010T\u001a\u00020!2\u0006\u0010U\u001a\u00020!H\u0007¢\u0006\u0004\b&\u0010WJ\u001f\u0010X\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010C\u001a\u00020!H\u0007¢\u0006\u0004\bX\u0010.J\u001f\u0010Y\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010C\u001a\u00020!H\u0007¢\u0006\u0004\bY\u0010.J\u001f\u0010[\u001a\u00020Z2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010C\u001a\u00020!H\u0007¢\u0006\u0004\b[\u0010\\JS\u0010_\u001a\u00020>2\u0006\u0010\u0018\u001a\u00020\n2\b\u0010^\u001a\u0004\u0018\u00010]2\u0006\u0010\"\u001a\u00020!2\u0006\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020!2\u0006\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u00020!2\b\b\u0002\u0010?\u001a\u00020>H\u0007¢\u0006\u0004\b_\u0010`JS\u0010A\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\n2\b\u00109\u001a\u0004\u0018\u0001082\u0006\u0010\"\u001a\u00020!2\u0006\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020!2\u0006\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u00020!2\b\b\u0002\u0010?\u001a\u00020>H\u0007¢\u0006\u0004\bA\u0010aJ%\u0010c\u001a\b\u0012\u0004\u0012\u00020b0\u001d2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\bc\u0010dJW\u0010i\u001a\u00020h2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!2\u0006\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020!2\u0006\u0010J\u001a\u00020!2\u0006\u0010K\u001a\u00020!2\u0006\u0010L\u001a\u00020!2\u0006\u0010f\u001a\u00020e2\u0006\u0010g\u001a\u00020eH\u0007¢\u0006\u0004\bi\u0010jJO\u0010k\u001a\u00020M2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!2\u0006\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020!2\u0006\u0010J\u001a\u00020!2\u0006\u0010K\u001a\u00020!2\u0006\u0010L\u001a\u00020!2\u0006\u0010N\u001a\u00020'H\u0007¢\u0006\u0004\bk\u0010lJ\"\u0010m\u001a\u00020#2\u0006\u0010\t\u001a\u00020!2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0082 ¢\u0006\u0004\bm\u0010nJ$\u0010o\u001a\u00020#2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0082 ¢\u0006\u0004\bo\u0010pJ*\u0010r\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020q2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010G\u001a\u00020#H\u0082 ¢\u0006\u0004\br\u0010sR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010t\u001a\u0004\bu\u0010vR\u0014\u0010w\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010x¨\u0006z"}, d2 = {"Lio/legere/pdfiumandroid/PdfiumCore;", "", "Landroid/content/Context;", j.al, "Lio/legere/pdfiumandroid/util/Config;", "config", "<init>", "(Landroid/content/Context;Lio/legere/pdfiumandroid/util/Config;)V", "Landroid/os/ParcelFileDescriptor;", "fd", "Lio/legere/pdfiumandroid/PdfDocument;", "newDocument", "(Landroid/os/ParcelFileDescriptor;)Lio/legere/pdfiumandroid/PdfDocument;", "parcelFileDescriptor", "", "password", "(Landroid/os/ParcelFileDescriptor;Ljava/lang/String;)Lio/legere/pdfiumandroid/PdfDocument;", "", "data", "([B)Lio/legere/pdfiumandroid/PdfDocument;", "([BLjava/lang/String;)Lio/legere/pdfiumandroid/PdfDocument;", "Lio/legere/pdfiumandroid/PdfiumSource;", "(Lio/legere/pdfiumandroid/PdfiumSource;)Lio/legere/pdfiumandroid/PdfDocument;", "(Lio/legere/pdfiumandroid/PdfiumSource;Ljava/lang/String;)Lio/legere/pdfiumandroid/PdfDocument;", "pdfDocument", "Lkotlin/m;", "getPageCount", "(Lio/legere/pdfiumandroid/PdfDocument;)V", "closeDocument", "", "Lio/legere/pdfiumandroid/PdfDocument$Bookmark;", "getTableOfContents", "(Lio/legere/pdfiumandroid/PdfDocument;)Ljava/util/List;", "", "pageIndex", "", "openTextPage", "(Lio/legere/pdfiumandroid/PdfDocument;I)J", "openPage", "Landroid/graphics/RectF;", "getPageMediaBox", "(Lio/legere/pdfiumandroid/PdfDocument;I)Landroid/graphics/RectF;", "closePage", "(Lio/legere/pdfiumandroid/PdfDocument;I)V", "closeTextPage", "textPageCountChars", "(Lio/legere/pdfiumandroid/PdfDocument;I)I", "start", "count", "textPageGetText", "(Lio/legere/pdfiumandroid/PdfDocument;III)Ljava/lang/String;", "Lio/legere/pdfiumandroid/PdfDocument$Meta;", "getDocumentMeta", "(Lio/legere/pdfiumandroid/PdfDocument;)Lio/legere/pdfiumandroid/PdfDocument$Meta;", "getPageWidthPoint", "getPageHeightPoint", "Landroid/graphics/Bitmap;", "bitmap", "startX", "startY", "drawSizeX", "drawSizeY", "", "renderAnnot", "textMask", "renderPageBitmap", "(Lio/legere/pdfiumandroid/PdfDocument;Landroid/graphics/Bitmap;IIIIIZZ)V", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "textPageGetRect", "(Lio/legere/pdfiumandroid/PdfDocument;II)Landroid/graphics/RectF;", "sourceRect", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "textPageGetBoundedText", "(Lio/legere/pdfiumandroid/PdfDocument;ILandroid/graphics/RectF;I)Ljava/lang/String;", "sizeX", "sizeY", "rotate", "Landroid/graphics/Rect;", "coords", "mapRectToPage", "(Lio/legere/pdfiumandroid/PdfDocument;IIIIIILandroid/graphics/Rect;)Landroid/graphics/RectF;", "startIndex", "textPageCountRects", "(Lio/legere/pdfiumandroid/PdfDocument;III)I", "fromIndex", "toIndex", "", "(Lio/legere/pdfiumandroid/PdfDocument;II)[Ljava/lang/Long;", "getPageWidth", "getPageHeight", "Lio/legere/pdfiumandroid/util/Size;", "getPageSize", "(Lio/legere/pdfiumandroid/PdfDocument;I)Lio/legere/pdfiumandroid/util/Size;", "Landroid/view/Surface;", "surface", "renderPage", "(Lio/legere/pdfiumandroid/PdfDocument;Landroid/view/Surface;IIIIIZ)Z", "(Lio/legere/pdfiumandroid/PdfDocument;Landroid/graphics/Bitmap;IIIIIZ)V", "Lio/legere/pdfiumandroid/PdfDocument$Link;", "getPageLinks", "(Lio/legere/pdfiumandroid/PdfDocument;I)Ljava/util/List;", "", "pageX", "pageY", "Landroid/graphics/Point;", "mapPageCoordsToDevice", "(Lio/legere/pdfiumandroid/PdfDocument;IIIIIIDD)Landroid/graphics/Point;", "mapRectToDevice", "(Lio/legere/pdfiumandroid/PdfDocument;IIIIIILandroid/graphics/RectF;)Landroid/graphics/Rect;", "nativeOpenDocument", "(ILjava/lang/String;)J", "nativeOpenMemDocument", "([BLjava/lang/String;)J", "Lio/legere/pdfiumandroid/util/PdfiumNativeSourceBridge;", "nativeOpenCustomDocument", "(Lio/legere/pdfiumandroid/util/PdfiumNativeSourceBridge;Ljava/lang/String;J)J", "Lio/legere/pdfiumandroid/util/Config;", "getConfig", "()Lio/legere/pdfiumandroid/util/Config;", "mCurrentDpi", "I", "Companion", "pdfiumandroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfiumCore {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG;
    private static final InitLock isReady;
    private static final Object lock;
    private static final a surfaceMutex;
    private final Config config;
    private final int mCurrentDpi;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u001c\u0010\u0013\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/legere/pdfiumandroid/PdfiumCore$Companion;", "", "<init>", "()V", "lock", "Ljava/lang/Object;", "getLock", "()Ljava/lang/Object;", "Lkotlinx/coroutines/sync/a;", "surfaceMutex", "Lkotlinx/coroutines/sync/a;", "getSurfaceMutex", "()Lkotlinx/coroutines/sync/a;", "Lio/legere/pdfiumandroid/util/InitLock;", "isReady", "Lio/legere/pdfiumandroid/util/InitLock;", "()Lio/legere/pdfiumandroid/util/InitLock;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "pdfiumandroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Object getLock() {
            return PdfiumCore.lock;
        }

        public final a getSurfaceMutex() {
            return PdfiumCore.surfaceMutex;
        }

        public final InitLock isReady() {
            return PdfiumCore.isReady;
        }

        private Companion() {
        }
    }

    static {
        String name = PdfiumCore.class.getName();
        TAG = name;
        lock = new Object();
        surfaceMutex = new d();
        isReady = new InitLock();
        Log.d(name, "init");
        new Thread(new Ha.a(0)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PdfiumCore() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$32() {
        String str = TAG;
        Log.d(str, "init thread start");
        synchronized (lock) {
            Log.d(str, "init in lock");
            try {
                System.loadLibrary("pdfium");
                System.loadLibrary("pdfiumandroid");
                isReady.markReady();
            } catch (UnsatisfiedLinkError e10) {
                Logger logger = Logger.INSTANCE;
                String TAG2 = TAG;
                h.f(TAG2, "TAG");
                logger.e(TAG2, e10, "Native libraries failed to load");
            }
            Log.d(TAG, "init in lock");
        }
    }

    private final native long nativeOpenCustomDocument(PdfiumNativeSourceBridge data, String password, long size);

    private final native long nativeOpenDocument(int fd2, String password);

    private final native long nativeOpenMemDocument(byte[] data, String password);

    public static /* synthetic */ void renderPageBitmap$default(PdfiumCore pdfiumCore, PdfDocument pdfDocument, Bitmap bitmap, int i3, int i10, int i11, int i12, int i13, boolean z10, boolean z11, int i14, Object obj) {
        if ((i14 & 128) != 0) {
            z10 = false;
        }
        if ((i14 & 256) != 0) {
            z11 = false;
        }
        pdfiumCore.renderPageBitmap(pdfDocument, bitmap, i3, i10, i11, i12, i13, z10, z11);
    }

    public final void closeDocument(PdfDocument pdfDocument) {
        h.g(pdfDocument, "pdfDocument");
        pdfDocument.close();
    }

    public final void closePage(PdfDocument pdfDocument, int pageIndex) {
        h.g(pdfDocument, "pdfDocument");
    }

    public final void closeTextPage(PdfDocument pdfDocument, int pageIndex) {
        h.g(pdfDocument, "pdfDocument");
    }

    public final Config getConfig() {
        return this.config;
    }

    public final PdfDocument.Meta getDocumentMeta(PdfDocument pdfDocument) {
        h.g(pdfDocument, "pdfDocument");
        return pdfDocument.getDocumentMeta();
    }

    public final void getPageCount(PdfDocument pdfDocument) {
        h.g(pdfDocument, "pdfDocument");
        pdfDocument.getPageCount();
    }

    public final int getPageHeight(PdfDocument pdfDocument, int index) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(index);
        try {
            int pageHeight = pdfPageOpenPage.getPageHeight(this.mCurrentDpi);
            R5.a.k(pdfPageOpenPage, null);
            return pageHeight;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(pdfPageOpenPage, th);
                throw th2;
            }
        }
    }

    public final int getPageHeightPoint(PdfDocument pdfDocument, int pageIndex) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            int pageHeightPoint = pdfPageOpenPage.getPageHeightPoint();
            R5.a.k(pdfPageOpenPage, null);
            return pageHeightPoint;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(pdfPageOpenPage, th);
                throw th2;
            }
        }
    }

    public final List<PdfDocument.Link> getPageLinks(PdfDocument pdfDocument, int pageIndex) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            List<PdfDocument.Link> pageLinks = pdfPageOpenPage.getPageLinks();
            R5.a.k(pdfPageOpenPage, null);
            return pageLinks;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(pdfPageOpenPage, th);
                throw th2;
            }
        }
    }

    public final RectF getPageMediaBox(PdfDocument pdfDocument, int pageIndex) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            RectF pageMediaBox = pdfPageOpenPage.getPageMediaBox();
            R5.a.k(pdfPageOpenPage, null);
            return pageMediaBox;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(pdfPageOpenPage, th);
                throw th2;
            }
        }
    }

    public final Size getPageSize(PdfDocument pdfDocument, int index) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(index);
        try {
            Size pageSize = pdfPageOpenPage.getPageSize(this.mCurrentDpi);
            R5.a.k(pdfPageOpenPage, null);
            return pageSize;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(pdfPageOpenPage, th);
                throw th2;
            }
        }
    }

    public final int getPageWidth(PdfDocument pdfDocument, int index) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(index);
        try {
            int pageWidth = pdfPageOpenPage.getPageWidth(this.mCurrentDpi);
            R5.a.k(pdfPageOpenPage, null);
            return pageWidth;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(pdfPageOpenPage, th);
                throw th2;
            }
        }
    }

    public final int getPageWidthPoint(PdfDocument pdfDocument, int pageIndex) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            int pageWidthPoint = pdfPageOpenPage.getPageWidthPoint();
            R5.a.k(pdfPageOpenPage, null);
            return pageWidthPoint;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(pdfPageOpenPage, th);
                throw th2;
            }
        }
    }

    public final List<PdfDocument.Bookmark> getTableOfContents(PdfDocument pdfDocument) {
        h.g(pdfDocument, "pdfDocument");
        return pdfDocument.getTableOfContents();
    }

    public final Point mapPageCoordsToDevice(PdfDocument pdfDocument, int pageIndex, int startX, int startY, int sizeX, int sizeY, int rotate, double pageX, double pageY) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            Point pointMapPageCoordsToDevice = pdfPageOpenPage.mapPageCoordsToDevice(startX, startY, sizeX, sizeY, rotate, pageX, pageY);
            R5.a.k(pdfPageOpenPage, null);
            return pointMapPageCoordsToDevice;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(pdfPageOpenPage, th);
                throw th2;
            }
        }
    }

    public final Rect mapRectToDevice(PdfDocument pdfDocument, int pageIndex, int startX, int startY, int sizeX, int sizeY, int rotate, RectF coords) {
        h.g(pdfDocument, "pdfDocument");
        h.g(coords, "coords");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            Rect rectMapRectToDevice = pdfPageOpenPage.mapRectToDevice(startX, startY, sizeX, sizeY, rotate, coords);
            R5.a.k(pdfPageOpenPage, null);
            return rectMapRectToDevice;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(pdfPageOpenPage, th);
                throw th2;
            }
        }
    }

    public final RectF mapRectToPage(PdfDocument pdfDocument, int pageIndex, int startX, int startY, int sizeX, int sizeY, int rotate, Rect coords) {
        h.g(pdfDocument, "pdfDocument");
        h.g(coords, "coords");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            RectF rectFMapRectToPage = pdfPageOpenPage.mapRectToPage(startX, startY, sizeX, sizeY, rotate, coords);
            R5.a.k(pdfPageOpenPage, null);
            return rectFMapRectToPage;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(pdfPageOpenPage, th);
                throw th2;
            }
        }
    }

    public final PdfDocument newDocument(ParcelFileDescriptor fd2) throws IOException {
        h.g(fd2, "fd");
        return newDocument(fd2, (String) null);
    }

    public final long openPage(PdfDocument pdfDocument, int pageIndex) {
        h.g(pdfDocument, "pdfDocument");
        return pageIndex;
    }

    public final long openTextPage(PdfDocument pdfDocument, int pageIndex) {
        h.g(pdfDocument, "pdfDocument");
        return pageIndex;
    }

    public final boolean renderPage(PdfDocument pdfDocument, Surface surface, int pageIndex, int startX, int startY, int drawSizeX, int drawSizeY, boolean renderAnnot) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            int[] iArr = new int[2];
            long[] jArr = new long[2];
            if (surface != null) {
                PdfPage.INSTANCE.lockSurface(surface, iArr, jArr);
            }
            boolean zRenderPage = false;
            long j = jArr[0];
            long j2 = jArr[1];
            if (j2 != 0 && j2 != -1 && j != 0 && j != -1) {
                zRenderPage = pdfPageOpenPage.renderPage(j2, startX, startY, drawSizeX, drawSizeY, (192 & 32) != 0 ? false : renderAnnot, (192 & 64) != 0 ? -8092540 : 0, (192 & 128) != 0 ? -1 : 0);
                if (surface != null) {
                    PdfPage.INSTANCE.unlockSurface(jArr);
                }
            }
            R5.a.k(pdfPageOpenPage, null);
            return zRenderPage;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(pdfPageOpenPage, th);
                throw th2;
            }
        }
    }

    public final void renderPageBitmap(PdfDocument pdfDocument, Bitmap bitmap, int pageIndex, int startX, int startY, int drawSizeX, int drawSizeY, boolean renderAnnot, boolean textMask) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            PdfPage.renderPageBitmap$default(pdfPageOpenPage, bitmap, startX, startY, drawSizeX, drawSizeY, renderAnnot, textMask, 0, 0, 384, null);
            R5.a.k(pdfPageOpenPage, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(pdfPageOpenPage, th);
                throw th2;
            }
        }
    }

    public final int textPageCountChars(PdfDocument pdfDocument, int pageIndex) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            PdfTextPage pdfTextPageOpenTextPage = pdfPageOpenPage.openTextPage();
            try {
                int iTextPageCountChars = pdfTextPageOpenTextPage.textPageCountChars();
                R5.a.k(pdfTextPageOpenTextPage, null);
                R5.a.k(pdfPageOpenPage, null);
                return iTextPageCountChars;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(pdfTextPageOpenTextPage, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                R5.a.k(pdfPageOpenPage, th3);
                throw th4;
            }
        }
    }

    public final int textPageCountRects(PdfDocument pdfDocument, int pageIndex, int startIndex, int count) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            PdfTextPage pdfTextPageOpenTextPage = pdfPageOpenPage.openTextPage();
            try {
                int iTextPageCountRects = pdfTextPageOpenTextPage.textPageCountRects(startIndex, count);
                R5.a.k(pdfTextPageOpenTextPage, null);
                R5.a.k(pdfPageOpenPage, null);
                return iTextPageCountRects;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(pdfTextPageOpenTextPage, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                R5.a.k(pdfPageOpenPage, th3);
                throw th4;
            }
        }
    }

    public final String textPageGetBoundedText(PdfDocument pdfDocument, int pageIndex, RectF sourceRect, int size) {
        h.g(pdfDocument, "pdfDocument");
        h.g(sourceRect, "sourceRect");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            PdfTextPage pdfTextPageOpenTextPage = pdfPageOpenPage.openTextPage();
            try {
                String strTextPageGetBoundedText = pdfTextPageOpenTextPage.textPageGetBoundedText(sourceRect, size);
                R5.a.k(pdfTextPageOpenTextPage, null);
                R5.a.k(pdfPageOpenPage, null);
                return strTextPageGetBoundedText;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(pdfTextPageOpenTextPage, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                R5.a.k(pdfPageOpenPage, th3);
                throw th4;
            }
        }
    }

    public final RectF textPageGetRect(PdfDocument pdfDocument, int pageIndex, int index) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            PdfTextPage pdfTextPageOpenTextPage = pdfPageOpenPage.openTextPage();
            try {
                RectF rectFTextPageGetRect = pdfTextPageOpenTextPage.textPageGetRect(index);
                R5.a.k(pdfTextPageOpenTextPage, null);
                R5.a.k(pdfPageOpenPage, null);
                return rectFTextPageGetRect;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(pdfTextPageOpenTextPage, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                R5.a.k(pdfPageOpenPage, th3);
                throw th4;
            }
        }
    }

    public final String textPageGetText(PdfDocument pdfDocument, int pageIndex, int start, int count) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            PdfTextPage pdfTextPageOpenTextPage = pdfPageOpenPage.openTextPage();
            try {
                String strTextPageGetText = pdfTextPageOpenTextPage.textPageGetText(start, count);
                R5.a.k(pdfTextPageOpenTextPage, null);
                R5.a.k(pdfPageOpenPage, null);
                return strTextPageGetText;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(pdfTextPageOpenTextPage, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                R5.a.k(pdfPageOpenPage, th3);
                throw th4;
            }
        }
    }

    public PdfiumCore(Context context, Config config) {
        Resources resources;
        DisplayMetrics displayMetrics;
        h.g(config, "config");
        this.config = config;
        ConfigKt.setPdfiumConfig(config);
        Logger logger = Logger.INSTANCE;
        logger.setLogger(config.getLogger());
        String TAG2 = TAG;
        h.f(TAG2, "TAG");
        logger.d(TAG2, "Starting PdfiumAndroid ");
        this.mCurrentDpi = (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? -1 : displayMetrics.densityDpi;
        isReady.waitForReady();
    }

    public final PdfDocument newDocument(ParcelFileDescriptor parcelFileDescriptor, String password) throws IOException {
        PdfDocument pdfDocument;
        h.g(parcelFileDescriptor, "parcelFileDescriptor");
        synchronized (lock) {
            pdfDocument = new PdfDocument(nativeOpenDocument(parcelFileDescriptor.getFd(), password));
            pdfDocument.setParcelFileDescriptor(parcelFileDescriptor);
            pdfDocument.setSource(null);
        }
        return pdfDocument;
    }

    public final Long[] openPage(PdfDocument pdfDocument, int fromIndex, int toIndex) {
        h.g(pdfDocument, "pdfDocument");
        return (Long[]) s.e1(new k(fromIndex, toIndex)).toArray(new Long[0]);
    }

    public final void renderPageBitmap(PdfDocument pdfDocument, Bitmap bitmap, int pageIndex, int startX, int startY, int drawSizeX, int drawSizeY, boolean renderAnnot) {
        h.g(pdfDocument, "pdfDocument");
        PdfPage pdfPageOpenPage = pdfDocument.openPage(pageIndex);
        try {
            PdfPage.renderPageBitmap$default(pdfPageOpenPage, bitmap, startX, startY, drawSizeX, drawSizeY, renderAnnot, false, 0, 0, 448, null);
            R5.a.k(pdfPageOpenPage, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(pdfPageOpenPage, th);
                throw th2;
            }
        }
    }

    public final PdfDocument newDocument(byte[] data) throws IOException {
        return newDocument(data, (String) null);
    }

    public final PdfDocument newDocument(byte[] data, String password) throws IOException {
        PdfDocument pdfDocument;
        synchronized (lock) {
            pdfDocument = new PdfDocument(nativeOpenMemDocument(data, password));
            pdfDocument.setParcelFileDescriptor(null);
            pdfDocument.setSource(null);
        }
        return pdfDocument;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PdfiumCore(Context context, Config config, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : context, (i3 & 2) != 0 ? new Config(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : config);
    }

    public final PdfDocument newDocument(PdfiumSource data) throws IOException {
        h.g(data, "data");
        return newDocument(data, (String) null);
    }

    public final PdfDocument newDocument(PdfiumSource data, String password) throws IOException {
        PdfDocument pdfDocument;
        h.g(data, "data");
        synchronized (lock) {
            pdfDocument = new PdfDocument(nativeOpenCustomDocument(new PdfiumNativeSourceBridge(data), password, data.getLength()));
            pdfDocument.setParcelFileDescriptor(null);
            pdfDocument.setSource(data);
        }
        return pdfDocument;
    }
}
