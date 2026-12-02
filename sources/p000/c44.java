package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c44 {

    /* JADX INFO: renamed from: a */
    public final Object f3700a;

    /* JADX INFO: renamed from: b */
    public final Object f3701b;

    public c44(Object obj, Object obj2) {
        this.f3700a = obj;
        this.f3701b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c44)) {
            return false;
        }
        c44 c44Var = (c44) obj;
        return z14.m12812k(this.f3700a, c44Var.f3700a) && z14.m12812k(this.f3701b, c44Var.f3701b);
    }

    public final int hashCode() {
        int iHashCode;
        Object obj = this.f3700a;
        int iHashCode2 = 0;
        if (obj instanceof Enum) {
            iHashCode = ((Enum) obj).ordinal();
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        int i = iHashCode * 31;
        Object obj2 = this.f3701b;
        if (obj2 instanceof Enum) {
            iHashCode2 = ((Enum) obj2).ordinal();
        } else if (obj2 != null) {
            iHashCode2 = obj2.hashCode();
        }
        return iHashCode2 + i;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f3700a + ", right=" + this.f3701b + ")";
    }
}
