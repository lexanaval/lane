package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ar7 implements e42 {

    /* JADX INFO: renamed from: A */
    public td4 f1546A;

    /* JADX INFO: renamed from: B */
    public e42 f1547B;

    /* JADX INFO: renamed from: C */
    public ce4 f1548C;

    /* JADX INFO: renamed from: D */
    public gy0 f1549D;

    /* JADX INFO: renamed from: E */
    public fc1 f1550E;

    /* JADX INFO: renamed from: F */
    public byte f1551F;

    /* JADX INFO: renamed from: G */
    public cr4 f1552G;

    /* JADX INFO: renamed from: i */
    public int f1553i;

    /* JADX INFO: renamed from: j */
    public float f1554j = 1.0f;

    /* JADX INFO: renamed from: k */
    public float f1555k = 1.0f;

    /* JADX INFO: renamed from: l */
    public float f1556l = 1.0f;

    /* JADX INFO: renamed from: m */
    public float f1557m;

    /* JADX INFO: renamed from: n */
    public float f1558n;

    /* JADX INFO: renamed from: o */
    public float f1559o;

    /* JADX INFO: renamed from: p */
    public long f1560p;

    /* JADX INFO: renamed from: q */
    public long f1561q;

    /* JADX INFO: renamed from: r */
    public float f1562r;

    /* JADX INFO: renamed from: s */
    public float f1563s;

    /* JADX INFO: renamed from: t */
    public float f1564t;

    /* JADX INFO: renamed from: u */
    public float f1565u;

    /* JADX INFO: renamed from: v */
    public long f1566v;

    /* JADX INFO: renamed from: w */
    public k78 f1567w;

    /* JADX INFO: renamed from: x */
    public boolean f1568x;

    /* JADX INFO: renamed from: y */
    public byte f1569y;

    /* JADX INFO: renamed from: z */
    public long f1570z;

    public ar7() {
        long j = hd3.f12566a;
        this.f1560p = j;
        this.f1561q = j;
        this.f1565u = 8.0f;
        this.f1566v = j79.f15875b;
        this.f1567w = e65.f7205r;
        this.f1569y = (byte) 0;
        this.f1570z = 9205357640488583168L;
        this.f1546A = td4.f33749a;
        this.f1547B = kf2.m6223c();
        this.f1548C = ce4.f4130i;
        this.f1551F = (byte) 3;
    }

    /* JADX INFO: renamed from: B */
    public final void m559B(float f) {
        if (this.f1557m == f) {
            return;
        }
        this.f1553i |= 8;
        this.f1557m = f;
    }

    /* JADX INFO: renamed from: D */
    public final void m560D(float f) {
        if (this.f1558n == f) {
            return;
        }
        this.f1553i |= 16;
        this.f1558n = f;
    }

    /* JADX INFO: renamed from: a */
    public final void m561a() {
        m572q(1.0f);
        m573r(1.0f);
        m562c(1.0f);
        m559B(0.0f);
        m560D(0.0f);
        m574s(0.0f);
        long j = hd3.f12566a;
        m563d(j);
        m576y(j);
        m569k(0.0f);
        m570l(0.0f);
        m571n(0.0f);
        m564e(8.0f);
        m577z(j79.f15875b);
        m575u(e65.f7205r);
        m565f(false);
        m568j(null);
        m566g(null);
        if (this.f1551F != 3) {
            this.f1553i |= 524288;
            this.f1551F = (byte) 3;
        }
        m567i(0);
        td4 td4Var = td4.f33749a;
        if (!z14.m12812k(this.f1546A, td4Var)) {
            this.f1553i |= 1048576;
            this.f1546A = td4Var;
        }
        this.f1570z = 9205357640488583168L;
        this.f1552G = null;
        this.f1553i = 0;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f1547B.mo184b();
    }

    /* JADX INFO: renamed from: c */
    public final void m562c(float f) {
        if (this.f1556l == f) {
            return;
        }
        this.f1553i |= 4;
        this.f1556l = f;
    }

    /* JADX INFO: renamed from: d */
    public final void m563d(long j) {
        long j2 = this.f1560p;
        int i = bc1.f2456j;
        if (ua9.m10669a(j2, j)) {
            return;
        }
        this.f1553i |= 64;
        this.f1560p = j;
    }

    /* JADX INFO: renamed from: e */
    public final void m564e(float f) {
        if (this.f1565u == f) {
            return;
        }
        this.f1553i |= 2048;
        this.f1565u = f;
    }

    /* JADX INFO: renamed from: f */
    public final void m565f(boolean z) {
        if (this.f1568x != z) {
            this.f1553i |= 16384;
            this.f1568x = z;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m566g(fc1 fc1Var) {
        if (z14.m12812k(this.f1550E, fc1Var)) {
            return;
        }
        this.f1553i |= 262144;
        this.f1550E = fc1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final void m567i(int i) {
        if (this.f1569y == i) {
            return;
        }
        this.f1553i |= 32768;
        this.f1569y = i;
    }

    /* JADX INFO: renamed from: j */
    public final void m568j(gy0 gy0Var) {
        if (z14.m12812k(this.f1549D, gy0Var)) {
            return;
        }
        this.f1553i |= 131072;
        this.f1549D = gy0Var;
    }

    /* JADX INFO: renamed from: k */
    public final void m569k(float f) {
        if (this.f1562r == f) {
            return;
        }
        this.f1553i |= 256;
        this.f1562r = f;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return this.f1547B.mo188k0();
    }

    /* JADX INFO: renamed from: l */
    public final void m570l(float f) {
        if (this.f1563s == f) {
            return;
        }
        this.f1553i |= 512;
        this.f1563s = f;
    }

    /* JADX INFO: renamed from: n */
    public final void m571n(float f) {
        if (this.f1564t == f) {
            return;
        }
        this.f1553i |= 1024;
        this.f1564t = f;
    }

    /* JADX INFO: renamed from: q */
    public final void m572q(float f) {
        if (this.f1554j == f) {
            return;
        }
        this.f1553i |= 1;
        this.f1554j = f;
    }

    /* JADX INFO: renamed from: r */
    public final void m573r(float f) {
        if (this.f1555k == f) {
            return;
        }
        this.f1553i |= 2;
        this.f1555k = f;
    }

    /* JADX INFO: renamed from: s */
    public final void m574s(float f) {
        if (this.f1559o == f) {
            return;
        }
        this.f1553i |= 32;
        this.f1559o = f;
    }

    /* JADX INFO: renamed from: u */
    public final void m575u(k78 k78Var) {
        if (z14.m12812k(this.f1567w, k78Var)) {
            return;
        }
        this.f1553i |= 8192;
        this.f1567w = k78Var;
    }

    /* JADX INFO: renamed from: y */
    public final void m576y(long j) {
        long j2 = this.f1561q;
        int i = bc1.f2456j;
        if (ua9.m10669a(j2, j)) {
            return;
        }
        this.f1553i |= 128;
        this.f1561q = j;
    }

    /* JADX INFO: renamed from: z */
    public final void m577z(long j) {
        if (j79.m5524a(this.f1566v, j)) {
            return;
        }
        this.f1553i |= 4096;
        this.f1566v = j;
    }
}
