package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class me1 implements oe1 {

    /* JADX INFO: renamed from: a */
    public final String f22104a;

    /* JADX INFO: renamed from: b */
    public final String f22105b;

    public me1(String str) {
        str.getClass();
        this.f22104a = str;
        this.f22105b = "more:".concat(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof me1) && z14.m12812k(this.f22104a, ((me1) obj).f22104a);
    }

    @Override // p000.oe1
    public final String getKey() {
        return this.f22105b;
    }

    public final int hashCode() {
        return this.f22104a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("More(parentId=", this.f22104a, ")");
    }
}
