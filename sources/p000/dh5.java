package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dh5 {

    /* JADX INFO: renamed from: a */
    public final int f6161a;

    /* JADX INFO: renamed from: b */
    public final int f6162b;

    /* JADX INFO: renamed from: c */
    public final String f6163c;

    /* JADX INFO: renamed from: d */
    public final String f6164d;

    public dh5(int i, int i2, String str, String str2) {
        this.f6161a = i;
        this.f6162b = i2;
        this.f6163c = str;
        this.f6164d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dh5)) {
            return false;
        }
        dh5 dh5Var = (dh5) obj;
        return this.f6161a == dh5Var.f6161a && this.f6162b == dh5Var.f6162b && this.f6163c.equals(dh5Var.f6163c) && this.f6164d.equals(dh5Var.f6164d);
    }

    public final int hashCode() {
        return this.f6164d.hashCode() + wv8.m11684c(tc5.m10160c(this.f6162b, Integer.hashCode(this.f6161a) * 31, 31), this.f6163c, 31);
    }

    public final String toString() {
        return ml1.m7225m(tc5.m10178u("NativeAudioResponse(result=", this.f6161a, ", httpStatus=", this.f6162b, ", json="), this.f6163c, ", code=", this.f6164d, ")");
    }
}
