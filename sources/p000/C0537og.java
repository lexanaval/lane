package p000;

/* JADX INFO: renamed from: og */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0537og extends tc2 {

    /* JADX INFO: renamed from: R */
    public C0723tg f25329R;

    /* JADX INFO: renamed from: S */
    public qw2 f25330S;

    /* JADX INFO: renamed from: T */
    public qw2 f25331T;

    /* JADX INFO: renamed from: U */
    public e42 f25332U;

    @Override // p000.tc2
    /* JADX INFO: renamed from: F1 */
    public final boolean mo3407F1() {
        return this.f25329R.f33910h.getValue() != null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: I1 */
    public final Object m8002I1(float f, pn1 pn1Var) {
        C0426lg c0426lg;
        zj7 zj7Var;
        if (pn1Var instanceof C0426lg) {
            c0426lg = (C0426lg) pn1Var;
            int i = c0426lg.f19710o;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0426lg.f19710o = i - Integer.MIN_VALUE;
            } else {
                c0426lg = new C0426lg(this, pn1Var);
            }
        } else {
            c0426lg = new C0426lg(this, pn1Var);
        }
        Object obj = c0426lg.f19708m;
        int i2 = c0426lg.f19710o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            this.f25329R.getClass();
            zj7 zj7Var2 = new zj7();
            zj7Var2.f43474i = f;
            C0723tg c0723tg = this.f25329R;
            C0500ng c0500ng = new C0500ng(this, zj7Var2, f, null);
            c0426lg.f19707l = zj7Var2;
            c0426lg.f19710o = 2;
            Object objM10297b = C0723tg.m10297b(c0723tg, c0500ng, c0426lg);
            ap1 ap1Var = ap1.f1423i;
            if (objM10297b == ap1Var) {
                return ap1Var;
            }
            zj7Var = zj7Var2;
        } else {
            if (i2 == 1) {
                yy4.m12769w(obj);
                return obj;
            }
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zj7Var = c0426lg.f19707l;
            yy4.m12769w(obj);
        }
        return new Float(zj7Var.f43474i);
    }

    /* JADX INFO: renamed from: J1 */
    public final boolean m8003J1() {
        return C0823w5.m11355R(this).f33822H == ce4.f4131j && this.f33696y == bv5.f3295j;
    }

    /* JADX INFO: renamed from: K1 */
    public final void m8004K1(qw2 qw2Var) {
        if (qw2Var == null) {
            k99 k99Var = AbstractC0205fg.f9336a;
            C0856x1 c0856x1 = AbstractC0205fg.f9337b;
            e42 e42Var = C0823w5.m11355R(this).f33821G;
            this.f25332U = e42Var;
            C0723tg c0723tg = this.f25329R;
            qw2Var = new id8(new oa1((Object) c0723tg, (Object) c0856x1, (Object) new C0083c6(e42Var, (byte) 2), (byte) 3), hz0.f13517j, k99Var);
        }
        this.f25331T = qw2Var;
    }

    @Override // p000.j32, p000.qt6
    /* JADX INFO: renamed from: f */
    public final void mo3601f() {
        mo3599R();
        if (this.f23514v) {
            e42 e42Var = C0823w5.m11355R(this).f33821G;
            e42 e42Var2 = this.f25332U;
            if (e42Var2 == null || !e42Var2.equals(e42Var)) {
                this.f25332U = e42Var;
                m8004K1(this.f25330S);
            }
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        m8004K1(this.f25330S);
    }

    @Override // p000.tc2
    /* JADX INFO: renamed from: r1 */
    public final Object mo3408r1(C0314ie c0314ie, zs0 zs0Var) {
        Object objM10297b = C0723tg.m10297b(this.f25329R, new C0389kg(c0314ie, this, null, (byte) 0), zs0Var);
        return objM10297b == ap1.f1423i ? objM10297b : dc9.f5870a;
    }
}
