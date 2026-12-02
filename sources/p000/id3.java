package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class id3 implements fd3 {

    /* JADX INFO: renamed from: K */
    public static final AtomicBoolean f14335K = new AtomicBoolean(true);

    /* JADX INFO: renamed from: A */
    public boolean f14336A;

    /* JADX INFO: renamed from: B */
    public int f14337B;

    /* JADX INFO: renamed from: C */
    public int f14338C;

    /* JADX INFO: renamed from: D */
    public int f14339D;

    /* JADX INFO: renamed from: E */
    public int f14340E;

    /* JADX INFO: renamed from: F */
    public boolean f14341F;

    /* JADX INFO: renamed from: G */
    public boolean f14342G;

    /* JADX INFO: renamed from: H */
    public int f14343H;

    /* JADX INFO: renamed from: I */
    public int f14344I;

    /* JADX INFO: renamed from: J */
    public gy0 f14345J;

    /* JADX INFO: renamed from: b */
    public final b71 f14346b;

    /* JADX INFO: renamed from: c */
    public final a71 f14347c;

    /* JADX INFO: renamed from: d */
    public final RenderNode f14348d;

    /* JADX INFO: renamed from: e */
    public long f14349e;

    /* JADX INFO: renamed from: f */
    public Paint f14350f;

    /* JADX INFO: renamed from: g */
    public Matrix f14351g;

    /* JADX INFO: renamed from: h */
    public boolean f14352h;

    /* JADX INFO: renamed from: i */
    public long f14353i;

    /* JADX INFO: renamed from: j */
    public byte f14354j;

    /* JADX INFO: renamed from: k */
    public byte f14355k;

    /* JADX INFO: renamed from: l */
    public fc1 f14356l;

    /* JADX INFO: renamed from: m */
    public float f14357m;

    /* JADX INFO: renamed from: n */
    public boolean f14358n;

    /* JADX INFO: renamed from: o */
    public long f14359o;

    /* JADX INFO: renamed from: p */
    public float f14360p;

    /* JADX INFO: renamed from: q */
    public float f14361q;

    /* JADX INFO: renamed from: r */
    public float f14362r;

    /* JADX INFO: renamed from: s */
    public float f14363s;

    /* JADX INFO: renamed from: t */
    public float f14364t;

    /* JADX INFO: renamed from: u */
    public long f14365u;

    /* JADX INFO: renamed from: v */
    public long f14366v;

    /* JADX INFO: renamed from: w */
    public float f14367w;

    /* JADX INFO: renamed from: x */
    public float f14368x;

    /* JADX INFO: renamed from: y */
    public float f14369y;

    /* JADX INFO: renamed from: z */
    public float f14370z;

    public id3(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, b71 b71Var, a71 a71Var) {
        this.f14346b = b71Var;
        this.f14347c = a71Var;
        RenderNode renderNodeCreate = RenderNode.create("Compose", viewTreeObserverOnGlobalLayoutListenerC0429lj);
        this.f14348d = renderNodeCreate;
        this.f14349e = 0L;
        this.f14353i = 0L;
        if (f14335K.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                km7.m6337c(renderNodeCreate, km7.m6335a(renderNodeCreate));
                km7.m6338d(renderNodeCreate, km7.m6336b(renderNodeCreate));
            }
            jm7.m5756a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        renderNodeCreate.setClipToBounds(false);
        m5020R(0);
        this.f14354j = (byte) 0;
        this.f14355k = (byte) 3;
        this.f14357m = 1.0f;
        this.f14359o = 9205357640488583168L;
        this.f14360p = 1.0f;
        this.f14361q = 1.0f;
        long j = bc1.f2448b;
        this.f14365u = j;
        this.f14366v = j;
        this.f14370z = 8.0f;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: A */
    public final void mo3411A(float f) {
        this.f14360p = f;
        this.f14348d.setScaleX(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: B */
    public final float mo3412B() {
        return this.f14370z;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00cd A[Catch: all -> 0x0158, TRY_LEAVE, TryCatch #2 {all -> 0x0158, blocks: (B:10:0x0087, B:12:0x009f, B:22:0x0133, B:14:0x00b3, B:15:0x00c4, B:19:0x00cd, B:21:0x0113, B:11:0x009c), top: B:41:0x0064, inners: #0 }] */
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
    public final void mo3413C(e42 e42Var, ce4 ce4Var, dd3 dd3Var, C0808vr c0808vr) throws Throwable {
        DisplayListCanvas displayListCanvas;
        DisplayListCanvas displayListCanvas2;
        e42 e42VarM7927z;
        ce4 ce4VarM7886B;
        x61 x61VarM7923v;
        long jM7889E;
        dd3 dd3Var2;
        a71 a71Var = this.f14347c;
        oa1 oa1Var = a71Var.f301j;
        DisplayListCanvas displayListCanvasStart = this.f14348d.start(Math.max(((int) (this.f14349e >> 32)) + this.f14337B + this.f14339D, (int) (this.f14353i >> 32)), Math.max(((int) (this.f14349e & 4294967295L)) + this.f14338C + this.f14340E, (int) (this.f14353i & 4294967295L)));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.f14337B)) << 32) | (((long) Float.floatToRawIntBits(this.f14338C)) & 4294967295L);
        try {
            C0725ti c0725ti = this.f14346b.f2199a;
            Canvas canvas = c0725ti.f33971a;
            c0725ti.f33971a = (Canvas) displayListCanvasStart;
            try {
                if (this.f14337B <= 0.0f) {
                    try {
                        if (this.f14338C <= 0.0f) {
                            long jM11778O = x11.m11778O(this.f14349e);
                            e42 e42VarM7927z2 = oa1Var.m7927z();
                            ce4 ce4VarM7886B2 = oa1Var.m7886B();
                            x61 x61VarM7923v2 = oa1Var.m7923v();
                            long jM7889E2 = oa1Var.m7889E();
                            displayListCanvas2 = displayListCanvasStart;
                            dd3 dd3Var3 = (dd3) oa1Var.f25077k;
                            oa1Var.m7905W(e42Var);
                            oa1Var.m7906X(ce4Var);
                            oa1Var.m7904V(c0725ti);
                            oa1Var.m7907Y(jM11778O);
                            oa1Var.f25077k = dd3Var;
                            c0725ti.mo9341i();
                            try {
                                c0808vr.mo37c(a71Var);
                                c0725ti.mo9349q();
                                oa1Var.m7905W(e42VarM7927z2);
                                oa1Var.m7906X(ce4VarM7886B2);
                                oa1Var.m7904V(x61VarM7923v2);
                                oa1Var.m7907Y(jM7889E2);
                                oa1Var.f25077k = dd3Var3;
                            } catch (Throwable th) {
                                c0725ti.mo9349q();
                                oa1Var.m7905W(e42VarM7927z2);
                                oa1Var.m7906X(ce4VarM7886B2);
                                oa1Var.m7904V(x61VarM7923v2);
                                oa1Var.m7907Y(jM7889E2);
                                oa1Var.f25077k = dd3Var3;
                                throw th;
                            }
                        } else {
                            displayListCanvas2 = displayListCanvasStart;
                            int i = (int) (jFloatToRawIntBits >> 32);
                            int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                            c0725ti.mo9347o(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                            long jM11778O2 = x11.m11778O(this.f14349e);
                            e42VarM7927z = oa1Var.m7927z();
                            ce4VarM7886B = oa1Var.m7886B();
                            x61VarM7923v = oa1Var.m7923v();
                            jM7889E = oa1Var.m7889E();
                            dd3Var2 = (dd3) oa1Var.f25077k;
                            oa1Var.m7905W(e42Var);
                            oa1Var.m7906X(ce4Var);
                            oa1Var.m7904V(c0725ti);
                            oa1Var.m7907Y(jM11778O2);
                            oa1Var.f25077k = dd3Var;
                            c0725ti.mo9341i();
                            try {
                                c0808vr.mo37c(a71Var);
                                c0725ti.mo9349q();
                                oa1Var.m7905W(e42VarM7927z);
                                oa1Var.m7906X(ce4VarM7886B);
                                oa1Var.m7904V(x61VarM7923v);
                                oa1Var.m7907Y(jM7889E);
                                oa1Var.f25077k = dd3Var2;
                                c0725ti.mo9347o(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
                            } catch (Throwable th2) {
                                displayListCanvas = displayListCanvas2;
                                try {
                                    c0725ti.mo9349q();
                                    oa1Var.m7905W(e42VarM7927z);
                                    oa1Var.m7906X(ce4VarM7886B);
                                    oa1Var.m7904V(x61VarM7923v);
                                    oa1Var.m7907Y(jM7889E);
                                    oa1Var.f25077k = dd3Var2;
                                    throw th2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    this.f14348d.end(displayListCanvas);
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        displayListCanvas2 = displayListCanvasStart;
                        displayListCanvas = displayListCanvas2;
                        this.f14348d.end(displayListCanvas);
                        throw th;
                    }
                } else {
                    displayListCanvas2 = displayListCanvasStart;
                    int i3 = (int) (jFloatToRawIntBits >> 32);
                    int i4 = (int) (jFloatToRawIntBits & 4294967295L);
                    c0725ti.mo9347o(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    long jM11778O3 = x11.m11778O(this.f14349e);
                    e42VarM7927z = oa1Var.m7927z();
                    ce4VarM7886B = oa1Var.m7886B();
                    x61VarM7923v = oa1Var.m7923v();
                    jM7889E = oa1Var.m7889E();
                    dd3Var2 = (dd3) oa1Var.f25077k;
                    oa1Var.m7905W(e42Var);
                    oa1Var.m7906X(ce4Var);
                    oa1Var.m7904V(c0725ti);
                    oa1Var.m7907Y(jM11778O3);
                    oa1Var.f25077k = dd3Var;
                    c0725ti.mo9341i();
                    c0808vr.mo37c(a71Var);
                    c0725ti.mo9349q();
                    oa1Var.m7905W(e42VarM7927z);
                    oa1Var.m7906X(ce4VarM7886B);
                    oa1Var.m7904V(x61VarM7923v);
                    oa1Var.m7907Y(jM7889E);
                    oa1Var.f25077k = dd3Var2;
                    c0725ti.mo9347o(-Float.intBitsToFloat(i3), -Float.intBitsToFloat(i4));
                }
                c0725ti.f33971a = canvas;
                this.f14348d.end(displayListCanvas2);
            } catch (Throwable th5) {
                th = th5;
                displayListCanvas = displayListCanvas2;
                this.f14348d.end(displayListCanvas);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            displayListCanvas = displayListCanvasStart;
        }
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: D */
    public final float mo3414D() {
        return this.f14362r;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: E */
    public final void mo3415E(gy0 gy0Var) {
        this.f14345J = gy0Var;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: F */
    public final void mo3416F(boolean z) {
        this.f14336A = z;
        m5019Q();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: G */
    public final float mo3417G() {
        return this.f14367w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.fd3
    /* JADX INFO: renamed from: H */
    public final void mo3418H(int i) {
        this.f14354j = i;
        m5021S();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: I */
    public final void mo3419I(float f) {
        this.f14362r = f;
        this.f14348d.setTranslationX(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: J */
    public final void mo3420J(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f14366v = j;
            km7.m6338d(this.f14348d, jo7.m5793P(j));
        }
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: K */
    public final Matrix mo3421K() {
        Matrix matrix = this.f14351g;
        if (matrix == null) {
            matrix = new Matrix();
            this.f14351g = matrix;
        }
        this.f14348d.getMatrix(matrix);
        return matrix;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: L */
    public final void mo3422L(float f) {
        this.f14370z = f;
        this.f14348d.setCameraDistance(-f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: M */
    public final float mo3423M() {
        return this.f14364t;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: N */
    public final float mo3424N() {
        return this.f14361q;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: O */
    public final void mo3425O(float f) {
        this.f14367w = f;
        this.f14348d.setRotationX(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: P */
    public final int mo3426P() {
        return this.f14355k;
    }

    /* JADX INFO: renamed from: Q */
    public final void m5019Q() {
        boolean z = this.f14336A;
        boolean z2 = false;
        boolean z3 = z && !this.f14352h;
        if (z && this.f14352h) {
            z2 = true;
        }
        if (z3 != this.f14341F) {
            this.f14341F = z3;
            this.f14348d.setClipToBounds(z3);
        }
        if (z2 != this.f14342G) {
            this.f14342G = z2;
            this.f14348d.setClipToOutline(z2);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m5020R(int i) {
        RenderNode renderNode = this.f14348d;
        if (i == 1) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.f14350f);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f14350f);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f14350f);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m5021S() {
        byte b = this.f14354j;
        if (b != 1 && this.f14355k == 3 && this.f14356l == null) {
            m5020R(b);
        } else {
            m5020R(1);
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m5022T() {
        long j = this.f14359o;
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            this.f14358n = true;
            this.f14348d.setPivotX((((int) (this.f14349e >> 32)) / 2.0f) + this.f14337B);
            this.f14348d.setPivotY((((int) (this.f14349e & 4294967295L)) / 2.0f) + this.f14338C);
        } else {
            this.f14358n = false;
            this.f14348d.setPivotX(Float.intBitsToFloat((int) (j >> 32)) + this.f14337B);
            this.f14348d.setPivotY(Float.intBitsToFloat((int) (this.f14359o & 4294967295L)) + this.f14338C);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m5023U() {
        RenderNode renderNode = this.f14348d;
        int i = this.f14343H;
        int i2 = i - this.f14337B;
        int i3 = this.f14344I;
        int i4 = i3 - this.f14338C;
        long j = this.f14349e;
        renderNode.setLeftTopRightBottom(i2, i4, i + ((int) (j >> 32)) + this.f14339D, i3 + ((int) (j & 4294967295L)) + this.f14340E);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: a */
    public final float mo3427a() {
        return this.f14357m;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: b */
    public final void mo3428b(float f) {
        this.f14368x = f;
        this.f14348d.setRotationY(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: c */
    public final float mo3429c() {
        return this.f14360p;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: d */
    public final void mo3430d(float f) {
        this.f14364t = f;
        this.f14348d.setElevation(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: e */
    public final gy0 mo3431e() {
        return this.f14345J;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: f */
    public final void mo3432f(float f) {
        this.f14369y = f;
        this.f14348d.setRotation(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: g */
    public final void mo3433g(float f) {
        this.f14363s = f;
        this.f14348d.setTranslationY(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: h */
    public final void mo3434h(Outline outline, long j) {
        this.f14353i = j;
        this.f14348d.setOutline(outline);
        this.f14352h = outline != null;
        m5019Q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.fd3
    /* JADX INFO: renamed from: i */
    public final void mo3435i(int i) {
        if (this.f14355k == i) {
            return;
        }
        this.f14355k = i;
        Paint paint = this.f14350f;
        if (paint == null) {
            paint = new Paint();
            this.f14350f = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(C0823w5.m11361X(i)));
        m5021S();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: j */
    public final void mo3436j() {
        jm7.m5756a(this.f14348d);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: k */
    public final void mo3437k(x61 x61Var) {
        DisplayListCanvas displayListCanvasM10714b = AbstractC0762ui.m10714b(x61Var);
        displayListCanvasM10714b.getClass();
        displayListCanvasM10714b.drawRenderNode(this.f14348d);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: l */
    public final int mo3438l() {
        return this.f14354j;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: m */
    public final fc1 mo3439m() {
        return this.f14356l;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: n */
    public final void mo3440n(float f) {
        this.f14361q = f;
        this.f14348d.setScaleY(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: o */
    public final void mo3441o(int i, int i2, long j) {
        this.f14343H = i;
        this.f14344I = i2;
        boolean zM11749a = x04.m11749a(this.f14349e, j);
        this.f14349e = j;
        m5023U();
        if (zM11749a) {
            return;
        }
        if (this.f14358n || nq5.m7691c(this.f14359o, 9205357640488583168L)) {
            this.f14348d.setPivotX((((int) (j >> 32)) / 2.0f) + this.f14337B);
            this.f14348d.setPivotY((((int) (j & 4294967295L)) / 2.0f) + this.f14338C);
        }
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: p */
    public final float mo3442p() {
        return this.f14368x;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: q */
    public final boolean mo3443q() {
        return this.f14348d.isValid();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: r */
    public final float mo3444r() {
        return this.f14369y;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: s */
    public final void mo3445s(long j) {
        this.f14359o = j;
        m5022T();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: t */
    public final long mo3446t() {
        return this.f14365u;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: u */
    public final void mo3447u(float f) {
        this.f14357m = f;
        this.f14348d.setAlpha(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: v */
    public final void mo3448v(fc1 fc1Var) {
        this.f14356l = fc1Var;
        if (fc1Var == null) {
            m5021S();
            return;
        }
        m5020R(1);
        RenderNode renderNode = this.f14348d;
        Paint paint = this.f14350f;
        if (paint == null) {
            paint = new Paint();
            this.f14350f = paint;
        }
        paint.setColorFilter(fc1Var.f9182a);
        renderNode.setLayerPaint(paint);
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
        int i5 = this.f14337B;
        if (i == i5 && i2 == this.f14338C && i3 == this.f14339D && i4 == this.f14340E) {
            return;
        }
        boolean z = (i == i5 && i2 == this.f14338C) ? false : true;
        this.f14337B = i;
        this.f14338C = i2;
        this.f14339D = i3;
        this.f14340E = i4;
        m5023U();
        if (z) {
            m5022T();
        }
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: x */
    public final float mo3450x() {
        return this.f14363s;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: y */
    public final long mo3451y() {
        return this.f14366v;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: z */
    public final void mo3452z(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f14365u = j;
            km7.m6337c(this.f14348d, jo7.m5793P(j));
        }
    }
}
