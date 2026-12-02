package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w07 implements b17 {

    /* JADX INFO: renamed from: i */
    public final int f37902i;

    /* JADX INFO: renamed from: j */
    public final String f37903j;

    public w07(int i, String str) {
        this.f37902i = i;
        this.f37903j = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w07)) {
            return false;
        }
        w07 w07Var = (w07) obj;
        return this.f37902i == w07Var.f37902i && z14.m12812k(this.f37903j, w07Var.f37903j);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f37902i) * 31;
        String str = this.f37903j;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Authentication(status=" + this.f37902i + ", code=" + this.f37903j + ")";
    }
}
