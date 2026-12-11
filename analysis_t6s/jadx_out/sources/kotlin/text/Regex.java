package kotlin.text;

import androidx.core.view.C0878i0;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.uimanager.ViewProps;
import com.realsil.sdk.dfu.DfuException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0011\u0018\u0000 =2\u00060\u0001j\u0002`\u0002:\u0002>?B\u0011\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fB\u001f\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0005\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0086\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0017J!\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0019H\u0007¢\u0006\u0004\b$\u0010\u001dJ\u001f\u0010%\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0019H\u0007¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0007¢\u0006\u0004\b(\u0010)J)\u0010(\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00130*¢\u0006\u0004\b(\u0010,J\u001d\u0010-\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0007¢\u0006\u0004\b-\u0010)J%\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070/2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010.\u001a\u00020\u0019¢\u0006\u0004\b0\u00101J'\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070\u001e2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010.\u001a\u00020\u0019H\u0007¢\u0006\u0004\b2\u0010 J\u000f\u00103\u001a\u00020\u0007H\u0016¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0003¢\u0006\u0004\b5\u00106R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00107R\u001e\u00108\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0011\u0010\b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b:\u00104R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lkotlin/text/Regex;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Ljava/util/regex/Pattern;", "nativePattern", "<init>", "(Ljava/util/regex/Pattern;)V", "", "pattern", "(Ljava/lang/String;)V", "Lkotlin/text/RegexOption;", "option", "(Ljava/lang/String;Lkotlin/text/RegexOption;)V", "", "options", "(Ljava/lang/String;Ljava/util/Set;)V", "", "writeReplace", "()Ljava/lang/Object;", "", "input", "", "matches", "(Ljava/lang/CharSequence;)Z", "containsMatchIn", "", "startIndex", "Lkotlin/text/m;", "find", "(Ljava/lang/CharSequence;I)Lkotlin/text/m;", "Lkotlin/sequences/j;", "findAll", "(Ljava/lang/CharSequence;I)Lkotlin/sequences/j;", "matchEntire", "(Ljava/lang/CharSequence;)Lkotlin/text/m;", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "matchAt", "matchesAt", "(Ljava/lang/CharSequence;I)Z", "replacement", "replace", "(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", ViewProps.TRANSFORM, "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "replaceFirst", "limit", "", "split", "(Ljava/lang/CharSequence;I)Ljava/util/List;", "splitToSequence", "toString", "()Ljava/lang/String;", "toPattern", "()Ljava/util/regex/Pattern;", "Ljava/util/regex/Pattern;", "_options", "Ljava/util/Set;", "getPattern", "getOptions", "()Ljava/util/Set;", "Companion", "Serialized", "kotlin/text/o", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Regex implements Serializable {
    public static final o Companion = new o();
    private Set<? extends RegexOption> _options;
    private final Pattern nativePattern;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0002\u0018\u0000 \u00122\u00060\u0001j\u0002`\u0002:\u0001\u0013B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lkotlin/text/Regex$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "pattern", "", "flags", "<init>", "(Ljava/lang/String;I)V", "", "readResolve", "()Ljava/lang/Object;", "Ljava/lang/String;", "getPattern", "()Ljava/lang/String;", "I", "getFlags", "()I", "Companion", "kotlin/text/p", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Serialized implements Serializable {
        public static final p Companion = new p();
        private static final long serialVersionUID = 0;
        private final int flags;
        private final String pattern;

        public Serialized(String pattern, int i3) {
            kotlin.jvm.internal.h.g(pattern, "pattern");
            this.pattern = pattern;
            this.flags = i3;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.pattern, this.flags);
            kotlin.jvm.internal.h.f(patternCompile, "compile(...)");
            return new Regex(patternCompile);
        }

        public final int getFlags() {
            return this.flags;
        }

        public final String getPattern() {
            return this.pattern;
        }
    }

    /* JADX INFO: renamed from: kotlin.text.Regex$findAll$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, m.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final m invoke(m p3) {
            kotlin.jvm.internal.h.g(p3, "p0");
            return ((n) p3).d();
        }
    }

    /* JADX INFO: renamed from: kotlin.text.Regex$splitToSequence$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/l;", "", "Lkotlin/m;", "<anonymous>", "(Lkotlin/sequences/l;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "kotlin.text.Regex$splitToSequence$1", f = "Regex.kt", l = {DfuException.ERROR_SEND_COMMAND_FAIL, DfuException.ERROR_DFU_ALREADY_BE_LATEST_VERSION, 291}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ CharSequence $input;
        final /* synthetic */ int $limit;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CharSequence charSequence, int i3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$input = charSequence;
            this.$limit = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = Regex.this.new AnonymousClass1(this.$input, this.$limit, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x006f A[PHI: r1 r7 r11
  0x006f: PHI (r1v8 int) = (r1v7 int), (r1v12 int) binds: [B:21:0x006c, B:11:0x001d] A[DONT_GENERATE, DONT_INLINE]
  0x006f: PHI (r7v2 kotlin.sequences.l) = (r7v1 kotlin.sequences.l), (r7v4 kotlin.sequences.l) binds: [B:21:0x006c, B:11:0x001d] A[DONT_GENERATE, DONT_INLINE]
  0x006f: PHI (r11v6 java.util.regex.Matcher) = (r11v5 java.util.regex.Matcher), (r11v11 java.util.regex.Matcher) binds: [B:21:0x006c, B:11:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:25:0x0079  */
        /* JADX WARN: Code duplicated, block: B:33:0x00aa A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x006c -> B:23:0x006f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iEnd;
            kotlin.sequences.l lVar;
            Matcher matcher;
            int i3;
            String string;
            String string2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            kotlin.m mVar = kotlin.m.f33901a;
            if (i10 == 0) {
                kotlin.f.b(obj);
                kotlin.sequences.l lVar2 = (kotlin.sequences.l) this.L$0;
                Matcher matcher2 = Regex.this.nativePattern.matcher(this.$input);
                if (this.$limit == 1 || !matcher2.find()) {
                    String string3 = this.$input.toString();
                    this.label = 1;
                    if (lVar2.a(string3, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return mVar;
                }
                iEnd = 0;
                lVar = lVar2;
                matcher = matcher2;
                i3 = 0;
                string = this.$input.subSequence(iEnd, matcher.start()).toString();
                this.L$0 = lVar;
                this.L$1 = matcher;
                this.I$0 = i3;
                this.label = 2;
                if (lVar.a(string, this) != coroutineSingletons) {
                    iEnd = matcher.end();
                    i3++;
                    if (i3 == this.$limit - 1) {
                    }
                    CharSequence charSequence = this.$input;
                    string2 = charSequence.subSequence(iEnd, charSequence.length()).toString();
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 3;
                    if (lVar.a(string2, this) != coroutineSingletons) {
                        return mVar;
                    }
                }
                return coroutineSingletons;
            }
            if (i10 == 1) {
                kotlin.f.b(obj);
                return mVar;
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                return mVar;
            }
            i3 = this.I$0;
            Matcher matcher3 = (Matcher) this.L$1;
            lVar = (kotlin.sequences.l) this.L$0;
            kotlin.f.b(obj);
            matcher = matcher3;
            iEnd = matcher.end();
            i3++;
            if (i3 == this.$limit - 1 && matcher.find()) {
                string = this.$input.subSequence(iEnd, matcher.start()).toString();
                this.L$0 = lVar;
                this.L$1 = matcher;
                this.I$0 = i3;
                this.label = 2;
                if (lVar.a(string, this) != coroutineSingletons) {
                    iEnd = matcher.end();
                    i3++;
                    if (i3 == this.$limit - 1) {
                    }
                    CharSequence charSequence2 = this.$input;
                    string2 = charSequence2.subSequence(iEnd, charSequence2.length()).toString();
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 3;
                    if (lVar.a(string2, this) != coroutineSingletons) {
                        return mVar;
                    }
                }
            } else {
                CharSequence charSequence3 = this.$input;
                string2 = charSequence3.subSequence(iEnd, charSequence3.length()).toString();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 3;
                if (lVar.a(string2, this) != coroutineSingletons) {
                    return mVar;
                }
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlin.sequences.l lVar, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(lVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    public Regex(Pattern nativePattern) {
        kotlin.jvm.internal.h.g(nativePattern, "nativePattern");
        this.nativePattern = nativePattern;
    }

    public static /* synthetic */ m find$default(Regex regex, CharSequence charSequence, int i3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i3 = 0;
        }
        return regex.find(charSequence, i3);
    }

    public static /* synthetic */ kotlin.sequences.j findAll$default(Regex regex, CharSequence charSequence, int i3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i3 = 0;
        }
        return regex.findAll(charSequence, i3);
    }

    public static /* synthetic */ List split$default(Regex regex, CharSequence charSequence, int i3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i3 = 0;
        }
        return regex.split(charSequence, i3);
    }

    public static /* synthetic */ kotlin.sequences.j splitToSequence$default(Regex regex, CharSequence charSequence, int i3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i3 = 0;
        }
        return regex.splitToSequence(charSequence, i3);
    }

    private final Object writeReplace() {
        String strPattern = this.nativePattern.pattern();
        kotlin.jvm.internal.h.f(strPattern, "pattern(...)");
        return new Serialized(strPattern, this.nativePattern.flags());
    }

    public final boolean containsMatchIn(CharSequence input) {
        kotlin.jvm.internal.h.g(input, "input");
        return this.nativePattern.matcher(input).find();
    }

    public final m find(CharSequence input, int startIndex) {
        kotlin.jvm.internal.h.g(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        kotlin.jvm.internal.h.f(matcher, "matcher(...)");
        if (matcher.find(startIndex)) {
            return new n(matcher, input);
        }
        return null;
    }

    public final kotlin.sequences.j findAll(CharSequence input, int startIndex) {
        kotlin.jvm.internal.h.g(input, "input");
        if (startIndex < 0 || startIndex > input.length()) {
            StringBuilder sbP = D0.c.p(startIndex, "Start index out of bounds: ", ", input length: ");
            sbP.append(input.length());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        I5.a aVar = new I5.a(this, input, startIndex);
        AnonymousClass2 nextFunction = AnonymousClass2.INSTANCE;
        kotlin.jvm.internal.h.g(nextFunction, "nextFunction");
        return new kotlin.io.i(aVar, nextFunction);
    }

    public final Set<RegexOption> getOptions() {
        Set set = this._options;
        if (set != null) {
            return set;
        }
        int iFlags = this.nativePattern.flags();
        EnumSet enumSetAllOf = EnumSet.allOf(RegexOption.class);
        kotlin.jvm.internal.h.d(enumSetAllOf);
        Iterator it = enumSetAllOf.iterator();
        while (it.hasNext()) {
            f fVar = (f) ((Enum) it.next());
            if (!((fVar.getMask() & iFlags) == fVar.getValue())) {
                it.remove();
            }
        }
        Set<RegexOption> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        kotlin.jvm.internal.h.f(setUnmodifiableSet, "unmodifiableSet(...)");
        this._options = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    public final String getPattern() {
        String strPattern = this.nativePattern.pattern();
        kotlin.jvm.internal.h.f(strPattern, "pattern(...)");
        return strPattern;
    }

    public final m matchAt(CharSequence input, int index) {
        kotlin.jvm.internal.h.g(input, "input");
        Matcher matcherRegion = this.nativePattern.matcher(input).useAnchoringBounds(false).useTransparentBounds(true).region(index, input.length());
        if (matcherRegion.lookingAt()) {
            return new n(matcherRegion, input);
        }
        return null;
    }

    public final m matchEntire(CharSequence input) {
        kotlin.jvm.internal.h.g(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        kotlin.jvm.internal.h.f(matcher, "matcher(...)");
        if (matcher.matches()) {
            return new n(matcher, input);
        }
        return null;
    }

    public final boolean matches(CharSequence input) {
        kotlin.jvm.internal.h.g(input, "input");
        return this.nativePattern.matcher(input).matches();
    }

    public final boolean matchesAt(CharSequence input, int index) {
        kotlin.jvm.internal.h.g(input, "input");
        return this.nativePattern.matcher(input).useAnchoringBounds(false).useTransparentBounds(true).region(index, input.length()).lookingAt();
    }

    public final String replace(CharSequence input, String replacement) {
        kotlin.jvm.internal.h.g(input, "input");
        kotlin.jvm.internal.h.g(replacement, "replacement");
        String strReplaceAll = this.nativePattern.matcher(input).replaceAll(replacement);
        kotlin.jvm.internal.h.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final String replaceFirst(CharSequence input, String replacement) {
        kotlin.jvm.internal.h.g(input, "input");
        kotlin.jvm.internal.h.g(replacement, "replacement");
        String strReplaceFirst = this.nativePattern.matcher(input).replaceFirst(replacement);
        kotlin.jvm.internal.h.f(strReplaceFirst, "replaceFirst(...)");
        return strReplaceFirst;
    }

    public final List<String> split(CharSequence input, int limit) {
        kotlin.jvm.internal.h.g(input, "input");
        q.W0(limit);
        Matcher matcher = this.nativePattern.matcher(input);
        if (limit == 1 || !matcher.find()) {
            return kotlin.reflect.full.a.H(input.toString());
        }
        int i3 = 10;
        if (limit > 0 && limit <= 10) {
            i3 = limit;
        }
        ArrayList arrayList = new ArrayList(i3);
        int i10 = limit - 1;
        int iEnd = 0;
        do {
            arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i10 >= 0 && arrayList.size() == i10) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(iEnd, input.length()).toString());
        return arrayList;
    }

    public final kotlin.sequences.j splitToSequence(CharSequence input, int limit) {
        kotlin.jvm.internal.h.g(input, "input");
        q.W0(limit);
        return new C0878i0(new AnonymousClass1(input, limit, null));
    }

    /* JADX INFO: renamed from: toPattern, reason: from getter */
    public final Pattern getNativePattern() {
        return this.nativePattern;
    }

    public String toString() {
        String string = this.nativePattern.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    public final String replace(CharSequence input, Function1 transform) {
        kotlin.jvm.internal.h.g(input, "input");
        kotlin.jvm.internal.h.g(transform, "transform");
        int i3 = 0;
        Object objFind$default = find$default(this, input, 0, 2, null);
        if (objFind$default == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb2 = new StringBuilder(length);
        do {
            n nVar = (n) objFind$default;
            sb2.append(input, i3, nVar.b().f31153a);
            sb2.append((CharSequence) transform.invoke(objFind$default));
            i3 = nVar.b().f31154b + 1;
            objFind$default = nVar.d();
            if (i3 >= length) {
                break;
            }
        } while (objFind$default != null);
        if (i3 < length) {
            sb2.append(input, i3, length);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String pattern) {
        kotlin.jvm.internal.h.g(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.h.f(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String pattern, RegexOption option) {
        kotlin.jvm.internal.h.g(pattern, "pattern");
        kotlin.jvm.internal.h.g(option, "option");
        o oVar = Companion;
        int value = option.getValue();
        oVar.getClass();
        Pattern patternCompile = Pattern.compile(pattern, (value & 2) != 0 ? value | 64 : value);
        kotlin.jvm.internal.h.f(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String pattern, Set<? extends RegexOption> options) {
        kotlin.jvm.internal.h.g(pattern, "pattern");
        kotlin.jvm.internal.h.g(options, "options");
        o oVar = Companion;
        Iterator<T> it = options.iterator();
        int value = 0;
        while (it.hasNext()) {
            value |= ((f) it.next()).getValue();
        }
        oVar.getClass();
        Pattern patternCompile = Pattern.compile(pattern, (value & 2) != 0 ? value | 64 : value);
        kotlin.jvm.internal.h.f(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
