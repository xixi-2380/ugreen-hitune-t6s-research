package com.facebook.react.views.textinput;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.KeyListener;
import android.text.method.QwertyKeyListener;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.util.f;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.C0896t;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import com.facebook.react.uimanager.BackgroundStyleApplicator;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ReactAccessibilityDelegate;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.common.ViewUtil;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.facebook.react.uimanager.style.Overflow;
import com.facebook.react.views.text.ReactTextUpdate;
import com.facebook.react.views.text.ReactTypefaceUtils;
import com.facebook.react.views.text.TextAttributes;
import com.facebook.react.views.text.TextLayoutManager;
import com.facebook.react.views.text.internal.span.CustomLetterSpacingSpan;
import com.facebook.react.views.text.internal.span.CustomLineHeightSpan;
import com.facebook.react.views.text.internal.span.CustomStyleSpan;
import com.facebook.react.views.text.internal.span.ReactAbsoluteSizeSpan;
import com.facebook.react.views.text.internal.span.ReactBackgroundColorSpan;
import com.facebook.react.views.text.internal.span.ReactForegroundColorSpan;
import com.facebook.react.views.text.internal.span.ReactSpan;
import com.facebook.react.views.text.internal.span.ReactStrikethroughSpan;
import com.facebook.react.views.text.internal.span.ReactTextPaintHolderSpan;
import com.facebook.react.views.text.internal.span.ReactUnderlineSpan;
import com.facebook.react.views.text.internal.span.TextInlineImageSpan;
import com.jieli.lib.gif.GifError;
import com.quick.qt.analytics.pro.j;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0016\u0018\u0000 \u009c\u00022\u00020\u0001:\u0006\u009d\u0002\u009e\u0002\u009c\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010$\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH\u0014¢\u0006\u0004\b$\u0010%J\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020\u0006H\u0000¢\u0006\u0004\b.\u0010\bJ\u000f\u00101\u001a\u00020\u0006H\u0000¢\u0006\u0004\b0\u0010\bJ\u0017\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00062\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b6\u00105J\u0017\u00109\u001a\u00020\u00062\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00062\b\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b=\u0010>J%\u0010B\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\r2\u0006\u0010@\u001a\u00020\r2\u0006\u0010A\u001a\u00020\r¢\u0006\u0004\bB\u0010CJ\u001f\u0010D\u001a\u00020\u00062\u0006\u0010@\u001a\u00020\r2\u0006\u0010A\u001a\u00020\rH\u0016¢\u0006\u0004\bD\u0010EJ\u001f\u0010H\u001a\u00020\u00062\u0006\u0010F\u001a\u00020\r2\u0006\u0010G\u001a\u00020\rH\u0014¢\u0006\u0004\bH\u0010EJ)\u0010M\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\t2\u0006\u0010J\u001a\u00020\r2\b\u0010L\u001a\u0004\u0018\u00010KH\u0014¢\u0006\u0004\bM\u0010NJ\u0019\u0010S\u001a\u00020\u00062\b\u0010P\u001a\u0004\u0018\u00010OH\u0000¢\u0006\u0004\bQ\u0010RJ\u0015\u0010U\u001a\u00020\u00062\u0006\u0010T\u001a\u00020\t¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\t¢\u0006\u0004\bW\u0010\u000bJ\r\u0010X\u001a\u00020\t¢\u0006\u0004\bX\u0010\u000bJ\u000f\u0010Z\u001a\u00020\u0006H\u0000¢\u0006\u0004\bY\u0010\bJ\u0017\u0010\\\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\rH\u0016¢\u0006\u0004\b\\\u0010\u001fJ\u0017\u0010_\u001a\u00020\u00062\b\u0010^\u001a\u0004\u0018\u00010]¢\u0006\u0004\b_\u0010`J\u0017\u0010b\u001a\u00020\u00062\b\u0010a\u001a\u0004\u0018\u00010]¢\u0006\u0004\bb\u0010`J\u0017\u0010d\u001a\u00020\u00062\b\u0010c\u001a\u0004\u0018\u00010]¢\u0006\u0004\bd\u0010`J\u0017\u0010f\u001a\u00020\u00062\b\u0010e\u001a\u0004\u0018\u00010]¢\u0006\u0004\bf\u0010`J\u0019\u0010h\u001a\u00020\u00062\b\u0010g\u001a\u0004\u0018\u00010]H\u0016¢\u0006\u0004\bh\u0010`J\r\u0010i\u001a\u00020\u0006¢\u0006\u0004\bi\u0010\bJ\r\u0010j\u001a\u00020\u0006¢\u0006\u0004\bj\u0010\bJ\r\u0010k\u001a\u00020\r¢\u0006\u0004\bk\u0010lJ\u0015\u0010o\u001a\u00020\u00062\u0006\u0010n\u001a\u00020m¢\u0006\u0004\bo\u0010pJ\u0015\u0010q\u001a\u00020\u00062\u0006\u0010n\u001a\u00020m¢\u0006\u0004\bq\u0010pJ\u0015\u0010r\u001a\u00020\t2\u0006\u0010?\u001a\u00020\r¢\u0006\u0004\br\u0010-J\u000f\u0010s\u001a\u00020\tH\u0004¢\u0006\u0004\bs\u0010\u000bJ\u000f\u0010t\u001a\u00020\u0006H\u0004¢\u0006\u0004\bt\u0010\bJ\u0017\u0010w\u001a\u00020\t2\u0006\u0010v\u001a\u00020uH\u0014¢\u0006\u0004\bw\u0010xJ\u0017\u0010y\u001a\u00020\u00062\u0006\u0010v\u001a\u00020uH\u0016¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020\u0006H\u0016¢\u0006\u0004\b{\u0010\bJ\u000f\u0010|\u001a\u00020\u0006H\u0016¢\u0006\u0004\b|\u0010\bJ\u0018\u0010\u007f\u001a\u00020\u00062\u0006\u0010~\u001a\u00020}H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0081\u0001\u0010\bJ\u0011\u0010\u0082\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0082\u0001\u0010\bJ\u001a\u0010\u0084\u0001\u001a\u00020\u00062\u0007\u0010\u0083\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b\u0084\u0001\u0010\u001fJ#\u0010\u0088\u0001\u001a\u00020\u00062\u0007\u0010\u0085\u0001\u001a\u00020\r2\b\u0010\u0087\u0001\u001a\u00030\u0086\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J$\u0010\u008a\u0001\u001a\u00020\u00062\u0007\u0010\u0085\u0001\u001a\u00020\r2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\r¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0019\u0010\u008c\u0001\u001a\u00020\r2\u0007\u0010\u0085\u0001\u001a\u00020\r¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001a\u0010\u008f\u0001\u001a\u00020\u00062\b\u0010\u008e\u0001\u001a\u00030\u0086\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J#\u0010\u008f\u0001\u001a\u00020\u00062\b\u0010\u008e\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u0085\u0001\u001a\u00020\r¢\u0006\u0006\b\u008f\u0001\u0010\u0091\u0001J\u001a\u0010\u0093\u0001\u001a\u00020\u00062\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010]¢\u0006\u0005\b\u0093\u0001\u0010`J\u001a\u0010\u0095\u0001\u001a\u00020\u00062\b\u0010\u0094\u0001\u001a\u00030\u0086\u0001¢\u0006\u0006\b\u0095\u0001\u0010\u0090\u0001J\u0018\u0010\u0097\u0001\u001a\u00020\u00062\u0007\u0010\u0096\u0001\u001a\u00020\t¢\u0006\u0005\b\u0097\u0001\u0010VJ\u001a\u0010\u0099\u0001\u001a\u00020\u00062\b\u0010\u0098\u0001\u001a\u00030\u0086\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u0090\u0001J\u001a\u0010\u009b\u0001\u001a\u00020\u00062\b\u0010\u009a\u0001\u001a\u00030\u0086\u0001¢\u0006\u0006\b\u009b\u0001\u0010\u0090\u0001J\u0018\u0010\u009d\u0001\u001a\u00020\u00062\u0007\u0010\u009c\u0001\u001a\u00020\t¢\u0006\u0005\b\u009d\u0001\u0010VJ\u0018\u0010\u009f\u0001\u001a\u00020\u00062\u0007\u0010\u009e\u0001\u001a\u00020\t¢\u0006\u0005\b\u009f\u0001\u0010VJ\u0018\u0010¡\u0001\u001a\u00020\u00062\u0007\u0010 \u0001\u001a\u00020\t¢\u0006\u0005\b¡\u0001\u0010VJ\u0011\u0010¢\u0001\u001a\u00020\u0006H\u0004¢\u0006\u0005\b¢\u0001\u0010\bJ\u001c\u0010¥\u0001\u001a\u00020\u00062\n\u0010¤\u0001\u001a\u0005\u0018\u00010£\u0001¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u001a\u0010¨\u0001\u001a\u00020\u00062\t\u0010§\u0001\u001a\u0004\u0018\u00010]¢\u0006\u0005\b¨\u0001\u0010`J\u001c\u0010«\u0001\u001a\u00020\u00062\b\u0010ª\u0001\u001a\u00030©\u0001H\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001b\u0010®\u0001\u001a\u00020\t2\u0007\u0010\u001a\u001a\u00030\u00ad\u0001H\u0016¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u0011\u0010°\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b°\u0001\u0010\u000bJ\u001f\u0010B\u001a\u00020\u00062\u0006\u0010@\u001a\u00020\r2\u0006\u0010A\u001a\u00020\rH\u0002¢\u0006\u0004\bB\u0010EJ\u001b\u0010²\u0001\u001a\u00020\r2\u0007\u0010±\u0001\u001a\u00020\rH\u0002¢\u0006\u0006\b²\u0001\u0010\u008d\u0001J\u0019\u0010³\u0001\u001a\u00020\u00062\u0006\u0010n\u001a\u00020mH\u0002¢\u0006\u0005\b³\u0001\u0010pJ\u001c\u0010¶\u0001\u001a\u00020\u00062\b\u0010µ\u0001\u001a\u00030´\u0001H\u0002¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u001c\u0010¹\u0001\u001a\u00020\u00062\b\u0010¸\u0001\u001a\u00030´\u0001H\u0002¢\u0006\u0006\b¹\u0001\u0010·\u0001JC\u0010¿\u0001\u001a\u00020\u0006\"\u0005\b\u0000\u0010º\u00012\b\u0010¸\u0001\u001a\u00030´\u00012\u000e\u0010¼\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000»\u00012\u000e\u0010¾\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000½\u0001H\u0002¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u001c\u0010Â\u0001\u001a\u00020\u00062\b\u0010Á\u0001\u001a\u00030´\u0001H\u0002¢\u0006\u0006\bÂ\u0001\u0010·\u0001J\u0011\u0010Ã\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÃ\u0001\u0010\bJ\u0011\u0010Ä\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÄ\u0001\u0010\bJ\u0011\u0010Å\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÅ\u0001\u0010\bJ\u0011\u0010Æ\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÆ\u0001\u0010\bR\u0018\u0010È\u0001\u001a\u00030Ç\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u0017\u0010Ê\u0001\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R'\u0010Ì\u0001\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0005\bÌ\u0001\u0010\u000b\"\u0005\bÎ\u0001\u0010VR\u0017\u0010Ï\u0001\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u0017\u0010Ñ\u0001\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ð\u0001R'\u0010Ò\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\bÒ\u0001\u0010Ð\u0001\u001a\u0005\bÓ\u0001\u0010l\"\u0005\bÔ\u0001\u0010\u001fR\"\u0010Ö\u0001\u001a\u000b\u0012\u0004\u0012\u000202\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R'\u0010Ø\u0001\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bØ\u0001\u0010Ð\u0001\u001a\u0005\bÙ\u0001\u0010l\"\u0005\bÚ\u0001\u0010\u001fR'\u0010Û\u0001\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\bÛ\u0001\u0010Í\u0001\u001a\u0005\bÜ\u0001\u0010\u000b\"\u0005\bÝ\u0001\u0010VR*\u0010Þ\u0001\u001a\u0004\u0018\u00010]8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÞ\u0001\u0010Ë\u0001\u001a\u0006\bß\u0001\u0010à\u0001\"\u0005\bá\u0001\u0010`R2\u0010ã\u0001\u001a\u000b\u0012\u0004\u0012\u00020]\u0018\u00010â\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bã\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001\"\u0006\bç\u0001\u0010è\u0001R\u0019\u0010é\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010Í\u0001R\u0019\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bP\u0010ê\u0001R\u0019\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b8\u0010ë\u0001R\u0019\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b<\u0010ì\u0001R\u001c\u0010ð\u0001\u001a\u0005\u0018\u00010í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0019\u0010ñ\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010Í\u0001R\u0017\u0010T\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bT\u0010Í\u0001R\u0018\u0010ó\u0001\u001a\u00030ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bó\u0001\u0010ô\u0001R\u0019\u0010õ\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010Í\u0001R\u0019\u0010a\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\ba\u0010Ë\u0001R\u0019\u0010ö\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010Ð\u0001R\u0019\u0010÷\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010Ð\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010Í\u0001R\u0019\u0010 \u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010Í\u0001R\u0019\u0010ø\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0001\u0010Í\u0001R\u0019\u0010\u009e\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010Í\u0001R\u0019\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b^\u0010Ë\u0001R\u001a\u0010§\u0001\u001a\u00030ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010ú\u0001R,\u0010ü\u0001\u001a\u0005\u0018\u00010û\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bü\u0001\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001\"\u0006\b\u0080\u0002\u0010\u0081\u0002R'\u0010\u0082\u0002\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b\u0082\u0002\u0010Í\u0001\u001a\u0005\b\u0083\u0002\u0010\u000b\"\u0005\b\u0084\u0002\u0010VR'\u0010\u0085\u0002\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\b\u0085\u0002\u0010Í\u0001\u001a\u0005\b\u0085\u0002\u0010\u000b\"\u0005\b\u0086\u0002\u0010VR\u001c\u0010¤\u0001\u001a\u0005\u0018\u00010£\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010\u0087\u0002R(\u0010\u0089\u0002\u001a\t\u0018\u00010\u0088\u0002R\u00020\u00008B@\u0002X\u0082\u000e¢\u0006\u0010\n\u0006\b\u0089\u0002\u0010\u008a\u0002\u001a\u0006\b\u008b\u0002\u0010\u008c\u0002R5\u0010\u008d\u0002\u001a\u0004\u0018\u00010]2\t\u0010±\u0001\u001a\u0004\u0018\u00010]8\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\b\u008d\u0002\u0010Ë\u0001\u001a\u0006\b\u008e\u0002\u0010à\u0001\"\u0005\b\u008f\u0002\u0010`R\u0016\u0010\u0091\u0002\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0090\u0002\u0010\u000bR(\u0010\u0092\u0002\u001a\u00020\t2\u0007\u0010\u0092\u0002\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0093\u0002\u0010\u000b\"\u0005\b\u0094\u0002\u0010VR(\u0010\u0097\u0002\u001a\u00020\r2\u0007\u0010±\u0001\u001a\u00020\r8@@@X\u0080\u000e¢\u0006\u000e\u001a\u0005\b\u0095\u0002\u0010l\"\u0005\b\u0096\u0002\u0010\u001fR(\u0010\u009a\u0002\u001a\u00020\r2\u0007\u0010±\u0001\u001a\u00020\r8@@@X\u0080\u000e¢\u0006\u000e\u001a\u0005\b\u0098\u0002\u0010l\"\u0005\b\u0099\u0002\u0010\u001fR\u0016\u0010\u009b\u0002\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0002\u0010\u000b¨\u0006\u009f\u0002"}, d2 = {"Lcom/facebook/react/views/textinput/ReactEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "Landroid/content/Context;", j.al, "<init>", "(Landroid/content/Context;)V", "Lkotlin/m;", "finalize", "()V", "", "isLayoutRequested", "()Z", "changed", "", ViewProps.LEFT, ViewProps.TOP, ViewProps.RIGHT, ViewProps.BOTTOM, "onLayout", "(ZIIII)V", "Landroid/view/MotionEvent;", "ev", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "keyCode", "Landroid/view/KeyEvent;", "event", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", ViewProps.LINE_HEIGHT, "setLineHeight", "(I)V", "horiz", "vert", "oldHoriz", "oldVert", "onScrollChanged", "(IIII)V", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "onCreateInputConnection", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "id", "onTextContextMenuItem", "(I)Z", "clearFocusAndMaybeRefocus$ReactAndroid_release", "clearFocusAndMaybeRefocus", "clearFocusFromJS$ReactAndroid_release", "clearFocusFromJS", "Landroid/text/TextWatcher;", "watcher", "addTextChangedListener", "(Landroid/text/TextWatcher;)V", "removeTextChangedListener", "Lcom/facebook/react/views/textinput/ContentSizeWatcher;", "contentSizeWatcher", "setContentSizeWatcher", "(Lcom/facebook/react/views/textinput/ContentSizeWatcher;)V", "Lcom/facebook/react/views/textinput/ScrollWatcher;", "scrollWatcher", "setScrollWatcher", "(Lcom/facebook/react/views/textinput/ScrollWatcher;)V", "eventCounter", "start", ViewProps.END, "maybeSetSelection", "(III)V", "setSelection", "(II)V", "selStart", "selEnd", "onSelectionChanged", "focused", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Lcom/facebook/react/views/textinput/SelectionWatcher;", "selectionWatcher", "setSelectionWatcher$ReactAndroid_release", "(Lcom/facebook/react/views/textinput/SelectionWatcher;)V", "setSelectionWatcher", "onKeyPress", "setOnKeyPress", "(Z)V", "shouldBlurOnReturn", "shouldSubmitOnReturn", "commitStagedInputType$ReactAndroid_release", "commitStagedInputType", "type", "setInputType", "", ReactTextInputShadowNode.PROP_PLACEHOLDER, "setPlaceholder", "(Ljava/lang/String;)V", ViewProps.FONT_FAMILY, "setFontFamily", "fontWeightString", "setFontWeight", "fontStyleString", "setFontStyle", "fontFeatureSettings", "setFontFeatureSettings", "maybeUpdateTypeface", "requestFocusFromJS", "incrementAndGetEventCounter", "()I", "Lcom/facebook/react/views/text/ReactTextUpdate;", "reactTextUpdate", "maybeSetTextFromJS", "(Lcom/facebook/react/views/text/ReactTextUpdate;)V", "maybeSetTextFromState", "canUpdateWithEventCount", "showSoftKeyboard", "hideSoftKeyboard", "Landroid/graphics/drawable/Drawable;", "drawable", "verifyDrawable", "(Landroid/graphics/drawable/Drawable;)Z", "invalidateDrawable", "(Landroid/graphics/drawable/Drawable;)V", "onDetachedFromWindow", "onStartTemporaryDetach", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onAttachedToWindow", "onFinishTemporaryDetach", ViewProps.COLOR, "setBackgroundColor", "position", "", "width", "setBorderWidth", "(IF)V", "setBorderColor", "(ILjava/lang/Integer;)V", "getBorderColor", "(I)I", ViewProps.BORDER_RADIUS, "setBorderRadius", "(F)V", "(FI)V", "style", "setBorderStyle", "letterSpacingPt", "setLetterSpacingPt", ViewProps.ALLOW_FONT_SCALING, "setAllowFontScaling", ViewProps.FONT_SIZE, "setFontSize", ViewProps.MAX_FONT_SIZE_MULTIPLIER, "setMaxFontSizeMultiplier", "autoFocus", "setAutoFocus", "selectTextOnFocus", "setSelectTextOnFocus", "contextMenuHidden", "setContextMenuHidden", "applyTextAttributes", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "eventDispatcher", "setEventDispatcher", "(Lcom/facebook/react/uimanager/events/EventDispatcher;)V", ViewProps.OVERFLOW, "setOverflow", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/DragEvent;", "onDragEvent", "(Landroid/view/DragEvent;)Z", "requestFocusProgrammatically", TmpConstant.PROPERTY_VALUE, "clampToTextLength", "maybeSetText", "Landroid/text/SpannableStringBuilder;", "spannableStringBuilder", "manageSpans", "(Landroid/text/SpannableStringBuilder;)V", "sb", "stripStyleEquivalentSpans", "T", "Ljava/lang/Class;", "clazz", "Landroidx/core/util/f;", "shouldStrip", "stripSpansOfKind", "(Landroid/text/SpannableStringBuilder;Ljava/lang/Class;Landroidx/core/util/f;)V", "workingText", "addSpansFromStyleAttributes", "onContentSizeChange", "setIntrinsicContentSize", "updateImeOptions", "updateCachedSpannable", "Landroid/view/inputmethod/InputMethodManager;", "inputMethodManager", "Landroid/view/inputmethod/InputMethodManager;", "TAG", "Ljava/lang/String;", "isSettingTextFromJS", "Z", "setSettingTextFromJS", "defaultGravityHorizontal", "I", "defaultGravityVertical", "nativeEventCount", "getNativeEventCount", "setNativeEventCount", "Ljava/util/concurrent/CopyOnWriteArrayList;", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "stagedInputType", "getStagedInputType", "setStagedInputType", "containsImages", "getContainsImages", "setContainsImages", "submitBehavior", "getSubmitBehavior", "()Ljava/lang/String;", "setSubmitBehavior", "", "dragAndDropFilter", "Ljava/util/List;", "getDragAndDropFilter", "()Ljava/util/List;", "setDragAndDropFilter", "(Ljava/util/List;)V", "disableFullscreen", "Lcom/facebook/react/views/textinput/SelectionWatcher;", "Lcom/facebook/react/views/textinput/ContentSizeWatcher;", "Lcom/facebook/react/views/textinput/ScrollWatcher;", "Lcom/facebook/react/views/textinput/ReactEditText$InternalKeyListener;", "keyListener$1", "Lcom/facebook/react/views/textinput/ReactEditText$InternalKeyListener;", "keyListener", "detectScrollMovement", "Lcom/facebook/react/views/text/TextAttributes;", "textAttributes", "Lcom/facebook/react/views/text/TextAttributes;", "typefaceDirty", ViewProps.FONT_WEIGHT, ViewProps.FONT_STYLE, "didAttachToWindow", "Lcom/facebook/react/uimanager/style/Overflow;", "Lcom/facebook/react/uimanager/style/Overflow;", "Lcom/facebook/react/uimanager/StateWrapper;", "stateWrapper", "Lcom/facebook/react/uimanager/StateWrapper;", "getStateWrapper", "()Lcom/facebook/react/uimanager/StateWrapper;", "setStateWrapper", "(Lcom/facebook/react/uimanager/StateWrapper;)V", "disableTextDiffing", "getDisableTextDiffing$ReactAndroid_release", "setDisableTextDiffing$ReactAndroid_release", "isSettingTextFromState", "setSettingTextFromState", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "Lcom/facebook/react/views/textinput/ReactEditText$TextWatcherDelegator;", "textWatcherDelegator", "Lcom/facebook/react/views/textinput/ReactEditText$TextWatcherDelegator;", "getTextWatcherDelegator", "()Lcom/facebook/react/views/textinput/ReactEditText$TextWatcherDelegator;", "returnKeyType", "getReturnKeyType", "setReturnKeyType", "isMultiline$ReactAndroid_release", "isMultiline", "disableFullscreenUI", "getDisableFullscreenUI", "setDisableFullscreenUI", "getGravityHorizontal$ReactAndroid_release", "setGravityHorizontal$ReactAndroid_release", "gravityHorizontal", "getGravityVertical$ReactAndroid_release", "setGravityVertical$ReactAndroid_release", "gravityVertical", "isSecureText", "Companion", "TextWatcherDelegator", "InternalKeyListener", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ReactEditText extends AppCompatEditText {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final boolean DEBUG_MODE;
    private static final KeyListener keyListener;
    private final String TAG;
    private boolean autoFocus;
    private boolean containsImages;
    private ContentSizeWatcher contentSizeWatcher;
    private boolean contextMenuHidden;
    private final int defaultGravityHorizontal;
    private final int defaultGravityVertical;
    private boolean detectScrollMovement;
    private boolean didAttachToWindow;
    private boolean disableFullscreen;
    private boolean disableTextDiffing;
    private List<String> dragAndDropFilter;
    private EventDispatcher eventDispatcher;
    private String fontFamily;
    private int fontStyle;
    private int fontWeight;
    private final InputMethodManager inputMethodManager;
    private boolean isSettingTextFromJS;
    private boolean isSettingTextFromState;

    /* JADX INFO: renamed from: keyListener$1, reason: from kotlin metadata */
    private InternalKeyListener keyListener;
    private CopyOnWriteArrayList<TextWatcher> listeners;
    private int nativeEventCount;
    private boolean onKeyPress;
    private Overflow overflow;
    private String placeholder;
    private String returnKeyType;
    private ScrollWatcher scrollWatcher;
    private boolean selectTextOnFocus;
    private SelectionWatcher selectionWatcher;
    private int stagedInputType;
    private StateWrapper stateWrapper;
    private String submitBehavior;
    private final TextAttributes textAttributes;
    private TextWatcherDelegator textWatcherDelegator;
    private boolean typefaceDirty;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/facebook/react/views/textinput/ReactEditText$Companion;", "", "<init>", "()V", "DEBUG_MODE", "", "getDEBUG_MODE", "()Z", "keyListener", "Landroid/text/method/KeyListener;", "sameTextForSpan", "oldText", "Landroid/text/Editable;", "newText", "Landroid/text/SpannableStringBuilder;", "start", "", ViewProps.END, "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean sameTextForSpan(Editable oldText, SpannableStringBuilder newText, int start, int end) {
            if (start > newText.length() || end > newText.length()) {
                return false;
            }
            while (start < end) {
                if (oldText.charAt(start) != newText.charAt(start)) {
                    return false;
                }
                start++;
            }
            return true;
        }

        public final boolean getDEBUG_MODE() {
            return ReactEditText.DEBUG_MODE;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0015\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J'\u0010\u0016\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/facebook/react/views/textinput/ReactEditText$InternalKeyListener;", "Landroid/text/method/KeyListener;", "<init>", "()V", "", "getInputType", "()I", "inputType", "Lkotlin/m;", "setInputType", "(I)V", "Landroid/view/View;", "view", "Landroid/text/Editable;", "text", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "(Landroid/view/View;Landroid/text/Editable;ILandroid/view/KeyEvent;)Z", "onKeyUp", "onKeyOther", "(Landroid/view/View;Landroid/text/Editable;Landroid/view/KeyEvent;)Z", "content", "states", "clearMetaKeyState", "(Landroid/view/View;Landroid/text/Editable;I)V", "_inputType", "I", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InternalKeyListener implements KeyListener {
        private int _inputType;

        @Override // android.text.method.KeyListener
        public void clearMetaKeyState(View view, Editable content, int states) {
            h.g(view, "view");
            h.g(content, "content");
            ReactEditText.keyListener.clearMetaKeyState(view, content, states);
        }

        @Override // android.text.method.KeyListener
        public int getInputType() {
            return this._inputType;
        }

        @Override // android.text.method.KeyListener
        public boolean onKeyDown(View view, Editable text, int keyCode, KeyEvent event) {
            h.g(view, "view");
            h.g(text, "text");
            h.g(event, "event");
            return ReactEditText.keyListener.onKeyDown(view, text, keyCode, event);
        }

        @Override // android.text.method.KeyListener
        public boolean onKeyOther(View view, Editable text, KeyEvent event) {
            h.g(view, "view");
            h.g(text, "text");
            h.g(event, "event");
            return ReactEditText.keyListener.onKeyOther(view, text, event);
        }

        @Override // android.text.method.KeyListener
        public boolean onKeyUp(View view, Editable text, int keyCode, KeyEvent event) {
            h.g(view, "view");
            h.g(text, "text");
            h.g(event, "event");
            return ReactEditText.keyListener.onKeyUp(view, text, keyCode, event);
        }

        public final void setInputType(int inputType) {
            this._inputType = inputType;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/facebook/react/views/textinput/ReactEditText$TextWatcherDelegator;", "Landroid/text/TextWatcher;", "<init>", "(Lcom/facebook/react/views/textinput/ReactEditText;)V", "", "s", "", "start", "count", "after", "Lkotlin/m;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class TextWatcherDelegator implements TextWatcher {
        public TextWatcherDelegator() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            CopyOnWriteArrayList copyOnWriteArrayList;
            h.g(s10, "s");
            if (ReactEditText.this.getIsSettingTextFromJS() || (copyOnWriteArrayList = ReactEditText.this.listeners) == null) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((TextWatcher) it.next()).afterTextChanged(s10);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
            CopyOnWriteArrayList copyOnWriteArrayList;
            h.g(s10, "s");
            if (ReactEditText.this.getIsSettingTextFromJS() || (copyOnWriteArrayList = ReactEditText.this.listeners) == null) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((TextWatcher) it.next()).beforeTextChanged(s10, start, count, after);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int start, int before, int count) {
            CopyOnWriteArrayList copyOnWriteArrayList;
            h.g(s10, "s");
            if (ReactEditText.INSTANCE.getDEBUG_MODE()) {
                String str = ReactEditText.this.TAG;
                int id2 = ReactEditText.this.getId();
                StringBuilder sb2 = new StringBuilder("onTextChanged[");
                sb2.append(id2);
                sb2.append("]: ");
                sb2.append((Object) s10);
                sb2.append(" ");
                d.B(sb2, start, " ", before, " ");
                sb2.append(count);
                p252u2.a.f(str, sb2.toString());
            }
            if (!ReactEditText.this.getIsSettingTextFromJS() && (copyOnWriteArrayList = ReactEditText.this.listeners) != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((TextWatcher) it.next()).onTextChanged(s10, start, before, count);
                }
            }
            ReactEditText.this.updateCachedSpannable();
            ReactEditText.this.onContentSizeChange();
        }
    }

    static {
        ReactBuildConfig reactBuildConfig = ReactBuildConfig.INSTANCE;
        DEBUG_MODE = false;
        QwertyKeyListener instanceForFullKeyboard = QwertyKeyListener.getInstanceForFullKeyboard();
        h.f(instanceForFullKeyboard, "getInstanceForFullKeyboard(...)");
        keyListener = instanceForFullKeyboard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactEditText(Context context) {
        super(context, null);
        h.g(context, "context");
        this.TAG = "ReactEditText";
        this.fontWeight = -1;
        this.fontStyle = -1;
        this.overflow = Overflow.VISIBLE;
        Object systemService = context.getSystemService("input_method");
        h.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.inputMethodManager = (InputMethodManager) systemService;
        this.defaultGravityHorizontal = getGravity() & 8388615;
        this.defaultGravityVertical = getGravity() & 112;
        this.nativeEventCount = 0;
        this.isSettingTextFromJS = false;
        this.disableFullscreen = false;
        this.listeners = null;
        this.stagedInputType = getInputType();
        if (this.keyListener == null) {
            this.keyListener = new InternalKeyListener();
        }
        this.scrollWatcher = null;
        this.textAttributes = new TextAttributes();
        applyTextAttributes();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26 && i3 <= 27) {
            setLayerType(1, null);
        }
        final boolean zIsFocusable = isFocusable();
        final int importantForAccessibility = getImportantForAccessibility();
        AbstractC0872f0.o(this, new ReactAccessibilityDelegate(zIsFocusable, importantForAccessibility) { // from class: com.facebook.react.views.textinput.ReactEditText$editTextAccessibilityDelegate$1
            @Override // com.facebook.react.uimanager.ReactAccessibilityDelegate, androidx.core.view.C0863b
            public boolean performAccessibilityAction(View host, int action, Bundle args) {
                h.g(host, "host");
                if (action != 16) {
                    return super.performAccessibilityAction(host, action, args);
                }
                Editable text = this.this$0.getText();
                if (text == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                int length = text.length();
                if (length > 0) {
                    this.this$0.setSelection(length);
                }
                return this.this$0.requestFocusProgrammatically();
            }
        });
        ActionMode.Callback callback = new ActionMode.Callback() { // from class: com.facebook.react.views.textinput.ReactEditText$customActionModeCallback$1
            @Override // android.view.ActionMode.Callback
            public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
                h.g(mode, "mode");
                h.g(item, "item");
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onCreateActionMode(ActionMode mode, Menu menu) {
                h.g(mode, "mode");
                h.g(menu, "menu");
                if (this.this$0.contextMenuHidden) {
                    return false;
                }
                menu.removeItem(R.id.pasteAsPlainText);
                return true;
            }

            @Override // android.view.ActionMode.Callback
            public void onDestroyActionMode(ActionMode mode) {
                h.g(mode, "mode");
            }

            @Override // android.view.ActionMode.Callback
            public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
                h.g(mode, "mode");
                h.g(menu, "menu");
                return true;
            }
        };
        setCustomSelectionActionModeCallback(callback);
        setCustomInsertionActionModeCallback(callback);
    }

    private final void addSpansFromStyleAttributes(SpannableStringBuilder workingText) {
        workingText.setSpan(new ReactAbsoluteSizeSpan(this.textAttributes.getEffectiveFontSize()), 0, workingText.length(), 16711698);
        workingText.setSpan(new ReactForegroundColorSpan(getCurrentTextColor()), 0, workingText.length(), 16711698);
        Integer backgroundColor = BackgroundStyleApplicator.getBackgroundColor(this);
        if (backgroundColor != null && backgroundColor.intValue() != 0) {
            workingText.setSpan(new ReactBackgroundColorSpan(backgroundColor.intValue()), 0, workingText.length(), 16711698);
        }
        if ((getPaintFlags() & 16) != 0) {
            workingText.setSpan(new ReactStrikethroughSpan(), 0, workingText.length(), 16711698);
        }
        if ((getPaintFlags() & 8) != 0) {
            workingText.setSpan(new ReactUnderlineSpan(), 0, workingText.length(), 16711698);
        }
        float effectiveLetterSpacing = this.textAttributes.getEffectiveLetterSpacing();
        if (!Float.isNaN(effectiveLetterSpacing)) {
            workingText.setSpan(new CustomLetterSpacingSpan(effectiveLetterSpacing), 0, workingText.length(), 16711698);
        }
        if (this.fontStyle != -1 || this.fontWeight != -1 || this.fontFamily != null || getFontFeatureSettings() != null) {
            int i3 = this.fontStyle;
            int i10 = this.fontWeight;
            String fontFeatureSettings = getFontFeatureSettings();
            String str = this.fontFamily;
            AssetManager assets = getContext().getAssets();
            h.f(assets, "getAssets(...)");
            workingText.setSpan(new CustomStyleSpan(i3, i10, fontFeatureSettings, str, assets), 0, workingText.length(), 16711698);
        }
        float effectiveLineHeight = this.textAttributes.getEffectiveLineHeight();
        if (Float.isNaN(effectiveLineHeight)) {
            return;
        }
        workingText.setSpan(new CustomLineHeightSpan(effectiveLineHeight), 0, workingText.length(), 16711698);
    }

    private final int clampToTextLength(int value) {
        int length;
        if (getText() == null) {
            length = 0;
        } else {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            length = text.length();
        }
        return (int) Math.max(0.0d, Math.min(value, length));
    }

    private final TextWatcherDelegator getTextWatcherDelegator() {
        if (this.textWatcherDelegator == null) {
            this.textWatcherDelegator = new TextWatcherDelegator();
        }
        return this.textWatcherDelegator;
    }

    private final boolean isSecureText() {
        return (getInputType() & 144) != 0;
    }

    private final void manageSpans(SpannableStringBuilder spannableStringBuilder) {
        Editable text = getText();
        if (text == null) {
            throw new IllegalStateException("Required value was null.");
        }
        for (Object obj : text.getSpans(0, length(), Object.class)) {
            int spanFlags = text.getSpanFlags(obj);
            boolean z10 = (spanFlags & 33) == 33;
            if (obj instanceof ReactSpan) {
                text.removeSpan(obj);
            }
            if (z10) {
                int spanStart = text.getSpanStart(obj);
                int spanEnd = text.getSpanEnd(obj);
                text.removeSpan(obj);
                if (INSTANCE.sameTextForSpan(text, spannableStringBuilder, spanStart, spanEnd)) {
                    spannableStringBuilder.setSpan(obj, spanStart, spanEnd, spanFlags);
                }
            }
        }
    }

    private final void maybeSetText(ReactTextUpdate reactTextUpdate) {
        if (!(isSecureText() && h.b(getText(), reactTextUpdate.getText())) && canUpdateWithEventCount(reactTextUpdate.getJsEventCounter())) {
            if (DEBUG_MODE) {
                p252u2.a.f(this.TAG, "maybeSetText[" + getId() + "]: current text: " + ((Object) getText()) + " update: " + ((Object) reactTextUpdate.getText()));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(reactTextUpdate.getText());
            manageSpans(spannableStringBuilder);
            stripStyleEquivalentSpans(spannableStringBuilder);
            this.containsImages = reactTextUpdate.getContainsImages();
            this.disableTextDiffing = true;
            if (reactTextUpdate.getText().length() == 0) {
                setText((CharSequence) null);
            } else {
                Editable text = getText();
                if (text == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                text.replace(0, length(), spannableStringBuilder);
            }
            this.disableTextDiffing = false;
            if (getBreakStrategy() != reactTextUpdate.getTextBreakStrategy()) {
                setBreakStrategy(reactTextUpdate.getTextBreakStrategy());
            }
            updateCachedSpannable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onContentSizeChange() {
        ContentSizeWatcher contentSizeWatcher = this.contentSizeWatcher;
        if (contentSizeWatcher != null) {
            contentSizeWatcher.onLayout();
        }
        setIntrinsicContentSize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean requestFocusProgrammatically() {
        boolean zRequestFocus = super.requestFocus(130, null);
        if (isInTouchMode() && getShowSoftInputOnFocus()) {
            showSoftKeyboard();
        }
        return zRequestFocus;
    }

    private final void setIntrinsicContentSize() {
        ReactContext reactContext = UIManagerHelper.getReactContext(this);
        if (ReactBuildConfig.UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE || this.stateWrapper != null || reactContext.isBridgeless()) {
            return;
        }
        ReactTextInputLocalData reactTextInputLocalData = new ReactTextInputLocalData(this);
        UIManagerModule uIManagerModule = (UIManagerModule) reactContext.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.setViewLocalData(getId(), reactTextInputLocalData);
        }
    }

    private final <T> void stripSpansOfKind(SpannableStringBuilder sb2, Class<T> clazz, f shouldStrip) {
        C0896t c0896tK = h.k(sb2.getSpans(0, sb2.length(), clazz));
        while (c0896tK.hasNext()) {
            Object next = c0896tK.next();
            if (shouldStrip.test(next)) {
                sb2.removeSpan(next);
            }
        }
    }

    private final void stripStyleEquivalentSpans(SpannableStringBuilder sb2) {
        final int i3 = 0;
        stripSpansOfKind(sb2, ReactAbsoluteSizeSpan.class, new f(this) { // from class: com.facebook.react.views.textinput.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ReactEditText f20395b;

            {
                this.f20395b = this;
            }

            @Override // androidx.core.util.f
            public final boolean test(Object obj) {
                switch (i3) {
                    case 0:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$1(this.f20395b, (ReactAbsoluteSizeSpan) obj);
                    case 1:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$2(this.f20395b, (ReactBackgroundColorSpan) obj);
                    case 2:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$3(this.f20395b, (ReactForegroundColorSpan) obj);
                    case 3:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$4(this.f20395b, (ReactStrikethroughSpan) obj);
                    case 4:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$5(this.f20395b, (ReactUnderlineSpan) obj);
                    case 5:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$6(this.f20395b, (CustomLetterSpacingSpan) obj);
                    default:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$7(this.f20395b, (CustomStyleSpan) obj);
                }
            }
        });
        final int i10 = 1;
        stripSpansOfKind(sb2, ReactBackgroundColorSpan.class, new f(this) { // from class: com.facebook.react.views.textinput.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ReactEditText f20395b;

            {
                this.f20395b = this;
            }

            @Override // androidx.core.util.f
            public final boolean test(Object obj) {
                switch (i10) {
                    case 0:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$1(this.f20395b, (ReactAbsoluteSizeSpan) obj);
                    case 1:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$2(this.f20395b, (ReactBackgroundColorSpan) obj);
                    case 2:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$3(this.f20395b, (ReactForegroundColorSpan) obj);
                    case 3:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$4(this.f20395b, (ReactStrikethroughSpan) obj);
                    case 4:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$5(this.f20395b, (ReactUnderlineSpan) obj);
                    case 5:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$6(this.f20395b, (CustomLetterSpacingSpan) obj);
                    default:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$7(this.f20395b, (CustomStyleSpan) obj);
                }
            }
        });
        final int i11 = 2;
        stripSpansOfKind(sb2, ReactForegroundColorSpan.class, new f(this) { // from class: com.facebook.react.views.textinput.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ReactEditText f20395b;

            {
                this.f20395b = this;
            }

            @Override // androidx.core.util.f
            public final boolean test(Object obj) {
                switch (i11) {
                    case 0:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$1(this.f20395b, (ReactAbsoluteSizeSpan) obj);
                    case 1:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$2(this.f20395b, (ReactBackgroundColorSpan) obj);
                    case 2:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$3(this.f20395b, (ReactForegroundColorSpan) obj);
                    case 3:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$4(this.f20395b, (ReactStrikethroughSpan) obj);
                    case 4:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$5(this.f20395b, (ReactUnderlineSpan) obj);
                    case 5:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$6(this.f20395b, (CustomLetterSpacingSpan) obj);
                    default:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$7(this.f20395b, (CustomStyleSpan) obj);
                }
            }
        });
        final int i12 = 3;
        stripSpansOfKind(sb2, ReactStrikethroughSpan.class, new f(this) { // from class: com.facebook.react.views.textinput.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ReactEditText f20395b;

            {
                this.f20395b = this;
            }

            @Override // androidx.core.util.f
            public final boolean test(Object obj) {
                switch (i12) {
                    case 0:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$1(this.f20395b, (ReactAbsoluteSizeSpan) obj);
                    case 1:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$2(this.f20395b, (ReactBackgroundColorSpan) obj);
                    case 2:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$3(this.f20395b, (ReactForegroundColorSpan) obj);
                    case 3:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$4(this.f20395b, (ReactStrikethroughSpan) obj);
                    case 4:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$5(this.f20395b, (ReactUnderlineSpan) obj);
                    case 5:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$6(this.f20395b, (CustomLetterSpacingSpan) obj);
                    default:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$7(this.f20395b, (CustomStyleSpan) obj);
                }
            }
        });
        final int i13 = 4;
        stripSpansOfKind(sb2, ReactUnderlineSpan.class, new f(this) { // from class: com.facebook.react.views.textinput.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ReactEditText f20395b;

            {
                this.f20395b = this;
            }

            @Override // androidx.core.util.f
            public final boolean test(Object obj) {
                switch (i13) {
                    case 0:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$1(this.f20395b, (ReactAbsoluteSizeSpan) obj);
                    case 1:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$2(this.f20395b, (ReactBackgroundColorSpan) obj);
                    case 2:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$3(this.f20395b, (ReactForegroundColorSpan) obj);
                    case 3:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$4(this.f20395b, (ReactStrikethroughSpan) obj);
                    case 4:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$5(this.f20395b, (ReactUnderlineSpan) obj);
                    case 5:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$6(this.f20395b, (CustomLetterSpacingSpan) obj);
                    default:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$7(this.f20395b, (CustomStyleSpan) obj);
                }
            }
        });
        final int i14 = 5;
        stripSpansOfKind(sb2, CustomLetterSpacingSpan.class, new f(this) { // from class: com.facebook.react.views.textinput.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ReactEditText f20395b;

            {
                this.f20395b = this;
            }

            @Override // androidx.core.util.f
            public final boolean test(Object obj) {
                switch (i14) {
                    case 0:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$1(this.f20395b, (ReactAbsoluteSizeSpan) obj);
                    case 1:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$2(this.f20395b, (ReactBackgroundColorSpan) obj);
                    case 2:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$3(this.f20395b, (ReactForegroundColorSpan) obj);
                    case 3:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$4(this.f20395b, (ReactStrikethroughSpan) obj);
                    case 4:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$5(this.f20395b, (ReactUnderlineSpan) obj);
                    case 5:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$6(this.f20395b, (CustomLetterSpacingSpan) obj);
                    default:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$7(this.f20395b, (CustomStyleSpan) obj);
                }
            }
        });
        final int i15 = 6;
        stripSpansOfKind(sb2, CustomStyleSpan.class, new f(this) { // from class: com.facebook.react.views.textinput.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ReactEditText f20395b;

            {
                this.f20395b = this;
            }

            @Override // androidx.core.util.f
            public final boolean test(Object obj) {
                switch (i15) {
                    case 0:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$1(this.f20395b, (ReactAbsoluteSizeSpan) obj);
                    case 1:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$2(this.f20395b, (ReactBackgroundColorSpan) obj);
                    case 2:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$3(this.f20395b, (ReactForegroundColorSpan) obj);
                    case 3:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$4(this.f20395b, (ReactStrikethroughSpan) obj);
                    case 4:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$5(this.f20395b, (ReactUnderlineSpan) obj);
                    case 5:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$6(this.f20395b, (CustomLetterSpacingSpan) obj);
                    default:
                        return ReactEditText.stripStyleEquivalentSpans$lambda$7(this.f20395b, (CustomStyleSpan) obj);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stripStyleEquivalentSpans$lambda$1(ReactEditText reactEditText, ReactAbsoluteSizeSpan span) {
        h.g(span, "span");
        return span.getSize() == reactEditText.textAttributes.getEffectiveFontSize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stripStyleEquivalentSpans$lambda$2(ReactEditText reactEditText, ReactBackgroundColorSpan span) {
        h.g(span, "span");
        int backgroundColor = span.getBackgroundColor();
        Integer backgroundColor2 = BackgroundStyleApplicator.getBackgroundColor(reactEditText);
        return backgroundColor2 != null && backgroundColor == backgroundColor2.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stripStyleEquivalentSpans$lambda$3(ReactEditText reactEditText, ReactForegroundColorSpan span) {
        h.g(span, "span");
        return span.getForegroundColor() == reactEditText.getCurrentTextColor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stripStyleEquivalentSpans$lambda$4(ReactEditText reactEditText, ReactStrikethroughSpan reactStrikethroughSpan) {
        return (reactEditText.getPaintFlags() & 16) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stripStyleEquivalentSpans$lambda$5(ReactEditText reactEditText, ReactUnderlineSpan reactUnderlineSpan) {
        return (reactEditText.getPaintFlags() & 8) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stripStyleEquivalentSpans$lambda$6(ReactEditText reactEditText, CustomLetterSpacingSpan span) {
        h.g(span, "span");
        return span.getSpacing() == reactEditText.textAttributes.getEffectiveLetterSpacing();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stripStyleEquivalentSpans$lambda$7(ReactEditText reactEditText, CustomStyleSpan span) {
        h.g(span, "span");
        return span.getStyle() == reactEditText.fontStyle && h.b(span.getFontFamily(), reactEditText.fontFamily) && span.getWeight() == reactEditText.fontWeight && h.b(span.getFontFeatureSettings(), reactEditText.getFontFeatureSettings());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    public final void updateCachedSpannable() {
        if (this.stateWrapper == null || getId() == -1) {
            return;
        }
        Editable text = getText();
        boolean z10 = text == null || text.length() == 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (text != null && !z10) {
            try {
                spannableStringBuilder.append(text.subSequence(0, text.length()));
            } catch (IndexOutOfBoundsException e10) {
                ReactSoftExceptionLogger.logSoftException(this.TAG, e10);
            }
        }
        if (z10) {
            if (getHint() != null) {
                CharSequence hint = getHint();
                h.f(hint, "getHint(...)");
                if (hint.length() > 0) {
                    spannableStringBuilder.append(getHint());
                } else if (ViewUtil.getUIManagerType(this) != 2) {
                    spannableStringBuilder.append("I");
                }
            } else if (ViewUtil.getUIManagerType(this) != 2) {
                spannableStringBuilder.append("I");
            }
        }
        addSpansFromStyleAttributes(spannableStringBuilder);
        spannableStringBuilder.setSpan(new ReactTextPaintHolderSpan(new TextPaint(getPaint())), 0, spannableStringBuilder.length(), 18);
        TextLayoutManager.INSTANCE.setCachedSpannableForTag(getId(), spannableStringBuilder);
    }

    private final void updateImeOptions() {
        String str = this.returnKeyType;
        int i3 = 6;
        if (str != null) {
            switch (str.hashCode()) {
                case -1273775369:
                    if (str.equals("previous")) {
                        i3 = 7;
                    }
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        i3 = 3;
                    }
                    break;
                case 3304:
                    if (str.equals("go")) {
                        i3 = 2;
                    }
                    break;
                case 3089282:
                    str.equals("done");
                    break;
                case 3377907:
                    if (str.equals("next")) {
                        i3 = 5;
                    }
                    break;
                case 3387192:
                    if (str.equals("none")) {
                        i3 = 1;
                    }
                    break;
                case 3526536:
                    if (str.equals("send")) {
                        i3 = 4;
                    }
                    break;
            }
        }
        if (this.disableFullscreen) {
            i3 |= 33554432;
        }
        setImeOptions(i3);
    }

    @Override // android.widget.TextView
    public void addTextChangedListener(TextWatcher watcher) {
        h.g(watcher, "watcher");
        if (this.listeners == null) {
            this.listeners = new CopyOnWriteArrayList<>();
            super.addTextChangedListener(getTextWatcherDelegator());
        }
        CopyOnWriteArrayList<TextWatcher> copyOnWriteArrayList = this.listeners;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(watcher);
        }
    }

    public final void applyTextAttributes() {
        setTextSize(0, this.textAttributes.getEffectiveFontSize());
        float effectiveLetterSpacing = this.textAttributes.getEffectiveLetterSpacing();
        if (Float.isNaN(effectiveLetterSpacing)) {
            return;
        }
        setLetterSpacing(effectiveLetterSpacing);
    }

    public final boolean canUpdateWithEventCount(int eventCounter) {
        return eventCounter >= this.nativeEventCount;
    }

    public final void clearFocusAndMaybeRefocus$ReactAndroid_release() {
        if (Build.VERSION.SDK_INT > 28 || !isInTouchMode()) {
            super.clearFocus();
        } else {
            View rootView = getRootView();
            h.e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) rootView;
            int descendantFocusability = viewGroup.getDescendantFocusability();
            viewGroup.setDescendantFocusability(393216);
            super.clearFocus();
            viewGroup.setDescendantFocusability(descendantFocusability);
        }
        hideSoftKeyboard();
    }

    public final void clearFocusFromJS$ReactAndroid_release() {
        clearFocusAndMaybeRefocus$ReactAndroid_release();
    }

    public final void commitStagedInputType$ReactAndroid_release() {
        if (getInputType() != this.stagedInputType) {
            int selectionStart = getSelectionStart();
            int selectionEnd = getSelectionEnd();
            setInputType(this.stagedInputType);
            maybeSetSelection(selectionStart, selectionEnd);
        }
    }

    @SuppressLint({"ClassImplementsFinalize"})
    public final void finalize() {
        if (DEBUG_MODE) {
            p252u2.a.f(this.TAG, "finalize[" + getId() + "] delete cached spannable");
        }
        TextLayoutManager.INSTANCE.deleteCachedSpannableForTag(getId());
    }

    public final int getBorderColor(int position) {
        Integer borderColor = BackgroundStyleApplicator.getBorderColor(this, (LogicalEdge) LogicalEdge.getEntries().get(position));
        if (borderColor != null) {
            return borderColor.intValue();
        }
        return 0;
    }

    public final boolean getContainsImages() {
        return this.containsImages;
    }

    /* JADX INFO: renamed from: getDisableFullscreenUI, reason: from getter */
    public final boolean getDisableFullscreen() {
        return this.disableFullscreen;
    }

    /* JADX INFO: renamed from: getDisableTextDiffing$ReactAndroid_release, reason: from getter */
    public final boolean getDisableTextDiffing() {
        return this.disableTextDiffing;
    }

    public final List<String> getDragAndDropFilter() {
        return this.dragAndDropFilter;
    }

    public final int getGravityHorizontal$ReactAndroid_release() {
        return getGravity() & 8388615;
    }

    public final int getGravityVertical$ReactAndroid_release() {
        return getGravity() & 112;
    }

    public final int getNativeEventCount() {
        return this.nativeEventCount;
    }

    public final String getReturnKeyType() {
        return this.returnKeyType;
    }

    public final int getStagedInputType() {
        return this.stagedInputType;
    }

    public final StateWrapper getStateWrapper() {
        return this.stateWrapper;
    }

    public final String getSubmitBehavior() {
        return this.submitBehavior;
    }

    public final void hideSoftKeyboard() {
        this.inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
    }

    public final int incrementAndGetEventCounter() {
        int i3 = this.nativeEventCount + 1;
        this.nativeEventCount = i3;
        return i3;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        h.g(drawable, "drawable");
        if (this.containsImages) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C0896t c0896tK = h.k((TextInlineImageSpan[]) text.getSpans(0, text.length(), TextInlineImageSpan.class));
            while (c0896tK.hasNext()) {
                if (((TextInlineImageSpan) c0896tK.next()).getDrawable() == drawable) {
                    invalidate();
                }
            }
        }
        super.invalidateDrawable(drawable);
    }

    @Override // android.view.View
    public boolean isLayoutRequested() {
        return false;
    }

    public final boolean isMultiline$ReactAndroid_release() {
        return (getInputType() & 131072) != 0;
    }

    /* JADX INFO: renamed from: isSettingTextFromJS, reason: from getter */
    public final boolean getIsSettingTextFromJS() {
        return this.isSettingTextFromJS;
    }

    /* JADX INFO: renamed from: isSettingTextFromState, reason: from getter */
    public final boolean getIsSettingTextFromState() {
        return this.isSettingTextFromState;
    }

    public final void maybeSetSelection(int eventCounter, int start, int end) {
        if (canUpdateWithEventCount(eventCounter)) {
            maybeSetSelection(start, end);
        }
    }

    public final void maybeSetTextFromJS(ReactTextUpdate reactTextUpdate) {
        h.g(reactTextUpdate, "reactTextUpdate");
        this.isSettingTextFromJS = true;
        maybeSetText(reactTextUpdate);
        this.isSettingTextFromJS = false;
    }

    public final void maybeSetTextFromState(ReactTextUpdate reactTextUpdate) {
        h.g(reactTextUpdate, "reactTextUpdate");
        this.isSettingTextFromState = true;
        maybeSetText(reactTextUpdate);
        this.isSettingTextFromState = false;
    }

    public final void maybeUpdateTypeface() {
        if (this.typefaceDirty) {
            this.typefaceDirty = false;
            Typeface typeface = getTypeface();
            int i3 = this.fontStyle;
            int i10 = this.fontWeight;
            String str = this.fontFamily;
            AssetManager assets = getContext().getAssets();
            h.f(assets, "getAssets(...)");
            setTypeface(ReactTypefaceUtils.applyStyles(typeface, i3, i10, str, assets));
            setPaintFlags((this.fontStyle == -1 && this.fontWeight == -1 && this.fontFamily == null && getFontFeatureSettings() == null) ? getPaintFlags() & GifError.ERR_UNKNOWN_CHIP : getPaintFlags() | 128);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        super.setTextIsSelectable(true);
        maybeSetSelection(selectionStart, selectionEnd);
        if (this.containsImages) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C0896t c0896tK = h.k((TextInlineImageSpan[]) text.getSpans(0, text.length(), TextInlineImageSpan.class));
            while (c0896tK.hasNext()) {
                ((TextInlineImageSpan) c0896tK.next()).onAttachedToWindow();
            }
        }
        if (this.autoFocus && !this.didAttachToWindow) {
            requestFocusProgrammatically();
        }
        this.didAttachToWindow = true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        h.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture() && ReactNativeFeatureFlags.enableFontScaleChangesUpdatingLayout()) {
            applyTextAttributes();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        h.g(outAttrs, "outAttrs");
        ReactContext reactContext = UIManagerHelper.getReactContext(this);
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(outAttrs);
        if (inputConnectionOnCreateInputConnection != null && this.onKeyPress) {
            EventDispatcher eventDispatcher = this.eventDispatcher;
            if (eventDispatcher == null) {
                throw new IllegalStateException("Required value was null.");
            }
            inputConnectionOnCreateInputConnection = new ReactEditTextInputConnectionWrapper(inputConnectionOnCreateInputConnection, reactContext, this, eventDispatcher);
        }
        if (isMultiline$ReactAndroid_release() && (shouldBlurOnReturn() || shouldSubmitOnReturn())) {
            outAttrs.imeOptions &= -1073741825;
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.containsImages) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C0896t c0896tK = h.k((TextInlineImageSpan[]) text.getSpans(0, text.length(), TextInlineImageSpan.class));
            while (c0896tK.hasNext()) {
                ((TextInlineImageSpan) c0896tK.next()).onDetachedFromWindow();
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent event) {
        h.g(event, "event");
        List<String> list = this.dragAndDropFilter;
        if (list != null && event.getAction() == 1) {
            if (list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (event.getClipDescription().hasMimeType((String) it.next())) {
                }
            }
            return false;
        }
        return super.onDragEvent(event);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        h.g(canvas, "canvas");
        if (this.overflow != Overflow.VISIBLE) {
            BackgroundStyleApplicator.clipToPaddingBox(this, canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        if (this.containsImages) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C0896t c0896tK = h.k((TextInlineImageSpan[]) text.getSpans(0, text.length(), TextInlineImageSpan.class));
            while (c0896tK.hasNext()) {
                ((TextInlineImageSpan) c0896tK.next()).onFinishTemporaryDetach();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean focused, int direction, Rect previouslyFocusedRect) {
        SelectionWatcher selectionWatcher;
        super.onFocusChanged(focused, direction, previouslyFocusedRect);
        if (!focused || (selectionWatcher = this.selectionWatcher) == null || selectionWatcher == null) {
            return;
        }
        selectionWatcher.onSelectionChanged(getSelectionStart(), getSelectionEnd());
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        h.g(event, "event");
        if (keyCode != 66 || isMultiline$ReactAndroid_release()) {
            return super.onKeyUp(keyCode, event);
        }
        hideSoftKeyboard();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        onContentSizeChange();
        if (this.selectTextOnFocus && isFocused()) {
            selectAll();
            this.selectTextOnFocus = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onScrollChanged(int horiz, int vert, int oldHoriz, int oldVert) {
        super.onScrollChanged(horiz, vert, oldHoriz, oldVert);
        ScrollWatcher scrollWatcher = this.scrollWatcher;
        if (scrollWatcher != null) {
            scrollWatcher.onScrollChanged(horiz, vert, oldHoriz, oldVert);
        }
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int selStart, int selEnd) {
        SelectionWatcher selectionWatcher;
        if (DEBUG_MODE) {
            String str = this.TAG;
            StringBuilder sbL = d.l(getId(), selStart, "onSelectionChanged[", "]: ", " ");
            sbL.append(selEnd);
            p252u2.a.f(str, sbL.toString());
        }
        super.onSelectionChanged(selStart, selEnd);
        if (this.selectionWatcher == null || !hasFocus() || (selectionWatcher = this.selectionWatcher) == null) {
            return;
        }
        selectionWatcher.onSelectionChanged(selStart, selEnd);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        if (this.containsImages) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C0896t c0896tK = h.k((TextInlineImageSpan[]) text.getSpans(0, text.length(), TextInlineImageSpan.class));
            while (c0896tK.hasNext()) {
                ((TextInlineImageSpan) c0896tK.next()).onStartTemporaryDetach();
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int id2) {
        if (id2 == 16908322) {
            id2 = R.id.pasteAsPlainText;
        }
        return super.onTextContextMenuItem(id2);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        h.g(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            this.detectScrollMovement = true;
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 2 && this.detectScrollMovement) {
            if (!canScrollVertically(-1) && !canScrollVertically(1) && !canScrollHorizontally(-1) && !canScrollHorizontally(1)) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.detectScrollMovement = false;
        }
        return super.onTouchEvent(ev);
    }

    @Override // android.widget.TextView
    public void removeTextChangedListener(TextWatcher watcher) {
        h.g(watcher, "watcher");
        CopyOnWriteArrayList<TextWatcher> copyOnWriteArrayList = this.listeners;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(watcher);
            if (copyOnWriteArrayList.isEmpty()) {
                this.listeners = null;
                super.removeTextChangedListener(getTextWatcherDelegator());
            }
        }
    }

    public final void requestFocusFromJS() {
        requestFocusProgrammatically();
    }

    public final void setAllowFontScaling(boolean allowFontScaling) {
        if (this.textAttributes.getAllowFontScaling() != allowFontScaling) {
            this.textAttributes.setAllowFontScaling(allowFontScaling);
            applyTextAttributes();
        }
    }

    public final void setAutoFocus(boolean autoFocus) {
        this.autoFocus = autoFocus;
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        BackgroundStyleApplicator.setBackgroundColor(this, Integer.valueOf(color));
    }

    public final void setBorderColor(int position, Integer color) {
        BackgroundStyleApplicator.setBorderColor(this, (LogicalEdge) LogicalEdge.getEntries().get(position), color);
    }

    public final void setBorderRadius(float borderRadius) {
        setBorderRadius(borderRadius, BorderRadiusProp.BORDER_RADIUS.ordinal());
    }

    public final void setBorderStyle(String style) {
        BackgroundStyleApplicator.setBorderStyle(this, style == null ? null : BorderStyle.INSTANCE.fromString(style));
    }

    public final void setBorderWidth(int position, float width) {
        BackgroundStyleApplicator.setBorderWidth(this, (LogicalEdge) LogicalEdge.getEntries().get(position), Float.valueOf(PixelUtil.toDIPFromPixel(width)));
    }

    public final void setContainsImages(boolean z10) {
        this.containsImages = z10;
    }

    public final void setContentSizeWatcher(ContentSizeWatcher contentSizeWatcher) {
        this.contentSizeWatcher = contentSizeWatcher;
    }

    public final void setContextMenuHidden(boolean contextMenuHidden) {
        this.contextMenuHidden = contextMenuHidden;
    }

    public final void setDisableFullscreenUI(boolean z10) {
        this.disableFullscreen = z10;
        updateImeOptions();
    }

    public final void setDisableTextDiffing$ReactAndroid_release(boolean z10) {
        this.disableTextDiffing = z10;
    }

    public final void setDragAndDropFilter(List<String> list) {
        this.dragAndDropFilter = list;
    }

    public final void setEventDispatcher(EventDispatcher eventDispatcher) {
        this.eventDispatcher = eventDispatcher;
    }

    public final void setFontFamily(String fontFamily) {
        this.fontFamily = fontFamily;
        this.typefaceDirty = true;
    }

    @Override // android.widget.TextView
    public void setFontFeatureSettings(String fontFeatureSettings) {
        if (h.b(fontFeatureSettings, getFontFeatureSettings())) {
            return;
        }
        super.setFontFeatureSettings(fontFeatureSettings);
        this.typefaceDirty = true;
    }

    public final void setFontSize(float fontSize) {
        this.textAttributes.setFontSize(fontSize);
        applyTextAttributes();
    }

    public final void setFontStyle(String fontStyleString) {
        int fontStyle = ReactTypefaceUtils.parseFontStyle(fontStyleString);
        if (fontStyle != this.fontStyle) {
            this.fontStyle = fontStyle;
            this.typefaceDirty = true;
        }
    }

    public final void setFontWeight(String fontWeightString) {
        int fontWeight = ReactTypefaceUtils.parseFontWeight(fontWeightString);
        if (fontWeight != this.fontWeight) {
            this.fontWeight = fontWeight;
            this.typefaceDirty = true;
        }
    }

    public final void setGravityHorizontal$ReactAndroid_release(int i3) {
        if (i3 == 0) {
            i3 = this.defaultGravityHorizontal;
        }
        setGravity(i3 | (getGravity() & (-8388616)));
    }

    public final void setGravityVertical$ReactAndroid_release(int i3) {
        if (i3 == 0) {
            i3 = this.defaultGravityVertical;
        }
        setGravity(i3 | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setInputType(int type) {
        Typeface typeface = super.getTypeface();
        super.setInputType(type);
        this.stagedInputType = type;
        super.setTypeface(typeface);
        if (isMultiline$ReactAndroid_release()) {
            setSingleLine(false);
        }
        if (this.keyListener == null) {
            this.keyListener = new InternalKeyListener();
        }
        InternalKeyListener internalKeyListener = this.keyListener;
        if (internalKeyListener != null) {
            internalKeyListener.setInputType(type);
        }
        super.setKeyListener(this.keyListener);
    }

    public final void setLetterSpacingPt(float letterSpacingPt) {
        this.textAttributes.setLetterSpacing(letterSpacingPt);
        applyTextAttributes();
    }

    @Override // android.widget.TextView
    public void setLineHeight(int lineHeight) {
        this.textAttributes.setLineHeight(lineHeight);
    }

    public final void setMaxFontSizeMultiplier(float maxFontSizeMultiplier) {
        if (maxFontSizeMultiplier == this.textAttributes.getMaxFontSizeMultiplier()) {
            return;
        }
        this.textAttributes.setMaxFontSizeMultiplier(maxFontSizeMultiplier);
        applyTextAttributes();
    }

    public final void setNativeEventCount(int i3) {
        this.nativeEventCount = i3;
    }

    public final void setOnKeyPress(boolean onKeyPress) {
        this.onKeyPress = onKeyPress;
    }

    public final void setOverflow(String overflow) {
        if (overflow == null) {
            this.overflow = Overflow.VISIBLE;
        } else {
            Overflow overflowFromString = Overflow.INSTANCE.fromString(overflow);
            if (overflowFromString == null) {
                overflowFromString = Overflow.VISIBLE;
            }
            this.overflow = overflowFromString;
        }
        invalidate();
    }

    public final void setPlaceholder(String placeholder) {
        if (h.b(placeholder, this.placeholder)) {
            return;
        }
        this.placeholder = placeholder;
        setHint(placeholder);
    }

    public final void setReturnKeyType(String str) {
        this.returnKeyType = str;
        updateImeOptions();
    }

    public final void setScrollWatcher(ScrollWatcher scrollWatcher) {
        this.scrollWatcher = scrollWatcher;
    }

    public final void setSelectTextOnFocus(boolean selectTextOnFocus) {
        super.setSelectAllOnFocus(selectTextOnFocus);
        this.selectTextOnFocus = selectTextOnFocus;
    }

    @Override // android.widget.EditText
    public void setSelection(int start, int end) {
        if (DEBUG_MODE) {
            String str = this.TAG;
            StringBuilder sbL = d.l(getId(), start, "setSelection[", "]: ", " ");
            sbL.append(end);
            p252u2.a.f(str, sbL.toString());
        }
        super.setSelection(start, end);
    }

    public final void setSelectionWatcher$ReactAndroid_release(SelectionWatcher selectionWatcher) {
        this.selectionWatcher = selectionWatcher;
    }

    public final void setSettingTextFromJS(boolean z10) {
        this.isSettingTextFromJS = z10;
    }

    public final void setSettingTextFromState(boolean z10) {
        this.isSettingTextFromState = z10;
    }

    public final void setStagedInputType(int i3) {
        this.stagedInputType = i3;
    }

    public final void setStateWrapper(StateWrapper stateWrapper) {
        this.stateWrapper = stateWrapper;
    }

    public final void setSubmitBehavior(String str) {
        this.submitBehavior = str;
    }

    public final boolean shouldBlurOnReturn() {
        String str = this.submitBehavior;
        if (str == null) {
            return !isMultiline$ReactAndroid_release();
        }
        return str.equals("blurAndSubmit");
    }

    public final boolean shouldSubmitOnReturn() {
        String str = this.submitBehavior;
        if (str == null) {
            return !isMultiline$ReactAndroid_release();
        }
        return str.equals("submit") || str.equals("blurAndSubmit");
    }

    public final boolean showSoftKeyboard() {
        return this.inputMethodManager.showSoftInput(this, 0);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        h.g(drawable, "drawable");
        if (this.containsImages) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C0896t c0896tK = h.k((TextInlineImageSpan[]) text.getSpans(0, text.length(), TextInlineImageSpan.class));
            while (c0896tK.hasNext()) {
                if (((TextInlineImageSpan) c0896tK.next()).getDrawable() == drawable) {
                    return true;
                }
            }
        }
        return super.verifyDrawable(drawable);
    }

    public final void setBorderRadius(float borderRadius, int position) {
        BackgroundStyleApplicator.setBorderRadius(this, (BorderRadiusProp) BorderRadiusProp.getEntries().get(position), Float.isNaN(borderRadius) ? null : new LengthPercentage(PixelUtil.toDIPFromPixel(borderRadius), LengthPercentageType.POINT));
    }

    private final void maybeSetSelection(int start, int end) {
        if (start == -1 || end == -1) {
            return;
        }
        setSelection(clampToTextLength(start), clampToTextLength(end));
    }
}
