package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hq5 {

    /* JADX INFO: renamed from: a */
    public final zo1 f13206a;

    /* JADX INFO: renamed from: b */
    public final v84 f13207b;

    /* JADX INFO: renamed from: c */
    public final g84 f13208c;

    /* JADX INFO: renamed from: d */
    public final g84 f13209d;

    /* JADX INFO: renamed from: e */
    public final zj5 f13210e;

    /* JADX INFO: renamed from: f */
    public final mg8 f13211f;

    /* JADX INFO: renamed from: g */
    public final se7 f13212g;

    /* JADX INFO: renamed from: h */
    public fq5 f13213h;

    /* JADX INFO: renamed from: i */
    public boolean f13214i;

    /* JADX INFO: renamed from: j */
    public boolean f13215j;

    /* JADX INFO: renamed from: k */
    public long f13216k;

    /* JADX INFO: renamed from: l */
    public xf8 f13217l;

    /* JADX INFO: renamed from: m */
    public xf8 f13218m;

    /* JADX INFO: renamed from: n */
    public long f13219n;

    /* JADX INFO: renamed from: o */
    public long f13220o;

    public hq5(zo1 zo1Var, v84 v84Var, g84 g84Var, g84 g84Var2, zj5 zj5Var) {
        zo1Var.getClass();
        this.f13206a = zo1Var;
        this.f13207b = v84Var;
        this.f13208c = g84Var;
        this.f13209d = g84Var2;
        this.f13210e = zj5Var;
        mg8 mg8VarM51e = a25.m51e(new iq5(127, null));
        this.f13211f = mg8VarM51e;
        this.f13212g = ni0.m7572t(mg8VarM51e);
        this.f13213h = m4659b();
        this.f13220o = -1L;
    }

    /* JADX INFO: renamed from: a */
    public final void m4658a() {
        this.f13216k++;
        xf8 xf8Var = this.f13217l;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f13217l = null;
    }

    /* JADX INFO: renamed from: b */
    public final fq5 m4659b() {
        String str = (String) this.f13208c.mo240b();
        if (str == null) {
            return null;
        }
        if (nl8.m7654p0(str)) {
            str = null;
        }
        if (str != null) {
            return new fq5(((Number) this.f13209d.mo240b()).longValue(), str);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4660c() {
        return !this.f13215j && this.f13214i && this.f13213h != null && z14.m12812k(m4659b(), this.f13213h);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00b0 -> B:27:0x00d2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00c4 -> B:26:0x00cc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0177 -> B:53:0x0183). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: d */
    public final java.lang.Object m4661d(p000.j39 r21, p000.d54 r22, p000.yh2 r23, p000.pn1 r24) {
        /*
            Method dump skipped, instruction units count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hq5.m4661d(j39, d54, yh2, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: e */
    public final void m4662e(boolean z) {
        fq5 fq5Var;
        if (this.f13215j || !this.f13214i) {
            return;
        }
        xf8 xf8Var = this.f13217l;
        if ((xf8Var == null || !xf8Var.mo892g()) && m4664g() && (fq5Var = this.f13213h) != null) {
            this.f13219n = ((Number) this.f13210e.mo240b()).longValue();
            long j = this.f13216k + 1;
            this.f13216k = j;
            mg8 mg8Var = this.f13211f;
            mg8Var.m7181m(null, iq5.m5237a((iq5) mg8Var.getValue(), null, null, z, null, null, null, null, 123));
            xf8 xf8VarM2776G = e65.m2776G(this.f13206a, null, cp1.f4895j, new C0082c5(this, fq5Var, j, (nn1) null, (byte) 16), 1);
            this.f13217l = xf8VarM2776G;
            xf8VarM2776G.start();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4663f(boolean z) {
        if (this.f13215j || this.f13214i == z) {
            return;
        }
        this.f13214i = z;
        mg8 mg8Var = this.f13211f;
        if (z) {
            m4664g();
            m4662e(((iq5) mg8Var.getValue()).f15026a.isEmpty() && ((iq5) mg8Var.getValue()).f15027b.isEmpty());
            this.f13218m = e65.m2776G(this.f13206a, null, null, new hi4(this, (nn1) null, (byte) 1), 3);
        } else {
            xf8 xf8Var = this.f13218m;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            this.f13218m = null;
            m4658a();
            mg8Var.m7181m(null, iq5.m5237a((iq5) mg8Var.getValue(), null, null, false, null, null, null, null, 123));
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m4664g() {
        fq5 fq5VarM4659b = m4659b();
        boolean zM12812k = z14.m12812k(this.f13213h, fq5VarM4659b);
        sk5 sk5Var = sk5.f32500i;
        mg8 mg8Var = this.f13211f;
        if (!zM12812k) {
            m4658a();
            this.f13220o = -1L;
            this.f13213h = fq5VarM4659b;
            if (fq5VarM4659b != null) {
                sk5Var = null;
            }
            iq5 iq5Var = new iq5(119, sk5Var);
            mg8Var.getClass();
            mg8Var.m7181m(null, iq5Var);
        } else if (fq5VarM4659b == null && !z14.m12812k(((iq5) mg8Var.getValue()).f15029d, sk5Var)) {
            mg8Var.m7181m(null, new iq5(119, sk5Var));
        }
        return fq5VarM4659b != null;
    }
}
