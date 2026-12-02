package p000;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import com.skiy.lane.R;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: er */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0179er extends ViewGroup implements lk5, bi1, aw5, mr5 {

    /* JADX INFO: renamed from: I */
    public static final C0099cm f8216I = new C0099cm(6);

    /* JADX INFO: renamed from: A */
    public final C0031ar f8217A;

    /* JADX INFO: renamed from: B */
    public y73 f8218B;

    /* JADX INFO: renamed from: C */
    public final int[] f8219C;

    /* JADX INFO: renamed from: D */
    public int f8220D;

    /* JADX INFO: renamed from: E */
    public int f8221E;

    /* JADX INFO: renamed from: F */
    public final xs2 f8222F;

    /* JADX INFO: renamed from: G */
    public boolean f8223G;

    /* JADX INFO: renamed from: H */
    public final te4 f8224H;

    /* JADX INFO: renamed from: i */
    public final ck5 f8225i;

    /* JADX INFO: renamed from: j */
    public final View f8226j;

    /* JADX INFO: renamed from: k */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f8227k;

    /* JADX INFO: renamed from: l */
    public w73 f8228l;

    /* JADX INFO: renamed from: m */
    public boolean f8229m;

    /* JADX INFO: renamed from: n */
    public w73 f8230n;

    /* JADX INFO: renamed from: o */
    public w73 f8231o;

    /* JADX INFO: renamed from: p */
    public ob5 f8232p;

    /* JADX INFO: renamed from: q */
    public y73 f8233q;

    /* JADX INFO: renamed from: r */
    public e42 f8234r;

    /* JADX INFO: renamed from: s */
    public y73 f8235s;

    /* JADX INFO: renamed from: t */
    public mn4 f8236t;

    /* JADX INFO: renamed from: u */
    public nw7 f8237u;

    /* JADX INFO: renamed from: v */
    public final int[] f8238v;

    /* JADX INFO: renamed from: w */
    public long f8239w;

    /* JADX INFO: renamed from: x */
    public jn9 f8240x;

    /* JADX INFO: renamed from: y */
    public y73 f8241y;

    /* JADX INFO: renamed from: z */
    public final C0031ar f8242z;

    public AbstractC0179er(Context context, i93 i93Var, int i, ck5 ck5Var, View view, ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj) {
        super(context);
        this.f8225i = ck5Var;
        this.f8226j = view;
        this.f8227k = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        xe5 xe5Var = co9.f4709a;
        setTag(R.id.androidx_compose_ui_view_composition_context, i93Var);
        byte b = 0;
        setSaveFromParentEnabled(false);
        addView(view);
        ak9 ak9Var = (ak9) this;
        C0068br c0068br = new C0068br(ak9Var, b);
        Field field = xj9.f40499a;
        pm9.m8453a(this, c0068br);
        rj9.m9303c(this, this);
        byte b2 = 7;
        this.f8228l = new C0061bk(b2);
        this.f8230n = new C0061bk((byte) 8);
        this.f8231o = new C0061bk((byte) 9);
        lb5 lb5Var = lb5.f19503i;
        this.f8232p = lb5Var;
        this.f8234r = kf2.m6223c();
        this.f8238v = new int[2];
        this.f8239w = 0L;
        this.f8242z = new C0031ar(ak9Var, (byte) 0);
        byte b3 = 1;
        this.f8217A = new C0031ar(ak9Var, (byte) 1);
        this.f8219C = new int[2];
        this.f8220D = Integer.MIN_VALUE;
        this.f8221E = Integer.MIN_VALUE;
        this.f8222F = new xs2((byte) 2);
        te4 te4Var = new te4(3);
        te4Var.f33854w = ak9Var;
        ob5 ob5VarM2744b = e38.m2744b(zl5.m13011K(lb5Var, C0860x5.f39736b, ck5Var), true, new C0099cm(b2));
        tt6 tt6Var = new tt6();
        tt6Var.f34652i = new C0955zq(ak9Var, (byte) 2);
        C0804vn c0804vn = new C0804vn();
        C0804vn c0804vn2 = tt6Var.f34653j;
        if (c0804vn2 != null) {
            c0804vn2.f37321j = null;
        }
        tt6Var.f34653j = c0804vn;
        c0804vn.f37321j = tt6Var;
        setOnRequestDisallowInterceptTouchEvent$ui(c0804vn);
        ob5 ob5VarMo6714D = ds7.m2470L(ld0.m6764q(ob5VarM2744b.mo6714D(tt6Var), new C0643ra(ak9Var, te4Var, ak9Var, b3)), new C0918yq(ak9Var, te4Var, b)).mo6714D(new yz0(new C0955zq(ak9Var, b)));
        te4Var.m10237g0(this.f8232p.mo6714D(ob5VarMo6714D));
        this.f8233q = new C0483n(te4Var, ob5VarMo6714D, b2);
        te4Var.m10229c0(this.f8234r);
        this.f8235s = new m41(te4Var, (byte) 15);
        te4Var.f33835U = new C0918yq(ak9Var, te4Var, b3);
        te4Var.f33836V = new C0955zq(ak9Var, b3);
        te4Var.m10235f0(new C0106cr(ak9Var, te4Var));
        this.f8224H = te4Var;
    }

    private final bw5 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            sy3.m9965b("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return this.f8227k.getSnapshotObserver();
    }

    /* JADX INFO: renamed from: j */
    public static nz3 m3142j(nz3 nz3Var, int i, int i2, int i3, int i4) {
        int i5 = nz3Var.f24592a - i;
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = nz3Var.f24593b - i2;
        if (i6 < 0) {
            i6 = 0;
        }
        int i7 = nz3Var.f24594c - i3;
        if (i7 < 0) {
            i7 = 0;
        }
        int i8 = nz3Var.f24595d - i4;
        return nz3.m7781b(i5, i6, i7, i8 >= 0 ? i8 : 0);
    }

    /* JADX INFO: renamed from: l */
    public static int m3143l(int i, int i2, int i3) {
        if (i3 >= 0 || i == i2) {
            return View.MeasureSpec.makeMeasureSpec(nv4.m7752k(i3, i, i2), 1073741824);
        }
        if (i3 == -2 && i2 != Integer.MAX_VALUE) {
            return View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        }
        if (i3 != -1 || i2 == Integer.MAX_VALUE) {
            return 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
    }

    /* JADX INFO: renamed from: m */
    public static final void m3144m(ak9 ak9Var) {
        if (ak9Var.f8229m && ak9Var.isAttachedToWindow() && ak9Var.f8226j.getParent() == ak9Var) {
            bw5 snapshotObserver = ak9Var.getSnapshotObserver();
            snapshotObserver.f3348a.m4495d(ak9Var.f8228l, f8216I, ak9Var);
        }
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: a */
    public final void mo442a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5) {
        if (this.f8226j.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i3 * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i4 * (-1.0f))) & 4294967295L);
            int i6 = i5 == 0 ? 1 : 2;
            gk5 gk5Var = this.f8225i.f4574a;
            gk5 gk5VarM4129o1 = gk5Var != null ? gk5Var.m4129o1() : null;
            if (gk5VarM4129o1 != null) {
                gk5VarM4129o1.mo589I(jFloatToRawIntBits, i6, jFloatToRawIntBits2);
            }
        }
    }

    @Override // p000.bi1
    /* JADX INFO: renamed from: b */
    public final void mo1173b() {
        this.f8231o.mo240b();
    }

    @Override // p000.bi1
    /* JADX INFO: renamed from: c */
    public final void mo1174c() {
        this.f8230n.mo240b();
        removeAllViewsInLayout();
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: d */
    public final void mo444d(int i, int i2, int i3, int[] iArr) {
        if (this.f8226j.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L);
            int i4 = i3 == 0 ? 1 : 2;
            gk5 gk5Var = this.f8225i.f4574a;
            gk5 gk5VarM4129o1 = gk5Var != null ? gk5Var.m4129o1() : null;
            long jMo4004W = gk5VarM4129o1 != null ? gk5VarM4129o1.mo4004W(i4, jFloatToRawIntBits) : 0L;
            iArr[0] = j15.m5435C(Float.intBitsToFloat((int) (jMo4004W >> 32))) * (-1);
            iArr[1] = j15.m5435C(Float.intBitsToFloat((int) (jMo4004W & 4294967295L))) * (-1);
        }
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: e */
    public final boolean mo445e(View view, View view2, int i, int i2) {
        return ((i & 2) == 0 && (i & 1) == 0) ? false : true;
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: f */
    public final void mo446f(View view, View view2, int i, int i2) {
        xs2 xs2Var = this.f8222F;
        if (i2 == 1) {
            xs2Var.f40831k = i;
        } else {
            xs2Var.f40830j = i;
        }
    }

    @Override // p000.kk5
    /* JADX INFO: renamed from: g */
    public final void mo447g(View view, int i) {
        xs2 xs2Var = this.f8222F;
        if (i == 1) {
            xs2Var.f40831k = 0;
        } else {
            xs2Var.f40830j = 0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.f8219C;
        getLocationInWindow(iArr);
        int i = iArr[0];
        region.op(i, iArr[1], getWidth() + i, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final e42 getDensity() {
        return this.f8234r;
    }

    public final View getInteropView() {
        return this.f8226j;
    }

    public final te4 getLayoutNode() {
        return this.f8224H;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.f8226j.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final mn4 getLifecycleOwner() {
        return this.f8236t;
    }

    public final ob5 getModifier() {
        return this.f8232p;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        xs2 xs2Var = this.f8222F;
        return xs2Var.f40830j | xs2Var.f40831k;
    }

    public final y73 getOnDensityChanged$ui() {
        return this.f8235s;
    }

    public final y73 getOnModifierChanged$ui() {
        return this.f8233q;
    }

    public final y73 getOnRequestDisallowInterceptTouchEvent$ui() {
        return this.f8218B;
    }

    public final w73 getRelease() {
        return this.f8231o;
    }

    public final w73 getReset() {
        return this.f8230n;
    }

    public final nw7 getSavedStateRegistryOwner() {
        return this.f8237u;
    }

    public final w73 getUpdate() {
        return this.f8228l;
    }

    public final View getView() {
        return this.f8226j;
    }

    @Override // p000.lk5
    /* JADX INFO: renamed from: h */
    public final void mo448h(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.f8226j.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i3 * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i4 * (-1.0f))) & 4294967295L);
            int i6 = i5 == 0 ? 1 : 2;
            gk5 gk5Var = this.f8225i.f4574a;
            gk5 gk5VarM4129o1 = gk5Var != null ? gk5Var.m4129o1() : null;
            long jMo589I = gk5VarM4129o1 != null ? gk5VarM4129o1.mo589I(jFloatToRawIntBits, i6, jFloatToRawIntBits2) : 0L;
            iArr[0] = j15.m5435C(Float.intBitsToFloat((int) (jMo589I >> 32))) * (-1);
            iArr[1] = j15.m5435C(Float.intBitsToFloat((int) (jMo589I & 4294967295L))) * (-1);
        }
    }

    @Override // p000.mr5
    /* JADX INFO: renamed from: i */
    public final jn9 mo3145i(View view, jn9 jn9Var) {
        this.f8240x = new jn9(jn9Var);
        return m3146k(jn9Var);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.f8223G) {
            this.f8224H.m10207E();
            return null;
        }
        this.f8226j.postOnAnimation(new RunnableC0001a0(this.f8217A, (byte) 6));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f8226j.isNestedScrollingEnabled();
    }

    /* JADX INFO: renamed from: k */
    public final jn9 m3146k(jn9 jn9Var) {
        gn9 gn9Var = jn9Var.f16496a;
        nz3 nz3VarMo1826i = gn9Var.mo1826i(-1);
        nz3 nz3Var = nz3.f24591e;
        if (!nz3VarMo1826i.equals(nz3Var) || !gn9Var.mo1827j(-9).equals(nz3Var) || gn9Var.mo431h() != null) {
            yy3 yy3Var = (yy3) this.f8224H.f33828N.f13141d;
            if (yy3Var.f42525k0.f23514v) {
                long jM2649d0 = dz0.m2649d0(yy3Var.mo636P(0L));
                int i = (int) (jM2649d0 >> 32);
                if (i < 0) {
                    i = 0;
                }
                int i2 = (int) (jM2649d0 & 4294967295L);
                if (i2 < 0) {
                    i2 = 0;
                }
                long jMo642k = C0863x8.m11930E(yy3Var).mo642k();
                int i3 = (int) (jMo642k >> 32);
                int i4 = (int) (jMo642k & 4294967295L);
                long j = yy3Var.f19045k;
                long jM2649d1 = dz0.m2649d0(yy3Var.mo636P((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                int i5 = i3 - ((int) (jM2649d1 >> 32));
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = i4 - ((int) (jM2649d1 & 4294967295L));
                int i7 = i6 >= 0 ? i6 : 0;
                if (i != 0 || i2 != 0 || i5 != 0 || i7 != 0) {
                    return jn9Var.f16496a.mo1228r(i, i2, i5, i7);
                }
            }
        }
        return jn9Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f8242z.mo240b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.f8223G) {
            this.f8224H.m10207E();
            return;
        }
        this.f8226j.postOnAnimation(new RunnableC0001a0(this.f8217A, (byte) 6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().f3348a.m4493b(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f8226j.layout(0, 0, i3 - i, i4 - i2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View view = this.f8226j;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.f8220D = i;
        this.f8221E = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.f8226j.isNestedScrollingEnabled()) {
            return false;
        }
        e65.m2776G(this.f8225i.m1799c(), null, null, new C0142dr(z, this, cp4.m2029l(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.f8226j.isNestedScrollingEnabled()) {
            return false;
        }
        e65.m2776G(this.f8225i.m1799c(), null, null, new C0121d5(this, cp4.m2029l(f * (-1.0f), f2 * (-1.0f)), null, (byte) 3), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        y73 y73Var = this.f8241y;
        if (y73Var == null) {
            return true;
        }
        y73Var.mo37c(rect != null ? new uj7(rect.left, rect.top, rect.right, rect.bottom) : null);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        y73 y73Var = this.f8218B;
        if (y73Var != null) {
            y73Var.mo37c(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(e42 e42Var) {
        if (e42Var != this.f8234r) {
            this.f8234r = e42Var;
            y73 y73Var = this.f8235s;
            if (y73Var != null) {
                y73Var.mo37c(e42Var);
            }
        }
    }

    public final void setLifecycleOwner(mn4 mn4Var) {
        if (mn4Var != this.f8236t) {
            this.f8236t = mn4Var;
            setTag(R.id.view_tree_lifecycle_owner, mn4Var);
        }
    }

    public final void setModifier(ob5 ob5Var) {
        if (ob5Var != this.f8232p) {
            this.f8232p = ob5Var;
            y73 y73Var = this.f8233q;
            if (y73Var != null) {
                y73Var.mo37c(ob5Var);
            }
        }
    }

    public final void setOnDensityChanged$ui(y73 y73Var) {
        this.f8235s = y73Var;
    }

    public final void setOnModifierChanged$ui(y73 y73Var) {
        this.f8233q = y73Var;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui(y73 y73Var) {
        this.f8218B = y73Var;
    }

    public final void setRelease(w73 w73Var) {
        this.f8231o = w73Var;
    }

    public final void setReset(w73 w73Var) {
        this.f8230n = w73Var;
    }

    public final void setSavedStateRegistryOwner(nw7 nw7Var) {
        if (nw7Var != this.f8237u) {
            this.f8237u = nw7Var;
            setTag(R.id.view_tree_saved_state_registry_owner, nw7Var);
        }
    }

    public final void setUpdate(w73 w73Var) {
        this.f8228l = w73Var;
        this.f8229m = true;
        this.f8242z.mo240b();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // p000.aw5
    /* JADX INFO: renamed from: z */
    public final boolean mo669z() {
        return isAttachedToWindow();
    }
}
