package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ii0 {

    /* JADX INFO: renamed from: a */
    public final String f14608a;

    /* JADX INFO: renamed from: b */
    public final Integer f14609b;

    public ii0(Integer num, String str) {
        str.getClass();
        this.f14608a = str;
        this.f14609b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ii0)) {
            return false;
        }
        ii0 ii0Var = (ii0) obj;
        return z14.m12812k(this.f14608a, ii0Var.f14608a) && z14.m12812k(this.f14609b, ii0Var.f14609b);
    }

    public final int hashCode() {
        int iHashCode = this.f14608a.hashCode() * 31;
        Integer num = this.f14609b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "BackdropSource(url=" + this.f14608a + ", bitmapIdentity=" + this.f14609b + ")";
    }
}
