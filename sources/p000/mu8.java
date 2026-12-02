package p000;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mu8 extends ku8 implements jj1 {

    /* JADX INFO: renamed from: A */
    public uw8 f22798A;

    /* JADX INFO: renamed from: B */
    public boolean f22799B;

    /* JADX INFO: renamed from: C */
    public final ky5 f22800C;

    /* JADX INFO: renamed from: D */
    public final C0585pr f22801D;

    /* JADX INFO: renamed from: E */
    public final lv4 f22802E;

    /* JADX INFO: renamed from: F */
    public xf8 f22803F;

    /* JADX INFO: renamed from: y */
    public p79 f22804y;

    /* JADX INFO: renamed from: z */
    public pv8 f22805z;

    public mu8(p79 p79Var, pv8 pv8Var, uw8 uw8Var, boolean z) {
        this.f22804y = p79Var;
        this.f22805z = pv8Var;
        this.f22798A = uw8Var;
        this.f22799B = z;
        ky5 ky5VarM4847q = i15.m4847q(new x04(0L));
        this.f22800C = ky5VarM4847q;
        this.f22801D = new C0585pr(new nq5(k15.m5951h(this.f22804y, this.f22805z, this.f22798A, ((x04) ky5VarM4847q.getValue()).f39501a)), x11.f39566o, new nq5(4333543705419175690L), 8);
        final byte b = 0;
        y73 y73Var = new y73(this) { // from class: lu8

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ mu8 f20404j;

            {
                this.f20404j = this;
            }

            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                byte b2 = b;
                mu8 mu8Var = this.f20404j;
                switch (b2) {
                    case 0:
                        return (nq5) mu8Var.f22801D.m8478e();
                    default:
                        jb2 jb2Var = (jb2) obj;
                        e42 e42Var = (e42) z14.m12822v(mu8Var, oj1.f25525h);
                        mu8Var.f22800C.setValue(new x04((((long) e42Var.mo849H0(jb2.m5558b(jb2Var.f15983a))) << 32) | (((long) e42Var.mo849H0(jb2.m5557a(jb2Var.f15983a))) & 4294967295L)));
                        return dc9.f5870a;
                }
            }
        };
        final byte b2 = 1;
        y73 y73Var2 = new y73(this) { // from class: lu8

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ mu8 f20404j;

            {
                this.f20404j = this;
            }

            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                byte b3 = b2;
                mu8 mu8Var = this.f20404j;
                switch (b3) {
                    case 0:
                        return (nq5) mu8Var.f22801D.m8478e();
                    default:
                        jb2 jb2Var = (jb2) obj;
                        e42 e42Var = (e42) z14.m12822v(mu8Var, oj1.f25525h);
                        mu8Var.f22800C.setValue(new x04((((long) e42Var.mo849H0(jb2.m5558b(jb2Var.f15983a))) << 32) | (((long) e42Var.mo849H0(jb2.m5557a(jb2Var.f15983a))) & 4294967295L)));
                        return dc9.f5870a;
                }
            }
        };
        if (!mv4.m7335a()) {
            px7.m8575l("Magnifier is only supported on API level 28 and higher.");
            throw null;
        }
        lv4 lv4Var = new lv4(y73Var, y73Var2, Build.VERSION.SDK_INT == 28 ? m46.f20854a : o46.f24826a);
        m5993n1(lv4Var);
        this.f22802E = lv4Var;
    }

    @Override // p000.ku8, p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        ve4Var.m11009a();
        this.f22802E.mo591E0(ve4Var);
    }

    @Override // p000.ku8, p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        this.f22802E.mo519T0(o38Var);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        m7333r1();
    }

    @Override // p000.ku8
    /* JADX INFO: renamed from: p0 */
    public final void mo6398p0(im5 im5Var) {
        this.f22802E.mo581p0(im5Var);
    }

    @Override // p000.ku8
    /* JADX INFO: renamed from: q1 */
    public final void mo6399q1(p79 p79Var, pv8 pv8Var, uw8 uw8Var, boolean z) {
        p79 p79Var2 = this.f22804y;
        pv8 pv8Var2 = this.f22805z;
        uw8 uw8Var2 = this.f22798A;
        boolean z2 = this.f22799B;
        this.f22804y = p79Var;
        this.f22805z = pv8Var;
        this.f22798A = uw8Var;
        this.f22799B = z;
        if (z14.m12812k(p79Var, p79Var2) && pv8Var == pv8Var2 && z14.m12812k(uw8Var, uw8Var2) && z == z2) {
            return;
        }
        m7333r1();
    }

    /* JADX INFO: renamed from: r1 */
    public final void m7333r1() {
        xf8 xf8Var = this.f22803F;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f22803F = null;
        if (mv4.m7335a()) {
            if (!this.f22799B && (((nq5) this.f22801D.m8478e()).f24231a & 9223372034707292159L) != 9205357640488583168L) {
                e65.m2776G(m7465b1(), null, cp1.f4897l, new w05(this, null, (byte) 27), 1);
            }
            this.f22803F = e65.m2776G(m7465b1(), null, null, new m98(this, null, (byte) 7), 3);
        }
    }
}
