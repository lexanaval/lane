package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z78 implements a88 {

    /* JADX INFO: renamed from: a */
    public final String f42994a;

    public z78(String str) {
        str.getClass();
        this.f42994a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z78) && z14.m12812k(this.f42994a, ((z78) obj).f42994a);
    }

    @Override // p000.a88
    public final String getId() {
        return this.f42994a;
    }

    public final int hashCode() {
        return this.f42994a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Track(id=", this.f42994a, ")");
    }
}
