package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i78 {

    /* JADX INFO: renamed from: a */
    public final cr4 f14024a;

    /* JADX INFO: renamed from: b */
    public C0951zm f14025b;

    /* JADX INFO: renamed from: c */
    public yx0 f14026c;

    /* JADX INFO: renamed from: d */
    public long f14027d;

    /* JADX INFO: renamed from: e */
    public long f14028e;

    /* JADX INFO: renamed from: f */
    public long f14029f;

    /* JADX INFO: renamed from: g */
    public ce4 f14030g;

    /* JADX INFO: renamed from: h */
    public float f14031h;

    public i78(cr4 cr4Var) {
        this.f14024a = cr4Var;
        int i = bc1.f2456j;
        this.f14027d = bc1.f2455i;
        this.f14028e = 0L;
        this.f14029f = 9205357640488583168L;
        this.f14030g = ce4.f4130i;
        this.f14031h = 1.0f;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo1385a(md2 md2Var, long j, long j2, C0951zm c0951zm);

    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    /* JADX INFO: renamed from: b */
    public final void m4909b(md2 md2Var, fc1 fc1Var, long j, long j2, o01 o01Var, float f, int i) {
        cr4 cr4Var = this.f14024a;
        fc1 fc1Var2 = null;
        if (cr4Var instanceof hv5) {
            this.f14025b = ((hv5) cr4Var).f13378b;
            this.f14028e = 0L;
        } else if (cr4Var instanceof jv5) {
            jv5 jv5Var = (jv5) cr4Var;
            jt7 jt7Var = jv5Var.f16824b;
            if (f95.m3352t(jt7Var)) {
                this.f14025b = null;
                this.f14028e = jt7Var.f16774e;
            } else {
                this.f14025b = jv5Var.f16825c;
                this.f14028e = 0L;
            }
        } else if (!(cr4Var instanceof iv5)) {
            fr2.m3615n();
            return;
        } else {
            this.f14025b = null;
            this.f14028e = 0L;
        }
        if (fc1Var != null) {
            fc1Var2 = fc1Var;
        } else if (o01Var == null && j2 != 16) {
            yx0 yx0Var = this.f14026c;
            if (yx0Var != null) {
                long j3 = this.f14027d;
                int i2 = bc1.f2456j;
                if (!ua9.m10669a(j3, j2)) {
                    yx0Var = new yx0(j2, 5);
                    this.f14027d = j2;
                    this.f14026c = yx0Var;
                }
            } else {
                yx0Var = new yx0(j2, 5);
                this.f14027d = j2;
                this.f14026c = yx0Var;
            }
            fc1Var2 = yx0Var;
        }
        long j4 = this.f14029f;
        if (j4 == 9205357640488583168L || !ib8.m4952a(j4, j) || this.f14030g != md2Var.getLayoutDirection() || this.f14031h != md2Var.mo184b()) {
            mo1385a(md2Var, j, this.f14028e, this.f14025b);
            this.f14029f = j;
            this.f14030g = md2Var.getLayoutDirection();
            this.f14031h = md2Var.mo184b();
        }
        mo1386c(md2Var, this.f14028e, this.f14025b, f, fc1Var2, o01Var, i);
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo1386c(md2 md2Var, long j, C0951zm c0951zm, float f, fc1 fc1Var, o01 o01Var, int i);
}
