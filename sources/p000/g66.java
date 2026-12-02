package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g66 {

    /* JADX INFO: renamed from: a */
    public final zo1 f10601a;

    /* JADX INFO: renamed from: b */
    public final dj9 f10602b;

    /* JADX INFO: renamed from: c */
    public final long f10603c;

    /* JADX INFO: renamed from: d */
    public final qw4 f10604d;

    /* JADX INFO: renamed from: e */
    public final yh2 f10605e;

    /* JADX INFO: renamed from: f */
    public final C0961zw f10606f;

    /* JADX INFO: renamed from: g */
    public final C0961zw f10607g;

    /* JADX INFO: renamed from: h */
    public final yh2 f10608h;

    /* JADX INFO: renamed from: i */
    public final gf3 f10609i;

    /* JADX INFO: renamed from: j */
    public final w73 f10610j;

    /* JADX INFO: renamed from: k */
    public final mw4 f10611k;

    /* JADX INFO: renamed from: l */
    public final mg8 f10612l;

    /* JADX INFO: renamed from: m */
    public final g00 f10613m;

    /* JADX INFO: renamed from: n */
    public String f10614n;

    /* JADX INFO: renamed from: o */
    public k66 f10615o;

    /* JADX INFO: renamed from: p */
    public boolean f10616p;

    /* JADX INFO: renamed from: q */
    public String f10617q;

    /* JADX INFO: renamed from: r */
    public boolean f10618r;

    /* JADX INFO: renamed from: s */
    public boolean f10619s;

    /* JADX INFO: renamed from: t */
    public boolean f10620t;

    /* JADX INFO: renamed from: u */
    public Long f10621u;

    /* JADX INFO: renamed from: v */
    public long f10622v;

    /* JADX INFO: renamed from: w */
    public boolean f10623w;

    /* JADX INFO: renamed from: x */
    public xf8 f10624x;

    /* JADX INFO: renamed from: y */
    public xf8 f10625y;

    /* JADX INFO: renamed from: z */
    public xf8 f10626z;

    public g66(zo1 zo1Var, dj9 dj9Var, long j, qw4 qw4Var, yh2 yh2Var, C0961zw c0961zw, C0961zw c0961zw2, yh2 yh2Var2, gf3 gf3Var, w73 w73Var, mw4 mw4Var) {
        zo1Var.getClass();
        gf3Var.getClass();
        w73Var.getClass();
        this.f10601a = zo1Var;
        this.f10602b = dj9Var;
        this.f10603c = j;
        this.f10604d = qw4Var;
        this.f10605e = yh2Var;
        this.f10606f = c0961zw;
        this.f10607g = c0961zw2;
        this.f10608h = yh2Var2;
        this.f10609i = gf3Var;
        this.f10610j = w73Var;
        this.f10611k = mw4Var;
        this.f10612l = a25.m51e(yh2Var.mo240b());
        this.f10613m = new g00();
        this.f10614n = dj9Var.f6261a;
    }

    /* JADX INFO: renamed from: a */
    public final void m3942a() {
        if (this.f10618r || this.f10621u != null) {
            m3943b();
            return;
        }
        this.f10617q = f95.m3330B().toString();
        this.f10615o = null;
        this.f10616p = false;
        m3946e();
    }

    /* JADX INFO: renamed from: b */
    public final void m3943b() {
        this.f10623w = true;
        this.f10613m.clear();
        xf8 xf8Var = this.f10625y;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = this.f10624x;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        xf8 xf8Var3 = this.f10626z;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3944c() {
        if (m3945d()) {
            Boolean bool = (Boolean) this.f10605e.mo240b();
            boolean zBooleanValue = bool.booleanValue();
            mg8 mg8Var = this.f10612l;
            if (((Boolean) mg8Var.getValue()).booleanValue() != zBooleanValue) {
                m3946e();
                xf8 xf8Var = this.f10625y;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                mg8Var.m7181m(null, bool);
                if (zBooleanValue) {
                    m3953l();
                } else if (this.f10621u != null) {
                    m3943b();
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3945d() {
        if (!this.f10623w) {
            dj9 dj9Var = this.f10602b;
            if (!dj9Var.f6263c || nl8.m7654p0(this.f10614n) || !((Boolean) this.f10604d.mo240b()).booleanValue() || !dj9Var.m2411a(((Number) this.f10610j.mo240b()).longValue())) {
                m3943b();
            }
        }
        return !this.f10623w;
    }

    /* JADX INFO: renamed from: e */
    public final void m3946e() {
        this.f10613m.clear();
        this.f10619s = true;
    }

    /* JADX INFO: renamed from: f */
    public final void m3947f(a66 a66Var, long j) {
        xf8 xf8Var = this.f10625y;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        if (!((Boolean) this.f10612l.getValue()).booleanValue() || this.f10623w) {
            return;
        }
        g00 g00Var = this.f10613m;
        if (g00Var.f10289k >= 16) {
            m3946e();
        }
        if (!this.f10619s) {
            g00Var.addLast(new b66(a66Var, j));
        }
        m3953l();
    }

    /* JADX INFO: renamed from: g */
    public final void m3948g(long j, boolean z) {
        if (this.f10623w || this.f10621u != null) {
            return;
        }
        m3944c();
        if (this.f10623w || this.f10620t == z) {
            return;
        }
        this.f10620t = z;
        m3947f(z ? a66.f259m : a66.f258l, j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00a6 -> B:18:0x0049). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x018e -> B:93:0x018f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:19:0x004d
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: h */
    public final java.lang.Object m3949h(p000.pn1 r26) {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.g66.m3949h(pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m3950i(String str, pn1 pn1Var) {
        e66 e66Var;
        g66 g66Var;
        String str2;
        if (pn1Var instanceof e66) {
            e66Var = (e66) pn1Var;
            int i = e66Var.f7212o;
            if ((i & Integer.MIN_VALUE) != 0) {
                e66Var.f7212o = i - Integer.MIN_VALUE;
            } else {
                e66Var = new e66(this, pn1Var);
            }
        } else {
            e66Var = new e66(this, pn1Var);
        }
        Object objM3951j = e66Var.f7210m;
        int i2 = e66Var.f7212o;
        nn1 nn1Var = null;
        if (i2 == 0) {
            yy4.m12769w(objM3951j);
            String str3 = this.f10614n;
            t66 t66Var = new t66(null);
            zj5 zj5Var = new zj5(this, (byte) 13);
            g66Var = this;
            C0649rg c0649rg = new C0649rg(g66Var, str3, str, nn1Var, (byte) 11);
            e66Var.f7209l = str3;
            e66Var.f7212o = 1;
            objM3951j = g66Var.m3951j(t66Var, zj5Var, c0649rg, e66Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM3951j == ap1Var) {
                return ap1Var;
            }
            str2 = str3;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = e66Var.f7209l;
            yy4.m12769w(objM3951j);
            g66Var = this;
        }
        u66 u66Var = (u66) objM3951j;
        if (u66Var == null) {
            return Boolean.FALSE;
        }
        if (g66Var.f10621u != null) {
            return Boolean.FALSE;
        }
        if (u66Var instanceof s66) {
            String str4 = ((s66) u66Var).f31691a;
            if (!nl8.m7654p0(str4) && !str4.equals(str2)) {
                g66Var.f10617q = null;
                g66Var.f10614n = str4;
                g66Var.f10618r = true;
                g66Var.f10611k.mo37c(str4);
                g66Var.m3946e();
                return Boolean.TRUE;
            }
        }
        g66Var.m3943b();
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0170  */
    /* JADX WARN: Code duplicated, block: B:56:0x0174  */
    /* JADX WARN: Code duplicated, block: B:62:0x0199  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:75:0x0208  */
    /* JADX WARN: Code duplicated, block: B:78:0x0215  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r18v13, types: [long] */
    /* JADX WARN: Type inference failed for: r18v16 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0208 -> B:76:0x020d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:24:0x009e
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: j */
    public final java.lang.Object m3951j(p000.b76 r30, p000.w73 r31, p000.y73 r32, p000.pn1 r33) {
        /*
            Method dump skipped, instruction units count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.g66.m3951j(b76, w73, y73, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: k */
    public final void m3952k(long j) {
        xf8 xf8Var;
        if (this.f10623w || this.f10621u != null) {
            return;
        }
        m3944c();
        if (this.f10615o != null || this.f10620t || ((xf8Var = this.f10624x) != null && xf8Var.mo892g())) {
            m3947f(a66.f260n, j);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m3953l() {
        if (this.f10623w || !((Boolean) this.f10612l.getValue()).booleanValue()) {
            return;
        }
        xf8 xf8Var = this.f10624x;
        if (xf8Var == null || !xf8Var.mo892g()) {
            xf8 xf8VarM2776G = e65.m2776G(this.f10601a, null, cp1.f4895j, new c66(this, null, (byte) 2), 1);
            this.f10624x = xf8VarM2776G;
            xf8VarM2776G.start();
        }
    }
}
