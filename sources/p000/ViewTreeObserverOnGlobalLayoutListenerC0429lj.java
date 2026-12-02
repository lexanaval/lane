package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.skiy.lane.R;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: renamed from: lj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC0429lj extends ViewGroup implements zs7, e12, cv5, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, jz2 {

    /* JADX INFO: renamed from: R0 */
    public static Class f19818R0;

    /* JADX INFO: renamed from: S0 */
    public static Method f19819S0;

    /* JADX INFO: renamed from: T0 */
    public static Method f19820T0;

    /* JADX INFO: renamed from: U0 */
    public static final pe5 f19821U0 = new pe5();

    /* JADX INFO: renamed from: V0 */
    public static RunnableC0457ma f19822V0;

    /* JADX INFO: renamed from: W0 */
    public static Method f19823W0;

    /* JADX INFO: renamed from: X0 */
    public static Method f19824X0;

    /* JADX INFO: renamed from: A */
    public final te4 f19825A;

    /* JADX INFO: renamed from: A0 */
    public float f19826A0;

    /* JADX INFO: renamed from: B */
    public final ce5 f19827B;

    /* JADX INFO: renamed from: B0 */
    public float f19828B0;

    /* JADX INFO: renamed from: C */
    public final vj7 f19829C;

    /* JADX INFO: renamed from: C0 */
    public float f19830C0;

    /* JADX INFO: renamed from: D */
    public final k38 f19831D;

    /* JADX INFO: renamed from: D0 */
    public final RunnableC0318ij f19832D0;

    /* JADX INFO: renamed from: E */
    public final ViewOnAttachStateChangeListenerC0689sj f19833E;

    /* JADX INFO: renamed from: E0 */
    public final RunnableC0135dj f19834E0;

    /* JADX INFO: renamed from: F */
    public ViewOnAttachStateChangeListenerC0283hk f19835F;

    /* JADX INFO: renamed from: F0 */
    public boolean f19836F0;

    /* JADX INFO: renamed from: G */
    public final C0728tl f19837G;

    /* JADX INFO: renamed from: G0 */
    public m83 f19838G0;

    /* JADX INFO: renamed from: H */
    public final kg0 f19839H;

    /* JADX INFO: renamed from: H0 */
    public final zx3 f19840H0;

    /* JADX INFO: renamed from: I */
    public final pe5 f19841I;

    /* JADX INFO: renamed from: I0 */
    public final C0947zi f19842I0;

    /* JADX INFO: renamed from: J */
    public pe5 f19843J;

    /* JADX INFO: renamed from: J0 */
    public final C0947zi f19844J0;

    /* JADX INFO: renamed from: K */
    public boolean f19845K;

    /* JADX INFO: renamed from: K0 */
    public boolean f19846K0;

    /* JADX INFO: renamed from: L */
    public boolean f19847L;

    /* JADX INFO: renamed from: L0 */
    public boolean f19848L0;

    /* JADX INFO: renamed from: M */
    public final kc5 f19849M;

    /* JADX INFO: renamed from: M0 */
    public boolean f19850M0;

    /* JADX INFO: renamed from: N */
    public final C0917yp f19851N;

    /* JADX INFO: renamed from: N0 */
    public final wx7 f19852N0;

    /* JADX INFO: renamed from: O */
    public final ky5 f19853O;

    /* JADX INFO: renamed from: O0 */
    public View f19854O0;

    /* JADX INFO: renamed from: P */
    public final q42 f19855P;

    /* JADX INFO: renamed from: P0 */
    public final C0282hj f19856P0;

    /* JADX INFO: renamed from: Q */
    public final C0501nh f19857Q;

    /* JADX INFO: renamed from: Q0 */
    public int f19858Q0;

    /* JADX INFO: renamed from: R */
    public final C0538oh f19859R;

    /* JADX INFO: renamed from: S */
    public boolean f19860S;

    /* JADX INFO: renamed from: T */
    public final bw5 f19861T;

    /* JADX INFO: renamed from: U */
    public boolean f19862U;

    /* JADX INFO: renamed from: V */
    public C0326ir f19863V;

    /* JADX INFO: renamed from: W */
    public nl1 f19864W;

    /* JADX INFO: renamed from: a0 */
    public boolean f19865a0;

    /* JADX INFO: renamed from: b0 */
    public final au2 f19866b0;

    /* JADX INFO: renamed from: c0 */
    public long f19867c0;

    /* JADX INFO: renamed from: d0 */
    public final int[] f19868d0;

    /* JADX INFO: renamed from: e0 */
    public final float[] f19869e0;

    /* JADX INFO: renamed from: f0 */
    public final Matrix f19870f0;

    /* JADX INFO: renamed from: g0 */
    public final float[] f19871g0;

    /* JADX INFO: renamed from: h0 */
    public final float[] f19872h0;

    /* JADX INFO: renamed from: i */
    public final ky5 f19873i;

    /* JADX INFO: renamed from: i0 */
    public long f19874i0;

    /* JADX INFO: renamed from: j */
    public long f19875j;

    /* JADX INFO: renamed from: j0 */
    public boolean f19876j0;

    /* JADX INFO: renamed from: k */
    public final boolean f19877k;

    /* JADX INFO: renamed from: k0 */
    public long f19878k0;

    /* JADX INFO: renamed from: l */
    public ox3 f19879l;

    /* JADX INFO: renamed from: l0 */
    public y73 f19880l0;

    /* JADX INFO: renamed from: m */
    public tn4 f19881m;

    /* JADX INFO: renamed from: m0 */
    public kw8 f19882m0;

    /* JADX INFO: renamed from: n */
    public un4 f19883n;

    /* JADX INFO: renamed from: n0 */
    public iw8 f19884n0;

    /* JADX INFO: renamed from: o */
    public aa2 f19885o;

    /* JADX INFO: renamed from: o0 */
    public final AtomicReference f19886o0;

    /* JADX INFO: renamed from: p */
    public xq7 f19887p;

    /* JADX INFO: renamed from: p0 */
    public u32 f19888p0;

    /* JADX INFO: renamed from: q */
    public final g00 f19889q;

    /* JADX INFO: renamed from: q0 */
    public final ky5 f19890q0;

    /* JADX INFO: renamed from: r */
    public final RunnableC0135dj f19891r;

    /* JADX INFO: renamed from: r0 */
    public final ky5 f19892r0;

    /* JADX INFO: renamed from: s */
    public final ky5 f19893s;

    /* JADX INFO: renamed from: s0 */
    public hz3 f19894s0;

    /* JADX INFO: renamed from: t */
    public final View f19895t;

    /* JADX INFO: renamed from: t0 */
    public final pb5 f19896t0;

    /* JADX INFO: renamed from: u */
    public final mz2 f19897u;

    /* JADX INFO: renamed from: u0 */
    public C0547oq f19898u0;

    /* JADX INFO: renamed from: v */
    public qo1 f19899v;

    /* JADX INFO: renamed from: v0 */
    public MotionEvent f19900v0;

    /* JADX INFO: renamed from: w */
    public final ViewOnDragListenerC0912yk f19901w;

    /* JADX INFO: renamed from: w0 */
    public long f19902w0;

    /* JADX INFO: renamed from: x */
    public final ky5 f19903x;

    /* JADX INFO: renamed from: x0 */
    public final gl9 f19904x0;

    /* JADX INFO: renamed from: y */
    public final q42 f19905y;

    /* JADX INFO: renamed from: y0 */
    public final pe5 f19906y0;

    /* JADX INFO: renamed from: z */
    public final qz3 f19907z;

    /* JADX INFO: renamed from: z0 */
    public float f19908z0;

    public ViewTreeObserverOnGlobalLayoutListenerC0429lj(Context context, ri1 ri1Var) {
        ce4 ce4Var;
        super(context);
        this.f19873i = i15.m4847q(ri1Var);
        this.f19875j = 9205357640488583168L;
        this.f19877k = true;
        this.f19887p = ko3.f18365u;
        this.f19889q = new g00();
        this.f19891r = new RunnableC0135dj(this, (byte) 0);
        this.f19893s = new ky5(r00.m9075a(context), fv7.f10092W);
        this.f19897u = new mz2(this, this);
        this.f19899v = ri1Var.m9287c().mo1757j();
        this.f19901w = new ViewOnDragListenerC0912yk();
        this.f19903x = i15.m4847q(Boolean.FALSE);
        this.f19905y = ae8.m271b(new C0947zi(this, (byte) 2));
        this.f19907z = new qz3();
        te4 te4Var = new te4(3);
        te4Var.m10235f0(at7.f1644c);
        te4Var.m10229c0(getDensity());
        te4Var.m10239h0(getViewConfiguration());
        te4Var.m10237g0(new C0354jj(this).mo6714D(((mz2) getFocusOwner()).f23031e).mo6714D(getDragAndDropManager().f41976c));
        this.f19825A = te4Var;
        ce5 ce5Var = o04.f24623a;
        this.f19827B = new ce5();
        this.f19829C = new vj7(m13216getLayoutNodes(), this);
        this.f19831D = new k38(getRoot(), new ao2(), m13216getLayoutNodes());
        ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj = new ViewOnAttachStateChangeListenerC0689sj(this);
        this.f19833E = viewOnAttachStateChangeListenerC0689sj;
        this.f19835F = new ViewOnAttachStateChangeListenerC0283hk(this, new C0673s3(0, this, AbstractC0021ak.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1, (byte) 11));
        this.f19837G = new C0728tl(this);
        this.f19839H = new kg0();
        this.f19841I = new pe5();
        this.f19849M = new kc5();
        te4 root = getRoot();
        C0917yp c0917yp = new C0917yp();
        c0917yp.f42171b = root;
        c0917yp.f42172c = new zf3((yy3) root.f33828N.f13141d);
        c0917yp.f42173d = new vk1((byte) 15);
        c0917yp.f42174e = new cg3();
        this.f19851N = c0917yp;
        this.f19853O = i15.m4847q(new Configuration(context.getResources().getConfiguration()));
        this.f19855P = ae8.m271b(new C0947zi(this, (byte) 3));
        this.f19857Q = new C0501nh(this, getAutofillTree());
        this.f19859R = new C0538oh(new d65(context, (byte) 21), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.f19861T = new bw5(new C0910yi(this, (byte) 1));
        this.f19866b0 = new au2(getRoot());
        this.f19867c0 = 9223372034707292159L;
        this.f19868d0 = new int[]{0, 0};
        this.f19869e0 = l15.m6480a();
        this.f19870f0 = new Matrix();
        this.f19871g0 = l15.m6480a();
        this.f19872h0 = l15.m6480a();
        this.f19874i0 = -1L;
        this.f19878k0 = 9187343241974906880L;
        this.f19886o0 = new AtomicReference(null);
        this.f19890q0 = ri1Var.f30531p;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int[] iArr = hz2.f13538a;
        ce4 ce4Var2 = ce4.f4130i;
        if (layoutDirection != 0) {
            ce4Var = layoutDirection != 1 ? null : ce4.f4131j;
        } else {
            ce4Var = ce4Var2;
        }
        this.f19892r0 = i15.m4847q(ce4Var != null ? ce4Var : ce4Var2);
        this.f19896t0 = new pb5(this);
        this.f19904x0 = new gl9();
        this.f19906y0 = new pe5();
        this.f19908z0 = Float.NaN;
        this.f19826A0 = Float.NaN;
        this.f19828B0 = Float.NaN;
        this.f19830C0 = Float.NaN;
        this.f19832D0 = new RunnableC0318ij(this, (byte) 0);
        this.f19834E0 = new RunnableC0135dj(this, (byte) 1);
        this.f19838G0 = new C0171ej(this);
        this.f19840H0 = new zx3(context, new C0910yi(this, (byte) 2));
        this.f19842I0 = new C0947zi(this, (byte) 4);
        this.f19844J0 = new C0947zi(this, (byte) 0);
        addOnAttachStateChangeListener(this.f19835F);
        setWillNotDraw(false);
        setFocusable(true);
        C0948zj.f43450a.m12981a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        xj9.m12217f(this, viewOnAttachStateChangeListenerC0689sj);
        setOnDragListener(getDragAndDropManager());
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            C0763uj.f35749a.m10721a(this);
        }
        if (m6830p()) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
            this.f19895t = view;
            addView(view, -1);
        }
        this.f19852N0 = i >= 31 ? new wx7() : null;
        this.f19856P0 = new C0282hj(this);
    }

    /* JADX INFO: renamed from: c */
    public static void m6826c(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewTreeObserverOnGlobalLayoutListenerC0429lj) {
                ((ViewTreeObserverOnGlobalLayoutListenerC0429lj) childAt).m6861y();
            } else if (childAt instanceof ViewGroup) {
                m6826c((ViewGroup) childAt);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static long m6827d(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return size;
        }
        if (mode == 0) {
            return 2147483647L;
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j = size;
        return (j << 32) | j;
    }

    private final b71 getCanvasHolder() {
        return getComposeViewContext().f30536u;
    }

    private final boolean getDerivedIsAttached() {
        return ((Boolean) this.f19905y.getValue()).booleanValue();
    }

    private final kw8 getLegacyTextInputServiceAndroid() {
        kw8 kw8Var = this.f19882m0;
        if (kw8Var != null) {
            return kw8Var;
        }
        kw8 kw8Var2 = new kw8(getView(), this, new ExecutorC0060bj(this, (byte) 0));
        this.f19882m0 = kw8Var2;
        return kw8Var2;
    }

    private final ri1 get_composeViewContext() {
        return (ri1) this.f19873i.getValue();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m6828h(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: n */
    public static void m6829n(te4 te4Var) {
        te4Var.m10208F();
        kf5 kf5VarM10203A = te4Var.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            m6829n((te4) objArr[i2]);
        }
    }

    /* JADX INFO: renamed from: p */
    public static boolean m6830p() {
        return Build.VERSION.SDK_INT >= 35;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m6831q(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || (Build.VERSION.SDK_INT >= 29 && !lc5.f19534a.m6726a(motionEvent, i));
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    private final void setAttached(boolean z) {
        this.f19903x.setValue(Boolean.valueOf(z));
    }

    private void setDensity(e42 e42Var) {
        this.f19893s.setValue(e42Var);
    }

    private void setLayoutDirection(ce4 ce4Var) {
        this.f19892r0.setValue(ce4Var);
    }

    private final void set_composeViewContext(ri1 ri1Var) {
        this.f19873i.setValue(ri1Var);
    }

    /* JADX INFO: renamed from: A */
    public final void m6832A(te4 te4Var, boolean z, boolean z2, boolean z3) {
        te4 te4VarM10252u;
        te4 te4VarM10252u2;
        au2 au2Var = this.f19866b0;
        if (!z) {
            if (au2Var.m619x(te4Var, z2) && z3) {
                m6841J(te4Var);
                return;
            }
            return;
        }
        oa1 oa1Var = (oa1) au2Var.f1682e;
        te4 te4Var2 = te4Var.f33847p;
        xe4 xe4Var = te4Var.f33829O;
        if (te4Var2 == null) {
            sy3.m9965b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int iOrdinal = xe4Var.f40186d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2 && iOrdinal != 3) {
                if (iOrdinal != 4) {
                    fr2.m3615n();
                    return;
                }
                if (!xe4Var.f40187e || z2) {
                    xe4Var.f40187e = true;
                    xe4Var.f40198p.f29733D = true;
                    if (te4Var.f33839Y) {
                        return;
                    }
                    if ((z14.m12812k(te4Var.m10215M(), Boolean.TRUE) || au2.m599k(te4Var)) && ((te4VarM10252u = te4Var.m10252u()) == null || !te4VarM10252u.f33829O.f40187e)) {
                        oa1Var.m7910d(te4Var, m24.f20717i);
                    } else if ((te4Var.m10214L() || au2.m600l(te4Var)) && ((te4VarM10252u2 = te4Var.m10252u()) == null || !te4VarM10252u2.m10248q())) {
                        oa1Var.m7910d(te4Var, m24.f20719k);
                    }
                    if (au2Var.f1680c || !z3) {
                        return;
                    }
                    m6841J(te4Var);
                    return;
                }
                return;
            }
        }
        ((kf5) au2Var.f1685h).m6248b(new p15(te4Var, true, z2));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX INFO: renamed from: B */
    public final void m6833B(te4 te4Var, boolean z, boolean z2) {
        xe4 xe4Var = te4Var.f33829O;
        m24 m24Var = m24.f20720l;
        au2 au2Var = this.f19866b0;
        if (!z) {
            au2Var.getClass();
            int iOrdinal = xe4Var.f40186d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return;
            }
            if (iOrdinal != 4) {
                fr2.m3615n();
                return;
            }
            te4 te4VarM10252u = te4Var.m10252u();
            boolean z3 = te4VarM10252u == null || te4VarM10252u.m10214L();
            if (!z2) {
                if (te4Var.m10248q()) {
                    return;
                }
                if (te4Var.m10247p() && te4Var.m10214L() == z3 && te4Var.m10214L() == xe4Var.f40198p.f29732C) {
                    return;
                }
            }
            r15 r15Var = xe4Var.f40198p;
            r15Var.f29734E = true;
            r15Var.f29735F = true;
            if (!te4Var.f33839Y && r15Var.f29732C && z3) {
                if (te4VarM10252u == null || (!te4VarM10252u.m10247p() && !te4VarM10252u.m10248q())) {
                    ((oa1) au2Var.f1682e).m7910d(te4Var, m24Var);
                }
                if (au2Var.f1680c) {
                    return;
                }
                m6841J(null);
                return;
            }
            return;
        }
        oa1 oa1Var = (oa1) au2Var.f1682e;
        int iOrdinal2 = xe4Var.f40186d.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                return;
            }
            if (iOrdinal2 != 2) {
                if (iOrdinal2 == 3) {
                    return;
                }
                if (iOrdinal2 != 4) {
                    fr2.m3615n();
                    return;
                }
            }
        }
        if ((xe4Var.f40187e || xe4Var.f40188f) && !z2) {
            return;
        }
        xe4Var.f40188f = true;
        xe4Var.f40189g = true;
        r15 r15Var2 = xe4Var.f40198p;
        r15Var2.f29734E = true;
        r15Var2.f29735F = true;
        if (te4Var.f33839Y) {
            return;
        }
        te4 te4VarM10252u2 = te4Var.m10252u();
        if (z14.m12812k(te4Var.m10215M(), Boolean.TRUE)) {
            if (te4VarM10252u2 != null) {
                xe4 xe4Var2 = te4VarM10252u2.f33829O;
                if (xe4Var2.f40187e || xe4Var2.f40188f) {
                    if (te4Var.m10214L()) {
                        oa1Var.m7910d(te4Var, m24Var);
                    }
                }
            }
            oa1Var.m7910d(te4Var, m24.f20718j);
        } else if (te4Var.m10214L() && (te4VarM10252u2 == null || (!te4VarM10252u2.m10247p() && !te4VarM10252u2.m10248q()))) {
            oa1Var.m7910d(te4Var, m24Var);
        }
        if (au2Var.f1680c) {
            return;
        }
        m6841J(null);
    }

    /* JADX INFO: renamed from: C */
    public final void m6834C() {
        ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj = this.f19833E;
        viewOnAttachStateChangeListenerC0689sj.f32391F = true;
        Handler handler = viewOnAttachStateChangeListenerC0689sj.f32407l.getHandler();
        if (viewOnAttachStateChangeListenerC0689sj.m9862q() && !viewOnAttachStateChangeListenerC0689sj.f32402Q && handler != null) {
            viewOnAttachStateChangeListenerC0689sj.f32402Q = true;
            handler.post(viewOnAttachStateChangeListenerC0689sj.f32404S);
        }
        ViewOnAttachStateChangeListenerC0283hk viewOnAttachStateChangeListenerC0283hk = this.f19835F;
        viewOnAttachStateChangeListenerC0283hk.f12930n = true;
        Handler handler2 = viewOnAttachStateChangeListenerC0283hk.f12925i.getHandler();
        if (!viewOnAttachStateChangeListenerC0283hk.m4582d() || viewOnAttachStateChangeListenerC0283hk.f12936t || handler2 == null) {
            return;
        }
        viewOnAttachStateChangeListenerC0283hk.f12936t = true;
        handler2.post(viewOnAttachStateChangeListenerC0283hk.f12937u);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    /* JADX INFO: renamed from: D */
    public final void m6835D(ViewStructure viewStructure) {
        C0538oh autofillManager = getAutofillManager();
        if (autofillManager != null) {
            te4 te4Var = autofillManager.f25374j.f17234a;
            AutofillId autofillId = autofillManager.f25379o;
            String str = autofillManager.f25377m;
            vj7 vj7Var = autofillManager.f25376l;
            jt4.m5869q(viewStructure, te4Var, autofillId, str, vj7Var);
            Object[] objArr = bp5.f3094a;
            pe5 pe5Var = new pe5(2);
            pe5Var.m8393a(te4Var);
            pe5Var.m8393a(viewStructure);
            while (pe5Var.m8402j()) {
                Object objM8404l = pe5Var.m8404l(pe5Var.f27194b - 1);
                objM8404l.getClass();
                ViewStructure viewStructure2 = (ViewStructure) objM8404l;
                Object objM8404l2 = pe5Var.m8404l(pe5Var.f27194b - 1);
                objM8404l2.getClass();
                ne5 ne5Var = (ne5) ((te4) objM8404l2).m10245n();
                int i = ((kf5) ne5Var.f23723j).f17778k;
                for (int i2 = 0; i2 < i; i2++) {
                    te4 te4Var2 = (te4) ne5Var.get(i2);
                    if (!te4Var2.f33839Y && te4Var2.m10213K() && te4Var2.m10214L()) {
                        c38 c38VarM10254w = te4Var2.m10254w();
                        if (c38VarM10254w != null) {
                            xe5 xe5Var = c38VarM10254w.f3627i;
                            if (xe5Var.m12111b(b38.f2021g) || xe5Var.m12111b(b38.f2022h) || xe5Var.m12111b(l38.f19088r) || xe5Var.m12111b(l38.f19089s) || (Build.VERSION.SDK_INT >= 34 && xe5Var.m12111b(C0823w5.f38219n))) {
                                ViewStructure viewStructureNewChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                                jt4.m5869q(viewStructureNewChild, te4Var2, autofillId, str, vj7Var);
                                pe5Var.m8393a(te4Var2);
                                pe5Var.m8393a(viewStructureNewChild);
                            } else {
                                pe5Var.m8393a(te4Var2);
                                pe5Var.m8393a(viewStructure2);
                            }
                        } else {
                            pe5Var.m8393a(te4Var2);
                            pe5Var.m8393a(viewStructure2);
                        }
                    }
                }
            }
        }
        C0501nh autofill = getAutofill();
        if (autofill != null) {
            kg0 kg0Var = autofill.f23811b;
            LinkedHashMap linkedHashMap = kg0Var.f17799a;
            LinkedHashMap linkedHashMap2 = kg0Var.f17799a;
            if (linkedHashMap.isEmpty()) {
                return;
            }
            int iAddChildCount = viewStructure.addChildCount(linkedHashMap2.size());
            Iterator it = linkedHashMap2.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                int iIntValue = ((Number) entry.getKey()).intValue();
                if (entry.getValue() != null) {
                    px7.m8567c();
                    return;
                }
                ViewStructure viewStructureNewChild2 = viewStructure.newChild(iAddChildCount);
                viewStructureNewChild2.setAutofillId(autofill.f23812c, iIntValue);
                viewStructureNewChild2.setId(iIntValue, autofill.f23810a.getContext().getPackageName(), null, null);
                viewStructureNewChild2.setAutofillType(1);
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m6836E() {
        if (this.f19876j0) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f19874i0) {
            this.f19874i0 = jCurrentAnimationTimeMillis;
            m6838G();
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f19868d0;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f19878k0 = (((long) Float.floatToRawIntBits(f - iArr[0])) << 32) | (((long) Float.floatToRawIntBits(f2 - iArr[1])) & 4294967295L);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m6837F(MotionEvent motionEvent) {
        this.f19874i0 = AnimationUtils.currentAnimationTimeMillis();
        m6838G();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long jM6481b = l15.m6481b((((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L), this.f19871g0);
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (jM6481b >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (jM6481b & 4294967295L));
        this.f19878k0 = (((long) Float.floatToRawIntBits(rawX)) << 32) | (((long) Float.floatToRawIntBits(rawY)) & 4294967295L);
    }

    /* JADX INFO: renamed from: G */
    public final void m6838G() {
        int i = Build.VERSION.SDK_INT;
        float[] fArr = this.f19871g0;
        int[] iArr = this.f19868d0;
        if (i >= 29) {
            v51.f36603a.m10952a(this, fArr, this.f19870f0, iArr);
        } else {
            l15.m6483d(fArr);
            r00.m9110r0(this, fArr, this.f19869e0, iArr);
        }
        kf2.m6240t(fArr, this.f19872h0);
    }

    /* JADX INFO: renamed from: H */
    public final boolean m6839H() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    /* JADX INFO: renamed from: I */
    public final void m6840I(w73 w73Var) {
        g00 g00Var = this.f19889q;
        boolean zIsEmpty = g00Var.isEmpty();
        g00Var.addLast(w73Var);
        if (zIsEmpty) {
            Handler handler = getHandler();
            if (handler != null) {
                handler.postAtFrontOfQueue(this.f19891r);
            } else {
                fr2.m3618q("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m6841J(te4 te4Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (te4Var != null) {
            while (te4Var != null && te4Var.m10249r() == re4.f30359i) {
                if (!this.f19865a0) {
                    te4 te4VarM10252u = te4Var.m10252u();
                    if (te4VarM10252u == null) {
                        break;
                    }
                    long j = ((yy3) te4VarM10252u.f33828N.f13141d).f19046l;
                    if (nl1.m7601f(j) && nl1.m7600e(j)) {
                        break;
                    }
                }
                te4Var = te4Var.m10252u();
            }
            if (te4Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: K */
    public final long m6842K(long j) {
        m6836E();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.f19878k0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.f19878k0 & 4294967295L));
        return l15.m6481b((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), this.f19872h0);
    }

    /* JADX INFO: renamed from: L */
    public final int m6843L(MotionEvent motionEvent) {
        Object obj;
        if (this.f19846K0) {
            this.f19846K0 = false;
            jj4 jj4Var = getComposeViewContext().f30535t;
            em9.f8005a.setValue(new ut6(motionEvent.getMetaState()));
        }
        kc5 kc5Var = this.f19849M;
        d65 d65VarM6170c = kc5Var.m6170c(motionEvent, this);
        int actionMasked = motionEvent.getActionMasked();
        C0917yp c0917yp = this.f19851N;
        if (d65VarM6170c == null) {
            if (!c0917yp.f42170a) {
                tu4 tu4Var = (tu4) ((vk1) c0917yp.f42173d).f37208i;
                int i = tu4Var.f34694l;
                Object[] objArr = tu4Var.f34693k;
                for (int i2 = 0; i2 < i; i2++) {
                    objArr[i2] = null;
                }
                tu4Var.f34694l = 0;
                tu4Var.f34691i = false;
                ((zf3) c0917yp.f42172c).m12930c();
            }
            return 0;
        }
        ArrayList arrayList = (ArrayList) d65VarM6170c.f5580j;
        int size = arrayList.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i3 = size - 1;
            obj = arrayList.get(size);
            if (((pt6) obj).f27859e && (actionMasked == 0 || actionMasked == 5)) {
                break;
            }
            if (i3 < 0) {
                obj = null;
                break;
            }
            size = i3;
        }
        pt6 pt6Var = (pt6) obj;
        if (pt6Var != null) {
            this.f19875j = pt6Var.f27858d;
        }
        int iM12699f = c0917yp.m12699f(d65VarM6170c, this, m6854r(motionEvent));
        d65VarM6170c.f5581k = null;
        if ((actionMasked != 0 && actionMasked != 5) || (iM12699f & 1) != 0) {
            return iM12699f;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        kc5Var.f17599c.delete(pointerId);
        kc5Var.f17598b.delete(pointerId);
        return iM12699f;
    }

    /* JADX INFO: renamed from: M */
    public final void m6844M(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            pointerPropertiesArr[i2] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerCoordsArr[i3] = new MotionEvent.PointerCoords();
        }
        int i4 = 0;
        while (i4 < pointerCount) {
            int i5 = ((actionIndex < 0 || actionIndex > i4) ? 0 : 1) + i4;
            motionEvent.getPointerProperties(i5, pointerPropertiesArr[i4]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i4];
            motionEvent.getPointerCoords(i5, pointerCoords);
            long jM6857u = m6857u((((long) Float.floatToRawIntBits(pointerCoords.x)) << 32) | (((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L));
            pointerCoords.x = Float.intBitsToFloat((int) (jM6857u >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jM6857u & 4294967295L));
            i4++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        d65 d65VarM6170c = this.f19849M.m6170c(motionEventObtain, this);
        d65VarM6170c.getClass();
        this.f19851N.m12699f(d65VarM6170c, this, true);
        motionEventObtain.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: N */
    public final void m6845N(m83 m83Var, pn1 pn1Var) {
        C0392kj c0392kj;
        if (pn1Var instanceof C0392kj) {
            c0392kj = (C0392kj) pn1Var;
            int i = c0392kj.f17954n;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0392kj.f17954n = i - Integer.MIN_VALUE;
            } else {
                c0392kj = new C0392kj(this, pn1Var);
            }
        } else {
            c0392kj = new C0392kj(this, pn1Var);
        }
        Object obj = c0392kj.f17952l;
        int i2 = c0392kj.f17954n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            C0910yi c0910yi = new C0910yi(this, (byte) 0);
            c0392kj.f17954n = 1;
            if (iz1.m5370t(new zs0(c0910yi, this.f19886o0, m83Var, (nn1) null, (byte) 17), c0392kj) == ap1.f1423i) {
                return;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            yy4.m12769w(obj);
        }
        fr2.m3617p();
    }

    /* JADX INFO: renamed from: O */
    public final void m6846O(Configuration configuration) {
        Configuration configuration2 = getConfiguration();
        if (z14.m12812k(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale == configuration.fontScale && configuration2.densityDpi == configuration.densityDpi) {
            return;
        }
        setDensity(r00.m9075a(getContext()));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0056  */
    /* JADX INFO: renamed from: P */
    public final void m6847P() {
        boolean z;
        int i;
        int[] iArr = this.f19868d0;
        getLocationOnScreen(iArr);
        long j = this.f19867c0;
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        int i4 = iArr[0];
        if (i2 == i4 && i3 == iArr[1] && this.f19874i0 >= 0) {
            z = false;
        } else {
            this.f19867c0 = (((long) i4) << 32) | (((long) iArr[1]) & 4294967295L);
            if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
                z = false;
            } else {
                kf5 kf5VarM10203A = getRoot().m10203A();
                Object[] objArr = kf5VarM10203A.f17776i;
                int i5 = kf5VarM10203A.f17778k;
                for (int i6 = 0; i6 < i5; i6++) {
                    ((te4) objArr[i6]).f33829O.f40198p.m9126C0();
                }
                z = true;
            }
        }
        m6836E();
        View rootView = this.f19854O0;
        if (rootView == null) {
            rootView = getRootView();
            this.f19854O0 = rootView;
        }
        vj7 rectManager = getRectManager();
        long j2 = this.f19867c0;
        long jM2649d0 = dz0.m2649d0(this.f19878k0);
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        rectManager.getClass();
        float[] fArr = this.f19871g0;
        if (fArr.length < 16) {
            i = 0;
        } else {
            i = ((((((((((fArr[0] == 1.0f ? 1 : 0) & (fArr[1] == 0.0f ? 1 : 0)) & (fArr[2] == 0.0f ? 1 : 0)) & (fArr[4] == 0.0f ? 1 : 0)) & (fArr[5] == 1.0f ? 1 : 0)) & (fArr[6] == 0.0f ? 1 : 0)) & (fArr[8] == 0.0f ? 1 : 0)) & (fArr[9] == 0.0f ? 1 : 0)) & (fArr[10] == 1.0f ? 1 : 0)) << 1) | ((fArr[12] == 0.0f ? 1 : 0) & (fArr[13] == 0.0f ? 1 : 0) & (fArr[14] == 0.0f ? 1 : 0) & (fArr[15] == 1.0f ? 1 : 0));
        }
        hy8 hy8Var = rectManager.f37184d;
        if ((i & 2) != 0) {
            fArr = null;
        }
        rectManager.f37187g = hy8Var.m4730b(j2, jM2649d0, fArr, width, height) || rectManager.f37187g;
        this.f19866b0.m604d(z);
        getRectManager().m11037a();
    }

    /* JADX INFO: renamed from: Q */
    public final void m6848Q(float f) {
        if (m6830p()) {
            if (f > 0.0f) {
                if (Float.isNaN(this.f19908z0) || f > this.f19908z0) {
                    this.f19908z0 = f;
                    return;
                }
                return;
            }
            if (f < 0.0f) {
                if (Float.isNaN(this.f19826A0) || f < this.f19826A0) {
                    this.f19826A0 = f;
                }
            }
        }
    }

    @Override // p000.jz2
    /* JADX INFO: renamed from: a */
    public final void mo5907a(zz2 zz2Var, zz2 zz2Var2) {
        C0288hp c0288hp;
        boolean z;
        C0288hp c0288hp2;
        boolean z2;
        if (zz2Var != null) {
            zz2 zz2Var3 = zz2Var;
            if (!zz2Var3.f23501i.f23514v) {
                sy3.m9965b("visitAncestors called on an unattached node");
            }
            nb5 nb5Var = zz2Var3.f23501i;
            te4 te4VarM11355R = C0823w5.m11355R(zz2Var);
            ye5 ye5Var = null;
            ArrayList arrayList = null;
            while (te4VarM11355R != null) {
                if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 2097152) != 0) {
                    while (nb5Var != null) {
                        if ((nb5Var.f23503k & 2097152) != 0) {
                            nb5 nb5VarM11348K = nb5Var;
                            kf5 kf5Var = null;
                            while (nb5VarM11348K != null) {
                                if (nb5VarM11348K instanceof xx3) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nb5VarM11348K);
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2 && (nb5VarM11348K.f23503k & 2097152) != 0 && (nb5VarM11348K instanceof k32)) {
                                    int i = 0;
                                    for (nb5 nb5Var2 = ((k32) nb5VarM11348K).f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
                                        if ((nb5Var2.f23503k & 2097152) != 0) {
                                            i++;
                                            if (i == 1) {
                                                nb5VarM11348K = nb5Var2;
                                            } else {
                                                if (kf5Var == null) {
                                                    kf5Var = new kf5(0, new nb5[16]);
                                                }
                                                if (nb5VarM11348K != null) {
                                                    kf5Var.m6248b(nb5VarM11348K);
                                                    nb5VarM11348K = null;
                                                }
                                                kf5Var.m6248b(nb5Var2);
                                            }
                                        }
                                    }
                                    if (i != 1) {
                                    }
                                }
                                nb5VarM11348K = C0823w5.m11348K(kf5Var);
                            }
                        }
                        nb5Var = nb5Var.f23505m;
                    }
                }
                te4VarM11355R = te4VarM11355R.m10252u();
                nb5Var = (te4VarM11355R == null || (c0288hp2 = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp2.f13143f;
            }
            if (arrayList != null) {
                if (zz2Var2 != null) {
                    if (!zz2Var2.f23501i.f23514v) {
                        sy3.m9965b("visitAncestors called on an unattached node");
                    }
                    nb5 nb5Var3 = zz2Var2.f23501i;
                    te4 te4VarM11355R2 = C0823w5.m11355R(zz2Var2);
                    ye5 ye5Var2 = null;
                    while (te4VarM11355R2 != null) {
                        if ((((nb5) te4VarM11355R2.f33828N.f13144g).f23504l & 2097152) != 0) {
                            while (nb5Var3 != null) {
                                if ((nb5Var3.f23503k & 2097152) != 0) {
                                    nb5 nb5VarM11348K2 = nb5Var3;
                                    kf5 kf5Var2 = null;
                                    while (nb5VarM11348K2 != null) {
                                        if (nb5VarM11348K2 instanceof xx3) {
                                            if (ye5Var2 == null) {
                                                ye5 ye5Var3 = hx7.f13446a;
                                                ye5Var2 = new ye5();
                                            }
                                            ye5Var2.m12610a(nb5VarM11348K2);
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (z && (nb5VarM11348K2.f23503k & 2097152) != 0 && (nb5VarM11348K2 instanceof k32)) {
                                            int i2 = 0;
                                            for (nb5 nb5Var4 = ((k32) nb5VarM11348K2).f17225x; nb5Var4 != null; nb5Var4 = nb5Var4.f23506n) {
                                                if ((nb5Var4.f23503k & 2097152) != 0) {
                                                    i2++;
                                                    if (i2 == 1) {
                                                        nb5VarM11348K2 = nb5Var4;
                                                    } else {
                                                        if (kf5Var2 == null) {
                                                            kf5Var2 = new kf5(0, new nb5[16]);
                                                        }
                                                        if (nb5VarM11348K2 != null) {
                                                            kf5Var2.m6248b(nb5VarM11348K2);
                                                            nb5VarM11348K2 = null;
                                                        }
                                                        kf5Var2.m6248b(nb5Var4);
                                                    }
                                                }
                                            }
                                            if (i2 != 1) {
                                            }
                                        }
                                        nb5VarM11348K2 = C0823w5.m11348K(kf5Var2);
                                    }
                                }
                                nb5Var3 = nb5Var3.f23505m;
                            }
                        }
                        te4VarM11355R2 = te4VarM11355R2.m10252u();
                        nb5Var3 = (te4VarM11355R2 == null || (c0288hp = te4VarM11355R2.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
                    }
                    ye5Var = ye5Var2;
                }
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    xx3 xx3Var = (xx3) arrayList.get(i3);
                    if (!(ye5Var != null ? ye5Var.m12612c(xx3Var) : false)) {
                        xx3Var.mo3988w0();
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        zz2 zz2Var = ((mz2) getFocusOwner()).f23029c;
        if (!zz2Var.f23514v) {
            return;
        }
        if (!zz2Var.f23501i.f23514v) {
            sy3.m9965b("visitSubtreeIf called on an unattached node");
        }
        kf5 kf5Var = new kf5(0, new nb5[16]);
        nb5 nb5Var = zz2Var.f23501i;
        nb5 nb5Var2 = nb5Var.f23506n;
        if (nb5Var2 == null) {
            C0823w5.m11371f(kf5Var, nb5Var);
        } else {
            kf5Var.m6248b(nb5Var2);
        }
        while (true) {
            int i3 = kf5Var.f17778k;
            if (i3 == 0) {
                return;
            }
            nb5 nb5Var3 = (nb5) kf5Var.m6257k(i3 - 1);
            if ((nb5Var3.f23504l & 1024) != 0) {
                for (nb5 nb5Var4 = nb5Var3; nb5Var4 != null && nb5Var4.f23514v; nb5Var4 = nb5Var4.f23506n) {
                    if ((nb5Var4.f23503k & 1024) != 0) {
                        nb5 nb5VarM11348K = nb5Var4;
                        kf5 kf5Var2 = null;
                        while (nb5VarM11348K != null) {
                            if (nb5VarM11348K instanceof zz2) {
                                zz2 zz2Var2 = (zz2) nb5VarM11348K;
                                if (zz2Var2.f23514v && zz2Var2.m13181p1().f26510a) {
                                    super.addFocusables(arrayList, i, i2);
                                    zz2 zz2Var3 = ((mz2) getFocusOwner()).f23029c;
                                    if (zz2Var3.f23514v) {
                                        if (!zz2Var3.f23501i.f23514v) {
                                            sy3.m9965b("visitSubtreeIf called on an unattached node");
                                        }
                                        kf5 kf5Var3 = new kf5(0, new nb5[16]);
                                        nb5 nb5Var5 = zz2Var3.f23501i;
                                        nb5 nb5Var6 = nb5Var5.f23506n;
                                        if (nb5Var6 == null) {
                                            C0823w5.m11371f(kf5Var3, nb5Var5);
                                        } else {
                                            kf5Var3.m6248b(nb5Var6);
                                        }
                                        while (true) {
                                            int i4 = kf5Var3.f17778k;
                                            if (i4 == 0) {
                                                break;
                                            }
                                            nb5 nb5Var7 = (nb5) kf5Var3.m6257k(i4 - 1);
                                            if ((nb5Var7.f23504l & 1024) != 0) {
                                                for (nb5 nb5Var8 = nb5Var7; nb5Var8 != null && nb5Var8.f23514v; nb5Var8 = nb5Var8.f23506n) {
                                                    if ((nb5Var8.f23503k & 1024) != 0) {
                                                        nb5 nb5VarM11348K2 = nb5Var8;
                                                        kf5 kf5Var4 = null;
                                                        while (nb5VarM11348K2 != null) {
                                                            if (nb5VarM11348K2 instanceof zz2) {
                                                                zz2 zz2Var4 = (zz2) nb5VarM11348K2;
                                                                if (zz2Var4.f23514v) {
                                                                    oz2 oz2VarM13181p1 = zz2Var4.m13181p1();
                                                                    if (zz2Var4.f23514v && !zz2Var4.f44128w && oz2VarM13181p1.f26510a) {
                                                                        return;
                                                                    }
                                                                }
                                                            } else if ((nb5VarM11348K2.f23503k & 1024) != 0 && (nb5VarM11348K2 instanceof k32)) {
                                                                int i5 = 0;
                                                                for (nb5 nb5Var9 = ((k32) nb5VarM11348K2).f17225x; nb5Var9 != null; nb5Var9 = nb5Var9.f23506n) {
                                                                    if ((nb5Var9.f23503k & 1024) != 0) {
                                                                        i5++;
                                                                        if (i5 == 1) {
                                                                            nb5VarM11348K2 = nb5Var9;
                                                                        } else {
                                                                            if (kf5Var4 == null) {
                                                                                kf5Var4 = new kf5(0, new nb5[16]);
                                                                            }
                                                                            if (nb5VarM11348K2 != null) {
                                                                                kf5Var4.m6248b(nb5VarM11348K2);
                                                                                nb5VarM11348K2 = null;
                                                                            }
                                                                            kf5Var4.m6248b(nb5Var9);
                                                                        }
                                                                    }
                                                                }
                                                                if (i5 != 1) {
                                                                }
                                                            }
                                                            nb5VarM11348K2 = C0823w5.m11348K(kf5Var4);
                                                        }
                                                    }
                                                }
                                            }
                                            C0823w5.m11371f(kf5Var3, nb5Var7);
                                        }
                                    }
                                    if (arrayList != null) {
                                        arrayList.remove(this);
                                        return;
                                    }
                                    return;
                                }
                            } else if ((nb5VarM11348K.f23503k & 1024) != 0 && (nb5VarM11348K instanceof k32)) {
                                int i6 = 0;
                                for (nb5 nb5Var10 = ((k32) nb5VarM11348K).f17225x; nb5Var10 != null; nb5Var10 = nb5Var10.f23506n) {
                                    if ((nb5Var10.f23503k & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            nb5VarM11348K = nb5Var10;
                                        } else {
                                            if (kf5Var2 == null) {
                                                kf5Var2 = new kf5(0, new nb5[16]);
                                            }
                                            if (nb5VarM11348K != null) {
                                                kf5Var2.m6248b(nb5VarM11348K);
                                                nb5VarM11348K = null;
                                            }
                                            kf5Var2.m6248b(nb5Var10);
                                        }
                                    }
                                }
                                if (i6 != 1) {
                                }
                            }
                            nb5VarM11348K = C0823w5.m11348K(kf5Var2);
                        }
                    }
                }
            }
            C0823w5.m11371f(kf5Var, nb5Var3);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        c38 c38VarM10254w;
        y73 y73Var;
        y73 y73Var2;
        C0538oh autofillManager = getAutofillManager();
        if (autofillManager != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                te4 te4Var = (te4) autofillManager.f25374j.f17236c.m7396b(iKeyAt);
                if (te4Var != null && (c38VarM10254w = te4Var.m10254w()) != null) {
                    xe5 xe5Var = c38VarM10254w.f3627i;
                    Object objM12116g = xe5Var.m12116g(b38.f2021g);
                    if (objM12116g == null) {
                        objM12116g = null;
                    }
                    C0191f2 c0191f2 = (C0191f2) objM12116g;
                    if (c0191f2 != null && (y73Var2 = (y73) c0191f2.f8732b) != null) {
                    }
                    Object objM12116g2 = xe5Var.m12116g(b38.f2022h);
                    C0191f2 c0191f3 = (C0191f2) (objM12116g2 != null ? objM12116g2 : null);
                    if (c0191f3 != null && (y73Var = (y73) c0191f3.f8732b) != null) {
                    }
                }
            }
        }
        C0501nh autofill = getAutofill();
        if (autofill != null) {
            kg0 kg0Var = autofill.f23811b;
            if (kg0Var.f17799a.isEmpty()) {
                return;
            }
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iKeyAt2 = sparseArray.keyAt(i2);
                AutofillValue autofillValue2 = (AutofillValue) sparseArray.get(iKeyAt2);
                if (autofillValue2.isText()) {
                    autofillValue2.getTextValue().toString();
                    if (kg0Var.f17799a.get(Integer.valueOf(iKeyAt2)) != null) {
                        px7.m8567c();
                        return;
                    }
                } else {
                    if (autofillValue2.isDate()) {
                        throw new ym5("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (autofillValue2.isList()) {
                        throw new ym5("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (autofillValue2.isToggle()) {
                        throw new ym5("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6849b(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int iM262d;
        ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj = this.f19833E;
        if (z14.m12812k(str, viewOnAttachStateChangeListenerC0689sj.f32397L)) {
            int iM262d2 = viewOnAttachStateChangeListenerC0689sj.f32395J.m262d(i);
            if (iM262d2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iM262d2);
                return;
            }
            return;
        }
        if (!z14.m12812k(str, viewOnAttachStateChangeListenerC0689sj.f32398M) || (iM262d = viewOnAttachStateChangeListenerC0689sj.f32396K.m262d(i)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, iM262d);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.f19833E.m9854h(i, this.f19875j, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.f19833E.m9854h(i, this.f19875j, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pe5 pe5Var = this.f19841I;
        if (!isAttachedToWindow()) {
            m6829n(getRoot());
        }
        m6858v(true);
        sd8.m9761h().mo1710m();
        this.f19845K = true;
        Trace.beginSection("AndroidOwner:draw");
        try {
            b71 canvasHolder = getCanvasHolder();
            C0725ti c0725ti = canvasHolder.f2199a;
            Canvas canvas2 = c0725ti.f33971a;
            c0725ti.f33971a = canvas;
            getRoot().m10240i(c0725ti, null);
            canvasHolder.f2199a.f33971a = canvas2;
            if (pe5Var.m8402j()) {
                int i = pe5Var.f27194b;
                for (int i2 = 0; i2 < i; i2++) {
                    ((gd3) ((zv5) pe5Var.m8399g(i2))).m4036g();
                }
            }
            int i3 = dk9.f6304i;
            pe5Var.m8396d();
            this.f19845K = false;
            Trace.endSection();
            pe5 pe5Var2 = this.f19843J;
            if (pe5Var2 != null) {
                pe5Var.m8394b(pe5Var2);
                pe5Var2.m8396d();
            }
            if (m6830p()) {
                if (Float.compare(this.f19908z0, this.f19828B0) != 0) {
                    float f = this.f19908z0;
                    this.f19828B0 = f;
                    AbstractC0366ju.m5882a(this, f);
                }
                View view = this.f19895t;
                if (view != null) {
                    if (Float.compare(this.f19826A0, this.f19830C0) != 0) {
                        float f2 = this.f19826A0;
                        this.f19830C0 = f2;
                        AbstractC0366ju.m5882a(view, f2);
                    }
                    if (!Float.isNaN(this.f19826A0)) {
                        view.invalidate();
                        drawChild(canvas, view, getDrawingTime());
                    }
                }
                this.f19908z0 = Float.NaN;
                this.f19826A0 = Float.NaN;
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r33v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r33v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r33v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v2 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r33v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v4 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r36v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r36v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r36v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v2 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r40v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v0 ??, new type: android.view.MotionEvent
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v10 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v11 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r40v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v0 ??, new type: android.view.MotionEvent
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v7 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r40) {
        /*
            Method dump skipped, instruction units count: 1913
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewTreeObserverOnGlobalLayoutListenerC0429lj.dispatchGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x015c, code lost:
    
        if (m6855s(r25) == false) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r25) {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewTreeObserverOnGlobalLayoutListenerC0429lj.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((mz2) getFocusOwner()).m7374e(keyEvent, new C0058bh(this, keyEvent, (byte) 3));
        }
        jj4 jj4Var = getComposeViewContext().f30535t;
        em9.f8005a.setValue(new ut6(keyEvent.getMetaState()));
        return ((mz2) getFocusOwner()).m7374e(keyEvent, new xj2((byte) 7)) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        C0288hp c0288hp;
        if (isFocused()) {
            mz2 mz2Var = (mz2) getFocusOwner();
            if (mz2Var.f23030d.f15405e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                zz2 zz2VarM6469q = l14.m6469q(mz2Var.f23029c);
                if (zz2VarM6469q != null) {
                    if (!zz2VarM6469q.f23501i.f23514v) {
                        sy3.m9965b("visitAncestors called on an unattached node");
                    }
                    nb5 nb5Var = zz2VarM6469q.f23501i;
                    te4 te4VarM11355R = C0823w5.m11355R(zz2VarM6469q);
                    while (te4VarM11355R != null) {
                        if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 131072) != 0) {
                            while (nb5Var != null) {
                                if ((nb5Var.f23503k & 131072) != 0) {
                                    nb5 nb5VarM11348K = nb5Var;
                                    kf5 kf5Var = null;
                                    while (nb5VarM11348K != null) {
                                        if ((nb5VarM11348K.f23503k & 131072) != 0 && (nb5VarM11348K instanceof k32)) {
                                            int i = 0;
                                            for (nb5 nb5Var2 = ((k32) nb5VarM11348K).f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
                                                if ((nb5Var2.f23503k & 131072) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        nb5VarM11348K = nb5Var2;
                                                    } else {
                                                        if (kf5Var == null) {
                                                            kf5Var = new kf5(0, new nb5[16]);
                                                        }
                                                        if (nb5VarM11348K != null) {
                                                            kf5Var.m6248b(nb5VarM11348K);
                                                            nb5VarM11348K = null;
                                                        }
                                                        kf5Var.m6248b(nb5Var2);
                                                    }
                                                }
                                            }
                                            if (i != 1) {
                                            }
                                        }
                                        nb5VarM11348K = C0823w5.m11348K(kf5Var);
                                    }
                                }
                                nb5Var = nb5Var.f23505m;
                            }
                        }
                        te4VarM11355R = te4VarM11355R.m10252u();
                        nb5Var = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        this.f19850M0 = true;
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            this.f19850M0 = false;
            m6835D(viewStructure);
        } catch (Throwable th) {
            this.f19850M0 = false;
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            C0726tj.f34013a.m10321a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) throws Throwable {
        Object oe0Var;
        zz2 zz2VarM7376g;
        if (this.f19836F0) {
            RunnableC0135dj runnableC0135dj = this.f19834E0;
            removeCallbacks(runnableC0135dj);
            MotionEvent motionEvent2 = this.f19900v0;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f19836F0 = false;
            } else {
                runnableC0135dj.run();
            }
        }
        if (!m6831q(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || m6855s(motionEvent))) {
            int iM6852m = m6852m(motionEvent);
            if ((iM6852m & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z2 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z && z2) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (oe0Var = view.getTag(R.id.auto_clear_focus_behavior_tag)) == null) {
                    oe0Var = new oe0(1);
                }
                if (oe0Var.equals(new oe0(1)) && (zz2VarM7376g = ((mz2) getFocusOwner()).m7376g()) != null) {
                    im5 im5VarM11354Q = C0823w5.m11354Q(zz2VarM7376g);
                    if (!C0863x8.m11930E(im5VarM11354Q).mo635N(im5VarM11354Q, true).m10728a((((long) Float.floatToRawIntBits(motionEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L))) {
                        kz2.m6429a(getFocusOwner());
                    }
                }
            }
            if ((iM6852m & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final zv5 m6850e(m83 m83Var, fm5 fm5Var, dd3 dd3Var) {
        kf5 kf5Var;
        Object obj;
        if (dd3Var != null) {
            return new gd3(dd3Var, null, this, m83Var, fm5Var);
        }
        while (true) {
            gl9 gl9Var = this.f19904x0;
            ReferenceQueue referenceQueue = (ReferenceQueue) gl9Var.f11459j;
            kf5Var = (kf5) gl9Var.f11458i;
            Reference referencePoll = referenceQueue.poll();
            if (referencePoll == null) {
                break;
            }
            kf5Var.m6256j(referencePoll);
        }
        do {
            int i = kf5Var.f17778k;
            if (i == 0) {
                obj = null;
                break;
            }
            obj = ((Reference) kf5Var.m6257k(i - 1)).get();
        } while (obj == null);
        zv5 zv5Var = (zv5) obj;
        if (zv5Var == null) {
            return new gd3(getGraphicsContext().mo244c(), getGraphicsContext(), this, m83Var, fm5Var);
        }
        gd3 gd3Var = (gd3) zv5Var;
        ad3 ad3Var = gd3Var.f10915j;
        if (ad3Var == null) {
            throw ov6.m8177e("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!gd3Var.f10914i.f5907s) {
            sy3.m9964a("layer should have been released before reuse");
        }
        gd3Var.f10914i = ad3Var.mo244c();
        gd3Var.f10920o = false;
        gd3Var.f10917l = m83Var;
        gd3Var.f10918m = fm5Var;
        gd3Var.f10930y = false;
        gd3Var.f10931z = false;
        gd3Var.f10911A = true;
        l15.m6483d(gd3Var.f10921p);
        float[] fArr = gd3Var.f10922q;
        if (fArr != null) {
            l15.m6483d(fArr);
        }
        gd3Var.f10928w = j79.f15875b;
        gd3Var.f10912B = false;
        gd3Var.f10919n = 9223372034707292159L;
        gd3Var.f10929x = null;
        gd3Var.f10927v = 0;
        return zv5Var;
    }

    @Override // p000.e12
    /* JADX INFO: renamed from: f */
    public final void mo2725f(mn4 mn4Var) {
        un4 un4Var = this.f19883n;
        if (un4Var != null) {
            b05 b05Var = (b05) un4Var.f35917a.f5083j;
            if (b05Var.f1929i && !b05Var.f1931k) {
                u61 u61Var = un4Var.f35920d;
                if (u61Var != null) {
                    u61Var.cancel();
                }
                un4Var.f35920d = null;
                return;
            }
            if (b05Var.f1930j) {
                return;
            }
            if (!b05Var.f1931k) {
                zu6.m13146a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
            }
            if (!b05Var.f1932l.m12118i()) {
                zu6.m13146a("Attempted to start retaining exited values with pending exited values");
            }
            b05Var.f1931k = false;
        }
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return e72.m2818l(this, i);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        uj7 uj7VarM4796a;
        if (view == null || this.f19866b0.f1679b) {
            return super.focusSearch(view, i);
        }
        View rootView = getRootView();
        rootView.getClass();
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i);
        if (viewFindNextFocus == null || !AbstractC0021ak.m343l(this, viewFindNextFocus)) {
            viewFindNextFocus = null;
        }
        if (view == this) {
            zz2 zz2VarM6469q = l14.m6469q(((mz2) getFocusOwner()).f23029c);
            uj7VarM4796a = zz2VarM6469q != null ? l14.m6471s(zz2VarM6469q) : null;
            if (uj7VarM4796a == null) {
                uj7VarM4796a = hz2.m4796a(view, this);
            }
        } else {
            uj7VarM4796a = hz2.m4796a(view, this);
        }
        az2 az2VarM4799d = hz2.m4799d(i);
        byte b = az2VarM4799d != null ? az2VarM4799d.f1869a : (byte) 6;
        ck7 ck7Var = new ck7();
        if (((mz2) getFocusOwner()).m7375f(b, uj7VarM4796a, new C0020aj(ck7Var, (byte) 0)) == null) {
            return view;
        }
        Object obj = ck7Var.f4584i;
        if (obj == null) {
            if (viewFindNextFocus == null) {
                return super.focusSearch(view, i);
            }
        } else if (viewFindNextFocus == null || b == 1 || b == 2 || s85.m9675v(l14.m6471s((zz2) obj), hz2.m4796a(viewFindNextFocus, this), uj7VarM4796a, b)) {
            return this;
        }
        return viewFindNextFocus;
    }

    public InterfaceC0523o2 getAccessibilityManager() {
        return getComposeViewContext().f30526k;
    }

    public final C0326ir getAndroidViewsHandler$ui() {
        if (this.f19863V == null) {
            C0326ir c0326ir = new C0326ir(getContext());
            this.f19863V = c0326ir;
            addView(c0326ir, -1);
            requestLayout();
        }
        C0326ir c0326ir2 = this.f19863V;
        c0326ir2.getClass();
        return c0326ir2;
    }

    public kg0 getAutofillTree() {
        return this.f19839H;
    }

    public va1 getClipboard() {
        return getComposeViewContext().f30529n;
    }

    public wa1 getClipboardManager() {
        return getComposeViewContext().f30528m;
    }

    public final ri1 getComposeViewContext() {
        return get_composeViewContext();
    }

    public final boolean getComposeViewContextIncrementedDuringInit$ui() {
        return this.f19848L0;
    }

    public final Configuration getConfiguration() {
        return (Configuration) this.f19853O.getValue();
    }

    public final ViewOnAttachStateChangeListenerC0283hk getContentCaptureManager$ui() {
        return this.f19835F;
    }

    public qo1 getCoroutineContext() {
        return this.f19899v;
    }

    public e42 getDensity() {
        return (e42) this.f19893s.getValue();
    }

    public uj7 getEmbeddedViewFocusRect() {
        if (isFocused()) {
            zz2 zz2VarM6469q = l14.m6469q(((mz2) getFocusOwner()).f23029c);
            if (zz2VarM6469q != null) {
                return l14.m6471s(zz2VarM6469q);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return hz2.m4796a(viewFindFocus, this);
        }
        return null;
    }

    public kz2 getFocusOwner() {
        return this.f19897u;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        uj7 embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.f35799a);
            rect.top = Math.round(embeddedViewFocusRect.f35800b);
            rect.right = Math.round(embeddedViewFocusRect.f35801c);
            rect.bottom = Math.round(embeddedViewFocusRect.f35802d);
            return;
        }
        if (z14.m12812k(((mz2) getFocusOwner()).m7375f(6, null, new C0856x1((byte) 24)), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public j03 getFontFamilyResolver() {
        return (j03) this.f19890q0.getValue();
    }

    public h03 getFontLoader() {
        return getComposeViewContext().f30530o;
    }

    public final tn4 getFrameEndScheduler$ui() {
        return this.f19881m;
    }

    public ad3 getGraphicsContext() {
        return this.f19837G;
    }

    public me3 getHapticFeedBack() {
        return getComposeViewContext().f30532q;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return ((oa1) this.f19866b0.f1682e).m7893J() || !this.f19889q.isEmpty();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    public hz3 getInputModeManager() {
        hz3 hz3Var = this.f19894s0;
        if (hz3Var == null) {
            hz3Var = new hz3(isInTouchMode() ? 1 : 2);
            this.f19894s0 = hz3Var;
        }
        return hz3Var;
    }

    public final qz3 getInsetsListener() {
        return this.f19907z;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.f19874i0;
    }

    @Override // android.view.View, android.view.ViewParent
    public ce4 getLayoutDirection() {
        return (ce4) this.f19892r0.getValue();
    }

    public bt4 getLocaleList() {
        return (bt4) this.f19855P.getValue();
    }

    public long getMeasureIteration() {
        if (this.f19866b0.f1679b) {
            return 1L;
        }
        sy3.m9964a("measureIteration should be only used during the measure/layout pass");
        return 1L;
    }

    public pb5 getModifierLocalManager() {
        return this.f19896t0;
    }

    public ViewTreeObserverOnGlobalLayoutListenerC0429lj getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    public k36 getPlacementScope() {
        xs5 xs5Var = m36.f20784a;
        return new yu4(this, (byte) 1);
    }

    public final m83 getPlayNavigationSoundEffect$ui() {
        return this.f19838G0;
    }

    public lt6 getPointerIconService() {
        return this.f19856P0;
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui */
    public final ox3 m13210getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
        return this.f19879l;
    }

    public vj7 getRectManager() {
        return this.f19829C;
    }

    public xq7 getRetainedValuesStore() {
        return this.f19887p;
    }

    public te4 getRoot() {
        return this.f19825A;
    }

    public final aa2 getSavedStateRegistry() {
        aa2 aa2Var = this.f19885o;
        if (aa2Var != null) {
            return aa2Var;
        }
        ri1 composeViewContext = getComposeViewContext();
        composeViewContext.m9291g();
        nw7 nw7Var = composeViewContext.f30520e;
        nw7Var.getClass();
        Object parent = getParent();
        parent.getClass();
        View view = (View) parent;
        Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
        LinkedHashMap linkedHashMap = null;
        String strValueOf = tag instanceof String ? (String) tag : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(view.getId());
        }
        String strM11686e = wv8.m11686e("SaveableStateRegistry:", strValueOf);
        ep3 ep3VarMo1184f = nw7Var.mo1184f();
        Bundle bundleM3130w = ep3VarMo1184f.m3130w(strM11686e);
        if (bundleM3130w != null) {
            linkedHashMap = new LinkedHashMap();
            for (String str : bundleM3130w.keySet()) {
                ArrayList parcelableArrayList = bundleM3130w.getParcelableArrayList(str);
                parcelableArrayList.getClass();
                linkedHashMap.put(str, parcelableArrayList);
            }
        }
        xp1 xp1Var = new xp1((byte) 23);
        we2 we2Var = nv7.f24455a;
        mv7 mv7Var = new mv7(linkedHashMap, xp1Var);
        boolean z = false;
        if (ep3VarMo1184f.m3100N(strM11686e) == null) {
            try {
                ep3VarMo1184f.m3109W(strM11686e, new dg1(mv7Var, (byte) 1));
                z = true;
            } catch (IllegalArgumentException unused) {
            }
        }
        aa2 aa2Var2 = new aa2(mv7Var, new an0(z, ep3VarMo1184f, strM11686e, (byte) 1));
        this.f19885o = aa2Var2;
        return aa2Var2;
    }

    public final boolean getScrollCaptureInProgress() {
        wx7 wx7Var;
        if (Build.VERSION.SDK_INT >= 31 && (wx7Var = this.f19852N0) != null && ((Boolean) wx7Var.f39431a.getValue()).booleanValue()) {
            return true;
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ViewTreeObserverOnGlobalLayoutListenerC0429lj) {
                return ((ViewTreeObserverOnGlobalLayoutListenerC0429lj) parent).getScrollCaptureInProgress();
            }
        }
        return false;
    }

    public k38 getSemanticsOwner() {
        return this.f19831D;
    }

    public ve4 getSharedDrawScope() {
        return getComposeViewContext().f30534s;
    }

    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? C0182eu.f8385a.m3166a(this) : this.f19862U;
    }

    public bw5 getSnapshotObserver() {
        return this.f19861T;
    }

    public qe8 getSoftwareKeyboardController() {
        u32 u32Var = this.f19888p0;
        if (u32Var != null) {
            return u32Var;
        }
        u32 u32Var2 = new u32(getTextInputService());
        this.f19888p0 = u32Var2;
        return u32Var2;
    }

    public iw8 getTextInputService() {
        iw8 iw8Var = this.f19884n0;
        if (iw8Var != null) {
            return iw8Var;
        }
        iw8 iw8Var2 = new iw8(getLegacyTextInputServiceAndroid());
        this.f19884n0 = iw8Var2;
        return iw8Var2;
    }

    public nx8 getTextToolbar() {
        C0547oq c0547oq = this.f19898u0;
        if (c0547oq != null) {
            return c0547oq;
        }
        C0547oq c0547oq2 = new C0547oq();
        new kj7(new C0083c6(c0547oq2, (byte) 9));
        this.f19898u0 = c0547oq2;
        return c0547oq2;
    }

    public final ys7 getUncaughtExceptionHandler$ui() {
        return null;
    }

    public zj9 getViewConfiguration() {
        return getComposeViewContext().f30533r;
    }

    public dm9 getWindowInfo() {
        return getComposeViewContext().f30535t;
    }

    /* JADX INFO: renamed from: k */
    public final void m6851k(te4 te4Var, boolean z) {
        this.f19866b0.m607i(te4Var, z);
    }

    @Override // p000.e12
    /* JADX INFO: renamed from: l */
    public final void mo2728l(mn4 mn4Var) {
        u61 u61VarMo1766s;
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(e72.m2822p());
        }
        un4 un4Var = this.f19883n;
        if (un4Var != null) {
            tn4 tn4Var = this.f19881m;
            tn4Var.getClass();
            b05 b05Var = (b05) un4Var.f35917a.f5083j;
            if (!b05Var.f1929i || b05Var.f1931k) {
                return;
            }
            try {
                u61VarMo1766s = ((jq9) tn4Var).f16696i.mo1766s(new xh2(un4Var, (byte) 23));
            } catch (CancellationException unused) {
                if (!b05Var.f1930j) {
                    if (b05Var.f1931k) {
                        zu6.m13146a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    b05Var.m789a();
                    b05Var.f1931k = true;
                }
                u61VarMo1766s = null;
            }
            u61 u61Var = un4Var.f35920d;
            if (u61Var != null) {
                u61Var.cancel();
            }
            un4Var.f35920d = u61VarMo1766s;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x014b A[Catch: all -> 0x01cd, TryCatch #3 {all -> 0x01cd, blocks: (B:4:0x0018, B:6:0x0021, B:52:0x00bd, B:54:0x00c3, B:62:0x00d4, B:67:0x00e1, B:68:0x00e4, B:70:0x00e8, B:72:0x00ee, B:74:0x00f2, B:76:0x00f8, B:79:0x0100, B:82:0x0108, B:83:0x0114, B:85:0x011a, B:87:0x0120, B:89:0x0126, B:91:0x012c, B:93:0x0130, B:94:0x0134, B:100:0x0147, B:102:0x014b, B:104:0x0152, B:111:0x0163, B:112:0x016d, B:114:0x0175, B:115:0x0178, B:116:0x017f), top: B:149:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0150  */
    /* JADX WARN: Code duplicated, block: B:106:0x015a  */
    /* JADX WARN: Code duplicated, block: B:107:0x015c  */
    /* JADX WARN: Code duplicated, block: B:109:0x015f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0163 A[Catch: all -> 0x01cd, TryCatch #3 {all -> 0x01cd, blocks: (B:4:0x0018, B:6:0x0021, B:52:0x00bd, B:54:0x00c3, B:62:0x00d4, B:67:0x00e1, B:68:0x00e4, B:70:0x00e8, B:72:0x00ee, B:74:0x00f2, B:76:0x00f8, B:79:0x0100, B:82:0x0108, B:83:0x0114, B:85:0x011a, B:87:0x0120, B:89:0x0126, B:91:0x012c, B:93:0x0130, B:94:0x0134, B:100:0x0147, B:102:0x014b, B:104:0x0152, B:111:0x0163, B:112:0x016d, B:114:0x0175, B:115:0x0178, B:116:0x017f), top: B:149:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0175 A[Catch: all -> 0x01cd, TryCatch #3 {all -> 0x01cd, blocks: (B:4:0x0018, B:6:0x0021, B:52:0x00bd, B:54:0x00c3, B:62:0x00d4, B:67:0x00e1, B:68:0x00e4, B:70:0x00e8, B:72:0x00ee, B:74:0x00f2, B:76:0x00f8, B:79:0x0100, B:82:0x0108, B:83:0x0114, B:85:0x011a, B:87:0x0120, B:89:0x0126, B:91:0x012c, B:93:0x0130, B:94:0x0134, B:100:0x0147, B:102:0x014b, B:104:0x0152, B:111:0x0163, B:112:0x016d, B:114:0x0175, B:115:0x0178, B:116:0x017f), top: B:149:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0178 A[Catch: all -> 0x01cd, TryCatch #3 {all -> 0x01cd, blocks: (B:4:0x0018, B:6:0x0021, B:52:0x00bd, B:54:0x00c3, B:62:0x00d4, B:67:0x00e1, B:68:0x00e4, B:70:0x00e8, B:72:0x00ee, B:74:0x00f2, B:76:0x00f8, B:79:0x0100, B:82:0x0108, B:83:0x0114, B:85:0x011a, B:87:0x0120, B:89:0x0126, B:91:0x012c, B:93:0x0130, B:94:0x0134, B:100:0x0147, B:102:0x014b, B:104:0x0152, B:111:0x0163, B:112:0x016d, B:114:0x0175, B:115:0x0178, B:116:0x017f), top: B:149:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0187 A[Catch: all -> 0x01ca, TRY_ENTER, TryCatch #2 {all -> 0x01ca, blocks: (B:12:0x0030, B:14:0x003a, B:19:0x0049, B:21:0x004f, B:27:0x005b, B:30:0x0063, B:39:0x009a, B:48:0x00ad, B:50:0x00b3, B:118:0x0187, B:119:0x0193, B:31:0x006f, B:33:0x0074, B:35:0x0083, B:36:0x0089), top: B:147:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00de  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e1 A[Catch: all -> 0x01cd, TryCatch #3 {all -> 0x01cd, blocks: (B:4:0x0018, B:6:0x0021, B:52:0x00bd, B:54:0x00c3, B:62:0x00d4, B:67:0x00e1, B:68:0x00e4, B:70:0x00e8, B:72:0x00ee, B:74:0x00f2, B:76:0x00f8, B:79:0x0100, B:82:0x0108, B:83:0x0114, B:85:0x011a, B:87:0x0120, B:89:0x0126, B:91:0x012c, B:93:0x0130, B:94:0x0134, B:100:0x0147, B:102:0x014b, B:104:0x0152, B:111:0x0163, B:112:0x016d, B:114:0x0175, B:115:0x0178, B:116:0x017f), top: B:149:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f2 A[Catch: all -> 0x01cd, TryCatch #3 {all -> 0x01cd, blocks: (B:4:0x0018, B:6:0x0021, B:52:0x00bd, B:54:0x00c3, B:62:0x00d4, B:67:0x00e1, B:68:0x00e4, B:70:0x00e8, B:72:0x00ee, B:74:0x00f2, B:76:0x00f8, B:79:0x0100, B:82:0x0108, B:83:0x0114, B:85:0x011a, B:87:0x0120, B:89:0x0126, B:91:0x012c, B:93:0x0130, B:94:0x0134, B:100:0x0147, B:102:0x014b, B:104:0x0152, B:111:0x0163, B:112:0x016d, B:114:0x0175, B:115:0x0178, B:116:0x017f), top: B:149:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x0114 A[Catch: all -> 0x01cd, TryCatch #3 {all -> 0x01cd, blocks: (B:4:0x0018, B:6:0x0021, B:52:0x00bd, B:54:0x00c3, B:62:0x00d4, B:67:0x00e1, B:68:0x00e4, B:70:0x00e8, B:72:0x00ee, B:74:0x00f2, B:76:0x00f8, B:79:0x0100, B:82:0x0108, B:83:0x0114, B:85:0x011a, B:87:0x0120, B:89:0x0126, B:91:0x012c, B:93:0x0130, B:94:0x0134, B:100:0x0147, B:102:0x014b, B:104:0x0152, B:111:0x0163, B:112:0x016d, B:114:0x0175, B:115:0x0178, B:116:0x017f), top: B:149:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x011a A[Catch: all -> 0x01cd, TryCatch #3 {all -> 0x01cd, blocks: (B:4:0x0018, B:6:0x0021, B:52:0x00bd, B:54:0x00c3, B:62:0x00d4, B:67:0x00e1, B:68:0x00e4, B:70:0x00e8, B:72:0x00ee, B:74:0x00f2, B:76:0x00f8, B:79:0x0100, B:82:0x0108, B:83:0x0114, B:85:0x011a, B:87:0x0120, B:89:0x0126, B:91:0x012c, B:93:0x0130, B:94:0x0134, B:100:0x0147, B:102:0x014b, B:104:0x0152, B:111:0x0163, B:112:0x016d, B:114:0x0175, B:115:0x0178, B:116:0x017f), top: B:149:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0126 A[Catch: all -> 0x01cd, TryCatch #3 {all -> 0x01cd, blocks: (B:4:0x0018, B:6:0x0021, B:52:0x00bd, B:54:0x00c3, B:62:0x00d4, B:67:0x00e1, B:68:0x00e4, B:70:0x00e8, B:72:0x00ee, B:74:0x00f2, B:76:0x00f8, B:79:0x0100, B:82:0x0108, B:83:0x0114, B:85:0x011a, B:87:0x0120, B:89:0x0126, B:91:0x012c, B:93:0x0130, B:94:0x0134, B:100:0x0147, B:102:0x014b, B:104:0x0152, B:111:0x0163, B:112:0x016d, B:114:0x0175, B:115:0x0178, B:116:0x017f), top: B:149:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x012b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0130 A[Catch: all -> 0x01cd, TryCatch #3 {all -> 0x01cd, blocks: (B:4:0x0018, B:6:0x0021, B:52:0x00bd, B:54:0x00c3, B:62:0x00d4, B:67:0x00e1, B:68:0x00e4, B:70:0x00e8, B:72:0x00ee, B:74:0x00f2, B:76:0x00f8, B:79:0x0100, B:82:0x0108, B:83:0x0114, B:85:0x011a, B:87:0x0120, B:89:0x0126, B:91:0x012c, B:93:0x0130, B:94:0x0134, B:100:0x0147, B:102:0x014b, B:104:0x0152, B:111:0x0163, B:112:0x016d, B:114:0x0175, B:115:0x0178, B:116:0x017f), top: B:149:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0140  */
    /* JADX WARN: Code duplicated, block: B:99:0x0146  */
    /* JADX INFO: renamed from: m */
    public final int m6852m(MotionEvent motionEvent) throws Throwable {
        MotionEvent motionEvent2;
        int actionMasked;
        boolean z;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj;
        boolean z2;
        boolean z3;
        MotionEvent motionEvent3;
        int iM6843L;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj2;
        MotionEvent motionEvent4;
        int pointerId;
        int action;
        kc5 kc5Var;
        MotionEvent motionEvent5;
        float x;
        float x2;
        boolean z4;
        MotionEvent motionEvent6;
        long eventTime;
        boolean z5;
        zf3 zf3Var;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj3 = this;
        viewTreeObserverOnGlobalLayoutListenerC0429lj3.removeCallbacks(viewTreeObserverOnGlobalLayoutListenerC0429lj3.f19832D0);
        try {
            m6837F(motionEvent);
            viewTreeObserverOnGlobalLayoutListenerC0429lj3.f19876j0 = true;
            viewTreeObserverOnGlobalLayoutListenerC0429lj3.m6858v(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent7 = viewTreeObserverOnGlobalLayoutListenerC0429lj3.f19900v0;
                boolean z6 = motionEvent7 != null && motionEvent7.getToolType(0) == 3;
                C0917yp c0917yp = viewTreeObserverOnGlobalLayoutListenerC0429lj3.f19851N;
                if (motionEvent7 == null) {
                    motionEvent2 = motionEvent7;
                    if (motionEvent.getToolType(0) == 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z6) {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj = this;
                    } else {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj = this;
                    }
                    if (motionEvent.getButtonState() != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (actionMasked2 == 8) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    motionEvent3 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                    if (motionEvent3 != null) {
                        motionEvent4 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                        if (motionEvent4 != null) {
                            pointerId = motionEvent4.getPointerId(0);
                        } else {
                            pointerId = -1;
                        }
                        action = motionEvent.getAction();
                        kc5Var = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19849M;
                        if (action == 9) {
                            if (motionEvent.getAction() == 0) {
                                motionEvent5 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                                if (motionEvent5 != null) {
                                    x = motionEvent5.getX();
                                } else {
                                    x = Float.NaN;
                                }
                                MotionEvent motionEvent8 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                                if (motionEvent8 != null) {
                                }
                                x2 = motionEvent.getX();
                                float y = motionEvent.getY();
                                if (x == x2) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                }
                                motionEvent6 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                                if (motionEvent6 != null) {
                                    eventTime = motionEvent6.getEventTime();
                                } else {
                                    eventTime = -1;
                                }
                                if (eventTime != motionEvent.getEventTime()) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z4) {
                                    if (pointerId >= 0) {
                                        kc5Var.f17599c.delete(pointerId);
                                        kc5Var.f17598b.delete(pointerId);
                                    }
                                    zf3Var = (zf3) c0917yp.f42172c;
                                    if (zf3Var.f43287d) {
                                        zf3Var.f43287d = true;
                                    } else {
                                        zf3Var.f43290g.f24065a.m6253g();
                                    }
                                } else {
                                    if (pointerId >= 0) {
                                        kc5Var.f17599c.delete(pointerId);
                                        kc5Var.f17598b.delete(pointerId);
                                    }
                                    zf3Var = (zf3) c0917yp.f42172c;
                                    if (zf3Var.f43287d) {
                                        zf3Var.f43287d = true;
                                    } else {
                                        zf3Var.f43290g.f24065a.m6253g();
                                    }
                                }
                            }
                        } else if (motionEvent.getAction() == 0) {
                            motionEvent5 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                            if (motionEvent5 != null) {
                                x = motionEvent5.getX();
                            } else {
                                x = Float.NaN;
                            }
                            MotionEvent motionEvent9 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                            if (motionEvent9 != null) {
                            }
                            x2 = motionEvent.getX();
                            float y2 = motionEvent.getY();
                            if (x == x2) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                            motionEvent6 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                            if (motionEvent6 != null) {
                                eventTime = motionEvent6.getEventTime();
                            } else {
                                eventTime = -1;
                            }
                            if (eventTime != motionEvent.getEventTime()) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z4) {
                                if (pointerId >= 0) {
                                    kc5Var.f17599c.delete(pointerId);
                                    kc5Var.f17598b.delete(pointerId);
                                }
                                zf3Var = (zf3) c0917yp.f42172c;
                                if (zf3Var.f43287d) {
                                    zf3Var.f43287d = true;
                                } else {
                                    zf3Var.f43290g.f24065a.m6253g();
                                }
                            } else {
                                if (pointerId >= 0) {
                                    kc5Var.f17599c.delete(pointerId);
                                    kc5Var.f17598b.delete(pointerId);
                                }
                                zf3Var = (zf3) c0917yp.f42172c;
                                if (zf3Var.f43287d) {
                                    zf3Var.f43287d = true;
                                } else {
                                    zf3Var.f43290g.f24065a.m6253g();
                                }
                            }
                        }
                    }
                    viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0 = MotionEvent.obtainNoHistory(motionEvent);
                    if (z3) {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj.m6844M(motionEvent, 10, motionEvent.getEventTime(), true);
                    }
                    iM6843L = m6843L(motionEvent);
                    Trace.endSection();
                    if ((iM6843L & 4) == 0) {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj2 = this;
                    } else {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj2 = this;
                    }
                    viewTreeObserverOnGlobalLayoutListenerC0429lj2.f19876j0 = false;
                    return iM6843L;
                }
                try {
                    if (!((motionEvent7.getSource() == motionEvent.getSource() && motionEvent7.getToolType(0) == motionEvent.getToolType(0)) ? false : true)) {
                        motionEvent2 = motionEvent7;
                    } else if (motionEvent7.getButtonState() != 0 || (actionMasked = motionEvent7.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                        motionEvent2 = motionEvent7;
                        if (!c0917yp.f42170a) {
                            tu4 tu4Var = (tu4) ((vk1) c0917yp.f42173d).f37208i;
                            int i = tu4Var.f34694l;
                            Object[] objArr = tu4Var.f34693k;
                            for (int i2 = 0; i2 < i; i2++) {
                                objArr[i2] = null;
                            }
                            tu4Var.f34694l = 0;
                            tu4Var.f34691i = false;
                            ((zf3) c0917yp.f42172c).m12930c();
                        }
                    } else if (motionEvent7.getActionMasked() == 10 || !z6) {
                        motionEvent2 = motionEvent7;
                    } else {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj3.m6844M(motionEvent7, 10, motionEvent7.getEventTime(), true);
                        motionEvent2 = motionEvent7;
                    }
                    if (motionEvent.getToolType(0) == 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z6 || !z || actionMasked2 == 3 || actionMasked2 == 9 || !m6854r(motionEvent)) {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj = this;
                    } else {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj = this;
                        viewTreeObserverOnGlobalLayoutListenerC0429lj.m6844M(motionEvent, 9, motionEvent.getEventTime(), true);
                    }
                    if (motionEvent.getButtonState() != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (actionMasked2 == 8 || z2 || motionEvent2 == null || motionEvent2.isFromSource(4098)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    motionEvent3 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                    if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                        motionEvent4 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                        if (motionEvent4 != null) {
                            pointerId = motionEvent4.getPointerId(0);
                        } else {
                            pointerId = -1;
                        }
                        action = motionEvent.getAction();
                        kc5Var = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19849M;
                        if (action == 9 || motionEvent.getHistorySize() != 0) {
                            if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                                motionEvent5 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                                if (motionEvent5 != null) {
                                    x = motionEvent5.getX();
                                } else {
                                    x = Float.NaN;
                                }
                                MotionEvent motionEvent10 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                                float y3 = motionEvent10 != null ? motionEvent10.getY() : Float.NaN;
                                x2 = motionEvent.getX();
                                float y4 = motionEvent.getY();
                                if (x == x2 || y3 != y4) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                motionEvent6 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                                if (motionEvent6 != null) {
                                    eventTime = motionEvent6.getEventTime();
                                } else {
                                    eventTime = -1;
                                }
                                if (eventTime != motionEvent.getEventTime()) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z4 || z5) {
                                    if (pointerId >= 0) {
                                        kc5Var.f17599c.delete(pointerId);
                                        kc5Var.f17598b.delete(pointerId);
                                    }
                                    zf3Var = (zf3) c0917yp.f42172c;
                                    if (zf3Var.f43287d) {
                                        zf3Var.f43287d = true;
                                    } else {
                                        zf3Var.f43290g.f24065a.m6253g();
                                    }
                                }
                            }
                        } else if (pointerId >= 0) {
                            kc5Var.f17599c.delete(pointerId);
                            kc5Var.f17598b.delete(pointerId);
                        }
                    }
                    viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0 = MotionEvent.obtainNoHistory(motionEvent);
                    if (z3) {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj.m6844M(motionEvent, 10, motionEvent.getEventTime(), true);
                    }
                    iM6843L = m6843L(motionEvent);
                    try {
                        Trace.endSection();
                        if ((iM6843L & 4) == 0 || !z3) {
                            viewTreeObserverOnGlobalLayoutListenerC0429lj2 = this;
                        } else {
                            zf3 zf3Var2 = (zf3) c0917yp.f42172c;
                            if (zf3Var2.f43287d) {
                                zf3Var2.f43287d = true;
                            } else {
                                zf3Var2.f43290g.f24065a.m6253g();
                            }
                            viewTreeObserverOnGlobalLayoutListenerC0429lj2 = this;
                            viewTreeObserverOnGlobalLayoutListenerC0429lj2.m6844M(motionEvent, 9, motionEvent.getEventTime(), true);
                        }
                        viewTreeObserverOnGlobalLayoutListenerC0429lj2.f19876j0 = false;
                        return iM6843L;
                    } catch (Throwable th) {
                        th = th;
                        viewTreeObserverOnGlobalLayoutListenerC0429lj3 = this;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        viewTreeObserverOnGlobalLayoutListenerC0429lj3.f19876j0 = false;
        throw th;
    }

    /* JADX INFO: renamed from: o */
    public final void m6853o(te4 te4Var) {
        this.f19866b0.m619x(te4Var, false);
        kf5 kf5VarM10203A = te4Var.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            m6853o((te4) objArr[i2]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        xq7 xq7Var;
        Object obj;
        super.onAttachedToWindow();
        if (!getRoot().m10213K()) {
            getRoot().m10230d(this);
        }
        setAttached(true);
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(e72.m2822p());
        }
        this.f19907z.onViewAttachedToWindow(this);
        if (!this.f19848L0) {
            getComposeViewContext().m9289e();
        }
        int i = 0;
        this.f19848L0 = false;
        m6853o(getRoot());
        m6829n(getRoot());
        getSnapshotObserver().f3348a.m4496e();
        ViewTreeObserverOnGlobalLayoutListenerC0429lj outOfFrameExecutor = getOutOfFrameExecutor();
        if (outOfFrameExecutor == null) {
            fr2.m3619r("Expected the view to be attached to window.");
            return;
        }
        outOfFrameExecutor.m6840I(new C0947zi(this, (byte) 1));
        getComposeViewContext().m9288d();
        ri1 composeViewContext = getComposeViewContext();
        composeViewContext.m9291g();
        pk9 pk9Var = composeViewContext.f30521f;
        tn4 tn4Var = this.f19881m;
        if (pk9Var == null || tn4Var == null) {
            xq7Var = null;
        } else {
            ok9 ok9VarMo1183e = pk9Var.mo1183e();
            lk9 lk9Var = new lk9();
            ir1 ir1Var = ir1.f15048b;
            ok9VarMo1183e.getClass();
            ir1Var.getClass();
            s58 s58Var = new s58(ok9VarMo1183e, lk9Var, ir1Var);
            p91 p91VarM3566a = fk7.m3566a(vn4.class);
            String strM8337c = p91VarM3566a.m8337c();
            if (strM8337c == null) {
                fr2.m3618q("Local and anonymous classes can not be ViewModels");
                return;
            }
            vn4 vn4Var = (vn4) s58Var.m9604M(p91VarM3566a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strM8337c));
            Object parent = getParent();
            parent.getClass();
            int id = ((View) parent).getId();
            ce5 ce5Var = vn4Var.f37331b;
            Object objM7396b = ce5Var.m7396b(id);
            if (objM7396b == null) {
                objM7396b = new pe5(1);
                ce5Var.m1685i(id, objM7396b);
            }
            pe5 pe5Var = (pe5) objM7396b;
            Object[] objArr = pe5Var.f27193a;
            int i2 = pe5Var.f27194b;
            while (true) {
                if (i >= i2) {
                    obj = null;
                    break;
                }
                obj = objArr[i];
                if (!((un4) obj).f35919c) {
                    break;
                } else {
                    i++;
                }
            }
            un4 un4Var = (un4) obj;
            if (un4Var == null) {
                un4Var = new un4();
                pe5Var.m8393a(un4Var);
            }
            un4Var.f35919c = true;
            this.f19883n = un4Var;
            xq7Var = un4Var.f35918b;
        }
        if (xq7Var == null) {
            xq7Var = ko3.f18365u;
        }
        this.f19887p = xq7Var;
        y73 y73Var = this.f19880l0;
        if (y73Var != null) {
            y73Var.mo37c(getComposeViewContext());
            this.f19880l0 = null;
        }
        qn4 qn4VarMo1185g = getComposeViewContext().m9288d().mo1185g();
        qn4VarMo1185g.m8800a(this);
        qn4VarMo1185g.m8800a(this.f19835F);
        getInputModeManager().f13540a.setValue(new fz3(isInTouchMode() ? 1 : 2));
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            C0874xj.f40392a.m12200b(this);
        }
        C0538oh autofillManager = getAutofillManager();
        if (autofillManager != null) {
            ((mz2) getFocusOwner()).f23033g.m8393a(autofillManager);
            getSemanticsOwner().f17237d.m8393a(autofillManager);
        }
        ((mz2) getFocusOwner()).f23033g.m8393a(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        z58 z58Var = (z58) this.f19886o0.get();
        C0322in c0322in = (C0322in) (z58Var != null ? z58Var.f42952b : null);
        if (c0322in == null) {
            return getLegacyTextInputServiceAndroid().f18659d;
        }
        z58 z58Var2 = (z58) c0322in.f14876l.get();
        ez3 ez3Var = (ez3) (z58Var2 != null ? z58Var2.f42952b : null);
        return ez3Var != null && (ez3Var.f8616e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m6846O(configuration);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x013b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0144  */
    /* JADX WARN: Code duplicated, block: B:107:0x0148  */
    /* JADX WARN: Code duplicated, block: B:108:0x014d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x014f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0154  */
    /* JADX WARN: Code duplicated, block: B:112:0x0157  */
    /* JADX WARN: Code duplicated, block: B:115:0x015f  */
    /* JADX WARN: Code duplicated, block: B:118:0x018d  */
    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        int i2;
        z58 z58Var = (z58) this.f19886o0.get();
        C0322in c0322in = (C0322in) (z58Var != null ? z58Var.f42952b : null);
        if (c0322in != null) {
            z58 z58Var2 = (z58) c0322in.f14876l.get();
            ez3 ez3Var = (ez3) (z58Var2 != null ? z58Var2.f42952b : null);
            if (ez3Var == null) {
                return null;
            }
            synchronized (ez3Var.f8614c) {
                if (ez3Var.f8616e) {
                    return null;
                }
                InputConnection inputConnectionMo2234a = ez3Var.f8612a.mo2234a(editorInfo);
                mi3 mi3Var = new mi3(ez3Var, (byte) 13);
                InputConnection ro5Var = Build.VERSION.SDK_INT >= 34 ? new ro5(inputConnectionMo2234a, mi3Var) : new qo5(inputConnectionMo2234a, mi3Var);
                ez3Var.f8615d.m6248b(new hl9(ro5Var));
                return ro5Var;
            }
        }
        kw8 legacyTextInputServiceAndroid = getLegacyTextInputServiceAndroid();
        if (!legacyTextInputServiceAndroid.f18659d) {
            return null;
        }
        zr3 zr3Var = legacyTextInputServiceAndroid.f18663h;
        bw8 bw8Var = legacyTextInputServiceAndroid.f18662g;
        int i3 = zr3Var.f43810e;
        boolean z = zr3Var.f43806a;
        int i4 = 4;
        int i5 = 3;
        if (i3 == 1) {
            i = !z ? 0 : 6;
        } else if (i3 == 0) {
            i = 1;
        } else if (i3 == 2) {
            i = 2;
        } else if (i3 == 6) {
            i = 5;
        } else if (i3 == 5) {
            i = 7;
        } else if (i3 == 3) {
            i = 3;
        } else if (i3 == 4) {
            i = 4;
        } else {
            if (i3 != 7) {
                fr2.m3619r("invalid ImeAction");
                return null;
            }
        }
        editorInfo.imeOptions = i;
        int i6 = zr3Var.f43809d;
        if (i6 != 1) {
            if (i6 == 2) {
                editorInfo.inputType = 1;
                i |= Integer.MIN_VALUE;
                editorInfo.imeOptions = i;
            } else if (i6 == 3) {
                editorInfo.inputType = 2;
                i4 = 2;
            } else {
                if (i6 == 4) {
                    editorInfo.inputType = 3;
                } else {
                    i5 = 17;
                    if (i6 == 5) {
                        editorInfo.inputType = 17;
                    } else if (i6 == 6) {
                        i4 = 33;
                        editorInfo.inputType = 33;
                    } else if (i6 == 7) {
                        i4 = 129;
                        editorInfo.inputType = 129;
                    } else if (i6 == 8) {
                        editorInfo.inputType = 18;
                        i4 = 18;
                    } else if (i6 == 9) {
                        i4 = 8194;
                        editorInfo.inputType = 8194;
                    } else if (i6 == 10) {
                        i4 = 145;
                        editorInfo.inputType = 145;
                    } else if (i6 == 11) {
                        i4 = 113;
                        editorInfo.inputType = 113;
                    } else if (i6 == 12) {
                        i4 = 97;
                        editorInfo.inputType = 97;
                    } else if (i6 == 13) {
                        i4 = 49;
                        editorInfo.inputType = 49;
                    } else if (i6 == 14) {
                        i4 = 65;
                        editorInfo.inputType = 65;
                    } else if (i6 == 15) {
                        i4 = 81;
                        editorInfo.inputType = 81;
                    } else if (i6 == 16) {
                        i4 = 177;
                        editorInfo.inputType = 177;
                    } else if (i6 == 17) {
                        i4 = 193;
                        editorInfo.inputType = 193;
                    } else if (i6 == 18) {
                        editorInfo.inputType = 4;
                    } else {
                        i4 = 20;
                        if (i6 == 19) {
                            editorInfo.inputType = 20;
                        } else if (i6 == 20) {
                            i4 = 36;
                            editorInfo.inputType = 36;
                        } else if (i6 == 21) {
                            i4 = 4098;
                            editorInfo.inputType = 4098;
                        } else if (i6 == 22) {
                            i4 = 12290;
                            editorInfo.inputType = 12290;
                        } else if (i6 == 23) {
                            i4 = 8210;
                            editorInfo.inputType = 8210;
                        } else if (i6 == 24) {
                            i4 = 4114;
                            editorInfo.inputType = 4114;
                        } else {
                            if (i6 != 25) {
                                fr2.m3619r("Invalid Keyboard Type");
                                return null;
                            }
                            i4 = 12306;
                            editorInfo.inputType = 12306;
                        }
                    }
                }
                i4 = i5;
            }
            if (!z && (i4 & 15) == 1) {
                i4 |= 131072;
                editorInfo.inputType = i4;
                if (i3 == 1) {
                    editorInfo.imeOptions = i | 1073741824;
                }
            }
            if ((i4 & 15) == 1) {
                i2 = zr3Var.f43807b;
                if (i2 == 1) {
                    i4 |= 4096;
                    editorInfo.inputType = i4;
                } else if (i2 == 2) {
                    i4 |= 8192;
                    editorInfo.inputType = i4;
                } else if (i2 == 3) {
                    i4 |= 16384;
                    editorInfo.inputType = i4;
                }
                if (zr3Var.f43808c) {
                    editorInfo.inputType = i4 | 32768;
                }
            }
            long j = bw8Var.f3362b;
            int i7 = dx8.f6869c;
            editorInfo.initialSelStart = (int) (j >> 32);
            editorInfo.initialSelEnd = (int) (j & 4294967295L);
            jo7.m5791N(editorInfo, bw8Var.f3361a.f32825j);
            editorInfo.imeOptions |= 33554432;
            if (vm2.m11069d()) {
                vm2.m11068a().m11076i(editorInfo);
            }
            qj7 qj7Var = new qj7(legacyTextInputServiceAndroid.f18662g, new vk1(legacyTextInputServiceAndroid), legacyTextInputServiceAndroid.f18663h.f43808c);
            legacyTextInputServiceAndroid.f18664i.add(new WeakReference(qj7Var));
            return qj7Var;
        }
        editorInfo.inputType = 1;
        i4 = 1;
        if (!z) {
            i4 |= 131072;
            editorInfo.inputType = i4;
            if (i3 == 1) {
                editorInfo.imeOptions = i | 1073741824;
            }
        }
        if ((i4 & 15) == 1) {
            i2 = zr3Var.f43807b;
            if (i2 == 1) {
                i4 |= 4096;
                editorInfo.inputType = i4;
            } else if (i2 == 2) {
                i4 |= 8192;
                editorInfo.inputType = i4;
            } else if (i2 == 3) {
                i4 |= 16384;
                editorInfo.inputType = i4;
            }
            if (zr3Var.f43808c) {
                editorInfo.inputType = i4 | 32768;
            }
        }
        long j2 = bw8Var.f3362b;
        int i8 = dx8.f6869c;
        editorInfo.initialSelStart = (int) (j2 >> 32);
        editorInfo.initialSelEnd = (int) (j2 & 4294967295L);
        jo7.m5791N(editorInfo, bw8Var.f3361a.f32825j);
        editorInfo.imeOptions |= 33554432;
        if (vm2.m11069d()) {
            vm2.m11068a().m11076i(editorInfo);
        }
        qj7 qj7Var2 = new qj7(legacyTextInputServiceAndroid.f18662g, new vk1(legacyTextInputServiceAndroid), legacyTextInputServiceAndroid.f18663h.f43808c);
        legacyTextInputServiceAndroid.f18664i.add(new WeakReference(qj7Var2));
        return qj7Var2;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        ViewOnAttachStateChangeListenerC0283hk viewOnAttachStateChangeListenerC0283hk = this.f19835F;
        viewOnAttachStateChangeListenerC0283hk.getClass();
        AbstractC0209fk.m3562e(viewOnAttachStateChangeListenerC0283hk, jArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
        this.f19907z.onViewDetachedFromWindow(this);
        View view = this.f19895t;
        if (m6830p() && view != null) {
            removeView(view);
        }
        int i = Build.VERSION.SDK_INT;
        if (i > 28) {
            pe5 pe5Var = f19821U0;
            synchronized (pe5Var) {
                pe5Var.m8403k(this);
            }
        }
        getComposeViewContext().m9286b();
        he8 he8Var = getSnapshotObserver().f3348a;
        C0161e9 c0161e9 = he8Var.f12638h;
        if (c0161e9 != null) {
            c0161e9.m2865m();
        }
        he8Var.m4492a();
        qn4 qn4VarMo1185g = getComposeViewContext().m9288d().mo1185g();
        qn4VarMo1185g.m8805f(this.f19835F);
        qn4VarMo1185g.m8805f(this);
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        un4 un4Var = this.f19883n;
        if (un4Var != null) {
            un4Var.f35919c = false;
        }
        this.f19883n = null;
        if (i >= 31) {
            C0874xj.f40392a.m12199a(this);
        }
        C0538oh autofillManager = getAutofillManager();
        if (autofillManager != null) {
            getSemanticsOwner().f17237d.m8403k(autofillManager);
            ((mz2) getFocusOwner()).f23033g.m8403k(autofillManager);
        }
        vj7 rectManager = getRectManager();
        rectManager.f37187g = rectManager.f37184d.m4730b(0L, 0L, null, 0, 0);
        getRectManager().m11037a();
        vj7 rectManager2 = getRectManager();
        RunnableC0001a0 runnableC0001a0 = rectManager2.f37189i;
        if (runnableC0001a0 != null) {
            rectManager2.f37182b.removeCallbacks(runnableC0001a0);
            rectManager2.f37189i = null;
        }
        ((mz2) getFocusOwner()).f23033g.m8403k(this);
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        mz2 mz2Var = (mz2) getFocusOwner();
        C0823w5.m11349L(mz2Var.f23029c, true);
        if (mz2Var.m7376g() != null) {
            zz2 zz2VarM7376g = mz2Var.m7376g();
            mz2Var.m7379j(null);
            if (zz2VarM7376g != null) {
                zz2VarM7376g.m13180o1(uz2.f36305i, uz2.f36307k);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f19874i0 = 0L;
        m6847P();
        int i = Build.VERSION.SDK_INT;
        if (32 > i || i >= 34) {
            return;
        }
        m6846O(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("AndroidOwner:onLayout");
        try {
            this.f19874i0 = 0L;
            this.f19866b0.m609n(this.f19842I0);
            this.f19864W = null;
            m6847P();
            if (this.f19863V != null) {
                Trace.beginSection("AndroidOwner:viewLayout");
                try {
                    getAndroidViewsHandler$ui().layout(0, 0, i3 - i, i4 - i2);
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        au2 au2Var = this.f19866b0;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!getRoot().m10213K()) {
                getRoot().m10230d(this);
            }
            if (!isAttachedToWindow()) {
                m6853o(getRoot());
            }
            long jM6827d = m6827d(i);
            long jM6827d2 = m6827d(i2);
            long jM2770A = e65.m2770A((int) (jM6827d >>> 32), (int) (jM6827d & 4294967295L), (int) (jM6827d2 >>> 32), (int) (jM6827d2 & 4294967295L));
            nl1 nl1Var = this.f19864W;
            if (nl1Var == null) {
                this.f19864W = new nl1(jM2770A);
                this.f19865a0 = false;
            } else if (!nl1.m7597b(nl1Var.f24018a, jM2770A)) {
                this.f19865a0 = true;
            }
            au2Var.m621z(jM2770A);
            au2Var.m611p();
            setMeasuredDimension(getRoot().f33829O.f40198p.f19043i, getRoot().f33829O.f40198p.f19044j);
            if (this.f19863V != null) {
                Trace.beginSection("AndroidOwner:androidViewMeasure");
                try {
                    getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f33829O.f40198p.f19043i, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().f33829O.f40198p.f19044j, 1073741824));
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (viewStructure == null || this.f19850M0) {
            return;
        }
        m6835D(viewStructure);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        C0470mn c0470mn;
        int toolType = motionEvent.getToolType(i);
        return (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || !(toolType == 2 || toolType == 4) || (c0470mn = ((C0282hj) getPointerIconService()).f12866a) == null) ? super.onResolvePointerIcon(motionEvent, i) : PointerIcon.getSystemIcon(getContext(), c0470mn.f22494b);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        ce4 ce4Var;
        if (this.f19877k) {
            int[] iArr = hz2.f13538a;
            ce4 ce4Var2 = ce4.f4130i;
            if (i != 0) {
                ce4Var = i != 1 ? null : ce4.f4131j;
            } else {
                ce4Var = ce4Var2;
            }
            if (ce4Var != null) {
                ce4Var2 = ce4Var;
            }
            setLayoutDirection(ce4Var2);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        wx7 wx7Var;
        if (Build.VERSION.SDK_INT < 31 || (wx7Var = this.f19852N0) == null) {
            return;
        }
        wx7Var.m11714a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        m6847P();
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        getInputModeManager().f13540a.setValue(new fz3(z ? 1 : 2));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        ViewOnAttachStateChangeListenerC0283hk viewOnAttachStateChangeListenerC0283hk = this.f19835F;
        viewOnAttachStateChangeListenerC0283hk.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (z14.m12812k(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            AbstractC0209fk.m3559b(viewOnAttachStateChangeListenerC0283hk, longSparseArray);
        } else {
            viewOnAttachStateChangeListenerC0283hk.f12925i.post(new RunnableC0172ek(viewOnAttachStateChangeListenerC0283hk, longSparseArray, (byte) 0));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zM2822p;
        this.f19846K0 = true;
        super.onWindowFocusChanged(z);
        if (!z || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (zM2822p = e72.m2822p())) {
            return;
        }
        setShowLayoutBounds(zM2822p);
        m6829n(getRoot());
    }

    /* JADX INFO: renamed from: r */
    public final boolean m6854r(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (!isFocused()) {
            az2 az2VarM4799d = hz2.m4799d(i);
            byte b = az2VarM4799d != null ? az2VarM4799d.f1869a : (byte) 7;
            Boolean boolM7375f = ((mz2) getFocusOwner()).m7375f(b, rect != null ? new uj7(rect.left, rect.top, rect.right, rect.bottom) : null, new C0096cj(b, (byte) 0));
            Boolean bool = Boolean.TRUE;
            if (!z14.m12812k(boolM7375f, bool)) {
                if (!z14.m12812k(((mz2) getFocusOwner()).m7375f(b, null, new C0096cj(b, (byte) 1)), bool)) {
                    if (hasFocus() && (b == 1 || b == 2)) {
                        return ((mz2) getFocusOwner()).m7378i(b);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m6855s(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f19900v0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.f19833E.f32411p = j;
    }

    public final void setComposeViewContext(ri1 ri1Var) {
        if (getCoroutineContext() != ri1Var.m9287c().mo1757j() && !((ne5) getRoot().m10245n()).isEmpty()) {
            sy3.m9964a("Changing ComposeViewContext cannot change the coroutine context without disposing of the composition first.");
        }
        nd8 nd8VarM4155c = gm7.m4155c();
        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
        try {
            ri1 ri1Var2 = get_composeViewContext();
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            if (ri1Var != ri1Var2) {
                if (isAttachedToWindow()) {
                    ri1Var2.m9286b();
                    ri1Var.m9289e();
                }
                set_composeViewContext(ri1Var);
                setCoroutineContext(ri1Var.m9287c().mo1757j());
            }
        } catch (Throwable th) {
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            throw th;
        }
    }

    public final void setComposeViewContextIncrementedDuringInit$ui(boolean z) {
        this.f19848L0 = z;
    }

    public final void setConfiguration(Configuration configuration) {
        this.f19853O.setValue(configuration);
    }

    public final void setContentCaptureManager$ui(ViewOnAttachStateChangeListenerC0283hk viewOnAttachStateChangeListenerC0283hk) {
        this.f19835F = viewOnAttachStateChangeListenerC0283hk;
    }

    public void setCoroutineContext(qo1 qo1Var) {
        this.f19899v = qo1Var;
    }

    public final void setFrameEndScheduler$ui(tn4 tn4Var) {
        this.f19881m = tn4Var;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j) {
        this.f19874i0 = j;
    }

    public final void setOnReadyForComposition(y73 y73Var) {
        getDerivedIsAttached();
        if (isAttachedToWindow() || this.f19848L0) {
            y73Var.mo37c(getComposeViewContext());
        } else {
            this.f19880l0 = y73Var;
        }
    }

    public final void setPlayNavigationSoundEffect$ui(m83 m83Var) {
        this.f19838G0 = m83Var;
    }

    /* JADX INFO: renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui */
    public final void m13211setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(ox3 ox3Var) {
        this.f19879l = ox3Var;
    }

    public void setShowLayoutBounds(boolean z) {
        this.f19862U = z;
    }

    public void setUncaughtExceptionHandler(ys7 ys7Var) {
        this.f19866b0.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final void m6856t(float[] fArr) {
        m6836E();
        l15.m6486g(fArr, this.f19871g0);
        AbstractC0021ak.m323A(fArr, Float.intBitsToFloat((int) (this.f19878k0 >> 32)), Float.intBitsToFloat((int) (this.f19878k0 & 4294967295L)), this.f19869e0);
    }

    /* JADX INFO: renamed from: u */
    public final long m6857u(long j) {
        m6836E();
        long jM6481b = l15.m6481b(j, this.f19871g0);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f19878k0 >> 32)) + Float.intBitsToFloat((int) (jM6481b >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.f19878k0 & 4294967295L)) + Float.intBitsToFloat((int) (jM6481b & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: v */
    public final void m6858v(boolean z) {
        au2 au2Var = this.f19866b0;
        if (((oa1) au2Var.f1682e).m7893J() || ((kf5) ((d65) au2Var.f1683f).f5580j).f17778k != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            try {
                if (au2Var.m609n(z ? this.f19842I0 : this.f19844J0)) {
                    requestLayout();
                }
                au2Var.m604d(false);
                getRectManager().m11037a();
                if (this.f19847L) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.f19847L = false;
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m6859w(te4 te4Var, long j) {
        au2 au2Var = this.f19866b0;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            au2Var.m610o(te4Var, j);
            if (!((oa1) au2Var.f1682e).m7893J()) {
                au2Var.m604d(false);
                getRectManager().m11037a();
                this.f19844J0.mo240b();
                if (this.f19847L) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.f19847L = false;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m6860x(int i) {
        if (i != 7 && i != 8) {
            Integer numM4798c = hz2.m4798c(i);
            if (numM4798c == null) {
                throw ov6.m8177e("Invalid focus direction");
            }
            int iIntValue = numM4798c.intValue();
            zz2 zz2VarM7376g = ((mz2) getFocusOwner()).m7376g();
            if (zz2VarM7376g == null) {
                fr2.m3619r("findNextViewInEmbeddedView called when owner does not have anything focused.");
                return false;
            }
            Integer numM4798c2 = hz2.m4798c(i);
            if (numM4798c2 == null) {
                throw ov6.m8177e("Invalid focus direction");
            }
            int iIntValue2 = numM4798c2.intValue();
            ak9 ak9Var = C0823w5.m11355R(zz2VarM7376g).f33854w;
            View interopView = ak9Var != null ? ak9Var.getInteropView() : null;
            View viewFindFocus = findFocus();
            FocusFinder focusFinder = FocusFinder.getInstance();
            View rootView = getRootView();
            rootView.getClass();
            View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindFocus, iIntValue2);
            if (viewFindNextFocus == null || interopView == null || !AbstractC0021ak.m343l(interopView, viewFindNextFocus)) {
                viewFindNextFocus = null;
            }
            if (viewFindNextFocus != null) {
                return hz2.m4797b(viewFindNextFocus, Integer.valueOf(iIntValue), null);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public final void m6861y() {
        pe5 pe5Var;
        Object[] objArr;
        if (this.f19860S) {
            he8 he8Var = getSnapshotObserver().f3348a;
            xs5 xs5Var = new xs5((byte) 11);
            synchronized (he8Var.f12637g) {
                kf5 kf5Var = he8Var.f12636f;
                int i = kf5Var.f17778k;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    objArr = kf5Var.f17776i;
                    if (i2 >= i) {
                        break;
                    }
                    ge8 ge8Var = (ge8) objArr[i2];
                    ge8Var.m4058d(xs5Var);
                    if (!ge8Var.f10978f.m12119j()) {
                        i3++;
                    } else if (i3 > 0) {
                        Object[] objArr2 = kf5Var.f17776i;
                        objArr2[i2 - i3] = objArr2[i2];
                    }
                    i2++;
                }
                int i4 = i - i3;
                Arrays.fill(objArr, i4, i, (Object) null);
                kf5Var.f17778k = i4;
            }
            this.f19860S = false;
        }
        C0326ir c0326ir = this.f19863V;
        if (c0326ir != null) {
            m6826c(c0326ir);
        }
        C0538oh autofillManager = getAutofillManager();
        if (autofillManager != null) {
            de5 de5Var = autofillManager.f25380p;
            if (de5Var.f5948d == 0 && autofillManager.f25381q) {
                autofillManager.f25373i.m2257m().commit();
                autofillManager.f25381q = false;
            }
            if (de5Var.f5948d != 0) {
                autofillManager.f25381q = true;
            }
        }
        while (this.f19906y0.m8402j() && this.f19906y0.m8399g(0) != null) {
            int i5 = this.f19906y0.f27194b;
            int i6 = 0;
            while (true) {
                pe5Var = this.f19906y0;
                if (i6 < i5) {
                    w73 w73Var = (w73) pe5Var.m8399g(i6);
                    this.f19906y0.m8407o(i6, null);
                    if (w73Var != null) {
                        w73Var.mo240b();
                    }
                    i6++;
                }
            }
            pe5Var.m8405m(0, i5);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m6862z(te4 te4Var) {
        ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj = this.f19833E;
        viewOnAttachStateChangeListenerC0689sj.f32391F = true;
        if (viewOnAttachStateChangeListenerC0689sj.m9862q()) {
            viewOnAttachStateChangeListenerC0689sj.m9863r(te4Var);
        }
        ViewOnAttachStateChangeListenerC0283hk viewOnAttachStateChangeListenerC0283hk = this.f19835F;
        viewOnAttachStateChangeListenerC0283hk.f12930n = true;
        if (viewOnAttachStateChangeListenerC0283hk.m4582d()) {
            viewOnAttachStateChangeListenerC0283hk.f12931o.mo3253d(dc9.f5870a);
        }
    }

    public C0501nh getAutofill() {
        return this.f19857Q;
    }

    public C0538oh getAutofillManager() {
        return this.f19859R;
    }

    public ViewOnDragListenerC0912yk getDragAndDropManager() {
        return this.f19901w;
    }

    /* JADX INFO: renamed from: getLayoutNodes */
    public ce5 m13216getLayoutNodes() {
        return this.f19827B;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    @m42
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    public static /* synthetic */ void getPlayNavigationSoundEffect$ui$annotations() {
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations */
    public static /* synthetic */ void m13209getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    @m42
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public static /* synthetic */ void getWindowInfo$annotations() {
    }

    public zs7 getRootForTest() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public final void setUncaughtExceptionHandler$ui(ys7 ys7Var) {
    }
}
