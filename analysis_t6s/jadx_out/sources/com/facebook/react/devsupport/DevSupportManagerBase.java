package com.facebook.react.devsupport;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.hardware.SensorManager;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.fbreact.specs.NativeRedBoxSpec;
import com.facebook.react.R;
import com.facebook.react.bridge.DefaultJSExceptionHandler;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.DebugServerException;
import com.facebook.react.common.JavascriptException;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.common.ShakeDetector;
import com.facebook.react.common.SurfaceDelegate;
import com.facebook.react.common.SurfaceDelegateFactory;
import com.facebook.react.devsupport.interfaces.BundleLoadCallback;
import com.facebook.react.devsupport.interfaces.DebuggerFrontendPanelName;
import com.facebook.react.devsupport.interfaces.DevBundleDownloadListener;
import com.facebook.react.devsupport.interfaces.DevLoadingViewManager;
import com.facebook.react.devsupport.interfaces.DevOptionHandler;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.devsupport.interfaces.ErrorCustomizer;
import com.facebook.react.devsupport.interfaces.ErrorType;
import com.facebook.react.devsupport.interfaces.PackagerStatusCallback;
import com.facebook.react.devsupport.interfaces.PausedInDebuggerOverlayManager;
import com.facebook.react.devsupport.interfaces.RedBoxHandler;
import com.facebook.react.devsupport.interfaces.StackFrame;
import com.facebook.react.devsupport.interfaces.TracingState;
import com.facebook.react.devsupport.interfaces.TracingStateProvider;
import com.facebook.react.devsupport.perfmonitor.PerfMonitorDevHelper;
import com.facebook.react.devsupport.perfmonitor.PerfMonitorInspectorTarget;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import com.facebook.react.modules.core.RCTNativeAppEventEmitter;
import com.facebook.react.modules.debug.interfaces.DeveloperSettings;
import com.facebook.react.packagerconnection.RequestHandler;
import com.facebook.react.uimanager.ViewProps;
import com.quick.qt.analytics.pro.az;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Regex;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\b&\u0018\u0000 \u0087\u00022\u00020\u0001:\u0004\u0088\u0002\u0087\u0002By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001f\u001a\u00020\u001e2\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010#\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J+\u0010-\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010\u00062\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020\u000eH\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u001e2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J;\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020504032\u0018\u00106\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u0002050403H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u001eH\u0016¢\u0006\u0004\b9\u0010:J\u0019\u0010=\u001a\u0004\u0018\u00010<2\u0006\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010>J\u0019\u0010@\u001a\u00020\u001e2\b\u0010?\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u001eH\u0016¢\u0006\u0004\bB\u0010:J\u0017\u0010E\u001a\u00020\u001e2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u001e2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bG\u0010FJ\u000f\u0010H\u001a\u00020\bH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u001eH\u0016¢\u0006\u0004\bJ\u0010:J\u000f\u0010K\u001a\u00020\u001eH\u0005¢\u0006\u0004\bK\u0010:J\u000f\u0010L\u001a\u00020\u001eH\u0005¢\u0006\u0004\bL\u0010:J\u001d\u0010P\u001a\u00020\u001e2\u0006\u0010M\u001a\u00020\u00062\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u001e2\u0006\u0010O\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJ!\u0010X\u001a\u0004\u0018\u00010V2\u0006\u0010U\u001a\u00020\u00062\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\bX\u0010YJ\u001f\u0010\\\u001a\u00020\u001e2\u0006\u0010Z\u001a\u00020\u00062\u0006\u0010O\u001a\u00020[H\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u001eH\u0016¢\u0006\u0004\b^\u0010:J\u000f\u0010_\u001a\u00020\u001eH\u0016¢\u0006\u0004\b_\u0010:J\u0017\u0010a\u001a\u00020\u001e2\u0006\u0010`\u001a\u00020\bH\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020\u001e2\u0006\u0010c\u001a\u00020\bH\u0016¢\u0006\u0004\bd\u0010bJ\u000f\u0010e\u001a\u00020\u001eH\u0016¢\u0006\u0004\be\u0010:J\u0017\u0010h\u001a\u00020\u001e2\u0006\u0010g\u001a\u00020fH\u0016¢\u0006\u0004\bh\u0010iJ\u0019\u0010l\u001a\u0004\u0018\u00010k2\u0006\u0010j\u001a\u00020\u0006H\u0016¢\u0006\u0004\bl\u0010mJ\u0019\u0010o\u001a\u00020\u001e2\b\u0010n\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bo\u0010pJ\u001f\u0010s\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010r\u001a\u00020qH\u0016¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u001eH\u0016¢\u0006\u0004\bu\u0010:J\u001f\u0010x\u001a\u00020\u001e2\u0006\u0010v\u001a\u00020\u00062\u0006\u0010w\u001a\u00020\u0006H\u0016¢\u0006\u0004\bx\u0010yJ\u0019\u0010~\u001a\u00020\u001e2\b\u0010{\u001a\u0004\u0018\u00010zH\u0000¢\u0006\u0004\b|\u0010}J\u001b\u0010\u007f\u001a\u00020\u001e2\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001cH\u0002¢\u0006\u0004\b\u007f\u0010 J\u0011\u0010\u0080\u0001\u001a\u00020\u001eH\u0002¢\u0006\u0005\b\u0080\u0001\u0010:J=\u0010\u0084\u0001\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010\u00062\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u000205042\u0006\u0010,\u001a\u00020\u000e2\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001b\u0010\u0086\u0001\u001a\u00020\u001e2\b\u0010D\u001a\u0004\u0018\u00010CH\u0002¢\u0006\u0005\b\u0086\u0001\u0010FJ\u001a\u0010\u0088\u0001\u001a\u00020\u001e2\u0007\u0010\u0087\u0001\u001a\u00020\u0006H\u0003¢\u0006\u0005\b\u0088\u0001\u0010pJ\u001a\u0010\u0089\u0001\u001a\u00020\u001e2\u0007\u0010\u0087\u0001\u001a\u00020\u0006H\u0003¢\u0006\u0005\b\u0089\u0001\u0010pJ\u0011\u0010\u008a\u0001\u001a\u00020\u001eH\u0003¢\u0006\u0005\b\u008a\u0001\u0010:J=\u0010\u008b\u0001\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010\u00062\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u000205042\u0006\u0010,\u001a\u00020\u000e2\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u0085\u0001J\u001e\u0010\u008d\u0001\u001a\u00020\u001e2\u000b\u0010\u008c\u0001\u001a\u00060\u001bj\u0002`\u001cH\u0002¢\u0006\u0005\b\u008d\u0001\u0010 J\u0011\u0010\u008e\u0001\u001a\u00020\u001eH\u0002¢\u0006\u0005\b\u008e\u0001\u0010:J8\u0010\u0095\u0001\u001a\u00020\u001e2\u0007\u0010\u008f\u0001\u001a\u00020\u00022\b\u0010\u0091\u0001\u001a\u00030\u0090\u00012\b\u0010\u0093\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0094\u0001\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001d\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\u000f\n\u0005\b\u0003\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001a\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u000f\n\u0005\b\u0005\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068G¢\u0006\u000f\n\u0005\b\u0007\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001f\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u000b\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R\u0017\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010£\u0001R#\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010¤\u0001R\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010¥\u0001R)\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0016\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0018\u0010«\u0001R-\u0010¬\u0001\u001a\u0004\u0018\u00010C2\b\u0010w\u001a\u0004\u0018\u00010C8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001R\u001d\u0010±\u0001\u001a\u00030°\u00018\u0006¢\u0006\u0010\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001R\u001d\u0010¶\u0001\u001a\u00030µ\u00018\u0006¢\u0006\u0010\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R*\u0010º\u0001\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bº\u0001\u0010\u009d\u0001\u001a\u0006\b»\u0001\u0010\u009f\u0001\"\u0005\b¼\u0001\u0010pR1\u0010½\u0001\u001a\n\u0012\u0004\u0012\u000205\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R,\u0010Ã\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001R)\u0010É\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R\u0018\u0010Ð\u0001\u001a\u00030Ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u0018\u0010Ò\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R5\u0010Ö\u0001\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020&0Ô\u0001j\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020&`Õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0017\u0010Ø\u0001\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u0017\u0010Ú\u0001\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Ù\u0001R\u0018\u0010Ü\u0001\u001a\u00030Û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u001b\u0010Þ\u0001\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u001c\u0010á\u0001\u001a\u0005\u0018\u00010à\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u001c\u0010ä\u0001\u001a\u0005\u0018\u00010ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u0019\u0010æ\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u0019\u0010è\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010Ê\u0001R\u0019\u0010é\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010ç\u0001R\u0019\u0010ê\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010ç\u0001R\u0019\u0010ë\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010ç\u0001R\u0019\u0010ì\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010ç\u0001R\u001e\u0010î\u0001\u001a\t\u0012\u0004\u0012\u00020/0í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0019\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bg\u0010ð\u0001R\u001c\u0010ò\u0001\u001a\u0005\u0018\u00010ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u001b\u0010ô\u0001\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u0017\u0010÷\u0001\u001a\u00020\u00068$X¤\u0004¢\u0006\b\u001a\u0006\bö\u0001\u0010\u009f\u0001R\u001a\u0010û\u0001\u001a\u0005\u0018\u00010ø\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bù\u0001\u0010ú\u0001R(\u0010þ\u0001\u001a\u00020\b2\u0007\u0010ë\u0001\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bü\u0001\u0010I\"\u0005\bý\u0001\u0010bR\u0017\u0010\u0080\u0002\u001a\u00020\u00068VX\u0096\u0004¢\u0006\b\u001a\u0006\bÿ\u0001\u0010\u009f\u0001R\u0017\u0010\u0082\u0002\u001a\u00020\u00068VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0081\u0002\u0010\u009f\u0001R\u0017\u0010\u0084\u0002\u001a\u00020\u00068VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0083\u0002\u0010\u009f\u0001R\u0019\u0010\u0086\u0002\u001a\u0004\u0018\u00010\u00068BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0085\u0002\u0010\u009f\u0001¨\u0006\u0089\u0002"}, d2 = {"Lcom/facebook/react/devsupport/DevSupportManagerBase;", "Lcom/facebook/react/devsupport/interfaces/DevSupportManager;", "Landroid/content/Context;", "applicationContext", "Lcom/facebook/react/devsupport/ReactInstanceDevHelper;", "reactInstanceDevHelper", "", "jsAppBundleName", "", "enableOnCreate", "Lcom/facebook/react/devsupport/interfaces/RedBoxHandler;", "redBoxHandler", "Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;", "devBundleDownloadListener", "", "minNumShakes", "", "Lcom/facebook/react/packagerconnection/RequestHandler;", "customPackagerCommandHandlers", "Lcom/facebook/react/common/SurfaceDelegateFactory;", "surfaceDelegateFactory", "Lcom/facebook/react/devsupport/interfaces/DevLoadingViewManager;", "devLoadingViewManager", "Lcom/facebook/react/devsupport/interfaces/PausedInDebuggerOverlayManager;", "pausedInDebuggerOverlayManager", "<init>", "(Landroid/content/Context;Lcom/facebook/react/devsupport/ReactInstanceDevHelper;Ljava/lang/String;ZLcom/facebook/react/devsupport/interfaces/RedBoxHandler;Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;ILjava/util/Map;Lcom/facebook/react/common/SurfaceDelegateFactory;Lcom/facebook/react/devsupport/interfaces/DevLoadingViewManager;Lcom/facebook/react/devsupport/interfaces/PausedInDebuggerOverlayManager;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "Lkotlin/m;", "handleException", "(Ljava/lang/Exception;)V", "message", "", "showNewJavaError", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "optionName", "Lcom/facebook/react/devsupport/interfaces/DevOptionHandler;", "optionHandler", "addCustomDevOption", "(Ljava/lang/String;Lcom/facebook/react/devsupport/interfaces/DevOptionHandler;)V", "Lcom/facebook/react/bridge/ReadableArray;", "details", "errorCookie", "showNewJSError", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;I)V", "Lcom/facebook/react/devsupport/interfaces/ErrorCustomizer;", "errorCustomizer", "registerErrorCustomizer", "(Lcom/facebook/react/devsupport/interfaces/ErrorCustomizer;)V", "Landroid/util/Pair;", "", "Lcom/facebook/react/devsupport/interfaces/StackFrame;", "errorInfo", "processErrorCustomizers", "(Landroid/util/Pair;)Landroid/util/Pair;", "hideRedboxDialog", "()V", "appKey", "Landroid/view/View;", "createRootView", "(Ljava/lang/String;)Landroid/view/View;", "rootView", "destroyRootView", "(Landroid/view/View;)V", "showDevOptionsDialog", "Lcom/facebook/react/bridge/ReactContext;", "reactContext", "onNewReactContextCreated", "(Lcom/facebook/react/bridge/ReactContext;)V", "onReactInstanceDestroyed", "hasUpToDateJSBundleInCache", "()Z", "reloadSettings", "showDevLoadingViewForRemoteJSEnabled", "hideDevLoadingView", "bundlePath", "Lcom/facebook/react/devsupport/DevSupportManagerBase$CallbackWithBundleLoader;", "callback", "fetchSplitBundleAndCreateBundleLoader", "(Ljava/lang/String;Lcom/facebook/react/devsupport/DevSupportManagerBase$CallbackWithBundleLoader;)V", "Lcom/facebook/react/devsupport/interfaces/PackagerStatusCallback;", "isPackagerRunning", "(Lcom/facebook/react/devsupport/interfaces/PackagerStatusCallback;)V", "resourceURL", "Ljava/io/File;", "outputFile", "downloadBundleResourceFromUrlSync", "(Ljava/lang/String;Ljava/io/File;)Ljava/io/File;", "bundleURL", "Lcom/facebook/react/devsupport/interfaces/BundleLoadCallback;", "reloadJSFromServer", "(Ljava/lang/String;Lcom/facebook/react/devsupport/interfaces/BundleLoadCallback;)V", "startInspector", "stopInspector", "isHotModuleReplacementEnabled", "setHotModuleReplacementEnabled", "(Z)V", "isFpsDebugEnabled", "setFpsDebugEnabled", "toggleElementInspector", "Lcom/facebook/react/devsupport/interfaces/DevSupportManager$PackagerLocationCustomizer;", "packagerLocationCustomizer", "setPackagerLocationCustomizer", "(Lcom/facebook/react/devsupport/interfaces/DevSupportManager$PackagerLocationCustomizer;)V", "moduleName", "Lcom/facebook/react/common/SurfaceDelegate;", "createSurfaceDelegate", "(Ljava/lang/String;)Lcom/facebook/react/common/SurfaceDelegate;", "panel", "openDebugger", "(Ljava/lang/String;)V", "Lcom/facebook/react/devsupport/interfaces/DevSupportManager$PausedInDebuggerOverlayCommandListener;", "listener", "showPausedInDebuggerOverlay", "(Ljava/lang/String;Lcom/facebook/react/devsupport/interfaces/DevSupportManager$PausedInDebuggerOverlayCommandListener;)V", "hidePausedInDebuggerOverlay", "name", TmpConstant.PROPERTY_VALUE, "setAdditionalOptionForPackager", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/facebook/react/devsupport/interfaces/TracingStateProvider;", com.quick.qt.analytics.pro.j.ag, "setTracingStateProvider$ReactAndroid_release", "(Lcom/facebook/react/devsupport/interfaces/TracingStateProvider;)V", "setTracingStateProvider", "logJSException", "hideDevOptionsDialog", StackTraceHelper.STACK_KEY, "Lcom/facebook/react/devsupport/interfaces/ErrorType;", "errorType", "showNewError", "(Ljava/lang/String;[Lcom/facebook/react/devsupport/interfaces/StackFrame;ILcom/facebook/react/devsupport/interfaces/ErrorType;)V", "resetCurrentContext", "bundleUrl", "showDevLoadingViewForUrl", "showSplitBundleDevLoadingView", "hideSplitBundleDevLoadingView", "updateLastErrorInfo", "cause", "reportBundleLoadingFailure", "reload", com.quick.qt.analytics.pro.j.al, "Landroid/content/BroadcastReceiver;", "receiver", "Landroid/content/IntentFilter;", ViewProps.FILTER, "exported", "compatRegisterReceiver", "(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Z)V", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "Lcom/facebook/react/devsupport/ReactInstanceDevHelper;", "getReactInstanceDevHelper", "()Lcom/facebook/react/devsupport/ReactInstanceDevHelper;", "Ljava/lang/String;", "getJSAppBundleName", "()Ljava/lang/String;", "Lcom/facebook/react/devsupport/interfaces/RedBoxHandler;", "getRedBoxHandler", "()Lcom/facebook/react/devsupport/interfaces/RedBoxHandler;", "Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;", "Ljava/util/Map;", "Lcom/facebook/react/common/SurfaceDelegateFactory;", "Lcom/facebook/react/devsupport/interfaces/DevLoadingViewManager;", "getDevLoadingViewManager", "()Lcom/facebook/react/devsupport/interfaces/DevLoadingViewManager;", "setDevLoadingViewManager", "(Lcom/facebook/react/devsupport/interfaces/DevLoadingViewManager;)V", "Lcom/facebook/react/devsupport/interfaces/PausedInDebuggerOverlayManager;", "currentReactContext", "Lcom/facebook/react/bridge/ReactContext;", "getCurrentReactContext", "()Lcom/facebook/react/bridge/ReactContext;", "Lcom/facebook/react/modules/debug/interfaces/DeveloperSettings;", "devSettings", "Lcom/facebook/react/modules/debug/interfaces/DeveloperSettings;", "getDevSettings", "()Lcom/facebook/react/modules/debug/interfaces/DeveloperSettings;", "Lcom/facebook/react/devsupport/DevServerHelper;", "devServerHelper", "Lcom/facebook/react/devsupport/DevServerHelper;", "getDevServerHelper", "()Lcom/facebook/react/devsupport/DevServerHelper;", "lastErrorTitle", "getLastErrorTitle", "setLastErrorTitle", "lastErrorStack", "[Lcom/facebook/react/devsupport/interfaces/StackFrame;", "getLastErrorStack", "()[Lcom/facebook/react/devsupport/interfaces/StackFrame;", "setLastErrorStack", "([Lcom/facebook/react/devsupport/interfaces/StackFrame;)V", "lastErrorType", "Lcom/facebook/react/devsupport/interfaces/ErrorType;", "getLastErrorType", "()Lcom/facebook/react/devsupport/interfaces/ErrorType;", "setLastErrorType", "(Lcom/facebook/react/devsupport/interfaces/ErrorType;)V", "lastErrorCookie", "I", "getLastErrorCookie", "()I", "setLastErrorCookie", "(I)V", "Lcom/facebook/react/common/ShakeDetector;", "shakeDetector", "Lcom/facebook/react/common/ShakeDetector;", "reloadAppBroadcastReceiver", "Landroid/content/BroadcastReceiver;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "customDevOptions", "Ljava/util/LinkedHashMap;", "jsBundleDownloadedFile", "Ljava/io/File;", "jsSplitBundlesDir", "Lcom/facebook/react/bridge/DefaultJSExceptionHandler;", "defaultJSExceptionHandler", "Lcom/facebook/react/bridge/DefaultJSExceptionHandler;", "redBoxSurfaceDelegate", "Lcom/facebook/react/common/SurfaceDelegate;", "Landroid/app/AlertDialog;", "devOptionsDialog", "Landroid/app/AlertDialog;", "Lcom/facebook/react/devsupport/DebugOverlayController;", "debugOverlayController", "Lcom/facebook/react/devsupport/DebugOverlayController;", "devLoadingViewVisible", "Z", "pendingJSSplitBundleRequests", "isReceiverRegistered", "isShakeDetectorStarted", "isDevSupportEnabled", "isPackagerConnected", "", "errorCustomizers", "Ljava/util/List;", "Lcom/facebook/react/devsupport/interfaces/DevSupportManager$PackagerLocationCustomizer;", "Lcom/facebook/react/devsupport/PerfMonitorOverlayViewManager;", "perfMonitorOverlayManager", "Lcom/facebook/react/devsupport/PerfMonitorOverlayViewManager;", "tracingStateProvider", "Lcom/facebook/react/devsupport/interfaces/TracingStateProvider;", "getUniqueTag", "uniqueTag", "Landroid/app/Activity;", "getCurrentActivity", "()Landroid/app/Activity;", "currentActivity", "getDevSupportEnabled", "setDevSupportEnabled", "devSupportEnabled", "getSourceMapUrl", "sourceMapUrl", "getSourceUrl", "sourceUrl", "getDownloadedJSBundleFile", "downloadedJSBundleFile", "getJSExecutorDescription", "jSExecutorDescription", "Companion", "CallbackWithBundleLoader", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class DevSupportManagerBase implements DevSupportManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EXOPACKAGE_LOCATION_FORMAT = "/data/local/tmp/exopackage/%s//secondary-dex";
    private static final int JAVA_ERROR_COOKIE = -1;
    private static final int JSEXCEPTION_ERROR_COOKIE = -1;
    private static final String RELOAD_APP_ACTION_SUFFIX = ".RELOAD_APP_ACTION";
    private final Context applicationContext;
    private ReactContext currentReactContext;
    private final LinkedHashMap<String, DevOptionHandler> customDevOptions;
    private final Map<String, RequestHandler> customPackagerCommandHandlers;
    private DebugOverlayController debugOverlayController;
    private final DefaultJSExceptionHandler defaultJSExceptionHandler;
    private final DevBundleDownloadListener devBundleDownloadListener;
    private DevLoadingViewManager devLoadingViewManager;
    private boolean devLoadingViewVisible;
    private AlertDialog devOptionsDialog;
    private final DevServerHelper devServerHelper;
    private final DeveloperSettings devSettings;
    private final List<ErrorCustomizer> errorCustomizers;
    private boolean isDevSupportEnabled;
    private boolean isPackagerConnected;
    private boolean isReceiverRegistered;
    private boolean isShakeDetectorStarted;
    private final String jsAppBundleName;
    private final File jsBundleDownloadedFile;
    private final File jsSplitBundlesDir;
    private int lastErrorCookie;
    private StackFrame[] lastErrorStack;
    private String lastErrorTitle;
    private ErrorType lastErrorType;
    private DevSupportManager.PackagerLocationCustomizer packagerLocationCustomizer;
    private PausedInDebuggerOverlayManager pausedInDebuggerOverlayManager;
    private int pendingJSSplitBundleRequests;
    private PerfMonitorOverlayViewManager perfMonitorOverlayManager;
    private final ReactInstanceDevHelper reactInstanceDevHelper;
    private final RedBoxHandler redBoxHandler;
    private SurfaceDelegate redBoxSurfaceDelegate;
    private final BroadcastReceiver reloadAppBroadcastReceiver;
    private final ShakeDetector shakeDetector;
    private final SurfaceDelegateFactory surfaceDelegateFactory;
    private TracingStateProvider tracingStateProvider;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/devsupport/DevSupportManagerBase$CallbackWithBundleLoader;", "", "Lcom/facebook/react/bridge/JSBundleLoader;", "bundleLoader", "Lkotlin/m;", "onSuccess", "(Lcom/facebook/react/bridge/JSBundleLoader;)V", "", "url", "", "cause", "onError", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface CallbackWithBundleLoader {
        void onError(String url, Throwable cause);

        void onSuccess(JSBundleLoader bundleLoader);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/facebook/react/devsupport/DevSupportManagerBase$Companion;", "", "<init>", "()V", "JAVA_ERROR_COOKIE", "", "JSEXCEPTION_ERROR_COOKIE", "RELOAD_APP_ACTION_SUFFIX", "", "EXOPACKAGE_LOCATION_FORMAT", "getReloadAppAction", com.quick.qt.analytics.pro.j.al, "Landroid/content/Context;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getReloadAppAction(Context context) {
            return androidx.compose.foundation.text.o.m(context.getPackageName(), DevSupportManagerBase.RELOAD_APP_ACTION_SUFFIX);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TracingState.values().length];
            try {
                iArr[TracingState.ENABLEDINBACKGROUNDMODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TracingState.ENABLEDINCDPMODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TracingState.DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.DevSupportManagerBase$reload$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u001d\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/facebook/react/devsupport/DevSupportManagerBase$reload$1", "Lcom/facebook/react/devsupport/DevServerHelper$PackagerCommandListener;", "Lkotlin/m;", "onPackagerConnected", "()V", "onPackagerDisconnected", "onPackagerReloadCommand", "onPackagerDevMenuCommand", "", "", "Lcom/facebook/react/packagerconnection/RequestHandler;", "customCommandHandlers", "()Ljava/util/Map;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements DevServerHelper.PackagerCommandListener {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onPackagerDevMenuCommand$lambda$1(DevSupportManagerBase devSupportManagerBase) {
            devSupportManagerBase.showDevOptionsDialog();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onPackagerReloadCommand$lambda$0(DevSupportManagerBase devSupportManagerBase) {
            devSupportManagerBase.handleReloadJS();
        }

        @Override // com.facebook.react.devsupport.DevServerHelper.PackagerCommandListener
        public Map<String, RequestHandler> customCommandHandlers() {
            return DevSupportManagerBase.this.customPackagerCommandHandlers;
        }

        @Override // com.facebook.react.devsupport.DevServerHelper.PackagerCommandListener
        public void onPackagerConnected() {
            DevSupportManagerBase.this.isPackagerConnected = true;
            PerfMonitorOverlayViewManager perfMonitorOverlayViewManager = DevSupportManagerBase.this.perfMonitorOverlayManager;
            if (perfMonitorOverlayViewManager != null) {
                perfMonitorOverlayViewManager.enable();
            }
        }

        @Override // com.facebook.react.devsupport.DevServerHelper.PackagerCommandListener
        public void onPackagerDevMenuCommand() {
            UiThreadUtil.runOnUiThread(new k(DevSupportManagerBase.this, 6));
        }

        @Override // com.facebook.react.devsupport.DevServerHelper.PackagerCommandListener
        public void onPackagerDisconnected() {
            DevSupportManagerBase.this.isPackagerConnected = false;
        }

        @Override // com.facebook.react.devsupport.DevServerHelper.PackagerCommandListener
        public void onPackagerReloadCommand() {
            if (!InspectorFlags.getFuseboxEnabled()) {
                DevSupportManagerBase.this.getDevServerHelper().disableDebugger();
            }
            UiThreadUtil.runOnUiThread(new k(DevSupportManagerBase.this, 5));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DevSupportManagerBase(Context applicationContext, ReactInstanceDevHelper reactInstanceDevHelper, String str, boolean z10, RedBoxHandler redBoxHandler, DevBundleDownloadListener devBundleDownloadListener, int i3, Map<String, ? extends RequestHandler> map, SurfaceDelegateFactory surfaceDelegateFactory, DevLoadingViewManager devLoadingViewManager, PausedInDebuggerOverlayManager pausedInDebuggerOverlayManager) {
        kotlin.jvm.internal.h.g(applicationContext, "applicationContext");
        kotlin.jvm.internal.h.g(reactInstanceDevHelper, "reactInstanceDevHelper");
        this.applicationContext = applicationContext;
        this.reactInstanceDevHelper = reactInstanceDevHelper;
        this.jsAppBundleName = str;
        this.redBoxHandler = redBoxHandler;
        this.devBundleDownloadListener = devBundleDownloadListener;
        this.customPackagerCommandHandlers = map;
        this.surfaceDelegateFactory = surfaceDelegateFactory;
        this.devLoadingViewManager = devLoadingViewManager;
        this.pausedInDebuggerOverlayManager = pausedInDebuggerOverlayManager;
        DevInternalSettings devInternalSettings = new DevInternalSettings(applicationContext, new DevInternalSettings.Listener() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$devSettings$1
            @Override // com.facebook.react.devsupport.DevInternalSettings.Listener
            public void onInternalSettingsChanged() {
                this.this$0.reloadSettings();
            }
        });
        this.devSettings = devInternalSettings;
        this.devServerHelper = new DevServerHelper(devInternalSettings, applicationContext, devInternalSettings.getPackagerConnectionSettings());
        this.shakeDetector = new ShakeDetector(new j(this, 1), i3);
        this.reloadAppBroadcastReceiver = new BroadcastReceiver() { // from class: com.facebook.react.devsupport.DevSupportManagerBase$reloadAppBroadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                kotlin.jvm.internal.h.g(context, "context");
                kotlin.jvm.internal.h.g(intent, "intent");
                if (kotlin.jvm.internal.h.b(DevSupportManagerBase.INSTANCE.getReloadAppAction(context), intent.getAction())) {
                    this.this$0.handleReloadJS();
                }
            }
        };
        this.customDevOptions = new LinkedHashMap<>();
        this.defaultJSExceptionHandler = new DefaultJSExceptionHandler();
        this.errorCustomizers = new ArrayList();
        String uniqueTag = getUniqueTag();
        this.jsBundleDownloadedFile = new File(applicationContext.getFilesDir(), androidx.compose.foundation.text.o.m(uniqueTag, "ReactNativeDevBundle.js"));
        String lowerCase = uniqueTag.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
        File dir = applicationContext.getDir(lowerCase.concat("_dev_js_split_bundles"), 0);
        kotlin.jvm.internal.h.f(dir, "getDir(...)");
        this.jsSplitBundlesDir = dir;
        setDevSupportEnabled(z10);
        if (this.devLoadingViewManager == null) {
            this.devLoadingViewManager = new DefaultDevLoadingViewImplementation(reactInstanceDevHelper);
        }
        if (this.pausedInDebuggerOverlayManager == null) {
            this.pausedInDebuggerOverlayManager = new PausedInDebuggerOverlayDialogManager(new j(this, 2));
        }
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture() && ReactNativeFeatureFlags.perfMonitorV2Enabled() && (reactInstanceDevHelper instanceof PerfMonitorDevHelper) && this.perfMonitorOverlayManager == null) {
            this.perfMonitorOverlayManager = new PerfMonitorOverlayViewManager(new j(this, 3), ((PerfMonitorDevHelper) reactInstanceDevHelper).getInspectorTarget());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context _init_$lambda$3(DevSupportManagerBase devSupportManagerBase) {
        Activity currentActivity = devSupportManagerBase.reactInstanceDevHelper.getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing()) {
            return null;
        }
        return currentActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context _init_$lambda$4(DevSupportManagerBase devSupportManagerBase) {
        Activity currentActivity = devSupportManagerBase.reactInstanceDevHelper.getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing()) {
            return null;
        }
        return currentActivity;
    }

    public static final /* synthetic */ void access$hideSplitBundleDevLoadingView(DevSupportManagerBase devSupportManagerBase) {
        devSupportManagerBase.hideSplitBundleDevLoadingView();
    }

    private final void compatRegisterReceiver(Context context, BroadcastReceiver receiver, IntentFilter filter, boolean exported) {
        if (Build.VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34) {
            context.registerReceiver(receiver, filter);
        } else {
            context.registerReceiver(receiver, filter, exported ? 2 : 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchSplitBundleAndCreateBundleLoader$lambda$27(DevSupportManagerBase devSupportManagerBase, String str, File file, CallbackWithBundleLoader callbackWithBundleLoader) {
        devSupportManagerBase.showSplitBundleDevLoadingView(str);
        DevServerHelper.downloadBundleFromURL$default(devSupportManagerBase.devServerHelper, new DevSupportManagerBase$fetchSplitBundleAndCreateBundleLoader$1$1(devSupportManagerBase, str, file, callbackWithBundleLoader), file, str, null, null, 16, null);
    }

    private final String getJSExecutorDescription() {
        try {
            return this.reactInstanceDevHelper.getJavaScriptExecutorFactory().toString();
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    private final void hideDevOptionsDialog() {
        AlertDialog alertDialog = this.devOptionsDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.devOptionsDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideSplitBundleDevLoadingView() {
        int i3 = this.pendingJSSplitBundleRequests - 1;
        this.pendingJSSplitBundleRequests = i3;
        if (i3 == 0) {
            hideDevLoadingView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void isPackagerRunning$lambda$28(DevSupportManagerBase devSupportManagerBase, PackagerStatusCallback packagerStatusCallback) {
        devSupportManagerBase.devServerHelper.isPackagerRunning(packagerStatusCallback);
    }

    private final void logJSException(Exception e10) {
        String message = e10.getMessage();
        if (message == null) {
            message = "Exception in native call from JS";
        }
        StringBuilder sb2 = new StringBuilder(message);
        for (Throwable cause = e10.getCause(); cause != null; cause = cause.getCause()) {
            sb2.append("\n\n");
            sb2.append(cause.getMessage());
        }
        if (!(e10 instanceof JavascriptException)) {
            showNewJavaError(sb2.toString(), e10);
        } else {
            p252u2.a.g(ReactConstants.TAG, "Exception in native call from JS", e10);
            showNewError(e10.getMessage(), new StackFrame[0], -1, ErrorType.JS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reload() {
        DevLoadingViewManager devLoadingViewManager;
        UiThreadUtil.assertOnUiThread();
        if (!this.isDevSupportEnabled) {
            DebugOverlayController debugOverlayController = this.debugOverlayController;
            if (debugOverlayController != null) {
                debugOverlayController.setFpsDebugViewVisible(false);
            }
            if (this.isShakeDetectorStarted) {
                this.shakeDetector.stop();
                this.isShakeDetectorStarted = false;
            }
            if (this.isReceiverRegistered) {
                this.applicationContext.unregisterReceiver(this.reloadAppBroadcastReceiver);
                this.isReceiverRegistered = false;
            }
            hideRedboxDialog();
            hideDevOptionsDialog();
            DevLoadingViewManager devLoadingViewManager2 = this.devLoadingViewManager;
            if (devLoadingViewManager2 != null) {
                devLoadingViewManager2.hide();
            }
            PerfMonitorOverlayViewManager perfMonitorOverlayViewManager = this.perfMonitorOverlayManager;
            if (perfMonitorOverlayViewManager != null) {
                perfMonitorOverlayViewManager.reset();
            }
            this.devServerHelper.closePackagerConnection();
            return;
        }
        DebugOverlayController debugOverlayController2 = this.debugOverlayController;
        if (debugOverlayController2 != null) {
            debugOverlayController2.setFpsDebugViewVisible(this.devSettings.isFpsDebugEnabled());
        }
        if (!this.isShakeDetectorStarted) {
            Object systemService = this.applicationContext.getSystemService(az.ac);
            kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            this.shakeDetector.start((SensorManager) systemService);
            this.isShakeDetectorStarted = true;
        }
        if (!this.isReceiverRegistered) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(INSTANCE.getReloadAppAction(this.applicationContext));
            compatRegisterReceiver(this.applicationContext, this.reloadAppBroadcastReceiver, intentFilter, true);
            this.isReceiverRegistered = true;
        }
        if (this.devLoadingViewVisible && (devLoadingViewManager = this.devLoadingViewManager) != null) {
            devLoadingViewManager.showMessage("Reloading...");
        }
        PerfMonitorOverlayViewManager perfMonitorOverlayViewManager2 = this.perfMonitorOverlayManager;
        if (perfMonitorOverlayViewManager2 != null) {
            perfMonitorOverlayViewManager2.reset();
        }
        this.devServerHelper.openPackagerConnection(getClass().getSimpleName(), new AnonymousClass1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reloadSettings$lambda$26(DevSupportManagerBase devSupportManagerBase) {
        devSupportManagerBase.reload();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportBundleLoadingFailure(Exception cause) {
        UiThreadUtil.runOnUiThread(new d(3, cause, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reportBundleLoadingFailure$lambda$29(Exception exc, DevSupportManagerBase devSupportManagerBase) {
        if (exc instanceof DebugServerException) {
            devSupportManagerBase.showNewJavaError(exc.getMessage(), exc);
        } else {
            devSupportManagerBase.showNewJavaError(devSupportManagerBase.applicationContext.getString(R.string.catalyst_reload_error), exc);
        }
    }

    private final void resetCurrentContext(ReactContext reactContext) {
        if (this.currentReactContext == reactContext) {
            return;
        }
        this.currentReactContext = reactContext;
        DebugOverlayController debugOverlayController = this.debugOverlayController;
        if (debugOverlayController != null) {
            debugOverlayController.setFpsDebugViewVisible(false);
        }
        if (reactContext != null) {
            this.debugOverlayController = new DebugOverlayController(reactContext);
        }
        if (reactContext != null) {
            try {
                URL url = new URL(getSourceUrl());
                String path = url.getPath();
                if (path != null) {
                    path = path.substring(1);
                    kotlin.jvm.internal.h.f(path, "substring(...)");
                }
                ((HMRClient) reactContext.getJSModule(HMRClient.class)).setup("android", path, url.getHost(), url.getPort() != -1 ? url.getPort() : url.getDefaultPort(), this.devSettings.isHotModuleReplacementEnabled(), url.getProtocol());
            } catch (MalformedURLException e10) {
                showNewJavaError(e10.getMessage(), e10);
            }
        }
        reloadSettings();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFpsDebugEnabled$lambda$31(DevSupportManagerBase devSupportManagerBase, boolean z10) {
        devSupportManagerBase.devSettings.setFpsDebugEnabled(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setHotModuleReplacementEnabled$lambda$30(DevSupportManagerBase devSupportManagerBase, boolean z10) {
        devSupportManagerBase.devSettings.setHotModuleReplacementEnabled(z10);
        devSupportManagerBase.handleReloadJS();
    }

    private final void showDevLoadingViewForUrl(String bundleUrl) {
        try {
            URL url = new URL(bundleUrl);
            int port = url.getPort() != -1 ? url.getPort() : url.getDefaultPort();
            DevLoadingViewManager devLoadingViewManager = this.devLoadingViewManager;
            if (devLoadingViewManager != null) {
                String string = this.applicationContext.getString(R.string.catalyst_loading_from_url, D0.c.j(port, url.getHost(), ":"));
                kotlin.jvm.internal.h.f(string, "getString(...)");
                devLoadingViewManager.showMessage(string);
            }
            this.devLoadingViewVisible = true;
        } catch (MalformedURLException e10) {
            p252u2.a.f(ReactConstants.TAG, "Bundle url format is invalid. \n\n" + e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDevOptionsDialog$lambda$11(DevSupportManagerBase devSupportManagerBase) {
        UiThreadUtil.runOnUiThread(new k(devSupportManagerBase, 2));
        devSupportManagerBase.openDebugger(DebuggerFrontendPanelName.PERFORMANCE.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDevOptionsDialog$lambda$11$lambda$10(DevSupportManagerBase devSupportManagerBase) {
        PerfMonitorInspectorTarget inspectorTarget;
        ReactInstanceDevHelper reactInstanceDevHelper = devSupportManagerBase.reactInstanceDevHelper;
        if (!(reactInstanceDevHelper instanceof PerfMonitorDevHelper) || (inspectorTarget = ((PerfMonitorDevHelper) reactInstanceDevHelper).getInspectorTarget()) == null) {
            return;
        }
        inspectorTarget.pauseAndAnalyzeBackgroundTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDevOptionsDialog$lambda$12(DevSupportManagerBase devSupportManagerBase) {
        PerfMonitorInspectorTarget inspectorTarget;
        ReactInstanceDevHelper reactInstanceDevHelper = devSupportManagerBase.reactInstanceDevHelper;
        if (!(reactInstanceDevHelper instanceof PerfMonitorDevHelper) || (inspectorTarget = ((PerfMonitorDevHelper) reactInstanceDevHelper).getInspectorTarget()) == null) {
            return;
        }
        inspectorTarget.resumeBackgroundTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDevOptionsDialog$lambda$15(DevSupportManagerBase devSupportManagerBase) {
        Activity currentActivity = devSupportManagerBase.reactInstanceDevHelper.getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing()) {
            p252u2.a.f(ReactConstants.TAG, "Unable to launch change bundle location because react activity is not available");
        } else {
            ChangeBundleLocationDialog.INSTANCE.show(currentActivity, devSupportManagerBase.devSettings, new j(devSupportManagerBase, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDevOptionsDialog$lambda$15$lambda$14(DevSupportManagerBase devSupportManagerBase, String host) {
        kotlin.jvm.internal.h.g(host, "host");
        devSupportManagerBase.devSettings.getPackagerConnectionSettings().setDebugServerHost(host);
        devSupportManagerBase.handleReloadJS();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDevOptionsDialog$lambda$16(DevSupportManagerBase devSupportManagerBase) {
        DeveloperSettings developerSettings = devSupportManagerBase.devSettings;
        developerSettings.setElementInspectorEnabled(!developerSettings.isElementInspectorEnabled());
        devSupportManagerBase.reactInstanceDevHelper.toggleElementInspector();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDevOptionsDialog$lambda$17(DevSupportManagerBase devSupportManagerBase) {
        boolean zIsHotModuleReplacementEnabled = devSupportManagerBase.devSettings.isHotModuleReplacementEnabled();
        devSupportManagerBase.devSettings.setHotModuleReplacementEnabled(!zIsHotModuleReplacementEnabled);
        ReactContext reactContext = devSupportManagerBase.currentReactContext;
        if (reactContext != null) {
            if (zIsHotModuleReplacementEnabled) {
                HMRClient hMRClient = (HMRClient) reactContext.getJSModule(HMRClient.class);
                if (hMRClient != null) {
                    hMRClient.disable();
                }
            } else {
                HMRClient hMRClient2 = (HMRClient) reactContext.getJSModule(HMRClient.class);
                if (hMRClient2 != null) {
                    hMRClient2.enable();
                }
            }
        }
        if (zIsHotModuleReplacementEnabled || devSupportManagerBase.devSettings.isJSDevModeEnabled()) {
            return;
        }
        Context context = devSupportManagerBase.applicationContext;
        Toast.makeText(context, context.getString(R.string.catalyst_hot_reloading_auto_enable), 1).show();
        devSupportManagerBase.devSettings.setJSDevModeEnabled(true);
        devSupportManagerBase.handleReloadJS();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDevOptionsDialog$lambda$18(DevSupportManagerBase devSupportManagerBase) {
        if (!devSupportManagerBase.devSettings.isFpsDebugEnabled()) {
            Activity currentActivity = devSupportManagerBase.reactInstanceDevHelper.getCurrentActivity();
            if (currentActivity == null) {
                p252u2.a.f(ReactConstants.TAG, "Unable to get reference to react activity");
            } else {
                DebugOverlayController.INSTANCE.requestPermission(currentActivity);
            }
        }
        DeveloperSettings developerSettings = devSupportManagerBase.devSettings;
        developerSettings.setFpsDebugEnabled(!developerSettings.isFpsDebugEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDevOptionsDialog$lambda$19(DevSupportManagerBase devSupportManagerBase) {
        Intent intent = new Intent(devSupportManagerBase.applicationContext, (Class<?>) DevSettingsActivity.class);
        intent.setFlags(ClientDefaults.MAX_MSG_SIZE);
        devSupportManagerBase.applicationContext.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDevOptionsDialog$lambda$22(DevOptionHandler[] devOptionHandlerArr, DevSupportManagerBase devSupportManagerBase, DialogInterface dialogInterface, int i3) {
        devOptionHandlerArr[i3].onOptionSelected();
        devSupportManagerBase.devOptionsDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDevOptionsDialog$lambda$8(DevSupportManagerBase devSupportManagerBase) {
        if (!devSupportManagerBase.devSettings.isJSDevModeEnabled() && devSupportManagerBase.devSettings.isHotModuleReplacementEnabled()) {
            Context context = devSupportManagerBase.applicationContext;
            Toast.makeText(context, context.getString(R.string.catalyst_hot_reloading_auto_disable), 1).show();
            devSupportManagerBase.devSettings.setHotModuleReplacementEnabled(false);
        }
        devSupportManagerBase.handleReloadJS();
    }

    private final void showNewError(String message, StackFrame[] stack, int errorCookie, ErrorType errorType) {
        UiThreadUtil.runOnUiThread(new l(this, message, stack, errorCookie, errorType, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNewError$lambda$7(DevSupportManagerBase devSupportManagerBase, String str, StackFrame[] stackFrameArr, int i3, ErrorType errorType) {
        SurfaceDelegate surfaceDelegate;
        devSupportManagerBase.updateLastErrorInfo(str, stackFrameArr, i3, errorType);
        if (devSupportManagerBase.redBoxSurfaceDelegate == null) {
            SurfaceDelegate surfaceDelegateCreateSurfaceDelegate = devSupportManagerBase.createSurfaceDelegate(NativeRedBoxSpec.NAME);
            if (surfaceDelegateCreateSurfaceDelegate == null) {
                surfaceDelegateCreateSurfaceDelegate = new RedBoxDialogSurfaceDelegate(devSupportManagerBase);
                surfaceDelegateCreateSurfaceDelegate.createContentView(NativeRedBoxSpec.NAME);
            }
            devSupportManagerBase.redBoxSurfaceDelegate = surfaceDelegateCreateSurfaceDelegate;
        }
        SurfaceDelegate surfaceDelegate2 = devSupportManagerBase.redBoxSurfaceDelegate;
        if ((surfaceDelegate2 == null || !surfaceDelegate2.isShowing()) && (surfaceDelegate = devSupportManagerBase.redBoxSurfaceDelegate) != null) {
            surfaceDelegate.show();
        }
    }

    private final void showSplitBundleDevLoadingView(String bundleUrl) {
        showDevLoadingViewForUrl(bundleUrl);
        this.pendingJSSplitBundleRequests++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggleElementInspector$lambda$32(DevSupportManagerBase devSupportManagerBase) {
        DeveloperSettings developerSettings = devSupportManagerBase.devSettings;
        developerSettings.setElementInspectorEnabled(!developerSettings.isElementInspectorEnabled());
        devSupportManagerBase.reactInstanceDevHelper.toggleElementInspector();
    }

    private final void updateLastErrorInfo(String message, StackFrame[] stack, int errorCookie, ErrorType errorType) {
        this.lastErrorTitle = message;
        this.lastErrorStack = stack;
        this.lastErrorCookie = errorCookie;
        this.lastErrorType = errorType;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void addCustomDevOption(String optionName, DevOptionHandler optionHandler) {
        kotlin.jvm.internal.h.g(optionName, "optionName");
        kotlin.jvm.internal.h.g(optionHandler, "optionHandler");
        this.customDevOptions.put(optionName, optionHandler);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public View createRootView(String appKey) {
        kotlin.jvm.internal.h.g(appKey, "appKey");
        return this.reactInstanceDevHelper.createRootView(appKey);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public SurfaceDelegate createSurfaceDelegate(String moduleName) {
        kotlin.jvm.internal.h.g(moduleName, "moduleName");
        SurfaceDelegateFactory surfaceDelegateFactory = this.surfaceDelegateFactory;
        if (surfaceDelegateFactory != null) {
            return surfaceDelegateFactory.createSurfaceDelegate(moduleName);
        }
        return null;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void destroyRootView(View rootView) {
        if (rootView != null) {
            this.reactInstanceDevHelper.destroyRootView(rootView);
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public File downloadBundleResourceFromUrlSync(String resourceURL, File outputFile) {
        kotlin.jvm.internal.h.g(resourceURL, "resourceURL");
        kotlin.jvm.internal.h.g(outputFile, "outputFile");
        return this.devServerHelper.downloadBundleResourceFromUrlSync(resourceURL, outputFile);
    }

    public final void fetchSplitBundleAndCreateBundleLoader(String bundlePath, CallbackWithBundleLoader callback) {
        kotlin.jvm.internal.h.g(bundlePath, "bundlePath");
        kotlin.jvm.internal.h.g(callback, "callback");
        UiThreadUtil.runOnUiThread(new f((Object) this, this.devServerHelper.getDevServerSplitBundleURL(bundlePath), (Object) new File(this.jsSplitBundlesDir, androidx.compose.foundation.text.o.m(new Regex("/").replace(bundlePath, "_"), ".jsbundle")), (Object) callback, 1));
    }

    public final Context getApplicationContext() {
        return this.applicationContext;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public Activity getCurrentActivity() {
        return this.reactInstanceDevHelper.getCurrentActivity();
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final ReactContext getCurrentReactContext() {
        return this.currentReactContext;
    }

    public final DevLoadingViewManager getDevLoadingViewManager() {
        return this.devLoadingViewManager;
    }

    public final DevServerHelper getDevServerHelper() {
        return this.devServerHelper;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final DeveloperSettings getDevSettings() {
        return this.devSettings;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    /* JADX INFO: renamed from: getDevSupportEnabled, reason: from getter */
    public final boolean getIsDevSupportEnabled() {
        return this.isDevSupportEnabled;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public String getDownloadedJSBundleFile() {
        String absolutePath = this.jsBundleDownloadedFile.getAbsolutePath();
        kotlin.jvm.internal.h.f(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    /* JADX INFO: renamed from: getJSAppBundleName, reason: from getter */
    public final String getJsAppBundleName() {
        return this.jsAppBundleName;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final int getLastErrorCookie() {
        return this.lastErrorCookie;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final StackFrame[] getLastErrorStack() {
        return this.lastErrorStack;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final String getLastErrorTitle() {
        return this.lastErrorTitle;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final ErrorType getLastErrorType() {
        return this.lastErrorType;
    }

    public final ReactInstanceDevHelper getReactInstanceDevHelper() {
        return this.reactInstanceDevHelper;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public RedBoxHandler getRedBoxHandler() {
        return this.redBoxHandler;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public String getSourceMapUrl() {
        String sourceMapUrl;
        String str = this.jsAppBundleName;
        return (str == null || (sourceMapUrl = this.devServerHelper.getSourceMapUrl(str)) == null) ? "" : sourceMapUrl;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public String getSourceUrl() {
        String sourceUrl;
        String str = this.jsAppBundleName;
        return (str == null || (sourceUrl = this.devServerHelper.getSourceUrl(str)) == null) ? "" : sourceUrl;
    }

    public abstract String getUniqueTag();

    @Override // com.facebook.react.bridge.JSExceptionHandler
    public void handleException(Exception e10) {
        kotlin.jvm.internal.h.g(e10, "e");
        if (this.isDevSupportEnabled) {
            logJSException(e10);
        } else {
            this.defaultJSExceptionHandler.handleException(e10);
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public boolean hasUpToDateJSBundleInCache() {
        if (this.isDevSupportEnabled && this.jsBundleDownloadedFile.exists()) {
            try {
                String packageName = this.applicationContext.getPackageName();
                PackageManager packageManager = this.applicationContext.getPackageManager();
                if (packageManager != null) {
                    if (this.jsBundleDownloadedFile.lastModified() > packageManager.getPackageInfo(packageName, 0).lastUpdateTime) {
                        File file = new File(String.format(Locale.US, EXOPACKAGE_LOCATION_FORMAT, Arrays.copyOf(new Object[]{packageName}, 1)));
                        if (!file.exists() || this.jsBundleDownloadedFile.lastModified() > file.lastModified()) {
                            return true;
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                p252u2.a.f(ReactConstants.TAG, "DevSupport is unable to get current app info");
            }
        }
        return false;
    }

    public final void hideDevLoadingView() {
        DevLoadingViewManager devLoadingViewManager = this.devLoadingViewManager;
        if (devLoadingViewManager != null) {
            devLoadingViewManager.hide();
        }
        this.devLoadingViewVisible = false;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void hidePausedInDebuggerOverlay() {
        PausedInDebuggerOverlayManager pausedInDebuggerOverlayManager = this.pausedInDebuggerOverlayManager;
        if (pausedInDebuggerOverlayManager != null) {
            pausedInDebuggerOverlayManager.hidePausedInDebuggerOverlay();
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void hideRedboxDialog() {
        SurfaceDelegate surfaceDelegate = this.redBoxSurfaceDelegate;
        if (surfaceDelegate != null) {
            surfaceDelegate.hide();
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void isPackagerRunning(PackagerStatusCallback callback) {
        kotlin.jvm.internal.h.g(callback, "callback");
        d dVar = new d(4, this, callback);
        DevSupportManager.PackagerLocationCustomizer packagerLocationCustomizer = this.packagerLocationCustomizer;
        if (packagerLocationCustomizer != null) {
            packagerLocationCustomizer.run(dVar);
        } else {
            dVar.run();
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void onNewReactContextCreated(ReactContext reactContext) {
        PerfMonitorInspectorTarget inspectorTarget;
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        resetCurrentContext(reactContext);
        PerfMonitorOverlayViewManager perfMonitorOverlayViewManager = this.perfMonitorOverlayManager;
        if (perfMonitorOverlayViewManager != null) {
            ReactInstanceDevHelper reactInstanceDevHelper = this.reactInstanceDevHelper;
            if (!(reactInstanceDevHelper instanceof PerfMonitorDevHelper) || perfMonitorOverlayViewManager == null || (inspectorTarget = ((PerfMonitorDevHelper) reactInstanceDevHelper).getInspectorTarget()) == null) {
                return;
            }
            inspectorTarget.addPerfMonitorListener(perfMonitorOverlayViewManager);
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void onReactInstanceDestroyed(ReactContext reactContext) {
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        if (reactContext == this.currentReactContext) {
            resetCurrentContext(null);
        }
        System.gc();
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void openDebugger(String panel) {
        this.devServerHelper.openDebugger(this.currentReactContext, this.applicationContext.getString(R.string.catalyst_open_debugger_error), panel);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public Pair<String, StackFrame[]> processErrorCustomizers(Pair<String, StackFrame[]> errorInfo) {
        kotlin.jvm.internal.h.g(errorInfo, "errorInfo");
        Iterator<ErrorCustomizer> it = this.errorCustomizers.iterator();
        Pair<String, StackFrame[]> pairCustomizeErrorInfo = errorInfo;
        while (it.hasNext()) {
            pairCustomizeErrorInfo = it.next().customizeErrorInfo(errorInfo);
        }
        return pairCustomizeErrorInfo;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void registerErrorCustomizer(ErrorCustomizer errorCustomizer) {
        kotlin.jvm.internal.h.g(errorCustomizer, "errorCustomizer");
        this.errorCustomizers.add(errorCustomizer);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void reloadJSFromServer(String bundleURL, final BundleLoadCallback callback) {
        kotlin.jvm.internal.h.g(bundleURL, "bundleURL");
        kotlin.jvm.internal.h.g(callback, "callback");
        ReactMarker.logMarker(ReactMarkerConstants.DOWNLOAD_START);
        showDevLoadingViewForUrl(bundleURL);
        final BundleDownloader.BundleInfo bundleInfo = new BundleDownloader.BundleInfo();
        DevServerHelper.downloadBundleFromURL$default(this.devServerHelper, new DevBundleDownloadListener() { // from class: com.facebook.react.devsupport.DevSupportManagerBase.reloadJSFromServer.1
            @Override // com.facebook.react.devsupport.interfaces.DevBundleDownloadListener
            public void onFailure(Exception cause) {
                kotlin.jvm.internal.h.g(cause, "cause");
                DevSupportManagerBase.this.hideDevLoadingView();
                DevBundleDownloadListener devBundleDownloadListener = DevSupportManagerBase.this.devBundleDownloadListener;
                if (devBundleDownloadListener != null) {
                    devBundleDownloadListener.onFailure(cause);
                }
                p252u2.a.g(ReactConstants.TAG, "Unable to download JS bundle", cause);
                DevSupportManagerBase.this.reportBundleLoadingFailure(cause);
                callback.onError(cause);
            }

            @Override // com.facebook.react.devsupport.interfaces.DevBundleDownloadListener
            public void onProgress(String status, Integer done, Integer total) {
                DevLoadingViewManager devLoadingViewManager = DevSupportManagerBase.this.getDevLoadingViewManager();
                if (devLoadingViewManager != null) {
                    devLoadingViewManager.updateProgress(status, done, total);
                }
                DevBundleDownloadListener devBundleDownloadListener = DevSupportManagerBase.this.devBundleDownloadListener;
                if (devBundleDownloadListener != null) {
                    devBundleDownloadListener.onProgress(status, done, total);
                }
            }

            @Override // com.facebook.react.devsupport.interfaces.DevBundleDownloadListener
            public void onSuccess() {
                DevSupportManagerBase.this.hideDevLoadingView();
                DevBundleDownloadListener devBundleDownloadListener = DevSupportManagerBase.this.devBundleDownloadListener;
                if (devBundleDownloadListener != null) {
                    devBundleDownloadListener.onSuccess();
                }
                ReactMarker.logMarker(ReactMarkerConstants.DOWNLOAD_END, bundleInfo.toJSONString());
                callback.onSuccess();
            }
        }, this.jsBundleDownloadedFile, bundleURL, bundleInfo, null, 16, null);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void reloadSettings() {
        if (UiThreadUtil.isOnUiThread()) {
            reload();
        } else {
            UiThreadUtil.runOnUiThread(new k(this, 1));
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void setAdditionalOptionForPackager(String name, String value) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(value, "value");
        this.devSettings.getPackagerConnectionSettings().setAdditionalOptionForPackager(name, value);
    }

    public final void setDevLoadingViewManager(DevLoadingViewManager devLoadingViewManager) {
        this.devLoadingViewManager = devLoadingViewManager;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public final void setDevSupportEnabled(boolean z10) {
        this.isDevSupportEnabled = z10;
        reloadSettings();
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void setFpsDebugEnabled(boolean isFpsDebugEnabled) {
        if (this.isDevSupportEnabled) {
            UiThreadUtil.runOnUiThread(new i(this, isFpsDebugEnabled, 0));
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void setHotModuleReplacementEnabled(boolean isHotModuleReplacementEnabled) {
        if (this.isDevSupportEnabled) {
            UiThreadUtil.runOnUiThread(new i(this, isHotModuleReplacementEnabled, 1));
        }
    }

    public final void setLastErrorCookie(int i3) {
        this.lastErrorCookie = i3;
    }

    public final void setLastErrorStack(StackFrame[] stackFrameArr) {
        this.lastErrorStack = stackFrameArr;
    }

    public final void setLastErrorTitle(String str) {
        this.lastErrorTitle = str;
    }

    public final void setLastErrorType(ErrorType errorType) {
        this.lastErrorType = errorType;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void setPackagerLocationCustomizer(DevSupportManager.PackagerLocationCustomizer packagerLocationCustomizer) {
        kotlin.jvm.internal.h.g(packagerLocationCustomizer, "packagerLocationCustomizer");
        this.packagerLocationCustomizer = packagerLocationCustomizer;
    }

    public final void setTracingStateProvider$ReactAndroid_release(TracingStateProvider provider) {
        this.tracingStateProvider = provider;
    }

    public final void showDevLoadingViewForRemoteJSEnabled() {
        DevLoadingViewManager devLoadingViewManager = this.devLoadingViewManager;
        if (devLoadingViewManager != null) {
            String string = this.applicationContext.getString(R.string.catalyst_debug_connecting);
            kotlin.jvm.internal.h.f(string, "getString(...)");
            devLoadingViewManager.showMessage(string);
        }
        this.devLoadingViewVisible = true;
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void showDevOptionsDialog() {
        RCTNativeAppEventEmitter rCTNativeAppEventEmitter;
        TracingState tracingState;
        String string;
        Object hVar;
        if (this.devOptionsDialog == null && this.isDevSupportEnabled && !ActivityManager.isUserAMonkey()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            final HashSet hashSet = new HashSet();
            final int i3 = 6;
            linkedHashMap.put(this.applicationContext.getString(R.string.catalyst_reload), new DevOptionHandler(this) { // from class: com.facebook.react.devsupport.g

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ DevSupportManagerBase f20273b;

                {
                    this.f20273b = this;
                }

                @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                public final void onOptionSelected() {
                    switch (i3) {
                        case 0:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$12(this.f20273b);
                            break;
                        case 1:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$15(this.f20273b);
                            break;
                        case 2:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$16(this.f20273b);
                            break;
                        case 3:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$17(this.f20273b);
                            break;
                        case 4:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$18(this.f20273b);
                            break;
                        case 5:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$19(this.f20273b);
                            break;
                        case 6:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$8(this.f20273b);
                            break;
                        case 7:
                            DevSupportManager.openDebugger$default(this.f20273b, null, 1, null);
                            break;
                        default:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$11(this.f20273b);
                            break;
                    }
                }
            });
            if (this.devSettings.getIsDeviceDebugEnabled()) {
                boolean z10 = this.isPackagerConnected;
                String string2 = this.applicationContext.getString(z10 ? R.string.catalyst_debug_open : R.string.catalyst_debug_open_disabled);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                if (!z10) {
                    hashSet.add(string2);
                }
                final int i10 = 7;
                linkedHashMap.put(string2, new DevOptionHandler(this) { // from class: com.facebook.react.devsupport.g

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ DevSupportManagerBase f20273b;

                    {
                        this.f20273b = this;
                    }

                    @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                    public final void onOptionSelected() {
                        switch (i10) {
                            case 0:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$12(this.f20273b);
                                break;
                            case 1:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$15(this.f20273b);
                                break;
                            case 2:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$16(this.f20273b);
                                break;
                            case 3:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$17(this.f20273b);
                                break;
                            case 4:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$18(this.f20273b);
                                break;
                            case 5:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$19(this.f20273b);
                                break;
                            case 6:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$8(this.f20273b);
                                break;
                            case 7:
                                DevSupportManager.openDebugger$default(this.f20273b, null, 1, null);
                                break;
                            default:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$11(this.f20273b);
                                break;
                        }
                    }
                });
            }
            if (ReactNativeFeatureFlags.perfMonitorV2Enabled()) {
                boolean z11 = this.isPackagerConnected;
                TracingStateProvider tracingStateProvider = this.tracingStateProvider;
                if (tracingStateProvider == null || (tracingState = tracingStateProvider.getTracingState()) == null) {
                    tracingState = TracingState.DISABLED;
                }
                int[] iArr = WhenMappings.$EnumSwitchMapping$0;
                int i11 = iArr[tracingState.ordinal()];
                if (i11 == 1) {
                    string = this.applicationContext.getString(R.string.catalyst_performance_background);
                } else if (i11 == 2) {
                    string = this.applicationContext.getString(R.string.catalyst_performance_cdp);
                } else {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    string = this.applicationContext.getString(R.string.catalyst_performance_disabled);
                }
                kotlin.jvm.internal.h.d(string);
                if (!z11 || tracingState == TracingState.ENABLEDINCDPMODE) {
                    hashSet.add(string);
                }
                int i12 = iArr[tracingState.ordinal()];
                if (i12 == 1) {
                    final int i13 = 8;
                    hVar = new DevOptionHandler(this) { // from class: com.facebook.react.devsupport.g

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ DevSupportManagerBase f20273b;

                        {
                            this.f20273b = this;
                        }

                        @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                        public final void onOptionSelected() {
                            switch (i13) {
                                case 0:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$12(this.f20273b);
                                    break;
                                case 1:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$15(this.f20273b);
                                    break;
                                case 2:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$16(this.f20273b);
                                    break;
                                case 3:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$17(this.f20273b);
                                    break;
                                case 4:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$18(this.f20273b);
                                    break;
                                case 5:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$19(this.f20273b);
                                    break;
                                case 6:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$8(this.f20273b);
                                    break;
                                case 7:
                                    DevSupportManager.openDebugger$default(this.f20273b, null, 1, null);
                                    break;
                                default:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$11(this.f20273b);
                                    break;
                            }
                        }
                    };
                } else if (i12 == 2) {
                    hVar = new h();
                } else {
                    if (i12 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    final int i14 = 0;
                    hVar = new DevOptionHandler(this) { // from class: com.facebook.react.devsupport.g

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ DevSupportManagerBase f20273b;

                        {
                            this.f20273b = this;
                        }

                        @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                        public final void onOptionSelected() {
                            switch (i14) {
                                case 0:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$12(this.f20273b);
                                    break;
                                case 1:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$15(this.f20273b);
                                    break;
                                case 2:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$16(this.f20273b);
                                    break;
                                case 3:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$17(this.f20273b);
                                    break;
                                case 4:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$18(this.f20273b);
                                    break;
                                case 5:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$19(this.f20273b);
                                    break;
                                case 6:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$8(this.f20273b);
                                    break;
                                case 7:
                                    DevSupportManager.openDebugger$default(this.f20273b, null, 1, null);
                                    break;
                                default:
                                    DevSupportManagerBase.showDevOptionsDialog$lambda$11(this.f20273b);
                                    break;
                            }
                        }
                    };
                }
                linkedHashMap.put(string, hVar);
            }
            final int i15 = 1;
            linkedHashMap.put(this.applicationContext.getString(R.string.catalyst_change_bundle_location), new DevOptionHandler(this) { // from class: com.facebook.react.devsupport.g

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ DevSupportManagerBase f20273b;

                {
                    this.f20273b = this;
                }

                @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                public final void onOptionSelected() {
                    switch (i15) {
                        case 0:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$12(this.f20273b);
                            break;
                        case 1:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$15(this.f20273b);
                            break;
                        case 2:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$16(this.f20273b);
                            break;
                        case 3:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$17(this.f20273b);
                            break;
                        case 4:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$18(this.f20273b);
                            break;
                        case 5:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$19(this.f20273b);
                            break;
                        case 6:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$8(this.f20273b);
                            break;
                        case 7:
                            DevSupportManager.openDebugger$default(this.f20273b, null, 1, null);
                            break;
                        default:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$11(this.f20273b);
                            break;
                    }
                }
            });
            final int i16 = 2;
            linkedHashMap.put(this.applicationContext.getString(R.string.catalyst_inspector_toggle), new DevOptionHandler(this) { // from class: com.facebook.react.devsupport.g

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ DevSupportManagerBase f20273b;

                {
                    this.f20273b = this;
                }

                @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                public final void onOptionSelected() {
                    switch (i16) {
                        case 0:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$12(this.f20273b);
                            break;
                        case 1:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$15(this.f20273b);
                            break;
                        case 2:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$16(this.f20273b);
                            break;
                        case 3:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$17(this.f20273b);
                            break;
                        case 4:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$18(this.f20273b);
                            break;
                        case 5:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$19(this.f20273b);
                            break;
                        case 6:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$8(this.f20273b);
                            break;
                        case 7:
                            DevSupportManager.openDebugger$default(this.f20273b, null, 1, null);
                            break;
                        default:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$11(this.f20273b);
                            break;
                    }
                }
            });
            String string3 = this.devSettings.isHotModuleReplacementEnabled() ? this.applicationContext.getString(R.string.catalyst_hot_reloading_stop) : this.applicationContext.getString(R.string.catalyst_hot_reloading);
            kotlin.jvm.internal.h.d(string3);
            final int i17 = 3;
            linkedHashMap.put(string3, new DevOptionHandler(this) { // from class: com.facebook.react.devsupport.g

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ DevSupportManagerBase f20273b;

                {
                    this.f20273b = this;
                }

                @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                public final void onOptionSelected() {
                    switch (i17) {
                        case 0:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$12(this.f20273b);
                            break;
                        case 1:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$15(this.f20273b);
                            break;
                        case 2:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$16(this.f20273b);
                            break;
                        case 3:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$17(this.f20273b);
                            break;
                        case 4:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$18(this.f20273b);
                            break;
                        case 5:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$19(this.f20273b);
                            break;
                        case 6:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$8(this.f20273b);
                            break;
                        case 7:
                            DevSupportManager.openDebugger$default(this.f20273b, null, 1, null);
                            break;
                        default:
                            DevSupportManagerBase.showDevOptionsDialog$lambda$11(this.f20273b);
                            break;
                    }
                }
            });
            if (!ReactNativeFeatureFlags.perfMonitorV2Enabled()) {
                String string4 = this.devSettings.isFpsDebugEnabled() ? this.applicationContext.getString(R.string.catalyst_perf_monitor_stop) : this.applicationContext.getString(R.string.catalyst_perf_monitor);
                kotlin.jvm.internal.h.d(string4);
                final int i18 = 4;
                linkedHashMap.put(string4, new DevOptionHandler(this) { // from class: com.facebook.react.devsupport.g

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ DevSupportManagerBase f20273b;

                    {
                        this.f20273b = this;
                    }

                    @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                    public final void onOptionSelected() {
                        switch (i18) {
                            case 0:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$12(this.f20273b);
                                break;
                            case 1:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$15(this.f20273b);
                                break;
                            case 2:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$16(this.f20273b);
                                break;
                            case 3:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$17(this.f20273b);
                                break;
                            case 4:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$18(this.f20273b);
                                break;
                            case 5:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$19(this.f20273b);
                                break;
                            case 6:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$8(this.f20273b);
                                break;
                            case 7:
                                DevSupportManager.openDebugger$default(this.f20273b, null, 1, null);
                                break;
                            default:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$11(this.f20273b);
                                break;
                        }
                    }
                });
                final int i19 = 5;
                linkedHashMap.put(this.applicationContext.getString(R.string.catalyst_settings), new DevOptionHandler(this) { // from class: com.facebook.react.devsupport.g

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ DevSupportManagerBase f20273b;

                    {
                        this.f20273b = this;
                    }

                    @Override // com.facebook.react.devsupport.interfaces.DevOptionHandler
                    public final void onOptionSelected() {
                        switch (i19) {
                            case 0:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$12(this.f20273b);
                                break;
                            case 1:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$15(this.f20273b);
                                break;
                            case 2:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$16(this.f20273b);
                                break;
                            case 3:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$17(this.f20273b);
                                break;
                            case 4:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$18(this.f20273b);
                                break;
                            case 5:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$19(this.f20273b);
                                break;
                            case 6:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$8(this.f20273b);
                                break;
                            case 7:
                                DevSupportManager.openDebugger$default(this.f20273b, null, 1, null);
                                break;
                            default:
                                DevSupportManagerBase.showDevOptionsDialog$lambda$11(this.f20273b);
                                break;
                        }
                    }
                });
            }
            if (!this.customDevOptions.isEmpty()) {
                linkedHashMap.putAll(this.customDevOptions);
            }
            Collection collectionValues = linkedHashMap.values();
            kotlin.jvm.internal.h.f(collectionValues, "<get-values>(...)");
            final DevOptionHandler[] devOptionHandlerArr = (DevOptionHandler[]) collectionValues.toArray(new DevOptionHandler[0]);
            final Activity currentActivity = this.reactInstanceDevHelper.getCurrentActivity();
            if (currentActivity == null || currentActivity.isFinishing()) {
                p252u2.a.f(ReactConstants.TAG, "Unable to launch dev options menu because react activity isn't available");
                return;
            }
            LinearLayout linearLayout = new LinearLayout(currentActivity);
            linearLayout.setOrientation(1);
            TextView textView = new TextView(currentActivity);
            textView.setText(currentActivity.getString(R.string.catalyst_dev_menu_header));
            textView.setPadding(0, 50, 0, 0);
            textView.setGravity(17);
            textView.setTextSize(16.0f);
            textView.setTypeface(textView.getTypeface(), 1);
            linearLayout.addView(textView);
            String jSExecutorDescription = getJSExecutorDescription();
            if (jSExecutorDescription != null) {
                TextView textView2 = new TextView(currentActivity);
                textView2.setText(currentActivity.getString(R.string.catalyst_dev_menu_sub_header, jSExecutorDescription));
                textView2.setPadding(0, 20, 0, 0);
                textView2.setGravity(17);
                textView2.setTextSize(14.0f);
                linearLayout.addView(textView2);
            }
            Set setKeySet = linkedHashMap.keySet();
            kotlin.jvm.internal.h.f(setKeySet, "<get-keys>(...)");
            final String[] strArr = (String[]) setKeySet.toArray(new String[0]);
            AlertDialog alertDialogCreate = new AlertDialog.Builder(currentActivity).setCustomTitle(linearLayout).setAdapter(new ArrayAdapter<String>(currentActivity, strArr) { // from class: com.facebook.react.devsupport.DevSupportManagerBase$showDevOptionsDialog$adapter$1
                @Override // android.widget.BaseAdapter, android.widget.ListAdapter
                public boolean areAllItemsEnabled() {
                    return false;
                }

                @Override // android.widget.ArrayAdapter, android.widget.Adapter
                public View getView(int position, View convertView, ViewGroup parent) {
                    kotlin.jvm.internal.h.g(parent, "parent");
                    View view = super.getView(position, convertView, parent);
                    kotlin.jvm.internal.h.f(view, "getView(...)");
                    view.setEnabled(isEnabled(position));
                    return view;
                }

                @Override // android.widget.BaseAdapter, android.widget.ListAdapter
                public boolean isEnabled(int position) {
                    return !hashSet.contains(getItem(position));
                }
            }, new DialogInterface.OnClickListener() { // from class: com.facebook.react.devsupport.m
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i20) {
                    DevSupportManagerBase.showDevOptionsDialog$lambda$22(devOptionHandlerArr, this, dialogInterface, i20);
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.facebook.react.devsupport.n
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.f20287a.devOptionsDialog = null;
                }
            }).create();
            this.devOptionsDialog = alertDialogCreate;
            if (alertDialogCreate != null) {
                alertDialogCreate.show();
            }
            ReactContext reactContext = this.currentReactContext;
            if (reactContext == null || (rCTNativeAppEventEmitter = (RCTNativeAppEventEmitter) reactContext.getJSModule(RCTNativeAppEventEmitter.class)) == null) {
                return;
            }
            rCTNativeAppEventEmitter.emit("RCTDevMenuShown", null);
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void showNewJSError(String message, ReadableArray details, int errorCookie) {
        showNewError(message, StackTraceHelper.convertJsStackTrace(details), errorCookie, ErrorType.JS);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void showNewJavaError(String message, Throwable e10) {
        kotlin.jvm.internal.h.g(e10, "e");
        p252u2.a.g(ReactConstants.TAG, "Exception in native call", e10);
        showNewError(message, StackTraceHelper.convertJavaStackTrace(e10), -1, ErrorType.NATIVE);
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void showPausedInDebuggerOverlay(String message, DevSupportManager.PausedInDebuggerOverlayCommandListener listener) {
        kotlin.jvm.internal.h.g(message, "message");
        kotlin.jvm.internal.h.g(listener, "listener");
        PausedInDebuggerOverlayManager pausedInDebuggerOverlayManager = this.pausedInDebuggerOverlayManager;
        if (pausedInDebuggerOverlayManager != null) {
            pausedInDebuggerOverlayManager.showPausedInDebuggerOverlay(message, listener);
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void startInspector() {
        if (this.isDevSupportEnabled) {
            this.devServerHelper.openInspectorConnection();
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void stopInspector() {
        this.devServerHelper.closeInspectorConnection();
    }

    @Override // com.facebook.react.devsupport.interfaces.DevSupportManager
    public void toggleElementInspector() {
        if (this.isDevSupportEnabled) {
            UiThreadUtil.runOnUiThread(new k(this, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDevOptionsDialog$lambda$13() {
    }
}
