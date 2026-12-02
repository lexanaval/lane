package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ii4 extends nb5 implements f38 {

    /* JADX INFO: renamed from: A */
    public ux7 f14628A;

    /* JADX INFO: renamed from: B */
    public final fi4 f14629B = new fi4(this, (byte) 0);

    /* JADX INFO: renamed from: C */
    public fi4 f14630C;

    /* JADX INFO: renamed from: w */
    public y64 f14631w;

    /* JADX INFO: renamed from: x */
    public bi4 f14632x;

    /* JADX INFO: renamed from: y */
    public bv5 f14633y;

    /* JADX INFO: renamed from: z */
    public boolean f14634z;

    public ii4(y64 y64Var, bi4 bi4Var, bv5 bv5Var, boolean z) {
        this.f14631w = y64Var;
        this.f14632x = bi4Var;
        this.f14633y = bv5Var;
        this.f14634z = z;
        m5106n1();
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        z64[] z64VarArr;
        m38.m7102t(o38Var);
        o38Var.mo1515a(l38.f19067P, this.f14629B);
        bv5 bv5Var = this.f14633y;
        ux7 ux7Var = this.f14628A;
        if (bv5Var == bv5.f3294i) {
            if (ux7Var == null) {
                z14.m12800N("scrollAxisRange");
                throw null;
            }
            n38 n38Var = l38.f19093w;
            z64VarArr = m38.f20786a;
            z64 z64Var = z64VarArr[13];
            n38Var.getClass();
            o38Var.mo1515a(n38Var, ux7Var);
        } else {
            if (ux7Var == null) {
                z14.m12800N("scrollAxisRange");
                throw null;
            }
            n38 n38Var2 = l38.f19092v;
            z64VarArr = m38.f20786a;
            z64 z64Var2 = z64VarArr[12];
            n38Var2.getClass();
            o38Var.mo1515a(n38Var2, ux7Var);
        }
        fi4 fi4Var = this.f14630C;
        if (fi4Var != null) {
            o38Var.mo1515a(b38.f2020f, new C0191f2(null, fi4Var));
        }
        o38Var.mo1515a(b38.f2014C, new C0191f2(null, new j17(new gi4(this, (byte) 2), (byte) 19)));
        ub1 ub1VarMo1179e = this.f14632x.mo1179e();
        n38 n38Var3 = l38.f19076f;
        z64 z64Var3 = z64VarArr[24];
        n38Var3.getClass();
        o38Var.mo1515a(n38Var3, ub1VarMo1179e);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    /* JADX INFO: renamed from: n1 */
    public final void m5106n1() {
        this.f14628A = new ux7(new gi4(this, (byte) 0), new gi4(this, (byte) 1));
        this.f14630C = this.f14634z ? new fi4(this, (byte) 1) : null;
    }
}
