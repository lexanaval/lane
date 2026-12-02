package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rk3 extends nb5 implements m89, qt6, jj1 {

    /* JADX INFO: renamed from: w */
    public kb2 f30676w;

    /* JADX INFO: renamed from: x */
    public C0470mn f30677x;

    /* JADX INFO: renamed from: y */
    public boolean f30678y;

    public rk3(C0470mn c0470mn, kb2 kb2Var) {
        this.f30676w = kb2Var;
        this.f30677x = c0470mn;
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: F */
    public final void mo3598F(ft6 ft6Var, gt6 gt6Var, long j) {
        if (gt6Var == gt6.f11791j) {
            List list = ft6Var.f9983a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (mo8093q1(((nt6) list.get(i)).f24351i)) {
                    byte b = ft6Var.f9988f;
                    if (b == 4) {
                        this.f30678y = true;
                        m9308p1();
                        return;
                    } else {
                        if (b == 5) {
                            m9309r1();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: R */
    public final void mo3599R() {
        m9309r1();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        m9309r1();
    }

    /* JADX INFO: renamed from: n1 */
    public final void m9307n1() {
        C0470mn c0470mn;
        ck7 ck7Var = new ck7();
        vz4.m11178Q(this, new va3(ck7Var, (byte) 24));
        rk3 rk3Var = (rk3) ck7Var.f4584i;
        if (rk3Var == null || (c0470mn = rk3Var.f30677x) == null) {
            c0470mn = this.f30677x;
        }
        mo5879o1(c0470mn);
    }

    /* JADX INFO: renamed from: o1 */
    public void mo5879o1(C0470mn c0470mn) {
        lt6 lt6Var = (lt6) z14.m12822v(this, oj1.f25540w);
        if (lt6Var != null) {
            ((C0282hj) lt6Var).f12866a = c0470mn;
        }
    }

    /* JADX INFO: renamed from: p1 */
    public final void m9308p1() {
        xj7 xj7Var = new xj7();
        xj7Var.f40405i = true;
        vz4.m11180S(this, new mi3((Object) xj7Var, (byte) 2));
        if (xj7Var.f40405i) {
            m9307n1();
        }
    }

    /* JADX INFO: renamed from: q1 */
    public boolean mo8093q1(int i) {
        return (i == 3 || i == 4) ? false : true;
    }

    /* JADX INFO: renamed from: r1 */
    public final void m9309r1() {
        if (this.f30678y) {
            this.f30678y = false;
            if (this.f23514v) {
                ck7 ck7Var = new ck7();
                vz4.m11178Q(this, new C0020aj(ck7Var, (byte) 2));
                rk3 rk3Var = (rk3) ck7Var.f4584i;
                if (rk3Var != null) {
                    rk3Var.m9307n1();
                } else {
                    mo5879o1(null);
                }
            }
        }
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: u */
    public final long mo6902u() {
        if (this.f30676w == null) {
            return a19.f47a;
        }
        e42 e42Var = C0823w5.m11355R(this).f33821G;
        int i = a19.f48b;
        return s85.m9646A(e42Var.mo849H0(10.0f), e42Var.mo849H0(40.0f), e42Var.mo849H0(10.0f), e42Var.mo849H0(40.0f));
    }
}
