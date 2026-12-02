package p000;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lo1 extends k32 implements f38 {

    /* JADX INFO: renamed from: A */
    public sj4 f20121A;

    /* JADX INFO: renamed from: B */
    public boolean f20122B;

    /* JADX INFO: renamed from: C */
    public wq5 f20123C;

    /* JADX INFO: renamed from: D */
    public yu8 f20124D;

    /* JADX INFO: renamed from: E */
    public zr3 f20125E;

    /* JADX INFO: renamed from: F */
    public qz2 f20126F;

    /* JADX INFO: renamed from: y */
    public m79 f20127y;

    /* JADX INFO: renamed from: z */
    public bw8 f20128z;

    /* JADX INFO: renamed from: q1 */
    public static void m6923q1(sj4 sj4Var, String str, boolean z) {
        if (z) {
            lw8 lw8Var = sj4Var.f32451e;
            yn1 yn1Var = sj4Var.f32468v;
            if (lw8Var == null) {
                int length = str.length();
                yn1Var.mo37c(new bw8(qr4.m8900c(length, length), 4, str));
            } else {
                bw8 bw8VarM3124n = sj4Var.f32450d.m3124n(zl5.m13005E(new y32(), new pe1(1, str)));
                lw8Var.m6998a(null, bw8VarM3124n);
                yn1Var.mo37c(bw8VarM3124n);
            }
        }
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        C0699st c0699st = this.f20128z.f3361a;
        z64[] z64VarArr = m38.f20786a;
        n38 n38Var = l38.f19057F;
        z64[] z64VarArr2 = m38.f20786a;
        z64 z64Var = z64VarArr2[18];
        n38Var.getClass();
        o38Var.mo1515a(n38Var, c0699st);
        C0699st c0699st2 = this.f20127y.f20992a;
        n38 n38Var2 = l38.f19058G;
        z64 z64Var2 = z64VarArr2[19];
        n38Var2.getClass();
        o38Var.mo1515a(n38Var2, c0699st2);
        long j = this.f20128z.f3362b;
        n38 n38Var3 = l38.f19059H;
        z64 z64Var3 = z64VarArr2[20];
        dx8 dx8Var = new dx8(j);
        n38Var3.getClass();
        o38Var.mo1515a(n38Var3, dx8Var);
        m38.m7088f(o38Var, ko3.f18358n);
        m38.m7092j(o38Var, new C0210fl(AutofillValue.forText(kg3.m6279P(this.f20128z.f3361a))));
        m38.m7085c(o38Var, new ko1(this, (byte) 0));
        int i = this.f20125E.f43809d;
        if (i == 6) {
            bn1.f2960a.getClass();
            m38.m7090h(o38Var, xm1.f40591c);
        } else if (i == 7 || i == 8) {
            bn1.f2960a.getClass();
            m38.m7090h(o38Var, xm1.f40590b);
        } else if (i == 4) {
            bn1.f2960a.getClass();
            m38.m7090h(o38Var, xm1.f40592d);
        }
        if (!this.f20122B) {
            o38Var.mo1515a(l38.f19080j, dc9.f5870a);
        }
        boolean z = this.f20122B;
        n38 n38Var4 = l38.f19068Q;
        z64 z64Var4 = z64VarArr2[28];
        Boolean boolValueOf = Boolean.valueOf(z);
        n38Var4.getClass();
        o38Var.mo1515a(n38Var4, boolValueOf);
        m38.m7083a(o38Var, new ko1(this, (byte) 1));
        byte b = 2;
        if (z) {
            o38Var.mo1515a(b38.f2025k, new C0191f2(null, new ko1(this, b)));
            o38Var.mo1515a(b38.f2029o, new C0191f2(null, new ko1(this, o38Var)));
        }
        o38Var.mo1515a(b38.f2024j, new C0191f2(null, new C0867xc((Object) this, (byte) 10)));
        m38.m7086d(o38Var, this.f20125E.f43810e, new jo1(this, (byte) 6));
        o38Var.mo1515a(b38.f2016b, new C0191f2(null, new jo1(this, (byte) 7)));
        m38.m7087e(o38Var, null, new jo1(this, (byte) 1));
        if (!dx8.m2611d(this.f20128z.f3362b)) {
            o38Var.mo1515a(b38.f2031q, new C0191f2(null, new jo1(this, (byte) 2)));
            if (this.f20122B) {
                o38Var.mo1515a(b38.f2032r, new C0191f2(null, new jo1(this, (byte) 3)));
            }
        }
        if (this.f20122B) {
            o38Var.mo1515a(b38.f2033s, new C0191f2(null, new jo1(this, (byte) 5)));
        }
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: U0 */
    public final boolean mo3301U0() {
        return true;
    }
}
