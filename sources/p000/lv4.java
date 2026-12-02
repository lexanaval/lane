package p000;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lv4 extends nb5 implements sb3, kd2, f38, ip5 {

    /* JADX INFO: renamed from: E */
    public k46 f20427E;

    /* JADX INFO: renamed from: F */
    public View f20428F;

    /* JADX INFO: renamed from: G */
    public e42 f20429G;

    /* JADX INFO: renamed from: H */
    public j46 f20430H;

    /* JADX INFO: renamed from: J */
    public q42 f20432J;

    /* JADX INFO: renamed from: L */
    public x04 f20434L;

    /* JADX INFO: renamed from: M */
    public f11 f20435M;

    /* JADX INFO: renamed from: w */
    public y73 f20436w;

    /* JADX INFO: renamed from: x */
    public y73 f20437x;

    /* JADX INFO: renamed from: y */
    public float f20438y = Float.NaN;

    /* JADX INFO: renamed from: z */
    public boolean f20439z = true;

    /* JADX INFO: renamed from: A */
    public long f20423A = 9205357640488583168L;

    /* JADX INFO: renamed from: B */
    public float f20424B = Float.NaN;

    /* JADX INFO: renamed from: C */
    public float f20425C = Float.NaN;

    /* JADX INFO: renamed from: D */
    public boolean f20426D = true;

    /* JADX INFO: renamed from: I */
    public final ky5 f20431I = new ky5(null, ko3.f18341A);

    /* JADX INFO: renamed from: K */
    public long f20433K = 9205357640488583168L;

    public lv4(y73 y73Var, y73 y73Var2, k46 k46Var) {
        this.f20436w = y73Var;
        this.f20437x = y73Var2;
        this.f20427E = k46Var;
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: B0 */
    public final void mo3222B0() {
        bz4.m1402p(this, new kv4(this, (byte) 0));
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        ve4Var.m11009a();
        f11 f11Var = this.f20435M;
        if (f11Var != null) {
            f11Var.mo3253d(dc9.f5870a);
        }
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        o38Var.mo1515a(mv4.f22822a, new kv4(this, (byte) 1));
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        mo3222B0();
        this.f20435M = fy5.m3814c(0, 7, null);
        e65.m2776G(m7465b1(), null, cp1.f4897l, new uc0(this, null, (byte) 6), 1);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        j46 j46Var = this.f20430H;
        if (j46Var != null) {
            ((l46) j46Var).m6530b();
        }
        this.f20430H = null;
    }

    /* JADX INFO: renamed from: n1 */
    public final long m6994n1() {
        q42 q42VarM271b = this.f20432J;
        if (q42VarM271b == null) {
            q42VarM271b = ae8.m271b(new kv4(this, (byte) 2));
            this.f20432J = q42VarM271b;
        }
        return ((nq5) q42VarM271b.getValue()).f24231a;
    }

    /* JADX INFO: renamed from: o1 */
    public final void m6995o1() {
        j46 j46Var = this.f20430H;
        if (j46Var != null) {
            ((l46) j46Var).m6530b();
        }
        View viewM6449D = this.f20428F;
        if (viewM6449D == null) {
            viewM6449D = l14.m6449D(this);
        }
        View view = viewM6449D;
        this.f20428F = view;
        e42 e42Var = this.f20429G;
        if (e42Var == null) {
            e42Var = C0823w5.m11355R(this).f33821G;
        }
        e42 e42Var2 = e42Var;
        this.f20429G = e42Var2;
        this.f20430H = this.f20427E.mo6020b(view, this.f20439z, this.f20423A, this.f20424B, this.f20425C, this.f20426D, e42Var2, this.f20438y);
        m6997q1();
    }

    @Override // p000.sb3
    /* JADX INFO: renamed from: p0 */
    public final void mo581p0(im5 im5Var) {
        this.f20431I.setValue(im5Var);
    }

    /* JADX INFO: renamed from: p1 */
    public final void m6996p1() {
        e42 e42Var = this.f20429G;
        if (e42Var == null) {
            e42Var = C0823w5.m11355R(this).f33821G;
            this.f20429G = e42Var;
        }
        long j = ((nq5) this.f20436w.mo37c(e42Var)).f24231a;
        if ((j & 9223372034707292159L) == 9205357640488583168L || (m6994n1() & 9223372034707292159L) == 9205357640488583168L) {
            this.f20433K = 9205357640488583168L;
            j46 j46Var = this.f20430H;
            if (j46Var != null) {
                ((l46) j46Var).m6530b();
                return;
            }
            return;
        }
        this.f20433K = nq5.m7695g(m6994n1(), j);
        if (this.f20430H == null) {
            m6995o1();
        }
        j46 j46Var2 = this.f20430H;
        if (j46Var2 != null) {
            j46Var2.mo5506a(this.f20433K, 9205357640488583168L, this.f20438y);
        }
        m6997q1();
    }

    /* JADX INFO: renamed from: q1 */
    public final void m6997q1() {
        e42 e42Var;
        j46 j46Var = this.f20430H;
        if (j46Var == null || (e42Var = this.f20429G) == null) {
            return;
        }
        l46 l46Var = (l46) j46Var;
        long jM6531c = l46Var.m6531c();
        x04 x04Var = this.f20434L;
        if (x04Var == null || jM6531c != x04Var.f39501a) {
            y73 y73Var = this.f20437x;
            if (y73Var != null) {
                y73Var.mo37c(new jb2(e42Var.mo861w(x11.m11778O(l46Var.m6531c()))));
            }
            this.f20434L = new x04(l46Var.m6531c());
        }
    }
}
