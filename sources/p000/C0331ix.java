package p000;

import java.util.List;

/* JADX INFO: renamed from: ix */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0331ix {

    /* JADX INFO: renamed from: a */
    public final List f15325a;

    /* JADX INFO: renamed from: b */
    public final boolean f15326b;

    public C0331ix(List list, boolean z) {
        this.f15325a = list;
        this.f15326b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0331ix)) {
            return false;
        }
        C0331ix c0331ix = (C0331ix) obj;
        return this.f15325a.equals(c0331ix.f15325a) && this.f15326b == c0331ix.f15326b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f15326b) + (this.f15325a.hashCode() * 31);
    }

    public final String toString() {
        return "ApiRouteSettings(candidates=" + this.f15325a + ", probeEnabled=" + this.f15326b + ")";
    }
}
