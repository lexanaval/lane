package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wz3 {

    /* JADX INFO: renamed from: a */
    public final int f39467a;

    /* JADX INFO: renamed from: b */
    public final int f39468b;

    /* JADX INFO: renamed from: c */
    public final int f39469c;

    /* JADX INFO: renamed from: d */
    public final int f39470d;

    public wz3(int i, int i2, int i3, int i4) {
        this.f39467a = i;
        this.f39468b = i2;
        this.f39469c = i3;
        this.f39470d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wz3)) {
            return false;
        }
        wz3 wz3Var = (wz3) obj;
        return this.f39467a == wz3Var.f39467a && this.f39468b == wz3Var.f39468b && this.f39469c == wz3Var.f39469c && this.f39470d == wz3Var.f39470d;
    }

    public final int hashCode() {
        return (((((this.f39467a * 31) + this.f39468b) * 31) + this.f39469c) * 31) + this.f39470d;
    }

    public final String toString() {
        StringBuilder sbM10178u = tc5.m10178u("InsetsValues(left=", this.f39467a, ", top=", this.f39468b, ", right=");
        sbM10178u.append(this.f39469c);
        sbM10178u.append(", bottom=");
        sbM10178u.append(this.f39470d);
        sbM10178u.append(")");
        return sbM10178u.toString();
    }
}
