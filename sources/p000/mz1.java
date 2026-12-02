package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mz1 {

    /* JADX INFO: renamed from: a */
    public final oq3 f23025a;

    /* JADX INFO: renamed from: b */
    public final boolean f23026b;

    public mz1(oq3 oq3Var, boolean z) {
        this.f23025a = oq3Var;
        this.f23026b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mz1)) {
            return false;
        }
        mz1 mz1Var = (mz1) obj;
        return z14.m12812k(this.f23025a, mz1Var.f23025a) && this.f23026b == mz1Var.f23026b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23026b) + (this.f23025a.hashCode() * 31);
    }

    public final String toString() {
        return "DecodeResult(image=" + this.f23025a + ", isSampled=" + this.f23026b + ")";
    }
}
