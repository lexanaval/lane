package p000;

import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ty7 extends tc2 implements n74, f38 {

    /* JADX INFO: renamed from: R */
    public final ck5 f34859R;

    /* JADX INFO: renamed from: S */
    public C0928z f34860S;

    /* JADX INFO: renamed from: T */
    public C0819w1 f34861T;

    /* JADX INFO: renamed from: U */
    public boolean f34862U;

    /* JADX INFO: renamed from: V */
    public boolean f34863V;

    /* JADX INFO: renamed from: W */
    public yc5 f34864W;

    /* JADX INFO: renamed from: X */
    public z69 f34865X;

    /* JADX INFO: renamed from: Y */
    public final n02 f34866Y;

    /* JADX INFO: renamed from: Z */
    public final zy7 f34867Z;

    /* JADX INFO: renamed from: a0 */
    public final ry7 f34868a0;

    /* JADX INFO: renamed from: b0 */
    public final zz2 f34869b0;

    /* JADX INFO: renamed from: c0 */
    public final hm1 f34870c0;

    public ty7(C0098cl c0098cl, k01 k01Var, qw2 qw2Var, ee5 ee5Var, bv5 bv5Var, uy7 uy7Var, boolean z, boolean z2) {
        super(ni0.f23849j, z, ee5Var, bv5Var);
        this.f34859R = new ck5();
        n02 n02Var = new n02(new kz1(new rg2(py7.f28136c)));
        this.f34866Y = n02Var;
        zy7 zy7Var = new zy7(uy7Var, c0098cl, qw2Var == null ? n02Var : qw2Var, bv5Var, z2, this.f34859R, this, new sy7(this, (byte) 0));
        this.f34867Z = zy7Var;
        ry7 ry7Var = new ry7(zy7Var, z);
        this.f34868a0 = ry7Var;
        zz2 zz2Var = new zz2(2, null, 10);
        m5993n1(zz2Var);
        this.f34869b0 = zz2Var;
        hm1 hm1Var = new hm1(bv5Var, zy7Var, z2, k01Var, new sy7(this, (byte) 1));
        m5993n1(hm1Var);
        this.f34870c0 = hm1Var;
        m5993n1(new gk5(ry7Var, this.f34859R));
        h01 h01Var = new h01();
        h01Var.f11981w = hm1Var;
        m5993n1(h01Var);
    }

    @Override // p000.tc2, p000.qt6
    /* JADX INFO: renamed from: F */
    public final void mo3598F(ft6 ft6Var, gt6 gt6Var, long j) {
        boolean z;
        byte b;
        byte b2;
        List list = ft6Var.f9983a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((Boolean) this.f33697z.mo37c(new vt6(((nt6) list.get(i)).f24351i))).booleanValue()) {
                super.mo3598F(ft6Var, gt6Var, j);
                break;
            }
        }
        if (this.f33679A) {
            if (this.f33687I == null) {
                z93 z93Var = new z93(this);
                m5993n1(z93Var);
                this.f33687I = z93Var;
            }
            gt6 gt6Var2 = gt6.f11790i;
            if (gt6Var == gt6Var2 && ft6Var.f9988f == 6) {
                if (this.f34862U) {
                    z = true;
                } else {
                    z = true;
                    this.f34864W = new yc5(this.f34867Z, new b0a(ViewConfiguration.get(l14.m6449D(this).getContext())), new ah1(2, this, ty7.class, "onMouseWheelScrollStopped", "onMouseWheelScrollStopped-TH1AsA0(J)V", 4, (byte) 1), C0823w5.m11355R(this).f33821G);
                    this.f34862U = true;
                }
                yc5 yc5Var = this.f34864W;
                if (yc5Var != null) {
                    zo1 zo1VarM7465b1 = m7465b1();
                    if (yc5Var.f41681h == null) {
                        yc5Var.f41681h = e65.m2776G(zo1VarM7465b1, null, null, new C0092cf(yc5Var, null, (byte) 12), 3);
                    }
                }
            } else {
                z = true;
            }
            yc5 yc5Var2 = this.f34864W;
            gt6 gt6Var3 = gt6.f11791j;
            if (yc5Var2 != null && ft6Var.f9988f == 6) {
                List list2 = ft6Var.f9983a;
                int size2 = list2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        if (gt6Var == gt6Var2 && yc5Var2.f35128a) {
                            yc5Var2.m12606H(ft6Var);
                            u55.m10615a(ft6Var);
                        }
                        if (gt6Var != gt6Var3 || yc5Var2.f35128a || !yc5Var2.m12606H(ft6Var)) {
                            break;
                            break;
                            break;
                        } else {
                            u55.m10615a(ft6Var);
                            break;
                        }
                    }
                    if (((nt6) list2.get(i2)).m7709c()) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            if (gt6Var == gt6Var2 && ((b2 = ft6Var.f9988f) == 10 || b2 == 11 || b2 == 12)) {
                if (this.f34863V) {
                    b = 10;
                } else {
                    b = 10;
                    this.f34865X = new z69(this.f34867Z, new ah1(2, this, ty7.class, "onTrackpadScrollStopped", "onTrackpadScrollStopped-TH1AsA0(J)V", 4, (byte) 2), C0823w5.m11355R(this).f33821G);
                    this.f34863V = z;
                }
                z69 z69Var = this.f34865X;
                if (z69Var != null) {
                    zo1 zo1VarM7465b2 = m7465b1();
                    if (z69Var.f42970g == null) {
                        z69Var.f42970g = e65.m2776G(zo1VarM7465b2, null, null, new zs0(z69Var, null, (byte) 18), 3);
                    }
                }
            } else {
                b = 10;
            }
            z69 z69Var2 = this.f34865X;
            if (z69Var2 != null) {
                byte b3 = ft6Var.f9988f;
                if (b3 == b || b3 == 11 || b3 == 12) {
                    List list3 = ft6Var.f9983a;
                    int size3 = list3.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        if (((nt6) list3.get(i3)).m7709c()) {
                            return;
                        }
                    }
                    if (gt6Var == gt6Var2 && z69Var2.f35128a) {
                        z69Var2.m12897F(ft6Var);
                        u55.m10615a(ft6Var);
                    }
                    if (gt6Var == gt6Var3 && !z69Var2.f35128a && z69Var2.m12897F(ft6Var)) {
                        u55.m10615a(ft6Var);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: I1 */
    public final void m10584I1(C0098cl c0098cl, k01 k01Var, qw2 qw2Var, ee5 ee5Var, bv5 bv5Var, uy7 uy7Var, boolean z, boolean z2) {
        boolean z3;
        if (this.f33679A != z) {
            this.f34868a0.f31325j = z;
            this.f34860S = null;
            this.f34861T = null;
            tt4.m10367B(this);
        }
        if (qw2Var == null) {
            qw2Var = this.f34866Y;
        }
        zy7 zy7Var = this.f34867Z;
        boolean z4 = true;
        if (z14.m12812k(zy7Var.f44106a, uy7Var)) {
            z3 = false;
        } else {
            zy7Var.f44106a = uy7Var;
            z3 = true;
        }
        zy7Var.f44107b = c0098cl;
        bv5 bv5Var2 = zy7Var.f44109d;
        if (bv5Var2 != bv5Var) {
            zy7Var.f44109d = bv5Var;
            bv5Var2 = bv5Var;
            z3 = true;
        }
        if (zy7Var.f44110e != z2) {
            zy7Var.f44110e = z2;
        } else {
            z4 = z3;
        }
        zy7Var.f44108c = qw2Var;
        zy7Var.f44111f = this.f34859R;
        hm1 hm1Var = this.f34870c0;
        hm1Var.f12999w = bv5Var;
        hm1Var.f13001y = z2;
        hm1Var.f13002z = k01Var;
        C0856x1 c0856x1 = ni0.f23849j;
        bv5 bv5Var3 = bv5.f3294i;
        if (bv5Var2 != bv5Var3) {
            bv5Var3 = bv5.f3295j;
        }
        m10148H1(c0856x1, z, ee5Var, bv5Var3, z4);
    }

    @Override // p000.n74
    /* JADX INFO: renamed from: N */
    public final boolean mo3542N(KeyEvent keyEvent) {
        long jFloatToRawIntBits;
        if (!this.f33679A || ((!i74.m4898a(ds7.m2466H(keyEvent), i74.f13957D) && !i74.m4898a(mr9.m7295c(keyEvent.getKeyCode()), i74.f13956C)) || ds7.m2468J(keyEvent) != 2 || keyEvent.isCtrlPressed())) {
            return false;
        }
        boolean z = this.f34867Z.f44109d == bv5.f3294i;
        hm1 hm1Var = this.f34870c0;
        if (z) {
            int iM4616o1 = (int) (hm1Var.m4616o1() & 4294967295L);
            jFloatToRawIntBits = ((long) Float.floatToRawIntBits(i74.m4898a(mr9.m7295c(keyEvent.getKeyCode()), i74.f13956C) ? iM4616o1 : -iM4616o1)) & 4294967295L;
        } else {
            int iM4616o2 = (int) (hm1Var.m4616o1() >> 32);
            jFloatToRawIntBits = ((long) Float.floatToRawIntBits(i74.m4898a(mr9.m7295c(keyEvent.getKeyCode()), i74.f13956C) ? iM4616o2 : -iM4616o2)) << 32;
        }
        e65.m2776G(m7465b1(), null, null, new C0819w1(this, jFloatToRawIntBits, null, (byte) 1), 3);
        return true;
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        if (this.f33679A && (this.f34860S == null || this.f34861T == null)) {
            this.f34860S = new C0928z(this, (byte) 1);
            this.f34861T = new C0819w1(this, null);
        }
        C0928z c0928z = this.f34860S;
        if (c0928z != null) {
            z64[] z64VarArr = m38.f20786a;
            o38Var.mo1515a(b38.f2018d, new C0191f2(null, c0928z));
        }
        C0819w1 c0819w1 = this.f34861T;
        if (c0819w1 != null) {
            z64[] z64VarArr2 = m38.f20786a;
            o38Var.mo1515a(b38.f2019e, c0819w1);
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.j32, p000.qt6
    /* JADX INFO: renamed from: f */
    public final void mo3601f() {
        mo3599R();
        yc5 yc5Var = this.f34864W;
        if (yc5Var != null) {
            yc5Var.f35131d = C0823w5.m11355R(this).f33821G;
        }
        z69 z69Var = this.f34865X;
        if (z69Var != null) {
            z69Var.f35131d = C0823w5.m11355R(this).f33821G;
        }
        mo3599R();
        if (this.f23514v) {
            e42 e42Var = C0823w5.m11355R(this).f33821G;
            n02 n02Var = this.f34866Y;
            n02Var.getClass();
            n02Var.f23073a = new kz1(new rg2(e42Var));
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        yc5 yc5Var = this.f34864W;
        if (yc5Var != null) {
            yc5Var.f35131d = C0823w5.m11355R(this).f33821G;
        }
        z69 z69Var = this.f34865X;
        if (z69Var != null) {
            z69Var.f35131d = C0823w5.m11355R(this).f33821G;
        }
        if (this.f23514v) {
            e42 e42Var = C0823w5.m11355R(this).f33821G;
            n02 n02Var = this.f34866Y;
            n02Var.getClass();
            n02Var.f23073a = new kz1(new rg2(e42Var));
        }
    }

    @Override // p000.n74
    /* JADX INFO: renamed from: n */
    public final boolean mo3543n(KeyEvent keyEvent) {
        return false;
    }

    @Override // p000.tc2
    /* JADX INFO: renamed from: r1 */
    public final Object mo3408r1(C0314ie c0314ie, zs0 zs0Var) {
        zy7 zy7Var = this.f34867Z;
        Object objM13172g = zy7Var.m13172g(nf5.f23754j, new j27(c0314ie, zy7Var, (nn1) null, (byte) 10), zs0Var);
        return objM13172g == ap1.f1423i ? objM13172g : dc9.f5870a;
    }

    @Override // p000.tc2
    /* JADX INFO: renamed from: x1 */
    public final void mo3410x1(bc2 bc2Var) {
        if (this.f23514v) {
            e65.m2776G(this.f34859R.m1799c(), null, null, new h86(bc2Var, this, (nn1) null, (byte) 29), 3);
        }
    }

    @Override // p000.tc2
    /* JADX INFO: renamed from: w1 */
    public final void mo3409w1(long j) {
    }
}
