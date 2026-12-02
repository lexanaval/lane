package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x78 implements a88 {

    /* JADX INFO: renamed from: a */
    public final String f39920a;

    public x78(String str) {
        str.getClass();
        this.f39920a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x78) && z14.m12812k(this.f39920a, ((x78) obj).f39920a);
    }

    @Override // p000.a88
    public final String getId() {
        return this.f39920a;
    }

    public final int hashCode() {
        return this.f39920a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Artist(id=", this.f39920a, ")");
    }
}
