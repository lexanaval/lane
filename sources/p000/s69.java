package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s69 {

    /* JADX INFO: renamed from: a */
    public final zo1 f31701a;

    /* JADX INFO: renamed from: b */
    public final String f31702b;

    /* JADX INFO: renamed from: c */
    public final C0934z5 f31703c;

    /* JADX INFO: renamed from: d */
    public final cm7 f31704d;

    /* JADX INFO: renamed from: e */
    public final mg8 f31705e;

    /* JADX INFO: renamed from: f */
    public final se7 f31706f;

    /* JADX INFO: renamed from: g */
    public boolean f31707g;

    /* JADX INFO: renamed from: h */
    public boolean f31708h;

    /* JADX INFO: renamed from: i */
    public long f31709i;

    /* JADX INFO: renamed from: j */
    public xf8 f31710j;

    public s69(zo1 zo1Var, String str, C0934z5 c0934z5, cm7 cm7Var) {
        zo1Var.getClass();
        str.getClass();
        this.f31701a = zo1Var;
        this.f31702b = str;
        this.f31703c = c0934z5;
        this.f31704d = cm7Var;
        boolean z = false;
        mg8 mg8VarM51e = a25.m51e(new t69(31, null, z, z));
        this.f31705e = mg8VarM51e;
        this.f31706f = ni0.m7572t(mg8VarM51e);
    }

    /* JADX INFO: renamed from: c */
    public static String m9640c(uk5 uk5Var, boolean z, boolean z2) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21272E8, new Object[0]);
        }
        if (z) {
            return jd4.m5641b(mc4.f21888t1, new Object[0]);
        }
        return z2 ? jd4.m5641b(mc4.f21858r3, new Object[0]) : jd4.m5641b(mc4.f21699h1, new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m9641a(long j) {
        return this.f31707g && !this.f31708h && this.f31709i == j;
    }

    /* JADX INFO: renamed from: b */
    public final void m9642b() {
        this.f31709i++;
        xf8 xf8Var = this.f31710j;
        String str = null;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f31710j = null;
        boolean z = false;
        this.f31705e.m7181m(null, new t69(31, str, z, z));
    }

    /* JADX INFO: renamed from: d */
    public final void m9643d() {
        if (!this.f31707g || this.f31708h || nl8.m7654p0(this.f31702b) || this.f31710j != null) {
            return;
        }
        long j = this.f31709i;
        boolean z = false;
        this.f31705e.m7181m(null, new t69(27, null, z, z));
        xf8 xf8VarM2776G = e65.m2776G(this.f31701a, null, cp1.f4895j, new C0121d5(this, j, 0 == true ? 1 : 0, (byte) 11), 1);
        this.f31710j = xf8VarM2776G;
        xf8VarM2776G.start();
    }
}
