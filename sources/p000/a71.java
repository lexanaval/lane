package p000;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a71 implements md2 {

    /* JADX INFO: renamed from: i */
    public final z61 f300i;

    /* JADX INFO: renamed from: j */
    public final oa1 f301j;

    /* JADX INFO: renamed from: k */
    public C0617qm f302k;

    /* JADX INFO: renamed from: l */
    public C0617qm f303l;

    public a71() {
        h42 h42Var = AbstractC0021ak.f941s;
        z61 z61Var = new z61();
        z61Var.f42957a = h42Var;
        z61Var.f42958b = ce4.f4130i;
        z61Var.f42959c = rn2.f30807a;
        z61Var.f42960d = 0L;
        this.f300i = z61Var;
        this.f301j = new oa1(this);
    }

    /* JADX INFO: renamed from: a */
    public static C0617qm m175a(a71 a71Var, long j, nd2 nd2Var, float f, fc1 fc1Var, int i) {
        C0617qm c0617qmM186d = a71Var.m186d(nd2Var);
        if (f != 1.0f) {
            j = bc1.m1005c(bc1.m1006d(j) * f, j);
        }
        long jM8753d = c0617qmM186d.m8753d();
        int i2 = bc1.f2456j;
        if (!ua9.m10669a(jM8753d, j)) {
            c0617qmM186d.m8759j(j);
        }
        if (((Shader) c0617qmM186d.f28971c) != null) {
            c0617qmM186d.m8763n(null);
        }
        if (!z14.m12812k((fc1) c0617qmM186d.f28972d, fc1Var)) {
            c0617qmM186d.m8760k(fc1Var);
        }
        if (c0617qmM186d.f28969a != i) {
            c0617qmM186d.m8758i(i);
        }
        if (((Paint) c0617qmM186d.f28970b).isFilterBitmap()) {
            return c0617qmM186d;
        }
        c0617qmM186d.m8761l(1);
        return c0617qmM186d;
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: A */
    public final void mo176A(C0951zm c0951zm, o01 o01Var, float f, nd2 nd2Var, fc1 fc1Var, int i) {
        this.f300i.f42959c.mo9337e(c0951zm, m185c(o01Var, nd2Var, f, fc1Var, i, 1));
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: E */
    public final void mo177E(long j, float f, float f2, long j2, long j3, float f3, nd2 nd2Var) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.f300i.f42959c.mo9352u(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), f, f2, m175a(this, j, nd2Var, f3, null, 3));
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: G0 */
    public final void mo178G0(long j, long j2, long j3, float f, nd2 nd2Var, fc1 fc1Var, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.f300i.f42959c.mo9344l(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i3), m175a(this, j, nd2Var, f, fc1Var, i));
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: H */
    public final void mo179H(long j, long j2, long j3) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.f300i.f42959c.mo9339g(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), m175a(this, j, uu2.f36135a, 1.0f, null, 3));
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: O */
    public final void mo180O(long j, long j2, long j3, float f, int i) {
        x61 x61Var = this.f300i.f42959c;
        C0617qm c0617qmM13028g = this.f303l;
        if (c0617qmM13028g == null) {
            c0617qmM13028g = zl5.m13028g();
            c0617qmM13028g.m8767r(1);
            this.f303l = c0617qmM13028g;
        }
        Paint paint = (Paint) c0617qmM13028g.f28970b;
        long jM8753d = c0617qmM13028g.m8753d();
        int i2 = bc1.f2456j;
        if (!ua9.m10669a(jM8753d, j)) {
            c0617qmM13028g.m8759j(j);
        }
        if (((Shader) c0617qmM13028g.f28971c) != null) {
            c0617qmM13028g.m8763n(null);
        }
        if (!z14.m12812k((fc1) c0617qmM13028g.f28972d, null)) {
            c0617qmM13028g.m8760k(null);
        }
        if (c0617qmM13028g.f28969a != 3) {
            c0617qmM13028g.m8758i(3);
        }
        if (paint.getStrokeWidth() != f) {
            c0617qmM13028g.m8766q(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (c0617qmM13028g.m8754e() != i) {
            c0617qmM13028g.m8764o(i);
        }
        if (c0617qmM13028g.m8755f() != 0) {
            c0617qmM13028g.m8765p(0);
        }
        if (!z14.m12812k((C0024an) c0617qmM13028g.f28973e, null)) {
            c0617qmM13028g.m8762m(null);
        }
        if (!paint.isFilterBitmap()) {
            c0617qmM13028g.m8761l(1);
        }
        x61Var.mo9342j(j2, j3, c0617qmM13028g);
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: O0 */
    public final void mo181O0(o01 o01Var, long j, long j2, long j3, float f, nd2 nd2Var, fc1 fc1Var, int i) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        this.f300i.f42959c.mo9340h(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), m185c(o01Var, nd2Var, f, fc1Var, i, 1));
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: X0 */
    public final void mo182X0(d78 d78Var, float f, long j, nd2 nd2Var) {
        this.f300i.f42959c.mo9335c(f, j, m185c(d78Var, nd2Var, 1.0f, null, 3, 1));
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: Y0 */
    public final void mo183Y0(o01 o01Var, long j, long j2, float f, nd2 nd2Var, fc1 fc1Var, int i) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        this.f300i.f42959c.mo9344l(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j2)) + Float.intBitsToFloat(i3), m185c(o01Var, nd2Var, f, fc1Var, i, 1));
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f300i.f42957a.mo184b();
    }

    /* JADX INFO: renamed from: c */
    public final C0617qm m185c(o01 o01Var, nd2 nd2Var, float f, fc1 fc1Var, int i, int i2) {
        C0617qm c0617qmM186d = m186d(nd2Var);
        Paint paint = (Paint) c0617qmM186d.f28970b;
        if (o01Var != null) {
            o01Var.mo2272a(f, mo7155h(), c0617qmM186d);
        } else {
            if (((Shader) c0617qmM186d.f28971c) != null) {
                c0617qmM186d.m8763n(null);
            }
            long jM8753d = c0617qmM186d.m8753d();
            long j = bc1.f2448b;
            if (!ua9.m10669a(jM8753d, j)) {
                c0617qmM186d.m8759j(j);
            }
            if (paint.getAlpha() / 255.0f != f) {
                c0617qmM186d.m8757h(f);
            }
        }
        if (!z14.m12812k((fc1) c0617qmM186d.f28972d, fc1Var)) {
            c0617qmM186d.m8760k(fc1Var);
        }
        if (c0617qmM186d.f28969a != i) {
            c0617qmM186d.m8758i(i);
        }
        if (paint.isFilterBitmap() == i2) {
            return c0617qmM186d;
        }
        c0617qmM186d.m8761l(i2);
        return c0617qmM186d;
    }

    /* JADX INFO: renamed from: d */
    public final C0617qm m186d(nd2 nd2Var) {
        if (z14.m12812k(nd2Var, uu2.f36135a)) {
            C0617qm c0617qm = this.f302k;
            if (c0617qm != null) {
                return c0617qm;
            }
            C0617qm c0617qmM13028g = zl5.m13028g();
            c0617qmM13028g.m8767r(0);
            this.f302k = c0617qmM13028g;
            return c0617qmM13028g;
        }
        if (!(nd2Var instanceof vl8)) {
            fr2.m3615n();
            return null;
        }
        C0617qm c0617qmM13028g2 = this.f303l;
        if (c0617qmM13028g2 == null) {
            c0617qmM13028g2 = zl5.m13028g();
            c0617qmM13028g2.m8767r(1);
            this.f303l = c0617qmM13028g2;
        }
        Paint paint = (Paint) c0617qmM13028g2.f28970b;
        float strokeWidth = paint.getStrokeWidth();
        vl8 vl8Var = (vl8) nd2Var;
        C0024an c0024an = vl8Var.f37256e;
        float f = vl8Var.f37252a;
        if (strokeWidth != f) {
            c0617qmM13028g2.m8766q(f);
        }
        int iM8754e = c0617qmM13028g2.m8754e();
        int i = vl8Var.f37254c;
        if (iM8754e != i) {
            c0617qmM13028g2.m8764o(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = vl8Var.f37253b;
        if (strokeMiter != f2) {
            paint.setStrokeMiter(f2);
        }
        int iM8755f = c0617qmM13028g2.m8755f();
        int i2 = vl8Var.f37255d;
        if (iM8755f != i2) {
            c0617qmM13028g2.m8765p(i2);
        }
        if (!z14.m12812k((C0024an) c0617qmM13028g2.f28973e, c0024an)) {
            c0617qmM13028g2.m8762m(c0024an);
        }
        return c0617qmM13028g2;
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: g0 */
    public final void mo187g0(C0765ul c0765ul, long j, long j2, long j3, long j4, float f, fc1 fc1Var, int i) {
        this.f300i.f42959c.mo9338f(c0765ul, j, j2, j3, j4, m185c(null, uu2.f36135a, f, fc1Var, 3, i));
    }

    @Override // p000.md2
    public final ce4 getLayoutDirection() {
        return this.f300i.f42958b;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return this.f300i.f42957a.mo188k0();
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: l0 */
    public final void mo189l0(long j, long j2, long j3, long j4, nd2 nd2Var, float f, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.f300i.f42959c.mo9340h(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), m175a(this, j, nd2Var, f, null, i));
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: o */
    public final void mo190o(C0951zm c0951zm, long j, float f, nd2 nd2Var, int i) {
        this.f300i.f42959c.mo9337e(c0951zm, m175a(this, j, nd2Var, f, null, i));
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: p */
    public final void mo191p(long j, float f, long j2, float f2, nd2 nd2Var) {
        this.f300i.f42959c.mo9335c(f, j2, m175a(this, j, nd2Var, f2, null, 3));
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: q0 */
    public final void mo192q0(o01 o01Var, long j, long j2, float f, float f2) {
        x61 x61Var = this.f300i.f42959c;
        C0617qm c0617qmM13028g = this.f303l;
        if (c0617qmM13028g == null) {
            c0617qmM13028g = zl5.m13028g();
            c0617qmM13028g.m8767r(1);
            this.f303l = c0617qmM13028g;
        }
        Paint paint = (Paint) c0617qmM13028g.f28970b;
        if (o01Var != null) {
            o01Var.mo2272a(f2, mo7155h(), c0617qmM13028g);
        } else if (paint.getAlpha() / 255.0f != f2) {
            c0617qmM13028g.m8757h(f2);
        }
        if (!z14.m12812k((fc1) c0617qmM13028g.f28972d, null)) {
            c0617qmM13028g.m8760k(null);
        }
        if (c0617qmM13028g.f28969a != 3) {
            c0617qmM13028g.m8758i(3);
        }
        if (paint.getStrokeWidth() != f) {
            c0617qmM13028g.m8766q(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (c0617qmM13028g.m8754e() != 0) {
            c0617qmM13028g.m8764o(0);
        }
        if (c0617qmM13028g.m8755f() != 0) {
            c0617qmM13028g.m8765p(0);
        }
        if (!z14.m12812k((C0024an) c0617qmM13028g.f28973e, null)) {
            c0617qmM13028g.m8762m(null);
        }
        if (!paint.isFilterBitmap()) {
            c0617qmM13028g.m8761l(1);
        }
        x61Var.mo9342j(j, j2, c0617qmM13028g);
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: u0 */
    public final void mo193u0(C0765ul c0765ul, long j, float f, fc1 fc1Var, int i) {
        this.f300i.f42959c.mo9348p(c0765ul, j, m185c(null, uu2.f36135a, f, fc1Var, i, 1));
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: y0 */
    public final oa1 mo194y0() {
        return this.f301j;
    }
}
