package p000;

import android.content.Context;
import android.os.IBinder;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import com.skiy.lane.R;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: b0 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0041b0 extends ViewGroup {

    /* JADX INFO: renamed from: i */
    public WeakReference f1885i;

    /* JADX INFO: renamed from: j */
    public IBinder f1886j;

    /* JADX INFO: renamed from: k */
    public hq9 f1887k;

    /* JADX INFO: renamed from: l */
    public cj1 f1888l;

    /* JADX INFO: renamed from: m */
    public ri1 f1889m;

    /* JADX INFO: renamed from: n */
    public qw4 f1890n;

    /* JADX INFO: renamed from: o */
    public boolean f1891o;

    /* JADX INFO: renamed from: p */
    public boolean f1892p;

    /* JADX INFO: renamed from: q */
    public boolean f1893q;

    public AbstractC0041b0(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        ViewOnAttachStateChangeListenerC0691sl viewOnAttachStateChangeListenerC0691sl = new ViewOnAttachStateChangeListenerC0691sl(this, (byte) 3);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0691sl);
        px7 px7Var = new px7((byte) 20);
        qr4.m8917t(this).f18601a.add(px7Var);
        this.f1890n = new qw4(this, viewOnAttachStateChangeListenerC0691sl, px7Var, (byte) 25);
    }

    private final void setParentContext(cj1 cj1Var) {
        if (this.f1888l != cj1Var) {
            this.f1888l = cj1Var;
            if (cj1Var != null) {
                this.f1885i = null;
            }
            hq9 hq9Var = this.f1887k;
            if (hq9Var != null) {
                hq9Var.m4695a();
                this.f1887k = null;
                if (isAttachedToWindow()) {
                    m728f();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f1886j != iBinder) {
            this.f1886j = iBinder;
            this.f1885i = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo214a(int i, k93 k93Var);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        m725c();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m725c();
        return super.addViewInLayout(view, i, layoutParams);
    }

    /* JADX INFO: renamed from: b */
    public final void m724b() {
        if (isAttachedToWindow()) {
            setPreviousAttachedWindowToken(getWindowToken());
            if (this.f1889m == null) {
                ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = null;
                if (getChildCount() != 0) {
                    View childAt = getChildAt(0);
                    if (childAt instanceof ViewTreeObserverOnGlobalLayoutListenerC0429lj) {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj = (ViewTreeObserverOnGlobalLayoutListenerC0429lj) childAt;
                    }
                }
                if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
                    viewTreeObserverOnGlobalLayoutListenerC0429lj.setComposeViewContext(m733l(b04.m784v(this), viewTreeObserverOnGlobalLayoutListenerC0429lj.getComposeViewContext()));
                }
            }
            if (getShouldCreateCompositionOnAttachedToWindow()) {
                m728f();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m725c() {
        if (this.f1892p) {
            return;
        }
        px7.m8575l(ml1.m7224l("Cannot add views to ", getClass().getSimpleName(), "; only Compose content is supported"));
    }

    /* JADX INFO: renamed from: d */
    public final void m726d() {
        ri1 ri1Var;
        if (this.f1888l != null || isAttachedToWindow() || ((ri1Var = this.f1889m) != null && ri1Var.f30516a.isAttachedToWindow())) {
            m728f();
        } else {
            fr2.m3619r("createComposition requires a previous call to createComposition(ComposeViewContext), a parent reference, or the View to be attached to a window. Attach the View or call setParentCompositionReference.");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m727e() {
        View childAt = getChildAt(0);
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = childAt instanceof ViewTreeObserverOnGlobalLayoutListenerC0429lj ? (ViewTreeObserverOnGlobalLayoutListenerC0429lj) childAt : null;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null && viewTreeObserverOnGlobalLayoutListenerC0429lj.f19848L0) {
            viewTreeObserverOnGlobalLayoutListenerC0429lj.getComposeViewContext().m9286b();
            viewTreeObserverOnGlobalLayoutListenerC0429lj.f19848L0 = false;
        }
        hq9 hq9Var = this.f1887k;
        if (hq9Var != null) {
            hq9Var.m4695a();
        }
        this.f1887k = null;
        requestLayout();
    }

    /* JADX INFO: renamed from: f */
    public final void m728f() {
        if (this.f1887k == null) {
            try {
                this.f1892p = true;
                Trace.beginSection("Compose:initializeView");
                try {
                    ri1 ri1VarM731j = this.f1889m;
                    if (ri1VarM731j == null) {
                        ri1VarM731j = m731j();
                    }
                    this.f1887k = kq9.m6376a(this, ri1VarM731j, new bh1(1003123809, true, new C0928z(this, (byte) 0)));
                    Trace.endSection();
                    this.f1892p = false;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                this.f1892p = false;
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo729g(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: getAutoClearFocusBehavior-4UtRPd4 */
    public final int m13207getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(R.id.auto_clear_focus_behavior_tag);
        oe0 oe0Var = tag instanceof oe0 ? (oe0) tag : null;
        if (oe0Var != null) {
            return oe0Var.f25247a;
        }
        return 1;
    }

    public final ri1 getComposeViewContext$ui() {
        return this.f1889m;
    }

    public final boolean getHasComposition() {
        return this.f1887k != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f1891o;
    }

    /* JADX INFO: renamed from: h */
    public void mo730h(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f1893q || super.isTransitionGroup();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    /* JADX INFO: renamed from: j */
    public final ri1 m731j() {
        ri1 composeViewContext;
        pk9 pk9Var;
        pk9 pk9Var2 = null;
        if (getChildCount() != 0) {
            View childAt = getChildAt(0);
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = childAt instanceof ViewTreeObserverOnGlobalLayoutListenerC0429lj ? (ViewTreeObserverOnGlobalLayoutListenerC0429lj) childAt : null;
            if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
                composeViewContext = viewTreeObserverOnGlobalLayoutListenerC0429lj.getComposeViewContext();
            } else {
                composeViewContext = null;
            }
        } else {
            composeViewContext = null;
        }
        View viewM784v = b04.m784v(this);
        ri1 ri1VarM788z = b04.m788z(viewM784v);
        if (ri1VarM788z != null) {
            return m733l(viewM784v, ri1VarM788z);
        }
        cj1 cj1VarM732k = m732k();
        mn4 mn4VarM10395u = tt4.m10395u(viewM784v);
        if (mn4VarM10395u == null) {
            mn4VarM10395u = composeViewContext != null ? composeViewContext.m9288d() : null;
            if (mn4VarM10395u == null) {
                fr2.m3619r("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
                return null;
            }
        }
        mn4 mn4Var = mn4VarM10395u;
        nw7 nw7VarM2563w = du4.m2563w(viewM784v);
        if (nw7VarM2563w == null) {
            if (composeViewContext != null) {
                composeViewContext.m9291g();
                nw7VarM2563w = composeViewContext.f30520e;
                nw7VarM2563w.getClass();
            } else {
                nw7VarM2563w = null;
            }
            if (nw7VarM2563w == null) {
                fr2.m3619r("Composed into the View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return null;
            }
        }
        nw7 nw7Var = nw7VarM2563w;
        pk9 pk9VarM8955k = qu4.m8955k(viewM784v);
        if (pk9VarM8955k == null) {
            if (composeViewContext != null) {
                composeViewContext.m9291g();
                pk9Var2 = composeViewContext.f30521f;
            }
            pk9Var = pk9Var2;
        } else {
            pk9Var = pk9VarM8955k;
        }
        ri1 ri1Var = new ri1(b04.m788z(b04.m784v(viewM784v)), viewM784v, cj1VarM732k, mn4Var, nw7Var, pk9Var);
        viewM784v.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(ri1Var));
        return ri1Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [cj1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [cj1] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [cj1] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [oj7] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX INFO: renamed from: k */
    public final cj1 m732k() {
        cj1 cj1Var;
        ?? M1829a = this.f1888l;
        if (M1829a == 0) {
            M1829a = co9.m1829a(this);
            if (M1829a == 0) {
                Object parent = getParent();
                M1829a = M1829a;
                while (M1829a == 0 && (parent instanceof View)) {
                    View view = (View) parent;
                    cj1 cj1VarM1829a = co9.m1829a(view);
                    parent = jt4.m5864l(view);
                    M1829a = cj1VarM1829a;
                }
            }
            lj7 lj7Var = lj7.f19950j;
            if (M1829a != 0) {
                ?? r3 = (!(M1829a instanceof oj7) || ((lj7) ((oj7) M1829a).f25590u.getValue()).compareTo(lj7Var) > 0) ? M1829a : 0;
                if (r3 != 0) {
                    this.f1885i = new WeakReference(r3);
                }
            } else {
                M1829a = 0;
            }
            if (M1829a == 0) {
                WeakReference weakReference = this.f1885i;
                if (weakReference == null || (cj1Var = (cj1) weakReference.get()) == null) {
                    M1829a = 0;
                } else {
                    boolean z = cj1Var instanceof oj7;
                    M1829a = cj1Var;
                    if (z) {
                        int iCompareTo = ((lj7) ((oj7) cj1Var).f25590u.getValue()).compareTo(lj7Var);
                        M1829a = cj1Var;
                        if (iCompareTo <= 0) {
                            M1829a = 0;
                        }
                    }
                }
                if (M1829a == 0) {
                    M1829a = co9.m1830b(this);
                    ?? r2 = ((lj7) M1829a.f25590u.getValue()).compareTo(lj7Var) > 0 ? M1829a : 0;
                    if (r2 != 0) {
                        this.f1885i = new WeakReference(r2);
                    }
                }
            }
        }
        return M1829a;
    }

    /* JADX INFO: renamed from: l */
    public final ri1 m733l(View view, ri1 ri1Var) {
        cj1 cj1VarM732k = m732k();
        mn4 mn4VarM10395u = tt4.m10395u(view);
        pk9 pk9VarM8955k = qu4.m8955k(view);
        nw7 nw7VarM2563w = du4.m2563w(view);
        if (cj1VarM732k == ri1Var.m9287c() && mn4VarM10395u == ri1Var.m9288d()) {
            ri1Var.m9291g();
            if (pk9VarM8955k == ri1Var.f30521f) {
                ri1Var.m9291g();
                nw7 nw7Var = ri1Var.f30520e;
                nw7Var.getClass();
                if (nw7VarM2563w == nw7Var) {
                    return ri1Var;
                }
            }
        }
        if (cj1VarM732k.mo1757j() != ri1Var.m9287c().mo1757j()) {
            m727e();
        }
        if (mn4VarM10395u == null) {
            mn4VarM10395u = ri1Var.m9288d();
        }
        mn4 mn4Var = mn4VarM10395u;
        if (nw7VarM2563w == null) {
            ri1Var.m9291g();
            nw7VarM2563w = ri1Var.f30520e;
            nw7VarM2563w.getClass();
        }
        ri1 ri1Var2 = new ri1(ri1Var, view, cj1VarM732k, mn4Var, nw7VarM2563w, pk9VarM8955k);
        view.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(ri1Var2));
        return ri1Var2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        xe5 xe5Var = co9.f4709a;
        Object objM5864l = jt4.m5864l(this);
        View view = this;
        while (objM5864l instanceof View) {
            View view2 = (View) objM5864l;
            if (view2.getId() == 16908290) {
                break;
            }
            view = view2;
            objM5864l = view2.getParent();
        }
        if (view.getParent() == null) {
            getHandler().postAtFrontOfQueue(new RunnableC0001a0(this, (byte) 0));
        } else {
            m724b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        mo729g(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        m728f();
        mo730h(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    /* JADX INFO: renamed from: setAutoClearFocusBehavior-17tfJxM */
    public final void m13208setAutoClearFocusBehavior17tfJxM(int i) {
        setTag(R.id.auto_clear_focus_behavior_tag, new oe0(i));
    }

    public final void setComposeViewContext$ui(ri1 ri1Var) {
        if (this.f1889m != ri1Var) {
            if (ri1Var == null) {
                m727e();
            } else if (getChildCount() != 0) {
                View childAt = getChildAt(0);
                ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = childAt instanceof ViewTreeObserverOnGlobalLayoutListenerC0429lj ? (ViewTreeObserverOnGlobalLayoutListenerC0429lj) childAt : null;
                if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
                    if (viewTreeObserverOnGlobalLayoutListenerC0429lj.getCoroutineContext() != ri1Var.m9287c().mo1757j()) {
                        m727e();
                    }
                    viewTreeObserverOnGlobalLayoutListenerC0429lj.setComposeViewContext(ri1Var);
                }
            }
            this.f1889m = ri1Var;
        }
    }

    public final void setParentCompositionContext(cj1 cj1Var) {
        setParentContext(cj1Var);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.f1891o = z;
        View childAt = getChildAt(0);
        if (childAt != null) {
            ((ViewTreeObserverOnGlobalLayoutListenerC0429lj) childAt).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.f1893q = true;
    }

    public final void setViewCompositionStrategy(yj9 yj9Var) {
        qw4 qw4Var = this.f1890n;
        if (qw4Var != null) {
            qw4Var.mo240b();
        }
        ((qr4) yj9Var).getClass();
        ViewOnAttachStateChangeListenerC0691sl viewOnAttachStateChangeListenerC0691sl = new ViewOnAttachStateChangeListenerC0691sl(this, (byte) 3);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0691sl);
        px7 px7Var = new px7((byte) 20);
        qr4.m8917t(this).f18601a.add(px7Var);
        this.f1890n = new qw4(this, viewOnAttachStateChangeListenerC0691sl, px7Var, (byte) 25);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        m725c();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        m725c();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        m725c();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m725c();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m725c();
        super.addView(view, i, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
