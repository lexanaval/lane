package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kd3 implements fd3 {

    /* JADX INFO: renamed from: A */
    public int f17641A;

    /* JADX INFO: renamed from: B */
    public int f17642B;

    /* JADX INFO: renamed from: C */
    public boolean f17643C;

    /* JADX INFO: renamed from: D */
    public boolean f17644D;

    /* JADX INFO: renamed from: E */
    public int f17645E;

    /* JADX INFO: renamed from: F */
    public int f17646F;

    /* JADX INFO: renamed from: G */
    public gy0 f17647G;

    /* JADX INFO: renamed from: H */
    public byte f17648H;

    /* JADX INFO: renamed from: b */
    public final b71 f17649b;

    /* JADX INFO: renamed from: c */
    public final a71 f17650c;

    /* JADX INFO: renamed from: d */
    public final RenderNode f17651d;

    /* JADX INFO: renamed from: e */
    public long f17652e;

    /* JADX INFO: renamed from: f */
    public Paint f17653f;

    /* JADX INFO: renamed from: g */
    public Matrix f17654g;

    /* JADX INFO: renamed from: h */
    public boolean f17655h;

    /* JADX INFO: renamed from: i */
    public float f17656i;

    /* JADX INFO: renamed from: j */
    public byte f17657j;

    /* JADX INFO: renamed from: k */
    public fc1 f17658k;

    /* JADX INFO: renamed from: l */
    public long f17659l;

    /* JADX INFO: renamed from: m */
    public float f17660m;

    /* JADX INFO: renamed from: n */
    public float f17661n;

    /* JADX INFO: renamed from: o */
    public float f17662o;

    /* JADX INFO: renamed from: p */
    public float f17663p;

    /* JADX INFO: renamed from: q */
    public float f17664q;

    /* JADX INFO: renamed from: r */
    public long f17665r;

    /* JADX INFO: renamed from: s */
    public long f17666s;

    /* JADX INFO: renamed from: t */
    public float f17667t;

    /* JADX INFO: renamed from: u */
    public float f17668u;

    /* JADX INFO: renamed from: v */
    public float f17669v;

    /* JADX INFO: renamed from: w */
    public float f17670w;

    /* JADX INFO: renamed from: x */
    public boolean f17671x;

    /* JADX INFO: renamed from: y */
    public int f17672y;

    /* JADX INFO: renamed from: z */
    public int f17673z;

    public kd3() {
        b71 b71Var = new b71();
        a71 a71Var = new a71();
        this.f17649b = b71Var;
        this.f17650c = a71Var;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.f17651d = renderNode;
        this.f17652e = 0L;
        renderNode.setClipToBounds(false);
        m6190R(renderNode, 0);
        this.f17656i = 1.0f;
        this.f17657j = (byte) 3;
        this.f17659l = 9205357640488583168L;
        this.f17660m = 1.0f;
        this.f17661n = 1.0f;
        long j = bc1.f2448b;
        this.f17665r = j;
        this.f17666s = j;
        this.f17670w = 8.0f;
        this.f17648H = (byte) 0;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: A */
    public final void mo3411A(float f) {
        this.f17660m = f;
        this.f17651d.setScaleX(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: B */
    public final float mo3412B() {
        return this.f17670w;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: C */
    public final void mo3413C(e42 e42Var, ce4 ce4Var, dd3 dd3Var, C0808vr c0808vr) {
        a71 a71Var = this.f17650c;
        RecordingCanvas recordingCanvasBeginRecording = this.f17651d.beginRecording();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.f17672y)) << 32) | (((long) Float.floatToRawIntBits(this.f17673z)) & 4294967295L);
        try {
            b71 b71Var = this.f17649b;
            C0725ti c0725ti = b71Var.f2199a;
            Canvas canvas = c0725ti.f33971a;
            c0725ti.f33971a = recordingCanvasBeginRecording;
            oa1 oa1Var = a71Var.f301j;
            oa1Var.m7905W(e42Var);
            oa1Var.m7906X(ce4Var);
            oa1Var.f25077k = dd3Var;
            oa1Var.m7907Y(this.f17652e);
            oa1Var.m7904V(c0725ti);
            if (this.f17672y > 0.0f || this.f17673z > 0.0f) {
                int i = (int) (jFloatToRawIntBits >> 32);
                int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                c0725ti.mo9347o(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                c0808vr.mo37c(a71Var);
                c0725ti.mo9347o(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
            } else {
                c0808vr.mo37c(a71Var);
            }
            b71Var.f2199a.f33971a = canvas;
        } finally {
            this.f17651d.endRecording();
        }
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: D */
    public final float mo3414D() {
        return this.f17662o;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: E */
    public final void mo3415E(gy0 gy0Var) {
        this.f17647G = gy0Var;
        if (Build.VERSION.SDK_INT >= 31) {
            this.f17651d.setRenderEffect(gy0Var != null ? gy0Var.m4322a() : null);
        }
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: F */
    public final void mo3416F(boolean z) {
        this.f17671x = z;
        m6189Q();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: G */
    public final float mo3417G() {
        return this.f17667t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.fd3
    /* JADX INFO: renamed from: H */
    public final void mo3418H(int i) {
        this.f17648H = i;
        m6191S();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: I */
    public final void mo3419I(float f) {
        this.f17662o = f;
        this.f17651d.setTranslationX(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: J */
    public final void mo3420J(long j) {
        this.f17666s = j;
        this.f17651d.setSpotShadowColor(jo7.m5793P(j));
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: K */
    public final Matrix mo3421K() {
        Matrix matrix = this.f17654g;
        if (matrix == null) {
            matrix = new Matrix();
            this.f17654g = matrix;
        }
        this.f17651d.getMatrix(matrix);
        return matrix;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: L */
    public final void mo3422L(float f) {
        this.f17670w = f;
        this.f17651d.setCameraDistance(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: M */
    public final float mo3423M() {
        return this.f17664q;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: N */
    public final float mo3424N() {
        return this.f17661n;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: O */
    public final void mo3425O(float f) {
        this.f17667t = f;
        this.f17651d.setRotationX(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: P */
    public final int mo3426P() {
        return this.f17657j;
    }

    /* JADX INFO: renamed from: Q */
    public final void m6189Q() {
        boolean z = this.f17671x;
        boolean z2 = false;
        boolean z3 = z && !this.f17655h;
        if (z && this.f17655h) {
            z2 = true;
        }
        if (z3 != this.f17643C) {
            this.f17643C = z3;
            this.f17651d.setClipToBounds(z3);
        }
        if (z2 != this.f17644D) {
            this.f17644D = z2;
            this.f17651d.setClipToOutline(z2);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m6190R(RenderNode renderNode, int i) {
        Paint paint = this.f17653f;
        if (i == 1) {
            renderNode.setUseCompositingLayer(true, paint);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m6191S() {
        byte b = this.f17648H;
        if (b != 1 && this.f17657j == 3 && this.f17658k == null && this.f17647G == null) {
            m6190R(this.f17651d, b);
        } else {
            m6190R(this.f17651d, 1);
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m6192T() {
        long j = this.f17659l;
        long j2 = 9223372034707292159L & j;
        RenderNode renderNode = this.f17651d;
        if (j2 == 9205357640488583168L) {
            renderNode.setPivotX((Float.intBitsToFloat((int) (this.f17652e >> 32)) / 2.0f) + this.f17672y);
            this.f17651d.setPivotY((Float.intBitsToFloat((int) (this.f17652e & 4294967295L)) / 2.0f) + this.f17673z);
        } else {
            renderNode.setPivotX(Float.intBitsToFloat((int) (j >> 32)) + this.f17672y);
            this.f17651d.setPivotY(Float.intBitsToFloat((int) (this.f17659l & 4294967295L)) + this.f17673z);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m6193U() {
        RenderNode renderNode = this.f17651d;
        int i = this.f17645E;
        renderNode.setPosition(i - this.f17672y, this.f17646F - this.f17673z, i + ((int) Float.intBitsToFloat((int) (this.f17652e >> 32))) + this.f17641A, this.f17646F + ((int) Float.intBitsToFloat((int) (this.f17652e & 4294967295L))) + this.f17642B);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: a */
    public final float mo3427a() {
        return this.f17656i;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: b */
    public final void mo3428b(float f) {
        this.f17668u = f;
        this.f17651d.setRotationY(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: c */
    public final float mo3429c() {
        return this.f17660m;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: d */
    public final void mo3430d(float f) {
        this.f17664q = f;
        this.f17651d.setElevation(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: e */
    public final gy0 mo3431e() {
        return this.f17647G;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: f */
    public final void mo3432f(float f) {
        this.f17669v = f;
        this.f17651d.setRotationZ(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: g */
    public final void mo3433g(float f) {
        this.f17663p = f;
        this.f17651d.setTranslationY(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: h */
    public final void mo3434h(Outline outline, long j) {
        this.f17651d.setOutline(outline);
        this.f17655h = outline != null;
        m6189Q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.fd3
    /* JADX INFO: renamed from: i */
    public final void mo3435i(int i) {
        this.f17657j = i;
        Paint paint = this.f17653f;
        if (paint == null) {
            paint = new Paint();
            this.f17653f = paint;
        }
        paint.setBlendMode(C0823w5.m11358U(i));
        m6191S();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: j */
    public final void mo3436j() {
        this.f17651d.discardDisplayList();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: k */
    public final void mo3437k(x61 x61Var) {
        AbstractC0762ui.m10714b(x61Var).drawRenderNode(this.f17651d);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: l */
    public final int mo3438l() {
        return this.f17648H;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: m */
    public final fc1 mo3439m() {
        return this.f17658k;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: n */
    public final void mo3440n(float f) {
        this.f17661n = f;
        this.f17651d.setScaleY(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: o */
    public final void mo3441o(int i, int i2, long j) {
        this.f17645E = i;
        this.f17646F = i2;
        boolean zM4952a = ib8.m4952a(this.f17652e, x11.m11778O(j));
        this.f17652e = x11.m11778O(j);
        m6193U();
        if (zM4952a || !nq5.m7691c(this.f17659l, 9205357640488583168L)) {
            return;
        }
        this.f17651d.setPivotX((((int) (j >> 32)) / 2.0f) + this.f17672y);
        this.f17651d.setPivotY((((int) (j & 4294967295L)) / 2.0f) + this.f17673z);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: p */
    public final float mo3442p() {
        return this.f17668u;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: q */
    public final boolean mo3443q() {
        return this.f17651d.hasDisplayList();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: r */
    public final float mo3444r() {
        return this.f17669v;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: s */
    public final void mo3445s(long j) {
        this.f17659l = j;
        m6192T();
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: t */
    public final long mo3446t() {
        return this.f17665r;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: u */
    public final void mo3447u(float f) {
        this.f17656i = f;
        this.f17651d.setAlpha(f);
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: v */
    public final void mo3448v(fc1 fc1Var) {
        this.f17658k = fc1Var;
        Paint paint = this.f17653f;
        if (paint == null) {
            paint = new Paint();
            this.f17653f = paint;
        }
        paint.setColorFilter(fc1Var != null ? fc1Var.f9182a : null);
        m6191S();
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
        int i5 = this.f17672y;
        if (i == i5 && i2 == this.f17673z && i3 == this.f17641A && i4 == this.f17642B) {
            return;
        }
        boolean z = (i == i5 && i2 == this.f17673z) ? false : true;
        this.f17672y = i;
        this.f17673z = i2;
        this.f17641A = i3;
        this.f17642B = i4;
        m6193U();
        if (z) {
            m6192T();
        }
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: x */
    public final float mo3450x() {
        return this.f17663p;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: y */
    public final long mo3451y() {
        return this.f17666s;
    }

    @Override // p000.fd3
    /* JADX INFO: renamed from: z */
    public final void mo3452z(long j) {
        this.f17665r = j;
        this.f17651d.setAmbientShadowColor(jo7.m5793P(j));
    }
}
