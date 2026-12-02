package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w18 {

    /* JADX INFO: renamed from: a */
    public final byte[] f37964a;

    /* JADX INFO: renamed from: b */
    public int f37965b;

    /* JADX INFO: renamed from: c */
    public int f37966c;

    /* JADX INFO: renamed from: d */
    public dk7 f37967d;

    /* JADX INFO: renamed from: e */
    public boolean f37968e;

    /* JADX INFO: renamed from: f */
    public w18 f37969f;

    /* JADX INFO: renamed from: g */
    public w18 f37970g;

    public w18() {
        this.f37964a = new byte[8192];
        this.f37968e = true;
        this.f37967d = null;
    }

    /* JADX INFO: renamed from: a */
    public final int m11234a() {
        return this.f37964a.length - this.f37966c;
    }

    /* JADX INFO: renamed from: b */
    public final int m11235b() {
        return this.f37966c - this.f37965b;
    }

    /* JADX INFO: renamed from: c */
    public final byte m11236c(int i) {
        return this.f37964a[this.f37965b + i];
    }

    /* JADX INFO: renamed from: d */
    public final w18 m11237d() {
        w18 w18Var = this.f37969f;
        w18 w18Var2 = this.f37970g;
        if (w18Var2 != null) {
            w18Var2.getClass();
            w18Var2.f37969f = this.f37969f;
        }
        w18 w18Var3 = this.f37969f;
        if (w18Var3 != null) {
            w18Var3.getClass();
            w18Var3.f37970g = this.f37970g;
        }
        this.f37969f = null;
        this.f37970g = null;
        return w18Var;
    }

    /* JADX INFO: renamed from: e */
    public final void m11238e(w18 w18Var) {
        w18Var.getClass();
        w18Var.f37970g = this;
        w18Var.f37969f = this.f37969f;
        w18 w18Var2 = this.f37969f;
        if (w18Var2 != null) {
            w18Var2.f37970g = w18Var;
        }
        this.f37969f = w18Var;
    }

    /* JADX INFO: renamed from: f */
    public final w18 m11239f() {
        dk7 dk7Var = this.f37967d;
        if (dk7Var == null) {
            w18 w18Var = b28.f1985a;
            dk7Var = new dk7();
            this.f37967d = dk7Var;
        }
        int i = this.f37965b;
        int i2 = this.f37966c;
        dk7.f6301b.incrementAndGet(dk7Var);
        return new w18(this.f37964a, i, i2, dk7Var);
    }

    /* JADX INFO: renamed from: g */
    public final void m11240g(w18 w18Var, int i) {
        w18Var.getClass();
        if (!w18Var.f37968e) {
            fr2.m3619r("only owner can write");
            return;
        }
        int i2 = w18Var.f37966c;
        if (i2 + i > 8192) {
            dk7 dk7Var = w18Var.f37967d;
            if (dk7Var != null && dk7Var.f6302a > 0) {
                px7.m8572i();
                return;
            }
            int i3 = w18Var.f37966c;
            int i4 = w18Var.f37965b;
            if ((i3 + i) - i4 > 8192) {
                px7.m8572i();
                return;
            }
            byte[] bArr = w18Var.f37964a;
            r00.m9105p(0, i4, i3, bArr, bArr);
            i2 = w18Var.f37966c - w18Var.f37965b;
            w18Var.f37966c = i2;
            w18Var.f37965b = 0;
        }
        byte[] bArr2 = this.f37964a;
        byte[] bArr3 = w18Var.f37964a;
        int i5 = this.f37965b;
        r00.m9105p(i2, i5, i5 + i, bArr2, bArr3);
        w18Var.f37966c += i;
        this.f37965b += i;
    }

    public w18(byte[] bArr, int i, int i2, dk7 dk7Var) {
        this.f37964a = bArr;
        this.f37965b = i;
        this.f37966c = i2;
        this.f37967d = dk7Var;
        this.f37968e = false;
    }
}
