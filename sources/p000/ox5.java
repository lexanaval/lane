package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ox5 implements Serializable {

    /* JADX INFO: renamed from: i */
    public final Object f26456i;

    /* JADX INFO: renamed from: j */
    public final Object f26457j;

    public ox5(Object obj, Object obj2) {
        this.f26456i = obj;
        this.f26457j = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ox5)) {
            return false;
        }
        ox5 ox5Var = (ox5) obj;
        return z14.m12812k(this.f26456i, ox5Var.f26456i) && z14.m12812k(this.f26457j, ox5Var.f26457j);
    }

    public final int hashCode() {
        Object obj = this.f26456i;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f26457j;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f26456i + ", " + this.f26457j + ')';
    }
}
