package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ve3 {

    /* JADX INFO: renamed from: a */
    public final int f36966a;

    /* JADX INFO: renamed from: b */
    public final int f36967b;

    /* JADX INFO: renamed from: c */
    public final int f36968c;

    public ve3(int i, int i2, int i3) {
        this.f36966a = i;
        this.f36967b = i2;
        this.f36968c = i3;
    }

    /* JADX INFO: renamed from: a */
    public static ve3 m11008a(ve3 ve3Var, int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = ve3Var.f36966a;
        }
        if ((i4 & 2) != 0) {
            i2 = ve3Var.f36967b;
        }
        if ((i4 & 4) != 0) {
            i3 = ve3Var.f36968c;
        }
        ve3Var.getClass();
        return new ve3(i, i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ve3)) {
            return false;
        }
        ve3 ve3Var = (ve3) obj;
        return this.f36966a == ve3Var.f36966a && this.f36967b == ve3Var.f36967b && this.f36968c == ve3Var.f36968c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36968c) + tc5.m10160c(this.f36967b, Integer.hashCode(this.f36966a) * 31, 31);
    }

    public final String toString() {
        return tc5.m10171n(tc5.m10178u("HeaderPhotoPhases(outerBlur=", this.f36966a, ", innerBlur=", this.f36967b, ", photo="), this.f36968c, ")");
    }
}
