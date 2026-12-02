package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class d93 implements Comparable<d93> {
    public static final c93 Companion = new c93();

    /* JADX INFO: renamed from: r */
    public static final kf4[] f5697r;

    /* JADX INFO: renamed from: i */
    public final int f5698i;

    /* JADX INFO: renamed from: j */
    public final int f5699j;

    /* JADX INFO: renamed from: k */
    public final int f5700k;

    /* JADX INFO: renamed from: l */
    public final yl9 f5701l;

    /* JADX INFO: renamed from: m */
    public final int f5702m;

    /* JADX INFO: renamed from: n */
    public final int f5703n;

    /* JADX INFO: renamed from: o */
    public final xb5 f5704o;

    /* JADX INFO: renamed from: p */
    public final int f5705p;

    /* JADX INFO: renamed from: q */
    public final long f5706q;

    static {
        xj2 xj2Var = new xj2((byte) 21);
        hj4 hj4Var = hj4.f12910j;
        f5697r = new kf4[]{null, null, null, o99.m7840K(hj4Var, xj2Var), null, null, o99.m7840K(hj4Var, new xj2((byte) 22)), null, null};
        ay1.m703a(0L);
    }

    public /* synthetic */ d93(int i, int i2, int i3, int i4, yl9 yl9Var, int i5, int i6, xb5 xb5Var, int i7, long j) {
        if (511 != (i & 511)) {
            s85.m9651F(i, 511, b93.f2312a.mo24e());
            throw null;
        }
        this.f5698i = i2;
        this.f5699j = i3;
        this.f5700k = i4;
        this.f5701l = yl9Var;
        this.f5702m = i5;
        this.f5703n = i6;
        this.f5704o = xb5Var;
        this.f5705p = i7;
        this.f5706q = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(d93 d93Var) {
        d93 d93Var2 = d93Var;
        d93Var2.getClass();
        return z14.m12821u(this.f5706q, d93Var2.f5706q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d93)) {
            return false;
        }
        d93 d93Var = (d93) obj;
        return this.f5698i == d93Var.f5698i && this.f5699j == d93Var.f5699j && this.f5700k == d93Var.f5700k && this.f5701l == d93Var.f5701l && this.f5702m == d93Var.f5702m && this.f5703n == d93Var.f5703n && this.f5704o == d93Var.f5704o && this.f5705p == d93Var.f5705p && this.f5706q == d93Var.f5706q;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5706q) + tc5.m10160c(this.f5705p, (this.f5704o.hashCode() + tc5.m10160c(this.f5703n, tc5.m10160c(this.f5702m, (this.f5701l.hashCode() + tc5.m10160c(this.f5700k, tc5.m10160c(this.f5699j, Integer.hashCode(this.f5698i) * 31, 31), 31)) * 31, 31), 31)) * 31, 31);
    }

    public final String toString() {
        return "GMTDate(seconds=" + this.f5698i + ", minutes=" + this.f5699j + ", hours=" + this.f5700k + ", dayOfWeek=" + this.f5701l + ", dayOfMonth=" + this.f5702m + ", dayOfYear=" + this.f5703n + ", month=" + this.f5704o + ", year=" + this.f5705p + ", timestamp=" + this.f5706q + ')';
    }

    public d93(int i, int i2, int i3, yl9 yl9Var, int i4, int i5, xb5 xb5Var, int i6, long j) {
        yl9Var.getClass();
        xb5Var.getClass();
        this.f5698i = i;
        this.f5699j = i2;
        this.f5700k = i3;
        this.f5701l = yl9Var;
        this.f5702m = i4;
        this.f5703n = i5;
        this.f5704o = xb5Var;
        this.f5705p = i6;
        this.f5706q = j;
    }
}
