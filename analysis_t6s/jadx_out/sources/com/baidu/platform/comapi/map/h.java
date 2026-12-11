package com.baidu.platform.comapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.nio.IntBuffer;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class h extends TextureView implements TextureView.SurfaceTextureListener {
    public static final int DEBUG_CHECK_GL_ERROR = 1;
    public static final int DEBUG_LOG_GL_CALLS = 2;
    public static final int RENDERMODE_CONTINUOUSLY = 1;
    public static final int RENDERMODE_WHEN_DIRTY = 0;
    private static final g c = new g(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View.OnLayoutChangeListener f18922b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakReference<h> f18923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f18924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ap f18925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private GLSurfaceView.EGLConfigChooser f18927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private GLSurfaceView.EGLContextFactory f18928i;
    private GLSurfaceView.EGLWindowSurfaceFactory j;
    private GLSurfaceView.GLWrapper k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f18929l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f18930m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18931n;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public abstract class a implements GLSurfaceView.EGLConfigChooser {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int[] f18932a;

        public a(int[] iArr) {
            this.f18932a = a(iArr);
        }

        private int[] a(int[] iArr) {
            if (h.this.f18930m != 2) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i3 = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            iArr2[i3] = 12352;
            iArr2[length] = 4;
            iArr2[length + 1] = 12344;
            return iArr2;
        }

        public abstract EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f18932a, null, 0, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int i3 = iArr[0];
            if (i3 <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i3];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f18932a, eGLConfigArr, i3, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            EGLConfig eGLConfigA = a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigA != null) {
                return eGLConfigA;
            }
            throw new IllegalArgumentException("No config chosen");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class d implements GLSurfaceView.EGLWindowSurfaceFactory {
        private d() {
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e10) {
                Log.e("GLTextureView", "eglCreateWindowSurface", e10);
                return null;
            }
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }

        public /* synthetic */ d(com.baidu.platform.comapi.map.i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        EGL10 f18942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        EGLDisplay f18943b;
        EGLSurface c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        EGLConfig f18944d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        EGLContext f18945e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<h> f18946f;

        public e(WeakReference<h> weakReference) {
            this.f18946f = weakReference;
        }

        public static void a(String str, String str2, int i3) {
        }

        private void g() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.c;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.f18942a.eglMakeCurrent(this.f18943b, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            h hVar = this.f18946f.get();
            if (hVar != null) {
                hVar.j.destroySurface(this.f18942a, this.f18943b, this.c);
            }
            this.c = null;
        }

        public boolean b() {
            Log.w("EglHelper", "createSurface()  tid=" + Thread.currentThread().getId());
            if (this.f18942a == null) {
                throw new RuntimeException("egl not initialized");
            }
            if (this.f18943b == null) {
                throw new RuntimeException("eglDisplay not initialized");
            }
            if (this.f18944d == null) {
                throw new RuntimeException("mEglConfig not initialized");
            }
            g();
            h hVar = this.f18946f.get();
            if (hVar != null) {
                this.c = hVar.j.createWindowSurface(this.f18942a, this.f18943b, this.f18944d, hVar.getSurfaceTexture());
            } else {
                this.c = null;
            }
            EGLSurface eGLSurface = this.c;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.f18942a.eglGetError() == 12299) {
                    Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.f18942a.eglMakeCurrent(this.f18943b, eGLSurface, eGLSurface, this.f18945e)) {
                return true;
            }
            a("EGLHelper", "eglMakeCurrent", this.f18942a.eglGetError());
            return false;
        }

        public GL c() {
            GL gl = this.f18945e.getGL();
            h hVar = this.f18946f.get();
            if (hVar == null) {
                return gl;
            }
            if (hVar.k != null) {
                gl = hVar.k.wrap(gl);
            }
            if ((hVar.f18929l & 3) != 0) {
                return GLDebugHelper.wrap(gl, (hVar.f18929l & 1) == 0 ? 0 : 1, (hVar.f18929l & 2) != 0 ? new C0109h() : null);
            }
            return gl;
        }

        public int d() {
            if (this.f18942a.eglSwapBuffers(this.f18943b, this.c)) {
                return 12288;
            }
            return this.f18942a.eglGetError();
        }

        public void e() {
            Log.w("EglHelper", "destroySurface()  tid=" + Thread.currentThread().getId());
            g();
        }

        public void f() {
            Log.w("EglHelper", "finish() tid=" + Thread.currentThread().getId());
            if (this.f18945e != null) {
                h hVar = this.f18946f.get();
                if (hVar != null) {
                    hVar.f18928i.destroyContext(this.f18942a, this.f18943b, this.f18945e);
                }
                this.f18945e = null;
            }
            EGLDisplay eGLDisplay = this.f18943b;
            if (eGLDisplay != null) {
                this.f18942a.eglTerminate(eGLDisplay);
                this.f18943b = null;
            }
        }

        public void a() {
            Log.w("EglHelper", "start() tid=" + Thread.currentThread().getId());
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f18942a = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f18943b = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                throw new RuntimeException("eglGetDisplay failed");
            }
            if (!this.f18942a.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                throw new RuntimeException("eglInitialize failed");
            }
            h hVar = this.f18946f.get();
            if (hVar == null) {
                this.f18944d = null;
                this.f18945e = null;
            } else {
                this.f18944d = hVar.f18927h.chooseConfig(this.f18942a, this.f18943b);
                this.f18945e = hVar.f18928i.createContext(this.f18942a, this.f18943b, this.f18944d);
            }
            EGLContext eGLContext = this.f18945e;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f18945e = null;
                a("createContext");
            }
            Log.w("EglHelper", "createContext " + this.f18945e + " tid=" + Thread.currentThread().getId());
            this.c = null;
        }

        public static String b(String str, int i3) {
            return D0.c.j(i3, str, " EGL failed code: ");
        }

        private void a(String str) {
            a(str, this.f18942a.eglGetError());
        }

        public static void a(String str, int i3) {
            String strB = b(str, i3);
            Log.e("EglHelper", "throwEglException tid=" + Thread.currentThread().getId() + " " + strB);
            throw new RuntimeException(strB);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class f extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f18947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f18948b;
        private boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f18949d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f18950e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f18951f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f18952g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f18953h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f18954i;
        private boolean j;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f18958o;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private e f18961r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private WeakReference<h> f18962s;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private ArrayList<Runnable> f18959p = new ArrayList<>();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f18960q = true;
        private int k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f18955l = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f18957n = true;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f18956m = 1;

        public f(WeakReference<h> weakReference) {
            this.f18962s = weakReference;
        }

        private void j() {
            if (this.f18954i) {
                this.f18954i = false;
                this.f18961r.e();
            }
        }

        private void k() {
            if (this.f18953h) {
                this.f18961r.f();
                this.f18953h = false;
                h.c.c(this);
            }
        }

        /* JADX WARN: Code duplicated, block: B:110:0x0273 A[Catch: all -> 0x024a, TryCatch #2 {all -> 0x024a, blocks: (B:4:0x001c, B:5:0x001e, B:92:0x0242, B:96:0x024f, B:98:0x025e, B:99:0x0260, B:107:0x026f, B:110:0x0273, B:113:0x0289, B:115:0x029a, B:120:0x02ba, B:122:0x02e7, B:124:0x02ef, B:126:0x02fd, B:128:0x030b, B:132:0x0319, B:133:0x0322, B:140:0x032e, B:141:0x032f, B:144:0x034f, B:147:0x0359, B:149:0x0367, B:150:0x0369, B:156:0x0371, B:164:0x040f, B:6:0x001f, B:8:0x0023, B:19:0x0035, B:21:0x003d, B:90:0x023f, B:22:0x004b, B:24:0x0051, B:26:0x0089, B:28:0x008d, B:30:0x00b3, B:32:0x00bc, B:34:0x00c0, B:36:0x00df, B:38:0x00e3, B:40:0x00ed, B:42:0x00f3, B:44:0x00fd, B:46:0x011c, B:48:0x0126, B:49:0x0145, B:51:0x0149, B:53:0x014d, B:55:0x016b, B:56:0x016e, B:57:0x0179, B:59:0x017d, B:61:0x0181, B:63:0x01a5, B:64:0x01c9, B:66:0x01cf, B:79:0x01fd, B:81:0x0201, B:83:0x0205, B:84:0x020b, B:86:0x020f, B:88:0x0213, B:89:0x0237, B:162:0x0380, B:70:0x01d9, B:72:0x01e3, B:74:0x01e9, B:76:0x01f3, B:77:0x01fa, B:135:0x0324, B:136:0x0329, B:101:0x0262, B:102:0x0267, B:151:0x036a, B:152:0x036d), top: B:176:0x001c, inners: #0, #4, #5, #6 }] */
        /* JADX WARN: Code duplicated, block: B:111:0x0285  */
        /* JADX WARN: Code duplicated, block: B:113:0x0289 A[Catch: all -> 0x024a, TryCatch #2 {all -> 0x024a, blocks: (B:4:0x001c, B:5:0x001e, B:92:0x0242, B:96:0x024f, B:98:0x025e, B:99:0x0260, B:107:0x026f, B:110:0x0273, B:113:0x0289, B:115:0x029a, B:120:0x02ba, B:122:0x02e7, B:124:0x02ef, B:126:0x02fd, B:128:0x030b, B:132:0x0319, B:133:0x0322, B:140:0x032e, B:141:0x032f, B:144:0x034f, B:147:0x0359, B:149:0x0367, B:150:0x0369, B:156:0x0371, B:164:0x040f, B:6:0x001f, B:8:0x0023, B:19:0x0035, B:21:0x003d, B:90:0x023f, B:22:0x004b, B:24:0x0051, B:26:0x0089, B:28:0x008d, B:30:0x00b3, B:32:0x00bc, B:34:0x00c0, B:36:0x00df, B:38:0x00e3, B:40:0x00ed, B:42:0x00f3, B:44:0x00fd, B:46:0x011c, B:48:0x0126, B:49:0x0145, B:51:0x0149, B:53:0x014d, B:55:0x016b, B:56:0x016e, B:57:0x0179, B:59:0x017d, B:61:0x0181, B:63:0x01a5, B:64:0x01c9, B:66:0x01cf, B:79:0x01fd, B:81:0x0201, B:83:0x0205, B:84:0x020b, B:86:0x020f, B:88:0x0213, B:89:0x0237, B:162:0x0380, B:70:0x01d9, B:72:0x01e3, B:74:0x01e9, B:76:0x01f3, B:77:0x01fa, B:135:0x0324, B:136:0x0329, B:101:0x0262, B:102:0x0267, B:151:0x036a, B:152:0x036d), top: B:176:0x001c, inners: #0, #4, #5, #6 }] */
        /* JADX WARN: Code duplicated, block: B:115:0x029a A[Catch: all -> 0x024a, TryCatch #2 {all -> 0x024a, blocks: (B:4:0x001c, B:5:0x001e, B:92:0x0242, B:96:0x024f, B:98:0x025e, B:99:0x0260, B:107:0x026f, B:110:0x0273, B:113:0x0289, B:115:0x029a, B:120:0x02ba, B:122:0x02e7, B:124:0x02ef, B:126:0x02fd, B:128:0x030b, B:132:0x0319, B:133:0x0322, B:140:0x032e, B:141:0x032f, B:144:0x034f, B:147:0x0359, B:149:0x0367, B:150:0x0369, B:156:0x0371, B:164:0x040f, B:6:0x001f, B:8:0x0023, B:19:0x0035, B:21:0x003d, B:90:0x023f, B:22:0x004b, B:24:0x0051, B:26:0x0089, B:28:0x008d, B:30:0x00b3, B:32:0x00bc, B:34:0x00c0, B:36:0x00df, B:38:0x00e3, B:40:0x00ed, B:42:0x00f3, B:44:0x00fd, B:46:0x011c, B:48:0x0126, B:49:0x0145, B:51:0x0149, B:53:0x014d, B:55:0x016b, B:56:0x016e, B:57:0x0179, B:59:0x017d, B:61:0x0181, B:63:0x01a5, B:64:0x01c9, B:66:0x01cf, B:79:0x01fd, B:81:0x0201, B:83:0x0205, B:84:0x020b, B:86:0x020f, B:88:0x0213, B:89:0x0237, B:162:0x0380, B:70:0x01d9, B:72:0x01e3, B:74:0x01e9, B:76:0x01f3, B:77:0x01fa, B:135:0x0324, B:136:0x0329, B:101:0x0262, B:102:0x0267, B:151:0x036a, B:152:0x036d), top: B:176:0x001c, inners: #0, #4, #5, #6 }] */
        /* JADX WARN: Code duplicated, block: B:116:0x02ae  */
        /* JADX WARN: Code duplicated, block: B:118:0x02b4  */
        /* JADX WARN: Code duplicated, block: B:120:0x02ba A[Catch: all -> 0x024a, TryCatch #2 {all -> 0x024a, blocks: (B:4:0x001c, B:5:0x001e, B:92:0x0242, B:96:0x024f, B:98:0x025e, B:99:0x0260, B:107:0x026f, B:110:0x0273, B:113:0x0289, B:115:0x029a, B:120:0x02ba, B:122:0x02e7, B:124:0x02ef, B:126:0x02fd, B:128:0x030b, B:132:0x0319, B:133:0x0322, B:140:0x032e, B:141:0x032f, B:144:0x034f, B:147:0x0359, B:149:0x0367, B:150:0x0369, B:156:0x0371, B:164:0x040f, B:6:0x001f, B:8:0x0023, B:19:0x0035, B:21:0x003d, B:90:0x023f, B:22:0x004b, B:24:0x0051, B:26:0x0089, B:28:0x008d, B:30:0x00b3, B:32:0x00bc, B:34:0x00c0, B:36:0x00df, B:38:0x00e3, B:40:0x00ed, B:42:0x00f3, B:44:0x00fd, B:46:0x011c, B:48:0x0126, B:49:0x0145, B:51:0x0149, B:53:0x014d, B:55:0x016b, B:56:0x016e, B:57:0x0179, B:59:0x017d, B:61:0x0181, B:63:0x01a5, B:64:0x01c9, B:66:0x01cf, B:79:0x01fd, B:81:0x0201, B:83:0x0205, B:84:0x020b, B:86:0x020f, B:88:0x0213, B:89:0x0237, B:162:0x0380, B:70:0x01d9, B:72:0x01e3, B:74:0x01e9, B:76:0x01f3, B:77:0x01fa, B:135:0x0324, B:136:0x0329, B:101:0x0262, B:102:0x0267, B:151:0x036a, B:152:0x036d), top: B:176:0x001c, inners: #0, #4, #5, #6 }] */
        /* JADX WARN: Code duplicated, block: B:122:0x02e7 A[Catch: all -> 0x024a, TryCatch #2 {all -> 0x024a, blocks: (B:4:0x001c, B:5:0x001e, B:92:0x0242, B:96:0x024f, B:98:0x025e, B:99:0x0260, B:107:0x026f, B:110:0x0273, B:113:0x0289, B:115:0x029a, B:120:0x02ba, B:122:0x02e7, B:124:0x02ef, B:126:0x02fd, B:128:0x030b, B:132:0x0319, B:133:0x0322, B:140:0x032e, B:141:0x032f, B:144:0x034f, B:147:0x0359, B:149:0x0367, B:150:0x0369, B:156:0x0371, B:164:0x040f, B:6:0x001f, B:8:0x0023, B:19:0x0035, B:21:0x003d, B:90:0x023f, B:22:0x004b, B:24:0x0051, B:26:0x0089, B:28:0x008d, B:30:0x00b3, B:32:0x00bc, B:34:0x00c0, B:36:0x00df, B:38:0x00e3, B:40:0x00ed, B:42:0x00f3, B:44:0x00fd, B:46:0x011c, B:48:0x0126, B:49:0x0145, B:51:0x0149, B:53:0x014d, B:55:0x016b, B:56:0x016e, B:57:0x0179, B:59:0x017d, B:61:0x0181, B:63:0x01a5, B:64:0x01c9, B:66:0x01cf, B:79:0x01fd, B:81:0x0201, B:83:0x0205, B:84:0x020b, B:86:0x020f, B:88:0x0213, B:89:0x0237, B:162:0x0380, B:70:0x01d9, B:72:0x01e3, B:74:0x01e9, B:76:0x01f3, B:77:0x01fa, B:135:0x0324, B:136:0x0329, B:101:0x0262, B:102:0x0267, B:151:0x036a, B:152:0x036d), top: B:176:0x001c, inners: #0, #4, #5, #6 }] */
        /* JADX WARN: Code duplicated, block: B:126:0x02fd A[Catch: all -> 0x024a, TryCatch #2 {all -> 0x024a, blocks: (B:4:0x001c, B:5:0x001e, B:92:0x0242, B:96:0x024f, B:98:0x025e, B:99:0x0260, B:107:0x026f, B:110:0x0273, B:113:0x0289, B:115:0x029a, B:120:0x02ba, B:122:0x02e7, B:124:0x02ef, B:126:0x02fd, B:128:0x030b, B:132:0x0319, B:133:0x0322, B:140:0x032e, B:141:0x032f, B:144:0x034f, B:147:0x0359, B:149:0x0367, B:150:0x0369, B:156:0x0371, B:164:0x040f, B:6:0x001f, B:8:0x0023, B:19:0x0035, B:21:0x003d, B:90:0x023f, B:22:0x004b, B:24:0x0051, B:26:0x0089, B:28:0x008d, B:30:0x00b3, B:32:0x00bc, B:34:0x00c0, B:36:0x00df, B:38:0x00e3, B:40:0x00ed, B:42:0x00f3, B:44:0x00fd, B:46:0x011c, B:48:0x0126, B:49:0x0145, B:51:0x0149, B:53:0x014d, B:55:0x016b, B:56:0x016e, B:57:0x0179, B:59:0x017d, B:61:0x0181, B:63:0x01a5, B:64:0x01c9, B:66:0x01cf, B:79:0x01fd, B:81:0x0201, B:83:0x0205, B:84:0x020b, B:86:0x020f, B:88:0x0213, B:89:0x0237, B:162:0x0380, B:70:0x01d9, B:72:0x01e3, B:74:0x01e9, B:76:0x01f3, B:77:0x01fa, B:135:0x0324, B:136:0x0329, B:101:0x0262, B:102:0x0267, B:151:0x036a, B:152:0x036d), top: B:176:0x001c, inners: #0, #4, #5, #6 }] */
        /* JADX WARN: Code duplicated, block: B:127:0x0309  */
        /* JADX WARN: Code duplicated, block: B:130:0x0315  */
        /* JADX WARN: Code duplicated, block: B:132:0x0319 A[Catch: all -> 0x024a, TryCatch #2 {all -> 0x024a, blocks: (B:4:0x001c, B:5:0x001e, B:92:0x0242, B:96:0x024f, B:98:0x025e, B:99:0x0260, B:107:0x026f, B:110:0x0273, B:113:0x0289, B:115:0x029a, B:120:0x02ba, B:122:0x02e7, B:124:0x02ef, B:126:0x02fd, B:128:0x030b, B:132:0x0319, B:133:0x0322, B:140:0x032e, B:141:0x032f, B:144:0x034f, B:147:0x0359, B:149:0x0367, B:150:0x0369, B:156:0x0371, B:164:0x040f, B:6:0x001f, B:8:0x0023, B:19:0x0035, B:21:0x003d, B:90:0x023f, B:22:0x004b, B:24:0x0051, B:26:0x0089, B:28:0x008d, B:30:0x00b3, B:32:0x00bc, B:34:0x00c0, B:36:0x00df, B:38:0x00e3, B:40:0x00ed, B:42:0x00f3, B:44:0x00fd, B:46:0x011c, B:48:0x0126, B:49:0x0145, B:51:0x0149, B:53:0x014d, B:55:0x016b, B:56:0x016e, B:57:0x0179, B:59:0x017d, B:61:0x0181, B:63:0x01a5, B:64:0x01c9, B:66:0x01cf, B:79:0x01fd, B:81:0x0201, B:83:0x0205, B:84:0x020b, B:86:0x020f, B:88:0x0213, B:89:0x0237, B:162:0x0380, B:70:0x01d9, B:72:0x01e3, B:74:0x01e9, B:76:0x01f3, B:77:0x01fa, B:135:0x0324, B:136:0x0329, B:101:0x0262, B:102:0x0267, B:151:0x036a, B:152:0x036d), top: B:176:0x001c, inners: #0, #4, #5, #6 }] */
        /* JADX WARN: Code duplicated, block: B:134:0x0323  */
        /* JADX WARN: Code duplicated, block: B:137:0x032a  */
        /* JADX WARN: Code duplicated, block: B:141:0x032f A[Catch: all -> 0x024a, TryCatch #2 {all -> 0x024a, blocks: (B:4:0x001c, B:5:0x001e, B:92:0x0242, B:96:0x024f, B:98:0x025e, B:99:0x0260, B:107:0x026f, B:110:0x0273, B:113:0x0289, B:115:0x029a, B:120:0x02ba, B:122:0x02e7, B:124:0x02ef, B:126:0x02fd, B:128:0x030b, B:132:0x0319, B:133:0x0322, B:140:0x032e, B:141:0x032f, B:144:0x034f, B:147:0x0359, B:149:0x0367, B:150:0x0369, B:156:0x0371, B:164:0x040f, B:6:0x001f, B:8:0x0023, B:19:0x0035, B:21:0x003d, B:90:0x023f, B:22:0x004b, B:24:0x0051, B:26:0x0089, B:28:0x008d, B:30:0x00b3, B:32:0x00bc, B:34:0x00c0, B:36:0x00df, B:38:0x00e3, B:40:0x00ed, B:42:0x00f3, B:44:0x00fd, B:46:0x011c, B:48:0x0126, B:49:0x0145, B:51:0x0149, B:53:0x014d, B:55:0x016b, B:56:0x016e, B:57:0x0179, B:59:0x017d, B:61:0x0181, B:63:0x01a5, B:64:0x01c9, B:66:0x01cf, B:79:0x01fd, B:81:0x0201, B:83:0x0205, B:84:0x020b, B:86:0x020f, B:88:0x0213, B:89:0x0237, B:162:0x0380, B:70:0x01d9, B:72:0x01e3, B:74:0x01e9, B:76:0x01f3, B:77:0x01fa, B:135:0x0324, B:136:0x0329, B:101:0x0262, B:102:0x0267, B:151:0x036a, B:152:0x036d), top: B:176:0x001c, inners: #0, #4, #5, #6 }] */
        /* JADX WARN: Code duplicated, block: B:143:0x034e  */
        /* JADX WARN: Code duplicated, block: B:146:0x0357 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:157:0x0372  */
        /* JADX WARN: Code duplicated, block: B:159:0x0379  */
        /* JADX WARN: Code duplicated, block: B:192:0x020f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:88:0x0213 A[Catch: all -> 0x0032, TryCatch #0 {, blocks: (B:6:0x001f, B:8:0x0023, B:19:0x0035, B:21:0x003d, B:90:0x023f, B:22:0x004b, B:24:0x0051, B:26:0x0089, B:28:0x008d, B:30:0x00b3, B:32:0x00bc, B:34:0x00c0, B:36:0x00df, B:38:0x00e3, B:40:0x00ed, B:42:0x00f3, B:44:0x00fd, B:46:0x011c, B:48:0x0126, B:49:0x0145, B:51:0x0149, B:53:0x014d, B:55:0x016b, B:56:0x016e, B:57:0x0179, B:59:0x017d, B:61:0x0181, B:63:0x01a5, B:64:0x01c9, B:66:0x01cf, B:79:0x01fd, B:81:0x0201, B:83:0x0205, B:84:0x020b, B:86:0x020f, B:88:0x0213, B:89:0x0237, B:162:0x0380, B:70:0x01d9, B:72:0x01e3, B:74:0x01e9, B:76:0x01f3, B:77:0x01fa), top: B:173:0x001f, outer: #2, inners: #1 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:120:0x02ba, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:141:0x032f, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:88:0x0213, please report this as an issue */
        private void l() throws InterruptedException {
            GL10 gl10;
            boolean z10;
            h hVar;
            int fps;
            int iD;
            GL10 gl11;
            Object obj;
            h hVar2;
            h hVar3;
            boolean z11;
            h hVar4;
            this.f18961r = new e(this.f18962s);
            this.f18953h = false;
            this.f18954i = false;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            int i3 = 0;
            int i10 = 0;
            GL10 gl12 = null;
            while (true) {
                Runnable runnableRemove = null;
                while (true) {
                    try {
                        synchronized (com.baidu.platform.a.a.f18588a) {
                            while (true) {
                                if (this.f18947a) {
                                    synchronized (com.baidu.platform.a.a.f18588a) {
                                        j();
                                        k();
                                    }
                                    return;
                                }
                                if (!this.f18959p.isEmpty()) {
                                    runnableRemove = this.f18959p.remove(0);
                                    gl12 = gl12;
                                    break;
                                }
                                boolean z20 = this.f18949d;
                                boolean z21 = this.c;
                                if (z20 != z21) {
                                    this.f18949d = z21;
                                    com.baidu.platform.a.a.f18588a.notifyAll();
                                    z11 = z21;
                                    Log.i("GLThread", "mPaused is now " + this.f18949d + " tid=" + getId());
                                } else {
                                    z11 = false;
                                }
                                if (this.j) {
                                    Log.i("GLThread", "releasing EGL context because asked to tid=" + getId());
                                    j();
                                    k();
                                    this.j = false;
                                    z19 = true;
                                }
                                if (z15) {
                                    j();
                                    k();
                                    z15 = false;
                                }
                                if (z11 && this.f18954i) {
                                    Log.i("GLThread", "releasing EGL surface because paused tid=" + getId());
                                    j();
                                }
                                if (z11 && this.f18953h && ((hVar4 = this.f18962s.get()) == null || !hVar4.f18931n || h.c.a())) {
                                    k();
                                    Log.i("GLThread", "releasing EGL context because paused tid=" + getId());
                                }
                                if (z11 && h.c.b()) {
                                    this.f18961r.f();
                                    Log.i("GLThread", "terminating EGL because paused tid=" + getId());
                                }
                                if (!this.f18950e && !this.f18952g) {
                                    Log.i("GLThread", "noticed surfaceView surface lost tid=" + getId());
                                    if (this.f18954i) {
                                        j();
                                    }
                                    this.f18952g = true;
                                    this.f18951f = false;
                                    com.baidu.platform.a.a.f18588a.notifyAll();
                                }
                                if (this.f18950e && this.f18952g) {
                                    Log.i("GLThread", "noticed surfaceView surface acquired tid=" + getId());
                                    this.f18952g = false;
                                    com.baidu.platform.a.a.f18588a.notifyAll();
                                }
                                if (z18) {
                                    Log.i("GLThread", "sending render notification tid=" + getId());
                                    this.f18958o = true;
                                    com.baidu.platform.a.a.f18588a.notifyAll();
                                    z17 = false;
                                    z18 = false;
                                }
                                if (m()) {
                                    if (!this.f18953h) {
                                        if (z19) {
                                            z12 = z12;
                                            z19 = false;
                                        } else if (h.c.b(this)) {
                                            try {
                                                this.f18961r.a();
                                                this.f18953h = true;
                                                com.baidu.platform.a.a.f18588a.notifyAll();
                                                z12 = true;
                                            } catch (RuntimeException e10) {
                                                h.c.c(this);
                                                throw e10;
                                            }
                                        }
                                        if (this.f18953h && !this.f18954i) {
                                            this.f18954i = true;
                                            z13 = true;
                                            z14 = true;
                                            z16 = true;
                                        }
                                        if (this.f18954i) {
                                            if (this.f18960q) {
                                                i3 = this.k;
                                                i10 = this.f18955l;
                                                Log.i("GLThread", "noticing that we want render notification tid=" + getId());
                                                this.f18960q = false;
                                                z13 = true;
                                                z16 = true;
                                                z17 = true;
                                            }
                                            this.f18957n = false;
                                            com.baidu.platform.a.a.f18588a.notifyAll();
                                            break;
                                        }
                                    }
                                    z12 = z12;
                                    if (this.f18953h) {
                                        this.f18954i = true;
                                        z13 = true;
                                        z14 = true;
                                        z16 = true;
                                    }
                                    if (this.f18954i) {
                                        if (this.f18960q) {
                                            i3 = this.k;
                                            i10 = this.f18955l;
                                            Log.i("GLThread", "noticing that we want render notification tid=" + getId());
                                            this.f18960q = false;
                                            z13 = true;
                                            z16 = true;
                                            z17 = true;
                                        }
                                        this.f18957n = false;
                                        com.baidu.platform.a.a.f18588a.notifyAll();
                                        break;
                                    }
                                } else {
                                    z12 = z12;
                                }
                                Log.i("GLThread", "waiting tid=" + getId() + " mHaveEglContext: " + this.f18953h + " mHaveEglSurface: " + this.f18954i + " mPaused: " + this.f18949d + " mHasSurface: " + this.f18950e + " mSurfaceIsBad: " + this.f18951f + " mWaitingForSurface: " + this.f18952g + " mWidth: " + this.k + " mHeight: " + this.f18955l + " mRequestRender: " + this.f18957n + " mRenderMode: " + this.f18956m);
                                com.baidu.platform.a.a.f18588a.wait();
                                z12 = z12;
                                z13 = z13;
                                gl12 = gl12;
                            }
                        }
                        if (runnableRemove != null) {
                            break;
                        }
                        if (z13) {
                            Log.w("GLThread", "egl createSurface");
                            if (this.f18961r.b()) {
                                z13 = false;
                                if (z14) {
                                    GL10 gl13 = (GL10) this.f18961r.c();
                                    h.c.a(gl13);
                                    gl10 = gl13;
                                    z14 = false;
                                } else {
                                    gl10 = gl12;
                                }
                                if (z12) {
                                    Log.w("GLThread", "onSurfaceCreated");
                                    hVar3 = this.f18962s.get();
                                    if (hVar3 != null) {
                                        z10 = false;
                                        hVar3.f18925f.a(null, hVar3.getWidth(), hVar3.getHeight(), 0);
                                    } else {
                                        z10 = false;
                                    }
                                    z12 = z10;
                                } else {
                                    z13 = z13;
                                    z10 = false;
                                }
                                if (z16) {
                                    Log.w("GLThread", "onSurfaceChanged(" + i3 + ", " + i10 + ")");
                                    hVar2 = this.f18962s.get();
                                    if (hVar2 != null) {
                                        hVar2.f18925f.a(i3, i10);
                                    }
                                    z16 = z10;
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                hVar = this.f18962s.get();
                                if (hVar != null) {
                                    hVar.f18925f.a(gl10);
                                    fps = hVar.getFPS();
                                } else {
                                    fps = 60;
                                }
                                iD = this.f18961r.d();
                                if (iD == 12288) {
                                    if (z17) {
                                        z18 = true;
                                    }
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    if (fps < 60 || fps <= 0) {
                                        gl11 = gl10;
                                    } else {
                                        int i11 = 1000 / fps;
                                        gl11 = gl10;
                                        long j = ((long) i11) - (jCurrentTimeMillis2 - jCurrentTimeMillis);
                                        if (j > 1) {
                                            Object obj2 = com.baidu.platform.a.a.f18588a;
                                            synchronized (obj2) {
                                                obj2.wait(j);
                                            }
                                        }
                                    }
                                    gl12 = gl11;
                                    z14 = z14;
                                    z13 = z13;
                                } else if (iD != 12302) {
                                    e.a("GLThread", "eglSwapBuffers", iD);
                                    obj = com.baidu.platform.a.a.f18588a;
                                    synchronized (obj) {
                                        this.f18951f = true;
                                        obj.notifyAll();
                                    }
                                    if (z17) {
                                        z18 = true;
                                    }
                                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    if (fps < 60) {
                                        gl11 = gl10;
                                    } else {
                                        gl11 = gl10;
                                    }
                                    gl12 = gl11;
                                    z14 = z14;
                                    z13 = z13;
                                } else {
                                    Log.i("GLThread", "egl context lost tid=" + getId());
                                    z15 = true;
                                    if (z17) {
                                        z18 = true;
                                    }
                                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                                    if (fps < 60) {
                                        gl11 = gl10;
                                    } else {
                                        gl11 = gl10;
                                    }
                                    gl12 = gl11;
                                    z14 = z14;
                                    z13 = z13;
                                }
                            } else {
                                Object obj3 = com.baidu.platform.a.a.f18588a;
                                synchronized (obj3) {
                                    this.f18951f = true;
                                    obj3.notifyAll();
                                }
                                gl12 = gl12;
                            }
                        } else {
                            if (z14) {
                                GL10 gl14 = (GL10) this.f18961r.c();
                                h.c.a(gl14);
                                gl10 = gl14;
                                z14 = false;
                            } else {
                                gl10 = gl12;
                            }
                            if (z12) {
                                Log.w("GLThread", "onSurfaceCreated");
                                hVar3 = this.f18962s.get();
                                if (hVar3 != null) {
                                    z10 = false;
                                    hVar3.f18925f.a(null, hVar3.getWidth(), hVar3.getHeight(), 0);
                                } else {
                                    z10 = false;
                                }
                                z12 = z10;
                            } else {
                                z13 = z13;
                                z10 = false;
                            }
                            if (z16) {
                                Log.w("GLThread", "onSurfaceChanged(" + i3 + ", " + i10 + ")");
                                hVar2 = this.f18962s.get();
                                if (hVar2 != null) {
                                    hVar2.f18925f.a(i3, i10);
                                }
                                z16 = z10;
                            }
                            long jCurrentTimeMillis5 = System.currentTimeMillis();
                            hVar = this.f18962s.get();
                            if (hVar != null) {
                                hVar.f18925f.a(gl10);
                                fps = hVar.getFPS();
                            } else {
                                fps = 60;
                            }
                            iD = this.f18961r.d();
                            if (iD == 12288) {
                                if (z17) {
                                    z18 = true;
                                }
                                long jCurrentTimeMillis6 = System.currentTimeMillis();
                                if (fps < 60) {
                                    gl11 = gl10;
                                } else {
                                    gl11 = gl10;
                                }
                                gl12 = gl11;
                                z14 = z14;
                                z13 = z13;
                            } else if (iD != 12302) {
                                e.a("GLThread", "eglSwapBuffers", iD);
                                obj = com.baidu.platform.a.a.f18588a;
                                synchronized (obj) {
                                    this.f18951f = true;
                                    obj.notifyAll();
                                    if (z17) {
                                        z18 = true;
                                    }
                                    long jCurrentTimeMillis7 = System.currentTimeMillis();
                                    if (fps < 60) {
                                        gl11 = gl10;
                                    } else {
                                        gl11 = gl10;
                                    }
                                    gl12 = gl11;
                                    z14 = z14;
                                    z13 = z13;
                                }
                            } else {
                                Log.i("GLThread", "egl context lost tid=" + getId());
                                z15 = true;
                                if (z17) {
                                    z18 = true;
                                }
                                long jCurrentTimeMillis8 = System.currentTimeMillis();
                                if (fps < 60) {
                                    gl11 = gl10;
                                } else {
                                    gl11 = gl10;
                                }
                                gl12 = gl11;
                                z14 = z14;
                                z13 = z13;
                            }
                        }
                    } catch (Throwable th) {
                        synchronized (com.baidu.platform.a.a.f18588a) {
                            j();
                            k();
                            throw th;
                        }
                    }
                }
                runnableRemove.run();
                gl12 = gl12;
            }
        }

        private boolean m() {
            if (this.f18949d || !this.f18950e || this.f18951f || this.k <= 0 || this.f18955l <= 0) {
                return false;
            }
            return this.f18957n || this.f18956m == 1;
        }

        public int b() {
            int i3;
            synchronized (com.baidu.platform.a.a.f18588a) {
                i3 = this.f18956m;
            }
            return i3;
        }

        public void c() {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                this.f18957n = true;
                obj.notifyAll();
            }
        }

        public void d() {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                Log.i("GLThread", "surfaceCreated tid=" + getId());
                this.f18950e = true;
                obj.notifyAll();
                while (this.f18952g && !this.f18948b) {
                    try {
                        com.baidu.platform.a.a.f18588a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void e() {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                Log.i("GLThread", "surfaceDestroyed tid=" + getId());
                this.f18950e = false;
                obj.notifyAll();
                while (!this.f18952g && !this.f18948b) {
                    try {
                        com.baidu.platform.a.a.f18588a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void f() {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                Log.i("GLThread", "onPause tid=" + getId());
                this.c = true;
                obj.notifyAll();
                while (!this.f18948b && !this.f18949d) {
                    Log.i("Main thread", "onPause waiting for mPaused.");
                    try {
                        com.baidu.platform.a.a.f18588a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void g() {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                Log.i("GLThread", "onResume tid=" + getId());
                this.c = false;
                this.f18957n = true;
                this.f18958o = false;
                obj.notifyAll();
                while (!this.f18948b && this.f18949d && !this.f18958o) {
                    Log.i("Main thread", "onResume waiting for !mPaused.");
                    try {
                        com.baidu.platform.a.a.f18588a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void h() {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                this.f18947a = true;
                obj.notifyAll();
                while (!this.f18948b) {
                    try {
                        com.baidu.platform.a.a.f18588a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void i() {
            this.j = true;
            com.baidu.platform.a.a.f18588a.notifyAll();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            Log.i("GLThread", "starting tid=" + getId());
            try {
                l();
            } catch (InterruptedException unused) {
            } finally {
                h.c.a(this);
            }
        }

        public boolean a() {
            return this.f18953h && this.f18954i && m();
        }

        public void a(int i3) {
            if (i3 >= 0 && i3 <= 1) {
                Object obj = com.baidu.platform.a.a.f18588a;
                synchronized (obj) {
                    this.f18956m = i3;
                    obj.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("renderMode");
        }

        public void a(int i3, int i10) {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                this.k = i3;
                this.f18955l = i10;
                this.f18960q = true;
                this.f18957n = true;
                this.f18958o = false;
                obj.notifyAll();
                while (!this.f18948b && !this.f18949d && !this.f18958o && a()) {
                    Log.i("Main thread", "onWindowResize waiting for render complete from tid=" + getId());
                    try {
                        com.baidu.platform.a.a.f18588a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void a(Runnable runnable) {
            if (runnable != null) {
                Object obj = com.baidu.platform.a.a.f18588a;
                synchronized (obj) {
                    this.f18959p.add(runnable);
                    obj.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static String f18963a = "GLThreadManager";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Class f18964b;
        private static final Method c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f18965d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f18966e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f18967f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f18968g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f18969h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private f f18970i;

        static {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                f18964b = cls;
                Method declaredMethod = cls.getDeclaredMethod("getInt", String.class, Integer.TYPE);
                c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }

        private g() {
        }

        public void a(f fVar) {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                try {
                    Log.i("GLThread", "exiting tid=" + fVar.getId());
                    fVar.f18948b = true;
                    if (this.f18970i == fVar) {
                        this.f18970i = null;
                    }
                    obj.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public boolean b(f fVar) {
            f fVar2 = this.f18970i;
            if (fVar2 == fVar || fVar2 == null) {
                this.f18970i = fVar;
                com.baidu.platform.a.a.f18588a.notifyAll();
                return true;
            }
            c();
            if (this.f18968g) {
                return true;
            }
            f fVar3 = this.f18970i;
            if (fVar3 == null) {
                return false;
            }
            fVar3.i();
            return false;
        }

        public void c(f fVar) {
            if (this.f18970i == fVar) {
                this.f18970i = null;
            }
            com.baidu.platform.a.a.f18588a.notifyAll();
        }

        public /* synthetic */ g(com.baidu.platform.comapi.map.i iVar) {
            this();
        }

        private void c() {
            if (this.f18965d) {
                return;
            }
            try {
                this.f18966e = ((Integer) c.invoke(null, "ro.opengles.version", 0)).intValue();
            } catch (Exception unused) {
                this.f18966e = DataUtil.SIZE_64K;
            }
            if (this.f18966e >= 131072) {
                this.f18968g = true;
            }
            Log.w(f18963a, "checkGLESVersion mGLESVersion = " + this.f18966e + " mMultipleGLESContextsAllowed = " + this.f18968g);
            this.f18965d = true;
        }

        public boolean a() {
            boolean z10;
            synchronized (com.baidu.platform.a.a.f18588a) {
                z10 = this.f18969h;
            }
            return z10;
        }

        public boolean b() {
            boolean z10;
            synchronized (com.baidu.platform.a.a.f18588a) {
                c();
                z10 = !this.f18968g;
            }
            return z10;
        }

        public void a(GL10 gl10) {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                try {
                    if (!this.f18967f) {
                        c();
                        String strGlGetString = gl10.glGetString(7937);
                        if (this.f18966e < 131072) {
                            this.f18968g = !strGlGetString.startsWith("Q3Dimension MSM7500 ");
                            obj.notifyAll();
                        }
                        this.f18969h = !this.f18968g;
                        Log.w(f18963a, "checkGLDriver renderer = \"" + strGlGetString + "\" multipleContextsAllowed = " + this.f18968g + " mLimitedGLESContexts = " + this.f18969h);
                        this.f18967f = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0109h extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private StringBuilder f18971a = new StringBuilder();

        private void a() {
            if (this.f18971a.length() > 0) {
                StringBuilder sb2 = this.f18971a;
                sb2.delete(0, sb2.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i3, int i10) {
            for (int i11 = 0; i11 < i10; i11++) {
                char c = cArr[i3 + i11];
                if (c == '\n') {
                    a();
                } else {
                    this.f18971a.append(c);
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class i extends b {
        public i(boolean z10) {
            super(8, 8, 8, 0, z10 ? 16 : 0, 0);
        }
    }

    public h(Context context) {
        super(context);
        this.f18921a = 60;
        this.f18922b = new com.baidu.platform.comapi.map.i(this);
        this.f18923d = new WeakReference<>(this);
        b();
    }

    public Bitmap captureImageFromSurface(int i3, int i10, int i11, int i12, Object obj, Bitmap.Config config) {
        return a(i3, i10, i11, i12, (GL10) obj, config);
    }

    public void finalize() throws Throwable {
        try {
            f fVar = this.f18924e;
            if (fVar != null) {
                fVar.h();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.f18929l;
    }

    public int getFPS() {
        return this.f18921a;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f18931n;
    }

    public int getRenderMode() {
        return this.f18924e.b();
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Log.d("GLTextureView", "onAttachedToWindow reattach =" + this.f18926g);
        if (this.f18926g && this.f18925f != null) {
            f fVar = this.f18924e;
            int iB = fVar != null ? fVar.b() : 1;
            f fVar2 = new f(this.f18923d);
            this.f18924e = fVar2;
            if (iB != 1) {
                fVar2.a(iB);
            }
            this.f18924e.start();
        }
        this.f18926g = false;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        Log.d("GLTextureView", "onDetachedFromWindow");
        f fVar = this.f18924e;
        if (fVar != null) {
            fVar.h();
        }
        this.f18926g = true;
        super.onDetachedFromWindow();
    }

    public void onPause() {
        f fVar = this.f18924e;
        if (fVar != null) {
            fVar.f();
        }
    }

    public void onResume() {
        f fVar = this.f18924e;
        if (fVar != null) {
            fVar.g();
        }
    }

    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i10) {
        surfaceCreated(surfaceTexture);
        surfaceChanged(surfaceTexture, 0, i3, i10);
    }

    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        surfaceDestroyed(surfaceTexture);
        return true;
    }

    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i10) {
        surfaceChanged(surfaceTexture, 0, i3, i10);
    }

    public void queueEvent(Runnable runnable) {
        f fVar = this.f18924e;
        if (fVar != null) {
            fVar.a(runnable);
        }
    }

    public void requestRender() {
        f fVar = this.f18924e;
        if (fVar != null) {
            fVar.c();
        }
    }

    public void setDebugFlags(int i3) {
        this.f18929l = i3;
    }

    public void setEGLConfigChooser(GLSurfaceView.EGLConfigChooser eGLConfigChooser) {
        c();
        this.f18927h = eGLConfigChooser;
    }

    public void setEGLContextClientVersion(int i3) {
        c();
        this.f18930m = i3;
    }

    public void setEGLContextFactory(GLSurfaceView.EGLContextFactory eGLContextFactory) {
        c();
        this.f18928i = eGLContextFactory;
    }

    public void setEGLWindowSurfaceFactory(GLSurfaceView.EGLWindowSurfaceFactory eGLWindowSurfaceFactory) {
        c();
        this.j = eGLWindowSurfaceFactory;
    }

    public void setFPS(int i3) {
        this.f18921a = i3;
    }

    public void setGLWrapper(GLSurfaceView.GLWrapper gLWrapper) {
        this.k = gLWrapper;
    }

    public void setPreserveEGLContextOnPause(boolean z10) {
        this.f18931n = z10;
    }

    public void setRenderMode(int i3) {
        this.f18924e.a(i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.baidu.platform.comapi.map.h] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public void setRenderer(ap apVar) {
        ?? r3;
        c();
        if (this.f18927h == null) {
            r3 = 8;
            try {
                try {
                    if (com.baidu.platform.comapi.util.h.a(8, 8, 8, 0, 24, 8)) {
                        h hVar = this;
                        hVar.setEGLConfigChooser(8, 8, 8, 0, 24, 8);
                        r3 = hVar;
                    } else {
                        r3 = this;
                        setEGLConfigChooser(true);
                    }
                } catch (IllegalArgumentException unused) {
                    setEGLConfigChooser(true);
                }
            } catch (IllegalArgumentException unused2) {
                r3 = this;
            }
        } else {
            r3 = this;
        }
        com.baidu.platform.comapi.map.i iVar = null;
        if (r3.f18928i == null) {
            r3.f18928i = new c(this, iVar);
        }
        if (r3.j == null) {
            r3.j = new d(iVar);
        }
        r3.f18925f = apVar;
        f fVar = new f(r3.f18923d);
        r3.f18924e = fVar;
        fVar.start();
    }

    public void surfaceChanged(SurfaceTexture surfaceTexture, int i3, int i10, int i11) {
        f fVar = this.f18924e;
        if (fVar != null) {
            fVar.a(i10, i11);
        }
    }

    public void surfaceCreated(SurfaceTexture surfaceTexture) {
        f fVar = this.f18924e;
        if (fVar != null) {
            fVar.d();
        }
    }

    public void surfaceDestroyed(SurfaceTexture surfaceTexture) {
        f fVar = this.f18924e;
        if (fVar != null) {
            fVar.e();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class c implements GLSurfaceView.EGLContextFactory {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f18941b;

        private c() {
            this.f18941b = 12440;
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.f18941b, h.this.f18930m, 12344};
            if (h.this.f18930m == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            Log.i("DefaultContextFactory", "tid=" + Thread.currentThread().getId());
            e.a("eglDestroyContex", egl10.eglGetError());
        }

        public /* synthetic */ c(h hVar, com.baidu.platform.comapi.map.i iVar) {
            this();
        }
    }

    private void b() {
        setSurfaceTextureListener(this);
        addOnLayoutChangeListener(this.f18922b);
    }

    private void c() {
        if (this.f18924e != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    private Bitmap a(int i3, int i10, int i11, int i12, GL10 gl10, Bitmap.Config config) {
        int i13 = i11 * i12;
        int[] iArr = new int[i13];
        int[] iArr2 = new int[i13];
        IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
        intBufferWrap.position(0);
        try {
            gl10.glReadPixels(i3, i10, i11, i12, 6408, 5121, intBufferWrap);
            for (int i14 = 0; i14 < i12; i14++) {
                int i15 = i14 * i11;
                int i16 = ((i12 - i14) - 1) * i11;
                for (int i17 = 0; i17 < i11; i17++) {
                    int i18 = iArr[i15 + i17];
                    iArr2[i16 + i17] = (i18 & (-16711936)) | ((i18 << 16) & 16711680) | ((i18 >> 16) & 255);
                }
            }
            if (config == null) {
                return Bitmap.createBitmap(iArr2, i11, i12, Bitmap.Config.ARGB_8888);
            }
            return Bitmap.createBitmap(iArr2, i11, i12, config);
        } catch (GLException unused) {
            return null;
        } catch (OutOfMemoryError e10) {
            Log.e("OutOfMemoryError", " createBitmap cause OutOfMemoryError : " + e10.getMessage());
            return null;
        }
    }

    public void setEGLConfigChooser(boolean z10) {
        setEGLConfigChooser(new i(z10));
    }

    public void setEGLConfigChooser(int i3, int i10, int i11, int i12, int i13, int i14) {
        setEGLConfigChooser(new b(i3, i10, i11, i12, i13, i14));
    }

    public h(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18921a = 60;
        this.f18922b = new com.baidu.platform.comapi.map.i(this);
        this.f18923d = new WeakReference<>(this);
        b();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b extends a {
        protected int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f18934d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected int f18935e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected int f18936f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected int f18937g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected int f18938h;
        private int[] j;

        public b(int i3, int i10, int i11, int i12, int i13, int i14) {
            super(new int[]{12324, i3, 12323, i10, 12322, i11, 12321, i12, 12325, i13, 12326, i14, 12344});
            this.j = new int[1];
            this.c = i3;
            this.f18934d = i10;
            this.f18935e = i11;
            this.f18936f = i12;
            this.f18937g = i13;
            this.f18938h = i14;
        }

        @Override // com.baidu.platform.comapi.map.h.a
        public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            int i3 = 0;
            while (i3 < length) {
                EGLConfig eGLConfig = eGLConfigArr[i3];
                EGL10 egl11 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                int iA = a(egl11, eGLDisplay2, eGLConfig, 12325, 0);
                int iA2 = a(egl11, eGLDisplay2, eGLConfig, 12326, 0);
                if (iA >= this.f18937g && iA2 >= this.f18938h) {
                    int iA3 = a(egl11, eGLDisplay2, eGLConfig, 12324, 0);
                    int iA4 = a(egl11, eGLDisplay2, eGLConfig, 12323, 0);
                    int iA5 = a(egl11, eGLDisplay2, eGLConfig, 12322, 0);
                    int iA6 = a(egl11, eGLDisplay2, eGLConfig, 12321, 0);
                    if (iA3 == this.c && iA4 == this.f18934d && iA5 == this.f18935e && iA6 == this.f18936f) {
                        return eGLConfig;
                    }
                }
                i3++;
                egl10 = egl11;
                eGLDisplay = eGLDisplay2;
            }
            return null;
        }

        private int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i3, int i10) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i3, this.j) ? this.j[0] : i10;
        }
    }

    public h(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f18921a = 60;
        this.f18922b = new com.baidu.platform.comapi.map.i(this);
        this.f18923d = new WeakReference<>(this);
        b();
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
