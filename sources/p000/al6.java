package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class al6 {

    /* JADX INFO: renamed from: a */
    public final zo1 f1023a;

    /* JADX INFO: renamed from: b */
    public final zh6 f1024b;

    /* JADX INFO: renamed from: c */
    public final g84 f1025c;

    /* JADX INFO: renamed from: d */
    public final g84 f1026d;

    /* JADX INFO: renamed from: e */
    public final mg8 f1027e;

    /* JADX INFO: renamed from: f */
    public final se7 f1028f;

    /* JADX INFO: renamed from: g */
    public zk6 f1029g;

    /* JADX INFO: renamed from: h */
    public String f1030h;

    /* JADX INFO: renamed from: i */
    public xf8 f1031i;

    /* JADX INFO: renamed from: j */
    public long f1032j;

    /* JADX INFO: renamed from: k */
    public boolean f1033k;

    public al6(zo1 zo1Var, zh6 zh6Var, g84 g84Var, g84 g84Var2) {
        zo1Var.getClass();
        this.f1023a = zo1Var;
        this.f1024b = zh6Var;
        this.f1025c = g84Var;
        this.f1026d = g84Var2;
        mg8 mg8VarM51e = a25.m51e(new bl6(null, null, 7));
        this.f1027e = mg8VarM51e;
        this.f1028f = ni0.m7572t(mg8VarM51e);
    }

    /* JADX INFO: renamed from: a */
    public final zk6 m375a() {
        String strM5004m = this.f1025c.f10697j.m5004m();
        if (strM5004m != null) {
            return new zk6(((Number) this.f1026d.mo240b()).longValue(), strM5004m);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m376b() {
        this.f1032j++;
        xf8 xf8Var = this.f1031i;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f1031i = null;
        this.f1030h = null;
        this.f1027e.m7181m(null, new bl6(null, sk5.f32500i, 2));
    }

    /* JADX INFO: renamed from: c */
    public final void m377c(String str) {
        zk6 zk6Var;
        str.getClass();
        if (this.f1033k) {
            return;
        }
        xf8 xf8Var = this.f1031i;
        if (xf8Var == null || !xf8Var.mo892g()) {
            zk6 zk6VarM375a = m375a();
            if (zk6VarM375a == null || !((zk6Var = this.f1029g) == null || zk6Var.equals(zk6VarM375a))) {
                m376b();
                return;
            }
            this.f1029g = zk6VarM375a;
            this.f1030h = str;
            long j = 1 + this.f1032j;
            this.f1032j = j;
            this.f1027e.m7181m(null, new bl6(null, null, 7));
            xf8 xf8VarM2776G = e65.m2776G(this.f1023a, null, cp1.f4895j, new C0572pe((Object) this, (Object) str, (Object) zk6VarM375a, j, (nn1) null, (byte) 15), 1);
            this.f1031i = xf8VarM2776G;
            xf8VarM2776G.start();
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m378d(zk6 zk6Var, long j) {
        if (this.f1033k || this.f1032j != j || !z14.m12812k(this.f1029g, zk6Var)) {
            return false;
        }
        if (z14.m12812k(m375a(), zk6Var)) {
            return true;
        }
        m376b();
        return false;
    }
}
