package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.ActionMode;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: a0 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0001a0 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f1i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f2j;

    public /* synthetic */ RunnableC0001a0(xh5 xh5Var) {
        this.f1i = (byte) 21;
        cs3 cs3Var = cs3.f5035j;
        this.f2j = xh5Var;
    }

    /* JADX INFO: renamed from: a */
    private final void m0a() {
        synchronized (((o75) this.f2j).f24919j) {
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m1b() {
        j05 j05Var = (j05) this.f2j;
        synchronized (((ArrayDeque) j05Var.f15463k)) {
            SharedPreferences.Editor editorEdit = ((SharedPreferences) j05Var.f15462j).edit();
            StringBuilder sb = new StringBuilder();
            Iterator it = ((ArrayDeque) j05Var.f15463k).iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append(",");
            }
            editorEdit.putString("topic_operation_queue", sb.toString()).apply();
        }
    }

    /* JADX WARN: Code duplicated, block: B:213:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:216:0x03a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x03ab A[Catch: all -> 0x03da, LOOP:1: B:204:0x0351->B:217:0x03ab, LOOP_END, TryCatch #9 {all -> 0x03da, blocks: (B:201:0x0343, B:204:0x0351, B:206:0x0361, B:208:0x036d, B:210:0x0376, B:212:0x0385, B:214:0x03a2, B:217:0x03ab, B:218:0x03af, B:220:0x03c1, B:224:0x03d6, B:225:0x03d9, B:219:0x03b4), top: B:261:0x0343, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:271:0x03af A[SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws IOException {
        View viewFindFocus;
        Boolean bool = null;
        int i = 0;
        switch (this.f1i) {
            case 0:
                ((AbstractC0041b0) this.f2j).m724b();
                return;
            case 1:
                ((zj5) this.f2j).mo240b();
                return;
            case 2:
                ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj = (ViewOnAttachStateChangeListenerC0689sj) this.f2j;
                Trace.beginSection("Compose:semantics:measureAndLayout");
                try {
                    viewOnAttachStateChangeListenerC0689sj.f32407l.m6858v(true);
                    Trace.endSection();
                    Trace.beginSection("Compose:semantics:checkForSemanticsChanges");
                    try {
                        viewOnAttachStateChangeListenerC0689sj.m9855i();
                        Trace.endSection();
                        viewOnAttachStateChangeListenerC0689sj.f32402Q = false;
                        return;
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            case 3:
                ViewOnAttachStateChangeListenerC0283hk viewOnAttachStateChangeListenerC0283hk = (ViewOnAttachStateChangeListenerC0283hk) this.f2j;
                boolean zM4582d = viewOnAttachStateChangeListenerC0283hk.m4582d();
                ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = viewOnAttachStateChangeListenerC0283hk.f12925i;
                if (zM4582d) {
                    Trace.beginSection("ContentCapture:changeChecker");
                    try {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj.m6858v(true);
                        ce5 ce5Var = viewOnAttachStateChangeListenerC0283hk.f12934r;
                        int[] iArr = ce5Var.f23082b;
                        long[] jArr = ce5Var.f23081a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                long j = jArr[i2];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                                    for (int i4 = i; i4 < i3; i4++) {
                                        if ((255 & j) < 128) {
                                            int i5 = iArr[(i2 << 3) + i4];
                                            if (!viewOnAttachStateChangeListenerC0283hk.m4581c().m7395a(i5)) {
                                                viewOnAttachStateChangeListenerC0283hk.f12928l.add(new vl1(i5, viewOnAttachStateChangeListenerC0283hk.f12933q, wl1.f38903j, null));
                                                viewOnAttachStateChangeListenerC0283hk.f12931o.mo3253d(dc9.f5870a);
                                            }
                                        }
                                        j >>= 8;
                                    }
                                    if (i3 == 8) {
                                        if (i2 != length) {
                                            i2++;
                                            i = 0;
                                        }
                                    }
                                } else if (i2 != length) {
                                    i2++;
                                    i = 0;
                                }
                            }
                        }
                        Trace.beginSection("ContentCapture:sendAppearEvents");
                        try {
                            viewOnAttachStateChangeListenerC0283hk.m4584h(viewTreeObserverOnGlobalLayoutListenerC0429lj.getSemanticsOwner().m6008a(), viewOnAttachStateChangeListenerC0283hk.f12935s);
                            Trace.endSection();
                            viewOnAttachStateChangeListenerC0283hk.m4580b(viewOnAttachStateChangeListenerC0283hk.m4581c());
                            viewOnAttachStateChangeListenerC0283hk.m4588o();
                            viewOnAttachStateChangeListenerC0283hk.f12936t = false;
                            return;
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                return;
            case 4:
                C0250go c0250go = (C0250go) this.f2j;
                oy2 oy2Var = c0250go.f11553u;
                c0250go.f11555w = false;
                if (c0250go.f11545m || oy2Var.f26483a || !c0250go.f11550r || !(c0250go.f11549q || c0250go.f11547o)) {
                    c0250go.m4214c();
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                Long l = c0250go.f11554v;
                long jLongValue = jUptimeMillis - (l != null ? l.longValue() : SystemClock.uptimeMillis());
                if (!oy2Var.f26484b && !oy2Var.f26483a && jLongValue >= 5000) {
                    c0250go.m4218g();
                    return;
                }
                WebView webView = c0250go.f11544l;
                if (c0250go.f11546n && webView != null && !c0250go.f11556x) {
                    c0250go.f11556x = true;
                    webView.evaluateJavascript("(function(){\n  const api=window.LaneWireframe;if(!api)return null;\n  const d=api.diagnostics(),p=document.getElementById('lane-poster');\n  if(p&&p.complete&&p.naturalWidth>0&&!window.__lanePremiumPosterDecodeStarted){\n    window.__lanePremiumPosterDecodeStarted=true;\n    if(typeof p.decode==='function')p.decode().then(()=>{window.__lanePremiumPosterDecoded=true;}).catch(()=>{});\n    else window.__lanePremiumPosterDecoded=true;\n  }\n  return JSON.stringify({webgl:d.webglAvailable,renderedFrames:d.renderedFrames,\n    settled:window.__lanePremiumFrameReady===true,\n    posterReady:(d.mode==='still'||d.mode==='fallback')&&window.__lanePremiumPosterDecoded===true});\n})()", new C0176eo(c0250go, webView, (byte) 1));
                }
                c0250go.m4214c();
                return;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ActionMode actionMode = ((C0178eq) this.f2j).f8188h;
                if (actionMode != null) {
                    actionMode.finish();
                    return;
                }
                return;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((C0031ar) this.f2j).mo240b();
                return;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((C0031ar) this.f2j).mo240b();
                return;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                mq0 mq0Var = (mq0) this.f2j;
                if (mq0Var.isAttachedToWindow() && mq0Var.getChildCount() == 0) {
                    Context context = mq0Var.getContext();
                    context.getClass();
                    nu0 nu0Var = new nu0(context);
                    mq0Var.f22616i.mo37c(nu0Var);
                    mq0Var.addView(nu0Var, new FrameLayout.LayoutParams(-1, -1));
                    return;
                }
                return;
            case 9:
                gg1 gg1Var = (gg1) this.f2j;
                Runnable runnable = gg1Var.f11039j;
                if (runnable != null) {
                    runnable.run();
                    gg1Var.f11039j = null;
                    return;
                }
                return;
            case 10:
                og1.m8010e((og1) this.f2j);
                return;
            case 11:
                ((qr1) this.f2j).m8876c().mo6981a(new ea3("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 3));
                return;
            case 12:
                ((vr1) this.f2j).m11098c().mo6981a(new ea3("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 3));
                return;
            case 13:
                v03 v03Var = (v03) this.f2j;
                synchronized (v03Var.f36357c) {
                    if (v03Var.f36361g == null) {
                        return;
                    }
                    try {
                        r13 r13VarM10863c = v03Var.m10863c();
                        int i6 = r13VarM10863c.f29728f;
                        if (i6 == 2) {
                            synchronized (v03Var.f36357c) {
                            }
                        }
                        if (i6 != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + i6 + ")");
                        }
                        try {
                            int i7 = c19.f3539a;
                            Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Context context2 = v03Var.f36355a;
                            r13[] r13VarArr = {r13VarM10863c};
                            ka5 ka5Var = t99.f33588a;
                            f95.m3337e("TypefaceCompat.createFromFontInfo");
                            try {
                                Typeface typefaceMo6154j = t99.f33588a.mo6154j(context2, r13VarArr, 0);
                                Trace.endSection();
                                MappedByteBuffer mappedByteBufferM12289x = xo4.m12289x(v03Var.f36355a, r13VarM10863c.f29723a);
                                if (mappedByteBufferM12289x == null || typefaceMo6154j == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    s58 s58Var = new s58(typefaceMo6154j, ka5.m6125N(mappedByteBufferM12289x));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (v03Var.f36357c) {
                                        mr9 mr9Var = v03Var.f36361g;
                                        if (mr9Var != null) {
                                            mr9Var.mo7318t(s58Var);
                                        }
                                        break;
                                    }
                                    v03Var.m10862b();
                                    return;
                                } catch (Throwable th4) {
                                    int i8 = c19.f3539a;
                                    Trace.endSection();
                                    throw th4;
                                }
                            } catch (Throwable th5) {
                                Trace.endSection();
                                throw th5;
                            }
                        } catch (Throwable th6) {
                            int i9 = c19.f3539a;
                            Trace.endSection();
                            throw th6;
                        }
                    } catch (Throwable th7) {
                        synchronized (v03Var.f36357c) {
                            mr9 mr9Var2 = v03Var.f36361g;
                            if (mr9Var2 != null) {
                                mr9Var2.mo7317s(th7);
                            }
                            v03Var.m10862b();
                            return;
                        }
                    }
                    break;
                }
            case 14:
                Iterator it = ((w23) this.f2j).f38016n.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    px7.m8567c();
                    return;
                }
                return;
            case 15:
                ((l25) this.f2j).m6505a();
                return;
            case 16:
                m0a();
                return;
            case 17:
                s47 s47Var = (s47) this.f2j;
                qn4 qn4Var = s47Var.f31577n;
                if (s47Var.f31573j == 0) {
                    s47Var.f31574k = true;
                    qn4Var.m8803d(dn4.ON_PAUSE);
                }
                if (s47Var.f31572i == 0 && s47Var.f31574k) {
                    qn4Var.m8803d(dn4.ON_STOP);
                    s47Var.f31575l = true;
                    return;
                }
                return;
            case 18:
                pr7.setRippleState$lambda$1((pr7) this.f2j);
                return;
            case 19:
                ((wo2) this.f2j).m11608f();
                return;
            case 20:
                m1b();
                return;
            case 21:
                xh5 xh5Var = (xh5) this.f2j;
                cs3 cs3Var = cs3.f5035j;
                xh5Var.getClass();
                String str = fh9.f9454a;
                Set set = xh5Var.f40307m;
                set.remove(cs3Var);
                if (!set.isEmpty() || xh5Var.f40310p) {
                    return;
                }
                xh5Var.m12154P1(xh5Var.m12151L1(), false, false);
                return;
            case 22:
                View view = (View) this.f2j;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 23:
                kw8 kw8Var = (kw8) this.f2j;
                oa1 oa1Var = kw8Var.f18657b;
                kw8Var.f18669n = null;
                kf5 kf5Var = kw8Var.f18668m;
                View view2 = kw8Var.f18656a;
                if (!view2.isFocused() && (viewFindFocus = view2.getRootView().findFocus()) != null && viewFindFocus.onCheckIsTextEditor()) {
                    kf5Var.m6253g();
                    return;
                }
                Object[] objArr = kf5Var.f17776i;
                int i10 = kf5Var.f17778k;
                Boolean boolValueOf = null;
                for (int i11 = 0; i11 < i10; i11++) {
                    jw8 jw8Var = (jw8) objArr[i11];
                    int iOrdinal = jw8Var.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            bool = Boolean.FALSE;
                        } else if (iOrdinal != 2 && iOrdinal != 3) {
                            fr2.m3615n();
                            return;
                        } else if (!z14.m12812k(bool, Boolean.FALSE)) {
                            boolValueOf = Boolean.valueOf(jw8Var == jw8.f16869k);
                        }
                    } else {
                        bool = Boolean.TRUE;
                    }
                    boolValueOf = bool;
                }
                kf5Var.m6253g();
                if (z14.m12812k(bool, Boolean.TRUE)) {
                    ((InputMethodManager) ((kf4) oa1Var.f25077k).getValue()).restartInput((View) oa1Var.f25076j);
                }
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        ((ct7) ((vk1) oa1Var.f25078l).f37208i).mo2129v();
                    } else {
                        ((ct7) ((vk1) oa1Var.f25078l).f37208i).mo2123p();
                    }
                }
                if (z14.m12812k(bool, Boolean.FALSE)) {
                    ((InputMethodManager) ((kf4) oa1Var.f25077k).getValue()).restartInput((View) oa1Var.f25076j);
                    return;
                }
                return;
            case 24:
                xp9 xp9Var = (xp9) this.f2j;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + xp9Var.f40754a.getAction() + " finishing.");
                xp9Var.f40755b.m11096d(null);
                return;
            default:
                s58 s58Var2 = (s58) this.f2j;
                ((pu7) s58Var2.f31638m).m8508p(new C0161e9(s58Var2, (byte) 26));
                return;
        }
    }

    public /* synthetic */ RunnableC0001a0(Object obj, byte b) {
        this.f1i = b;
        this.f2j = obj;
    }
}
