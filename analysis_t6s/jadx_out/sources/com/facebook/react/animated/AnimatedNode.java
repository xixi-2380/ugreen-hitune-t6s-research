package com.facebook.react.animated;

import androidx.compose.foundation.text.o;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.h;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\f\u0010\u0007J\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u0011\u001a\u00020\u0005H\u0010¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0012H ¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0014R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u001b8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001b8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006!"}, d2 = {"Lcom/facebook/react/animated/AnimatedNode;", "", "<init>", "()V", MapBundleKey.OfflineMapKey.OFFLINE_CHILD, "Lkotlin/m;", "addChild$ReactAndroid_release", "(Lcom/facebook/react/animated/AnimatedNode;)V", "addChild", "removeChild$ReactAndroid_release", "removeChild", "parent", "onAttachedToNode$ReactAndroid_release", "onAttachedToNode", "onDetachedFromNode$ReactAndroid_release", "onDetachedFromNode", "update$ReactAndroid_release", "update", "", "prettyPrint$ReactAndroid_release", "()Ljava/lang/String;", "prettyPrint", "prettyPrintWithChildren$ReactAndroid_release", "prettyPrintWithChildren", "", "children", "Ljava/util/List;", "", "activeIncomingNodes", "I", "BFSColor", "tag", "Companion", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AnimatedNode {
    public static final int DEFAULT_ANIMATED_NODE_CHILD_COUNT = 1;
    public static final int INITIAL_BFS_COLOR = 0;
    public int BFSColor;
    public int activeIncomingNodes;
    public List<AnimatedNode> children;
    public int tag = -1;

    public final void addChild$ReactAndroid_release(AnimatedNode child) {
        h.g(child, "child");
        List arrayList = this.children;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            this.children = arrayList;
        }
        arrayList.add(child);
        child.onAttachedToNode$ReactAndroid_release(this);
    }

    public void onAttachedToNode$ReactAndroid_release(AnimatedNode parent) {
        h.g(parent, "parent");
    }

    public void onDetachedFromNode$ReactAndroid_release(AnimatedNode parent) {
        h.g(parent, "parent");
    }

    public abstract String prettyPrint$ReactAndroid_release();

    public final String prettyPrintWithChildren$ReactAndroid_release() {
        List<AnimatedNode> list = this.children;
        String strI0 = list != null ? s.I0(list, " ", null, null, null, 62) : null;
        return o.m(prettyPrint$ReactAndroid_release(), (strI0 == null || q.N0(strI0)) ? "" : " children: ".concat(strI0));
    }

    public final void removeChild$ReactAndroid_release(AnimatedNode child) {
        h.g(child, "child");
        List<AnimatedNode> list = this.children;
        if (list == null) {
            return;
        }
        child.onDetachedFromNode$ReactAndroid_release(this);
        list.remove(child);
    }

    public void update$ReactAndroid_release() {
    }
}
