package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x18 {

    /* JADX INFO: renamed from: a */
    public final byte[] f39588a;

    /* JADX INFO: renamed from: b */
    public int f39589b;

    /* JADX INFO: renamed from: c */
    public int f39590c;

    /* JADX INFO: renamed from: d */
    public boolean f39591d;

    /* JADX INFO: renamed from: e */
    public final boolean f39592e;

    /* JADX INFO: renamed from: f */
    public x18 f39593f;

    /* JADX INFO: renamed from: g */
    public x18 f39594g;

    public x18(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        bArr.getClass();
        this.f39588a = bArr;
        this.f39589b = i;
        this.f39590c = i2;
        this.f39591d = z;
        this.f39592e = z2;
    }

    /* JADX INFO: renamed from: a */
    public final x18 m11803a() {
        x18 x18Var = this.f39593f;
        if (x18Var == this) {
            x18Var = null;
        }
        x18 x18Var2 = this.f39594g;
        x18Var2.getClass();
        x18Var2.f39593f = this.f39593f;
        x18 x18Var3 = this.f39593f;
        x18Var3.getClass();
        x18Var3.f39594g = this.f39594g;
        this.f39593f = null;
        this.f39594g = null;
        return x18Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m11804b(x18 x18Var) {
        x18Var.getClass();
        x18Var.f39594g = this;
        x18Var.f39593f = this.f39593f;
        x18 x18Var2 = this.f39593f;
        x18Var2.getClass();
        x18Var2.f39594g = x18Var;
        this.f39593f = x18Var;
    }

    /* JADX INFO: renamed from: c */
    public final x18 m11805c() {
        this.f39591d = true;
        return new x18(this.f39588a, this.f39589b, this.f39590c, true, false);
    }

    /* JADX INFO: renamed from: d */
    public final void m11806d(x18 x18Var, int i) {
        x18Var.getClass();
        byte[] bArr = x18Var.f39588a;
        if (!x18Var.f39592e) {
            fr2.m3619r("only owner can write");
            return;
        }
        int i2 = x18Var.f39590c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (x18Var.f39591d) {
                px7.m8572i();
                return;
            }
            int i4 = x18Var.f39589b;
            if (i3 - i4 > 8192) {
                px7.m8572i();
                return;
            }
            r00.m9105p(0, i4, i2, bArr, bArr);
            i2 = x18Var.f39590c - x18Var.f39589b;
            x18Var.f39590c = i2;
            x18Var.f39589b = 0;
        }
        int i5 = this.f39589b;
        r00.m9105p(i2, i5, i5 + i, this.f39588a, bArr);
        x18Var.f39590c += i;
        this.f39589b += i;
    }

    public x18() {
        this.f39588a = new byte[8192];
        this.f39592e = true;
        this.f39591d = false;
    }
}
