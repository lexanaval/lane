package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ff8 implements InterfaceC0550ot {

    /* JADX INFO: renamed from: a */
    public final dw8 f9316a;

    /* JADX INFO: renamed from: b */
    public final long f9317b;

    /* JADX INFO: renamed from: c */
    public final p13 f9318c;

    /* JADX INFO: renamed from: d */
    public final j13 f9319d;

    /* JADX INFO: renamed from: e */
    public final k13 f9320e;

    /* JADX INFO: renamed from: f */
    public final k03 f9321f;

    /* JADX INFO: renamed from: g */
    public final String f9322g;

    /* JADX INFO: renamed from: h */
    public final long f9323h;

    /* JADX INFO: renamed from: i */
    public final kv0 f9324i;

    /* JADX INFO: renamed from: j */
    public final ew8 f9325j;

    /* JADX INFO: renamed from: k */
    public final bt4 f9326k;

    /* JADX INFO: renamed from: l */
    public final long f9327l;

    /* JADX INFO: renamed from: m */
    public final ms8 f9328m;

    /* JADX INFO: renamed from: n */
    public final g78 f9329n;

    /* JADX INFO: renamed from: o */
    public final c56 f9330o;

    /* JADX INFO: renamed from: p */
    public final nd2 f9331p;

    public ff8(long j, long j2, p13 p13Var, j13 j13Var, k13 k13Var, k03 k03Var, String str, long j3, kv0 kv0Var, ew8 ew8Var, bt4 bt4Var, long j4, ms8 ms8Var, g78 g78Var, int i) {
        this((i & 1) != 0 ? bc1.f2455i : j, (i & 2) != 0 ? rx8.f31290c : j2, (i & 4) != 0 ? null : p13Var, (i & 8) != 0 ? null : j13Var, (i & 16) != 0 ? null : k13Var, (i & 32) != 0 ? null : k03Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? rx8.f31290c : j3, (i & 256) != 0 ? null : kv0Var, (i & 512) != 0 ? null : ew8Var, (i & 1024) != 0 ? null : bt4Var, (i & 2048) != 0 ? bc1.f2455i : j4, (i & 4096) != 0 ? null : ms8Var, (i & 8192) != 0 ? null : g78Var, (c56) null, (nd2) null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3497a(ff8 ff8Var) {
        if (this == ff8Var) {
            return true;
        }
        if (!rx8.m9444a(this.f9317b, ff8Var.f9317b) || !z14.m12812k(this.f9318c, ff8Var.f9318c) || !z14.m12812k(this.f9319d, ff8Var.f9319d) || !z14.m12812k(this.f9320e, ff8Var.f9320e) || !z14.m12812k(this.f9321f, ff8Var.f9321f) || !z14.m12812k(this.f9322g, ff8Var.f9322g) || !rx8.m9444a(this.f9323h, ff8Var.f9323h) || !z14.m12812k(this.f9324i, ff8Var.f9324i) || !z14.m12812k(this.f9325j, ff8Var.f9325j) || !z14.m12812k(this.f9326k, ff8Var.f9326k)) {
            return false;
        }
        long j = ff8Var.f9327l;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f9327l, j) && z14.m12812k(this.f9330o, ff8Var.f9330o);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3498b(ff8 ff8Var) {
        return z14.m12812k(this.f9316a, ff8Var.f9316a) && z14.m12812k(this.f9328m, ff8Var.f9328m) && z14.m12812k(this.f9329n, ff8Var.f9329n) && z14.m12812k(this.f9331p, ff8Var.f9331p);
    }

    /* JADX INFO: renamed from: c */
    public final ff8 m3499c(ff8 ff8Var) {
        if (ff8Var == null) {
            return this;
        }
        dw8 dw8Var = ff8Var.f9316a;
        return gf8.m4086a(this, dw8Var.mo2154b(), dw8Var.mo2155c(), dw8Var.mo2153a(), ff8Var.f9317b, ff8Var.f9318c, ff8Var.f9319d, ff8Var.f9320e, ff8Var.f9321f, ff8Var.f9322g, ff8Var.f9323h, ff8Var.f9324i, ff8Var.f9325j, ff8Var.f9326k, ff8Var.f9327l, ff8Var.f9328m, ff8Var.f9329n, ff8Var.f9330o, ff8Var.f9331p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ff8)) {
            return false;
        }
        ff8 ff8Var = (ff8) obj;
        return m3497a(ff8Var) && m3498b(ff8Var);
    }

    public final int hashCode() {
        dw8 dw8Var = this.f9316a;
        long jMo2154b = dw8Var.mo2154b();
        int i = bc1.f2456j;
        int iHashCode = Long.hashCode(jMo2154b) * 31;
        o01 o01VarMo2155c = dw8Var.mo2155c();
        int iHashCode2 = (Float.hashCode(dw8Var.mo2153a()) + ((iHashCode + (o01VarMo2155c != null ? o01VarMo2155c.hashCode() : 0)) * 31)) * 31;
        sx8[] sx8VarArr = rx8.f31289b;
        int iM10161d = tc5.m10161d(iHashCode2, 31, this.f9317b);
        p13 p13Var = this.f9318c;
        int i2 = (iM10161d + (p13Var != null ? p13Var.f26607i : 0)) * 31;
        j13 j13Var = this.f9319d;
        int iHashCode3 = (i2 + (j13Var != null ? Integer.hashCode(j13Var.f15492a) : 0)) * 31;
        k13 k13Var = this.f9320e;
        int iHashCode4 = (iHashCode3 + (k13Var != null ? Integer.hashCode(k13Var.f17131a) : 0)) * 31;
        k03 k03Var = this.f9321f;
        int iHashCode5 = (iHashCode4 + (k03Var != null ? k03Var.hashCode() : 0)) * 31;
        String str = this.f9322g;
        int iM10161d2 = tc5.m10161d((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f9323h);
        kv0 kv0Var = this.f9324i;
        int iHashCode6 = (iM10161d2 + (kv0Var != null ? Float.hashCode(kv0Var.f18612a) : 0)) * 31;
        ew8 ew8Var = this.f9325j;
        int iHashCode7 = (iHashCode6 + (ew8Var != null ? ew8Var.hashCode() : 0)) * 31;
        bt4 bt4Var = this.f9326k;
        int iM10161d3 = tc5.m10161d((iHashCode7 + (bt4Var != null ? bt4Var.f3228i.hashCode() : 0)) * 31, 31, this.f9327l);
        ms8 ms8Var = this.f9328m;
        int i3 = (iM10161d3 + (ms8Var != null ? ms8Var.f22730a : 0)) * 31;
        g78 g78Var = this.f9329n;
        int iHashCode8 = (i3 + (g78Var != null ? g78Var.hashCode() : 0)) * 31;
        c56 c56Var = this.f9330o;
        int iHashCode9 = (iHashCode8 + (c56Var != null ? c56Var.hashCode() : 0)) * 31;
        nd2 nd2Var = this.f9331p;
        return iHashCode9 + (nd2Var != null ? nd2Var.hashCode() : 0);
    }

    public final String toString() {
        dw8 dw8Var = this.f9316a;
        String strM1011i = bc1.m1011i(dw8Var.mo2154b());
        o01 o01VarMo2155c = dw8Var.mo2155c();
        float fMo2153a = dw8Var.mo2153a();
        String strM9448e = rx8.m9448e(this.f9317b);
        String strM9448e2 = rx8.m9448e(this.f9323h);
        String strM1011i2 = bc1.m1011i(this.f9327l);
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        sb.append(strM1011i);
        sb.append(", brush=");
        sb.append(o01VarMo2155c);
        sb.append(", alpha=");
        sb.append(fMo2153a);
        sb.append(", fontSize=");
        sb.append(strM9448e);
        sb.append(", fontWeight=");
        sb.append(this.f9318c);
        sb.append(", fontStyle=");
        sb.append(this.f9319d);
        sb.append(", fontSynthesis=");
        sb.append(this.f9320e);
        sb.append(", fontFamily=");
        sb.append(this.f9321f);
        sb.append(", fontFeatureSettings=");
        ml1.m7235w(sb, this.f9322g, ", letterSpacing=", strM9448e2, ", baselineShift=");
        sb.append(this.f9324i);
        sb.append(", textGeometricTransform=");
        sb.append(this.f9325j);
        sb.append(", localeList=");
        sb.append(this.f9326k);
        sb.append(", background=");
        sb.append(strM1011i2);
        sb.append(", textDecoration=");
        sb.append(this.f9328m);
        sb.append(", shadow=");
        sb.append(this.f9329n);
        sb.append(", platformStyle=");
        sb.append(this.f9330o);
        sb.append(", drawStyle=");
        sb.append(this.f9331p);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ff8(o01 o01Var) {
        long j = rx8.f31290c;
        this(o01Var, Float.NaN, j, null, null, null, null, null, j, null, null, null, bc1.f2455i, null, null, null, null);
    }

    public ff8(o01 o01Var, float f, long j, p13 p13Var, j13 j13Var, k13 k13Var, k03 k03Var, String str, long j2, kv0 kv0Var, ew8 ew8Var, bt4 bt4Var, long j3, ms8 ms8Var, g78 g78Var, c56 c56Var, nd2 nd2Var) {
        dw8 q01Var = cw8.f5219a;
        if (o01Var != null) {
            if (o01Var instanceof te8) {
                long jM3770p0 = fy4.m3770p0(f, ((te8) o01Var).f33868a);
                if (jM3770p0 != 16) {
                    q01Var = new uc1(jM3770p0);
                }
            } else {
                if (!(o01Var instanceof d78)) {
                    fr2.m3615n();
                    throw null;
                }
                q01Var = new q01((d78) o01Var, f);
            }
        }
        this(q01Var, j, p13Var, j13Var, k13Var, k03Var, str, j2, kv0Var, ew8Var, bt4Var, j3, ms8Var, g78Var, c56Var, nd2Var);
    }

    public ff8(dw8 dw8Var, long j, p13 p13Var, j13 j13Var, k13 k13Var, k03 k03Var, String str, long j2, kv0 kv0Var, ew8 ew8Var, bt4 bt4Var, long j3, ms8 ms8Var, g78 g78Var, c56 c56Var, nd2 nd2Var) {
        this.f9316a = dw8Var;
        this.f9317b = j;
        this.f9318c = p13Var;
        this.f9319d = j13Var;
        this.f9320e = k13Var;
        this.f9321f = k03Var;
        this.f9322g = str;
        this.f9323h = j2;
        this.f9324i = kv0Var;
        this.f9325j = ew8Var;
        this.f9326k = bt4Var;
        this.f9327l = j3;
        this.f9328m = ms8Var;
        this.f9329n = g78Var;
        this.f9330o = c56Var;
        this.f9331p = nd2Var;
    }

    public ff8(long j, long j2, p13 p13Var, j13 j13Var, k13 k13Var, k03 k03Var, String str, long j3, kv0 kv0Var, ew8 ew8Var, bt4 bt4Var, long j4, ms8 ms8Var, g78 g78Var, c56 c56Var, nd2 nd2Var) {
        dw8 uc1Var;
        if (j != 16) {
            uc1Var = new uc1(j);
        } else {
            uc1Var = cw8.f5219a;
        }
        this(uc1Var, j2, p13Var, j13Var, k13Var, k03Var, str, j3, kv0Var, ew8Var, bt4Var, j4, ms8Var, g78Var, c56Var, nd2Var);
    }
}
