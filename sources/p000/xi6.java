package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xi6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40377i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f40378j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f40379k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f40380l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f40381m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f40382n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f40383o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f40384p;

    public /* synthetic */ xi6(w73 w73Var, w73 w73Var2, dd3 dd3Var, m83 m83Var, long j, w73 w73Var3, m83 m83Var2) {
        this.f40379k = w73Var;
        this.f40380l = w73Var2;
        this.f40381m = dd3Var;
        this.f40382n = m83Var;
        this.f40378j = j;
        this.f40383o = w73Var3;
        this.f40384p = m83Var2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x013c  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        long j;
        byte b = this.f40377i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f40384p;
        Object obj3 = this.f40383o;
        long j2 = this.f40378j;
        Object obj4 = this.f40382n;
        Object obj5 = this.f40381m;
        Object obj6 = this.f40380l;
        Object obj7 = this.f40379k;
        switch (b) {
            case 0:
                bj6 bj6Var = (bj6) obj7;
                j39 j39Var = (j39) obj5;
                bk7 bk7Var = (bk7) obj4;
                bk7 bk7Var2 = (bk7) obj3;
                bk7 bk7Var3 = (bk7) obj2;
                fg5 fg5Var = (fg5) obj;
                boolean zM1193b = bj6Var.m1193b((ni6) obj6, j2);
                mg8 mg8Var = bj6Var.f2752p;
                if (zM1193b && !((uj6) mg8Var.getValue()).f35794o && z14.m12812k(((uj6) mg8Var.getValue()).f35789j, j39Var)) {
                    long j3 = fg5Var.f9359a;
                    if (j3 < 0) {
                        j3 = 0;
                    }
                    long jMax = Math.max(bk7Var.f2804i, j3);
                    bk7Var2.f2804i = (jMax - bk7Var.f2804i) + bk7Var2.f2804i;
                    bk7Var.f2804i = jMax;
                    long jLongValue = ((Number) bj6Var.f2743g.mo240b()).longValue();
                    long j4 = jLongValue - bk7Var3.f2804i;
                    uj6 uj6Var = (uj6) mg8Var.getValue();
                    long j5 = uj6Var.f35792m;
                    long j6 = j3;
                    if (j4 >= 1000) {
                        long j7 = bk7Var2.f2804i;
                        if (j7 > 0) {
                            long j8 = (long) ((j7 * 1000.0d) / j4);
                            j5 = j8 < 1 ? 1L : j8;
                            bk7Var3.f2804i = jLongValue;
                            j = 0;
                            bk7Var2.f2804i = 0L;
                        } else {
                            j = 0;
                        }
                    } else {
                        j = 0;
                    }
                    long j9 = j5;
                    long j10 = fg5Var.f9360b;
                    mg8Var.m7181m(null, uj6.m10725a(uj6Var, false, null, null, null, null, false, 0, 0, null, j6, j10 < j ? j : j10, j9, null, false, null, null, 254975));
                }
                return dc9Var;
            default:
                dd3 dd3Var = (dd3) obj5;
                m83 m83Var = (m83) obj4;
                w73 w73Var = (w73) obj3;
                m83 m83Var2 = (m83) obj2;
                ve4 ve4Var = (ve4) obj;
                ve4Var.getClass();
                a71 a71Var = ve4Var.f36969i;
                ((w73) obj7).mo240b();
                float fM7751j = nv4.m7751j(((Number) ((w73) obj6).mo240b()).floatValue(), 0.0f, 1.0f);
                if (fM7751j > 0.0f) {
                    md2.m7141L0(ve4Var, dd3Var, new v05(ve4Var, (byte) 2));
                    b04.m781s(ve4Var, dd3Var);
                    m83Var.mo5o(ve4Var, Float.valueOf(fM7751j));
                    int i = (int) (j2 & 4294967295L);
                    float fM7751j2 = nv4.m7751j(Float.intBitsToFloat(i) - ((Number) w73Var.mo240b()).floatValue(), 0.0f, Float.intBitsToFloat(i));
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (a71Var.mo7155h() >> 32));
                    oa1 oa1Var = a71Var.f301j;
                    long jM7889E = oa1Var.m7889E();
                    oa1Var.m7923v().mo9341i();
                    try {
                        ((ct7) oa1Var.f25076j).m2114d(0.0f, 0.0f, fIntBitsToFloat, fM7751j2, 1);
                        m83Var2.mo5o(ve4Var, Float.valueOf(fM7751j));
                    } finally {
                        ov6.m8194v(oa1Var, jM7889E);
                    }
                } else {
                    ve4Var.m11009a();
                }
                return dc9Var;
        }
    }

    public /* synthetic */ xi6(bj6 bj6Var, ni6 ni6Var, long j, j39 j39Var, bk7 bk7Var, bk7 bk7Var2, bk7 bk7Var3) {
        this.f40379k = bj6Var;
        this.f40380l = ni6Var;
        this.f40378j = j;
        this.f40381m = j39Var;
        this.f40382n = bk7Var;
        this.f40383o = bk7Var2;
        this.f40384p = bk7Var3;
    }
}
