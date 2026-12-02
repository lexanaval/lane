package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mb8 extends ne4 {

    /* JADX INFO: renamed from: w */
    public k99 f21160w;

    /* JADX INFO: renamed from: z */
    public boolean f21163z;

    /* JADX INFO: renamed from: x */
    public long f21161x = -9223372034707292160L;

    /* JADX INFO: renamed from: y */
    public long f21162y = ol1.m8072b(0, 0, 0, 0, 15);

    /* JADX INFO: renamed from: A */
    public final ky5 f21159A = i15.m4847q(null);

    public mb8(k99 k99Var) {
        this.f21160w = k99Var;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        l36 l36VarMo30s;
        kb8 kb8Var;
        long jM8074d;
        kb8 kb8Var2;
        if (u15Var.mo1151o0()) {
            this.f21162y = j;
            this.f21163z = true;
            l36VarMo30s = o15Var.mo30s(j);
        } else {
            l36VarMo30s = o15Var.mo30s(this.f21163z ? this.f21162y : j);
        }
        l36 l36Var = l36VarMo30s;
        char c = ' ';
        long j2 = (((long) l36Var.f19044j) & 4294967295L) | (((long) l36Var.f19043i) << 32);
        if (u15Var.mo1151o0()) {
            this.f21161x = j2;
            c = ' ';
            jM8074d = j2;
            j2 = jM8074d;
        } else {
            long j3 = !x04.m11749a(this.f21161x, -9223372034707292160L) ? this.f21161x : j2;
            ky5 ky5Var = this.f21159A;
            kb8 kb8Var3 = (kb8) ky5Var.getValue();
            if (kb8Var3 != null) {
                C0585pr c0585pr = kb8Var3.f17572a;
                boolean z = (x04.m11749a(j3, ((x04) c0585pr.m8478e()).f39501a) || c0585pr.m8479f()) ? false : true;
                if (!x04.m11749a(j3, ((x04) c0585pr.f27704e.getValue()).f39501a) || z) {
                    kb8Var3.f17573b = ((x04) c0585pr.m8478e()).f39501a;
                    kb8Var2 = kb8Var3;
                    e65.m2776G(m7465b1(), null, null, new C0082c5((Object) kb8Var2, j3, (Object) this, (nn1) null, (byte) 25), 3);
                } else {
                    kb8Var2 = kb8Var3;
                }
                kb8Var = kb8Var2;
            } else {
                long j4 = j3;
                kb8Var = new kb8(new C0585pr(new x04(j4), kg3.f17828I, new x04(4294967297L), 8), j4);
            }
            ky5Var.setValue(kb8Var);
            jM8074d = ol1.m8074d(j, ((x04) kb8Var.f17572a.m8478e()).f39501a);
        }
        int i = (int) (jM8074d >> c);
        int i2 = (int) (jM8074d & 4294967295L);
        return u15Var.mo7507T(i, i2, xn2.f40641i, new lb8(this, j2, i, i2, u15Var, l36Var));
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        this.f21161x = -9223372034707292160L;
        this.f21163z = false;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: h1 */
    public final void mo3223h1() {
        this.f21159A.setValue(null);
    }
}
