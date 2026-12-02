package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ux0 extends lx5 {

    /* JADX INFO: renamed from: n */
    public final C0765ul f36242n;

    /* JADX INFO: renamed from: o */
    public final long f36243o;

    /* JADX INFO: renamed from: p */
    public byte f36244p;

    /* JADX INFO: renamed from: q */
    public final long f36245q;

    /* JADX INFO: renamed from: r */
    public float f36246r;

    /* JADX INFO: renamed from: s */
    public fc1 f36247s;

    public ux0(long j, C0765ul c0765ul) {
        int i;
        this.f36242n = c0765ul;
        this.f36243o = j;
        this.f36244p = (byte) 1;
        int i2 = (int) (j >> 32);
        if (i2 < 0 || (i = (int) (4294967295L & j)) < 0 || i2 > c0765ul.f35826a.getWidth() || i > c0765ul.f35826a.getHeight()) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        this.f36245q = j;
        this.f36246r = 1.0f;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: d */
    public final boolean mo710d(float f) {
        this.f36246r = f;
        return true;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: e */
    public final boolean mo711e(fc1 fc1Var) {
        this.f36247s = fc1Var;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ux0)) {
            return false;
        }
        ux0 ux0Var = (ux0) obj;
        return z14.m12812k(this.f36242n, ux0Var.f36242n) && p04.m8246b(0L, 0L) && x04.m11749a(this.f36243o, ux0Var.f36243o) && this.f36244p == ux0Var.f36244p;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36244p) + tc5.m10161d(this.f36242n.hashCode() * 961, 31, this.f36243o);
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: i */
    public final long mo713i() {
        return x11.m11778O(this.f36245q);
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: j */
    public final void mo714j(md2 md2Var) {
        md2.m7152n0(md2Var, this.f36242n, 0L, this.f36243o, 0L, (((long) Math.round(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)))) & 4294967295L), this.f36246r, this.f36247s, this.f36244p, 328);
    }

    public final String toString() {
        String str;
        String strM8249e = p04.m8249e(0L);
        String strM11750b = x04.m11750b(this.f36243o);
        byte b = this.f36244p;
        if (b == 0) {
            str = "None";
        } else if (b == 1) {
            str = "Low";
        } else if (b == 2) {
            str = "Medium";
        } else {
            str = b == 3 ? "High" : "Unknown";
        }
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.f36242n);
        sb.append(", srcOffset=");
        sb.append(strM8249e);
        sb.append(", srcSize=");
        return ml1.m7225m(sb, strM11750b, ", filterQuality=", str, ")");
    }

    public ux0(C0765ul c0765ul) {
        this((((long) c0765ul.f35826a.getWidth()) << 32) | (((long) c0765ul.f35826a.getHeight()) & 4294967295L), c0765ul);
    }
}
