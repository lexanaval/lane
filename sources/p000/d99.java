package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d99 implements Serializable {

    /* JADX INFO: renamed from: i */
    public final Object f5746i;

    /* JADX INFO: renamed from: j */
    public final Object f5747j;

    /* JADX INFO: renamed from: k */
    public final Object f5748k;

    public d99(Object obj, Object obj2, Object obj3) {
        this.f5746i = obj;
        this.f5747j = obj2;
        this.f5748k = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d99)) {
            return false;
        }
        d99 d99Var = (d99) obj;
        return z14.m12812k(this.f5746i, d99Var.f5746i) && z14.m12812k(this.f5747j, d99Var.f5747j) && z14.m12812k(this.f5748k, d99Var.f5748k);
    }

    public final int hashCode() {
        Object obj = this.f5746i;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f5747j;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f5748k;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f5746i + ", " + this.f5747j + ", " + this.f5748k + ')';
    }
}
