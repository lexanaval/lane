package p000;

/* JADX INFO: renamed from: tg */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0723tg {

    /* JADX INFO: renamed from: c */
    public final ky5 f33905c;

    /* JADX INFO: renamed from: d */
    public final ky5 f33906d;

    /* JADX INFO: renamed from: g */
    public final gy5 f33909g;

    /* JADX INFO: renamed from: h */
    public final ky5 f33910h;

    /* JADX INFO: renamed from: i */
    public final ky5 f33911i;

    /* JADX INFO: renamed from: j */
    public final C0686sg f33912j;

    /* JADX INFO: renamed from: a */
    public y73 f33903a = new C0856x1((byte) 22);

    /* JADX INFO: renamed from: b */
    public final tf5 f33904b = new tf5();

    /* JADX INFO: renamed from: e */
    public final q42 f33907e = ae8.m271b(new C0574pg(this, (byte) 0));

    /* JADX INFO: renamed from: f */
    public final gy5 f33908f = new gy5(Float.NaN);

    public C0723tg(Object obj) {
        this.f33905c = i15.m4847q(obj);
        this.f33906d = i15.m4847q(obj);
        new h90(0);
        sd8.m9761h().mo2857g();
        ap5.f1442a.getClass();
        this.f33909g = new gy5(0.0f);
        this.f33910h = i15.m4847q(null);
        this.f33911i = i15.m4847q(new i02(wn2.f38991i, new float[0]));
        this.f33912j = new C0686sg(this);
    }

    /* JADX INFO: renamed from: b */
    public static Object m10297b(C0723tg c0723tg, n83 n83Var, pn1 pn1Var) {
        tf5 tf5Var = c0723tg.f33904b;
        C0007a6 c0007a6 = new C0007a6(c0723tg, n83Var, null, (byte) 1);
        tf5Var.getClass();
        Object objM5370t = iz1.m5370t(new cd0(nf5.f23753i, tf5Var, c0007a6, null), pn1Var);
        return objM5370t == ap1.f1423i ? objM5370t : dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m10298a(d98 d98Var, nf5 nf5Var, o83 o83Var, nn1 nn1Var) {
        C0611qg c0611qg;
        if (nn1Var instanceof C0611qg) {
            c0611qg = (C0611qg) nn1Var;
            int i = c0611qg.f28726n;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0611qg.f28726n = i - Integer.MIN_VALUE;
            } else {
                c0611qg = new C0611qg(this, nn1Var);
            }
        } else {
            c0611qg = new C0611qg(this, nn1Var);
        }
        Object obj = c0611qg.f28724l;
        int i2 = c0611qg.f28726n;
        ky5 ky5Var = this.f33910h;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                if (m10299c().m4810c(d98Var)) {
                    tf5 tf5Var = this.f33904b;
                    C0649rg c0649rg = new C0649rg(this, d98Var, o83Var, null, (byte) 0);
                    c0611qg.f28726n = 1;
                    tf5Var.getClass();
                    Object objM5370t = iz1.m5370t(new cd0(nf5Var, tf5Var, c0649rg, null), c0611qg);
                    ap1 ap1Var = ap1.f1423i;
                    if (objM5370t == ap1Var) {
                        return ap1Var;
                    }
                } else if (((Boolean) this.f33903a.mo37c(d98Var)).booleanValue()) {
                    this.f33906d.setValue(d98Var);
                    this.f33905c.setValue(d98Var);
                }
                return dc9.f5870a;
            }
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            ky5Var.setValue(null);
            return dc9.f5870a;
        } catch (Throwable th) {
            ky5Var.setValue(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final i02 m10299c() {
        return (i02) this.f33911i.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final float m10300d(float f) {
        gy5 gy5Var = this.f33908f;
        return nv4.m7751j((Float.isNaN(gy5Var.m4324h()) ? 0.0f : gy5Var.m4324h()) + f, m10299c().m4812e(), m10299c().m4811d());
    }

    /* JADX INFO: renamed from: e */
    public final float m10301e() {
        gy5 gy5Var = this.f33908f;
        if (Float.isNaN(gy5Var.m4324h())) {
            vy3.m11159c("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return gy5Var.m4324h();
    }

    /* JADX INFO: renamed from: f */
    public final void m10302f(i02 i02Var, Object obj) {
        if (z14.m12812k(m10299c(), i02Var)) {
            return;
        }
        this.f33911i.setValue(i02Var);
        tf5 tf5Var = this.f33904b;
        xf5 xf5Var = tf5Var.f33893b;
        xf5 xf5Var2 = tf5Var.f33893b;
        boolean zM12124e = xf5Var.m12124e();
        ky5 ky5Var = this.f33910h;
        if (zM12124e) {
            try {
                C0686sg c0686sg = this.f33912j;
                float fM4813f = m10299c().m4813f(obj);
                if (!Float.isNaN(fM4813f)) {
                    c0686sg.m9784a(fM4813f, 0.0f);
                    ky5Var.setValue(null);
                }
                this.f33905c.setValue(obj);
                this.f33906d.setValue(obj);
                xf5Var2.mo11013g(null);
            } catch (Throwable th) {
                xf5Var2.mo11013g(null);
                throw th;
            }
        }
        if (zM12124e) {
            return;
        }
        ky5Var.setValue(obj);
    }
}
