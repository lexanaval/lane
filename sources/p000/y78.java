package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y78 implements a88 {

    /* JADX INFO: renamed from: a */
    public final String f41480a;

    public y78(String str) {
        str.getClass();
        this.f41480a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y78) && z14.m12812k(this.f41480a, ((y78) obj).f41480a);
    }

    @Override // p000.a88
    public final String getId() {
        return this.f41480a;
    }

    public final int hashCode() {
        return this.f41480a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Playlist(id=", this.f41480a, ")");
    }
}
