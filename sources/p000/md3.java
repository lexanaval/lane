package p000;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class md3 implements fd3 {

    /* JADX INFO: renamed from: I */
    public static final ld3 f22031I = new ld3();

    /* JADX INFO: renamed from: A */
    public float f22032A;

    /* JADX INFO: renamed from: B */
    public float f22033B;

    /* JADX INFO: renamed from: C */
    public float f22034C;

    /* JADX INFO: renamed from: D */
    public int f22035D;

    /* JADX INFO: renamed from: E */
    public int f22036E;

    /* JADX INFO: renamed from: F */
    public int f22037F;

    /* JADX INFO: renamed from: G */
    public int f22038G;

    /* JADX INFO: renamed from: H */
    public gy0 f22039H;

    /* JADX INFO: renamed from: b */
    public final id2 f22040b;

    /* JADX INFO: renamed from: c */
    public final b71 f22041c;

    /* JADX INFO: renamed from: d */
    public final ek9 f22042d;

    /* JADX INFO: renamed from: e */
    public final Resources f22043e;

    /* JADX INFO: renamed from: f */
    public final Rect f22044f;

    /* JADX INFO: renamed from: g */
    public Paint f22045g;

    /* JADX INFO: renamed from: h */
    public int f22046h;

    /* JADX INFO: renamed from: i */
    public int f22047i;

    /* JADX INFO: renamed from: j */
    public long f22048j;

    /* JADX INFO: renamed from: k */
    public boolean f22049k;

    /* JADX INFO: renamed from: l */
    public boolean f22050l;

    /* JADX INFO: renamed from: m */
    public boolean f22051m;

    /* JADX INFO: renamed from: n */
    public byte f22052n;

    /* JADX INFO: renamed from: o */
    public fc1 f22053o;

    /* JADX INFO: renamed from: p */
    public byte f22054p;

    /* JADX INFO: renamed from: q */
    public float f22055q;

    /* JADX INFO: renamed from: r */
    public boolean f22056r;

    /* JADX INFO: renamed from: s */
    public long f22057s;

    /* JADX INFO: renamed from: t */
    public float f22058t;

    /* JADX INFO: renamed from: u */
    public float f22059u;

    /* JADX INFO: renamed from: v */
    public float f22060v;

    /* JADX INFO: renamed from: w */
    public float f22061w;

    /* JADX INFO: renamed from: x */
    public float f22062x;

    /* JADX INFO: renamed from: y */
    public long f22063y;

    /* JADX INFO: renamed from: z */
    public long f22064z;

    public md3(id2 id2Var) {
        b71 b71Var = new b71();
        a71 a71Var = new a71();
        this.f22040b = id2Var;
        this.f22041c = b71Var;
        ek9 ek9Var = new ek9(id2Var, b71Var, a71Var);
        this.f22042d = ek9Var;
        this.f22043e = id2Var.getResources();
        this.f22044f = new Rect();
        id2Var.addView(ek9Var);
        ek9Var.setClipBounds(null);
        this.f22048j = 0L;
        View.generateViewId();
        this.f22052n = (byte) 3;
        this.f22054p = (byte) 0;
        this.f22055q = 1.0f;
        this.f22057s = 9205357640488583168L;
        this.f22058t = 1.0f;
        this.f22059u = 1.0f;
        long j = bc1.f2448b;
        this.f22063y = j;
        this.f22064z = j;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: A */
    public final void mo3411A(float f) {
        this.f22058t = f;
        this.f22042d.setScaleX(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: B */
    public final float mo3412B() {
        return this.f22042d.getCameraDistance() / this.f22043e.getDisplayMetrics().densityDpi;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.fd3
    /* JADX INFO: renamed from: C */
    public final void mo3413C(e42 e42Var, ce4 ce4Var, dd3 dd3Var, C0808vr c0808vr) {
        ek9 ek9Var = this.f22042d;
        ViewParent parent = ek9Var.getParent();
        id2 id2Var = this.f22040b;
        if (parent == null) {
            id2Var.addView(ek9Var);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.f22035D)) << 32) | (((long) Float.floatToRawIntBits(this.f22036E)) & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
        ek9Var.f7903o = e42Var;
        ek9Var.f7904p = ce4Var;
        ek9Var.f7905q = c0808vr;
        ek9Var.f7906r = dd3Var;
        ek9Var.f7907s = fIntBitsToFloat;
        ek9Var.f7908t = fIntBitsToFloat2;
        if (ek9Var.isAttachedToWindow()) {
            ek9Var.setVisibility(4);
            ek9Var.setVisibility(0);
            try {
                C0725ti c0725ti = this.f22041c.f2199a;
                ld3 ld3Var = f22031I;
                Canvas canvas = c0725ti.f33971a;
                c0725ti.f33971a = ld3Var;
                id2Var.m5018a(c0725ti, ek9Var, ek9Var.getDrawingTime());
                c0725ti.f33971a = canvas;
            } catch (ClassCastException unused) {
            }
        }
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: D */
    public final float mo3414D() {
        return this.f22060v;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: E */
    public final void mo3415E(gy0 gy0Var) {
        this.f22039H = gy0Var;
        if (Build.VERSION.SDK_INT >= 31) {
            this.f22042d.setRenderEffect(gy0Var != null ? gy0Var.m4322a() : null);
        }
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: F */
    public final void mo3416F(boolean z) {
        boolean z2 = false;
        this.f22051m = z && !this.f22050l;
        this.f22049k = true;
        if (z && this.f22050l) {
            z2 = true;
        }
        this.f22042d.setClipToOutline(z2);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: G */
    public final float mo3417G() {
        return this.f22032A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.fd3
    /* JADX INFO: renamed from: H */
    public final void mo3418H(int i) {
        this.f22054p = i;
        m7159S();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: I */
    public final void mo3419I(float f) {
        this.f22060v = f;
        this.f22042d.setTranslationX(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: J */
    public final void mo3420J(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f22064z = j;
            this.f22042d.setOutlineSpotShadowColor(jo7.m5793P(j));
        }
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: K */
    public final Matrix mo3421K() {
        return this.f22042d.getMatrix();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: L */
    public final void mo3422L(float f) {
        this.f22042d.setCameraDistance(f * this.f22043e.getDisplayMetrics().densityDpi);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: M */
    public final float mo3423M() {
        return this.f22062x;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: N */
    public final float mo3424N() {
        return this.f22059u;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: O */
    public final void mo3425O(float f) {
        this.f22032A = f;
        this.f22042d.setRotationX(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: P */
    public final int mo3426P() {
        return this.f22052n;
    }

    /* JADX INFO: renamed from: Q */
    public final void m7157Q(int i) {
        Paint paint = this.f22045g;
        ek9 ek9Var = this.f22042d;
        boolean z = true;
        if (i == 1) {
            ek9Var.setLayerType(2, paint);
        } else if (i == 2) {
            ek9Var.setLayerType(0, paint);
            z = false;
        } else {
            ek9Var.setLayerType(0, paint);
        }
        ek9Var.setCanUseCompositingLayer$ui_graphics(z);
    }

    /* JADX INFO: renamed from: R */
    public final void m7158R() {
        boolean z = this.f22051m;
        ek9 ek9Var = this.f22042d;
        if (z || ek9Var.getClipToOutline()) {
            this.f22049k = true;
        }
        int i = this.f22046h;
        int i2 = i - this.f22035D;
        int i3 = this.f22047i;
        int i4 = i3 - this.f22036E;
        long j = this.f22048j;
        ek9Var.layout(i2, i4, i + ((int) (j >> 32)) + this.f22037F, i3 + ((int) (j & 4294967295L)) + this.f22038G);
    }

    /* JADX INFO: renamed from: S */
    public final void m7159S() {
        byte b = this.f22054p;
        if (b != 1 && this.f22052n == 3 && this.f22053o == null) {
            m7157Q(b);
        } else {
            m7157Q(1);
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m7160T() {
        boolean z = this.f22056r;
        ek9 ek9Var = this.f22042d;
        if (z || nq5.m7691c(this.f22057s, 9205357640488583168L)) {
            ek9Var.setPivotX((((int) (this.f22048j >> 32)) / 2.0f) + this.f22035D);
            ek9Var.setPivotY((((int) (this.f22048j & 4294967295L)) / 2.0f) + this.f22036E);
        } else {
            ek9Var.setPivotX(Float.intBitsToFloat((int) (this.f22057s >> 32)) + this.f22035D);
            ek9Var.setPivotY(Float.intBitsToFloat((int) (this.f22057s & 4294967295L)) + this.f22036E);
        }
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: a */
    public final float mo3427a() {
        return this.f22055q;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: b */
    public final void mo3428b(float f) {
        this.f22033B = f;
        this.f22042d.setRotationY(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: c */
    public final float mo3429c() {
        return this.f22058t;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: d */
    public final void mo3430d(float f) {
        this.f22062x = f;
        this.f22042d.setElevation(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: e */
    public final gy0 mo3431e() {
        return this.f22039H;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: f */
    public final void mo3432f(float f) {
        this.f22034C = f;
        this.f22042d.setRotation(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: g */
    public final void mo3433g(float f) {
        this.f22061w = f;
        this.f22042d.setTranslationY(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: h */
    public final void mo3434h(Outline outline, long j) {
        ek9 ek9Var = this.f22042d;
        ek9Var.f7901m = outline;
        ek9Var.invalidateOutline();
        if ((this.f22051m || ek9Var.getClipToOutline()) && outline != null) {
            ek9Var.setClipToOutline(true);
            if (this.f22051m) {
                this.f22051m = false;
                this.f22049k = true;
            }
        }
        this.f22050l = outline != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.fd3
    /* JADX INFO: renamed from: i */
    public final void mo3435i(int i) {
        this.f22052n = i;
        Paint paint = this.f22045g;
        if (paint == null) {
            paint = new Paint();
            this.f22045g = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(C0823w5.m11361X(i)));
        m7159S();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: j */
    public final void mo3436j() {
        this.f22040b.removeViewInLayout(this.f22042d);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: k */
    public final void mo3437k(x61 x61Var) {
        Rect rect;
        boolean z = this.f22049k;
        ek9 ek9Var = this.f22042d;
        if (z) {
            if ((this.f22051m || ek9Var.getClipToOutline()) && !this.f22050l) {
                rect = this.f22044f;
                rect.left = 0;
                rect.top = 0;
                rect.right = ek9Var.getWidth();
                rect.bottom = ek9Var.getHeight();
            } else {
                rect = null;
            }
            ek9Var.setClipBounds(rect);
        }
        if (AbstractC0762ui.m10714b(x61Var).isHardwareAccelerated()) {
            this.f22040b.m5018a(x61Var, ek9Var, ek9Var.getDrawingTime());
        }
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: l */
    public final int mo3438l() {
        return this.f22054p;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: m */
    public final fc1 mo3439m() {
        return this.f22053o;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: n */
    public final void mo3440n(float f) {
        this.f22059u = f;
        this.f22042d.setScaleY(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: o */
    public final void mo3441o(int i, int i2, long j) {
        if (!x04.m11749a(this.f22048j, j)) {
            this.f22046h = i;
            this.f22047i = i2;
            this.f22048j = j;
            m7158R();
            return;
        }
        int i3 = this.f22046h;
        ek9 ek9Var = this.f22042d;
        if (i3 != i) {
            ek9Var.offsetLeftAndRight(i - i3);
        }
        int i4 = this.f22047i;
        if (i4 != i2) {
            ek9Var.offsetTopAndBottom(i2 - i4);
        }
        this.f22046h = i;
        this.f22047i = i2;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: p */
    public final float mo3442p() {
        return this.f22033B;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: r */
    public final float mo3444r() {
        return this.f22034C;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: s */
    public final void mo3445s(long j) {
        this.f22057s = j;
        this.f22056r = (j & 9223372034707292159L) == 9205357640488583168L;
        m7160T();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: t */
    public final long mo3446t() {
        return this.f22063y;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: u */
    public final void mo3447u(float f) {
        this.f22055q = f;
        this.f22042d.setAlpha(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: v */
    public final void mo3448v(fc1 fc1Var) {
        this.f22053o = fc1Var;
        Paint paint = this.f22045g;
        if (paint == null) {
            paint = new Paint();
            this.f22045g = paint;
        }
        paint.setColorFilter(fc1Var != null ? fc1Var.f9182a : null);
        m7159S();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: w */
    public final void mo3449w(int i, int i2, int i3, int i4) {
        if (!(i >= 0 && i2 >= 0 && i3 >= 0 && i4 >= 0)) {
            StringBuilder sbM10178u = tc5.m10178u("Outsets cannot be negative! Left: ", i, ", Top: ", i2, ", Right: ");
            sbM10178u.append(i3);
            sbM10178u.append(", Bottom: ");
            sbM10178u.append(i4);
            ry3.m9449a(sbM10178u.toString());
        }
        int i5 = this.f22035D;
        if (i == i5 && i2 == this.f22036E && i3 == this.f22037F && i4 == this.f22038G) {
            return;
        }
        boolean z = (i == i5 && i2 == this.f22036E) ? false : true;
        this.f22035D = i;
        this.f22036E = i2;
        this.f22037F = i3;
        this.f22038G = i4;
        m7158R();
        if (z) {
            m7160T();
        }
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: x */
    public final float mo3450x() {
        return this.f22061w;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: y */
    public final long mo3451y() {
        return this.f22064z;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: z */
    public final void mo3452z(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f22063y = j;
            this.f22042d.setOutlineAmbientShadowColor(jo7.m5793P(j));
        }
    }
}
