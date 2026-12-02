package p000;

import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.skiy.lane.R;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nu6 extends AbstractC0041b0 {

    /* JADX INFO: renamed from: L */
    public static final mu6 f24388L = new mu6((byte) 0);

    /* JADX INFO: renamed from: A */
    public ce4 f24389A;

    /* JADX INFO: renamed from: B */
    public final ky5 f24390B;

    /* JADX INFO: renamed from: C */
    public final ky5 f24391C;

    /* JADX INFO: renamed from: D */
    public t04 f24392D;

    /* JADX INFO: renamed from: E */
    public final q42 f24393E;

    /* JADX INFO: renamed from: F */
    public final Rect f24394F;

    /* JADX INFO: renamed from: G */
    public final he8 f24395G;

    /* JADX INFO: renamed from: H */
    public C0256gu f24396H;

    /* JADX INFO: renamed from: I */
    public final ky5 f24397I;

    /* JADX INFO: renamed from: J */
    public boolean f24398J;

    /* JADX INFO: renamed from: K */
    public final int[] f24399K;

    /* JADX INFO: renamed from: r */
    public w73 f24400r;

    /* JADX INFO: renamed from: s */
    public ru6 f24401s;

    /* JADX INFO: renamed from: t */
    public String f24402t;

    /* JADX INFO: renamed from: u */
    public final View f24403u;

    /* JADX INFO: renamed from: v */
    public final boolean f24404v;

    /* JADX INFO: renamed from: w */
    public final C0431ll f24405w;

    /* JADX INFO: renamed from: x */
    public final WindowManager f24406x;

    /* JADX INFO: renamed from: y */
    public final WindowManager.LayoutParams f24407y;

    /* JADX INFO: renamed from: z */
    public qu6 f24408z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu6(w73 w73Var, ru6 ru6Var, String str, View view, e42 e42Var, qu6 qu6Var, UUID uuid, boolean z) {
        super(view.getContext());
        int i = Build.VERSION.SDK_INT;
        C0431ll pu6Var = i >= 30 ? new pu6((byte) 28) : i >= 29 ? new ou6((byte) 28) : new C0431ll((byte) 28);
        this.f24400r = w73Var;
        this.f24401s = ru6Var;
        this.f24402t = str;
        this.f24403u = view;
        this.f24404v = z;
        this.f24405w = pu6Var;
        Object systemService = view.getContext().getSystemService("window");
        systemService.getClass();
        this.f24406x = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        ru6 ru6Var2 = this.f24401s;
        boolean zM11591c = AbstractC0841wn.m11591c(view);
        boolean z2 = ru6Var2.f31156b;
        int i2 = ru6Var2.f31155a;
        if (z2) {
            if (zM11591c) {
                i2 |= 8192;
            } else if (!zM11591c) {
                i2 &= -8193;
            }
        }
        layoutParams.flags = i2;
        layoutParams.type = this.f24401s.f31160f;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f24407y = layoutParams;
        this.f24408z = qu6Var;
        this.f24389A = ce4.f4130i;
        this.f24390B = i15.m4847q(null);
        this.f24391C = i15.m4847q(null);
        this.f24393E = ae8.m271b(new zj5(this, (byte) 18));
        this.f24394F = new Rect();
        this.f24395G = new he8(new C0581pn(this, (byte) 2));
        setId(android.R.id.content);
        setTag(R.id.view_tree_lifecycle_owner, tt4.m10395u(view));
        setTag(R.id.view_tree_view_model_store_owner, qu4.m8955k(view));
        setTag(R.id.view_tree_saved_state_registry_owner, du4.m2563w(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(e42Var.mo859r0(8.0f));
        setOutlineProvider(new q82((byte) 2));
        this.f24397I = i15.m4847q(hz0.f13518k);
        this.f24399K = new int[2];
    }

    private final m83 getContent() {
        return (m83) this.f24397I.getValue();
    }

    private final t04 getDisplayBounds() {
        int i = this.f24401s.f31155a & 512;
        View view = this.f24403u;
        Rect rect = this.f24394F;
        C0431ll c0431ll = this.f24405w;
        if (i == 0) {
            c0431ll.getClass();
            view.getWindowVisibleDisplayFrame(rect);
        } else {
            c0431ll.mo6877t(view, rect);
        }
        return new t04(rect.left, rect.top, rect.right, rect.bottom);
    }

    private final be4 getParentLayoutCoordinates() {
        return (be4) this.f24391C.getValue();
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m7710m(nu6 nu6Var) {
        be4 parentLayoutCoordinates = nu6Var.getParentLayoutCoordinates();
        if (parentLayoutCoordinates == null || !parentLayoutCoordinates.mo639g()) {
            parentLayoutCoordinates = null;
        }
        return (parentLayoutCoordinates == null || nu6Var.m13218getPopupContentSizebOM6tXw() == null) ? false : true;
    }

    private final void setContent(m83 m83Var) {
        this.f24397I.setValue(m83Var);
    }

    private final void setParentLayoutCoordinates(be4 be4Var) {
        this.f24391C.setValue(be4Var);
    }

    @Override // p000.AbstractC0041b0
    /* JADX INFO: renamed from: a */
    public final void mo214a(int i, k93 k93Var) {
        k93Var.m6067d0(-857613600);
        int i2 = (k93Var.m6074h(this) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            getContent().mo5o(k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new pt3(this, i, (byte) 16);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f24401s.f31157c) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                w73 w73Var = this.f24400r;
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // p000.AbstractC0041b0
    /* JADX INFO: renamed from: g */
    public final void mo729g(boolean z, int i, int i2, int i3, int i4) {
        super.mo729g(z, i, i2, i3, i4);
        this.f24401s.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.f24407y;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.f24405w.getClass();
        this.f24406x.updateViewLayout(this, layoutParams);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.f24393E.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui() {
        return this.f24407y;
    }

    public final ce4 getParentLayoutDirection() {
        return this.f24389A;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw */
    public final x04 m13218getPopupContentSizebOM6tXw() {
        return (x04) this.f24390B.getValue();
    }

    public final qu6 getPositionProvider() {
        return this.f24408z;
    }

    @Override // p000.AbstractC0041b0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f24398J;
    }

    public final String getTestTag() {
        return this.f24402t;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // p000.AbstractC0041b0
    /* JADX INFO: renamed from: h */
    public final void mo730h(int i, int i2) {
        this.f24401s.getClass();
        t04 displayBounds = getDisplayBounds();
        super.mo730h(View.MeasureSpec.makeMeasureSpec(displayBounds.m9992d(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayBounds.m9990b(), Integer.MIN_VALUE));
    }

    /* JADX INFO: renamed from: n */
    public final void m7711n(cj1 cj1Var, m83 m83Var) {
        setParentCompositionContext(cj1Var);
        setContent(m83Var);
        this.f24398J = true;
    }

    /* JADX INFO: renamed from: o */
    public final void m7712o(w73 w73Var, ru6 ru6Var, String str, ce4 ce4Var) {
        int i;
        this.f24400r = w73Var;
        this.f24402t = str;
        if (!z14.m12812k(this.f24401s, ru6Var)) {
            ru6Var.getClass();
            this.f24401s = ru6Var;
            boolean zM11591c = AbstractC0841wn.m11591c(this.f24403u);
            boolean z = ru6Var.f31156b;
            int i2 = ru6Var.f31155a;
            if (z) {
                if (zM11591c) {
                    i2 |= 8192;
                } else if (!zM11591c) {
                    i2 &= -8193;
                }
            }
            WindowManager.LayoutParams layoutParams = this.f24407y;
            layoutParams.flags = i2;
            this.f24405w.getClass();
            this.f24406x.updateViewLayout(this, layoutParams);
        }
        int iOrdinal = ce4Var.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                fr2.m3615n();
                return;
            }
        } else {
            i = 0;
        }
        super.setLayoutDirection(i);
    }

    @Override // p000.AbstractC0041b0, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f24395G.m4496e();
        if (!this.f24401s.f31157c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        C0256gu c0256gu = this.f24396H;
        if (c0256gu == null) {
            C0256gu c0256gu2 = new C0256gu(this.f24400r, (byte) 0);
            this.f24396H = c0256gu2;
            c0256gu = c0256gu2;
        }
        AbstractC0820w2.m11248h(this, c0256gu);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        he8 he8Var = this.f24395G;
        C0161e9 c0161e9 = he8Var.f12638h;
        if (c0161e9 != null) {
            c0161e9.m2865m();
        }
        he8Var.m4492a();
        if (Build.VERSION.SDK_INT >= 33) {
            AbstractC0820w2.m11249i(this, this.f24396H);
        }
        this.f24396H = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f24401s.f31158d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            w73 w73Var = this.f24400r;
            if (w73Var != null) {
                w73Var.mo240b();
            }
            return true;
        }
        if (motionEvent == null || motionEvent.getAction() != 4) {
            return super.onTouchEvent(motionEvent);
        }
        w73 w73Var2 = this.f24400r;
        if (w73Var2 != null) {
            w73Var2.mo240b();
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m7713p() {
        be4 parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.mo639g()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates != null) {
                long jMo642k = parentLayoutCoordinates.mo642k();
                long jMo643r = this.f24404v ? parentLayoutCoordinates.mo643r(0L) : parentLayoutCoordinates.mo638d(0L);
                t04 t04VarM4762T = hz0.m4762T((((long) Math.round(Float.intBitsToFloat((int) (jMo643r >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jMo643r & 4294967295L)))) & 4294967295L), jMo642k);
                if (t04VarM4762T.equals(this.f24392D)) {
                    return;
                }
                this.f24392D = t04VarM4762T;
                m7715r();
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m7714q(be4 be4Var) {
        setParentLayoutCoordinates(be4Var);
        m7713p();
    }

    /* JADX INFO: renamed from: r */
    public final void m7715r() {
        x04 x04VarM13218getPopupContentSizebOM6tXw;
        final t04 t04Var = this.f24392D;
        if (t04Var == null || (x04VarM13218getPopupContentSizebOM6tXw = m13218getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        final long j = x04VarM13218getPopupContentSizebOM6tXw.f39501a;
        t04 displayBounds = getDisplayBounds();
        final long jM9990b = (((long) displayBounds.m9990b()) & 4294967295L) | (((long) displayBounds.m9992d()) << 32);
        final bk7 bk7Var = new bk7();
        bk7Var.f2804i = 0L;
        this.f24395G.m4495d(new w73() { // from class: lu6
            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                nu6 nu6Var = this;
                bk7Var.f2804i = nu6Var.f24408z.mo2344k(t04Var, jM9990b, nu6Var.f24389A, j);
                return dc9.f5870a;
            }
        }, f24388L, this);
        long j2 = bk7Var.f2804i;
        WindowManager.LayoutParams layoutParams = this.f24407y;
        layoutParams.x = (int) (j2 >> 32);
        layoutParams.y = (int) (j2 & 4294967295L);
        boolean z = this.f24401s.f31159e;
        C0431ll c0431ll = this.f24405w;
        if (z) {
            c0431ll.mo6881y(this, (int) (jM9990b >> 32), (int) (jM9990b & 4294967295L));
        }
        c0431ll.getClass();
        this.f24406x.updateViewLayout(this, layoutParams);
    }

    public final void setParentLayoutDirection(ce4 ce4Var) {
        this.f24389A = ce4Var;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA */
    public final void m13219setPopupContentSizefhxjrPA(x04 x04Var) {
        this.f24390B.setValue(x04Var);
    }

    public final void setPositionProvider(qu6 qu6Var) {
        this.f24408z = qu6Var;
    }

    public final void setTestTag(String str) {
        this.f24402t = str;
    }

    public static /* synthetic */ void getParams$ui$annotations() {
    }

    public AbstractC0041b0 getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }
}
