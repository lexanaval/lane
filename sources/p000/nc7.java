package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nc7 {

    /* JADX INFO: renamed from: a */
    public final String f23656a;

    /* JADX INFO: renamed from: b */
    public final String f23657b;

    /* JADX INFO: renamed from: c */
    public final boolean f23658c;

    public nc7(String str, String str2, boolean z) {
        str.getClass();
        this.f23656a = str;
        this.f23657b = str2;
        this.f23658c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nc7)) {
            return false;
        }
        nc7 nc7Var = (nc7) obj;
        return z14.m12812k(this.f23656a, nc7Var.f23656a) && z14.m12812k(this.f23657b, nc7Var.f23657b) && this.f23658c == nc7Var.f23658c;
    }

    public final int hashCode() {
        int iHashCode = ((this.f23656a.hashCode() * 31) - 861391249) * 31;
        String str = this.f23657b;
        return Boolean.hashCode(this.f23658c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "PushDeviceRegistration(platform=android, enabled=" + this.f23658c + ")";
    }
}
