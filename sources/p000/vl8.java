package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vl8 extends nd2 {

    /* JADX INFO: renamed from: a */
    public final float f37252a;

    /* JADX INFO: renamed from: b */
    public final float f37253b;

    /* JADX INFO: renamed from: c */
    public final int f37254c;

    /* JADX INFO: renamed from: d */
    public final int f37255d;

    /* JADX INFO: renamed from: e */
    public final C0024an f37256e;

    public vl8(float f, float f2, int i, int i2, C0024an c0024an, int i3) {
        f2 = (i3 & 2) != 0 ? 4.0f : f2;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        c0024an = (i3 & 16) != 0 ? null : c0024an;
        this.f37252a = f;
        this.f37253b = f2;
        this.f37254c = i;
        this.f37255d = i2;
        this.f37256e = c0024an;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vl8)) {
            return false;
        }
        vl8 vl8Var = (vl8) obj;
        return this.f37252a == vl8Var.f37252a && this.f37253b == vl8Var.f37253b && this.f37254c == vl8Var.f37254c && this.f37255d == vl8Var.f37255d && z14.m12812k(this.f37256e, vl8Var.f37256e);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f37255d, tc5.m10160c(this.f37254c, ml1.m7213a(this.f37253b, Float.hashCode(this.f37252a) * 31, 31), 31), 31);
        C0024an c0024an = this.f37256e;
        return iM10160c + (c0024an != null ? c0024an.hashCode() : 0);
    }

    public final String toString() {
        String str;
        String str2 = "Unknown";
        int i = this.f37254c;
        if (i == 0) {
            str = "Butt";
        } else if (i == 1) {
            str = "Round";
        } else {
            str = i == 2 ? "Square" : "Unknown";
        }
        int i2 = this.f37255d;
        if (i2 == 0) {
            str2 = "Miter";
        } else if (i2 == 1) {
            str2 = "Round";
        } else if (i2 == 2) {
            str2 = "Bevel";
        }
        StringBuilder sbM7227o = ml1.m7227o("Stroke(width=", this.f37252a, ", miter=", this.f37253b, ", cap=");
        ml1.m7235w(sbM7227o, str, ", join=", str2, ", pathEffect=");
        sbM7227o.append(this.f37256e);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
