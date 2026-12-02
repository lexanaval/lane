package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a84 {

    /* JADX INFO: renamed from: a */
    public final long f351a;

    /* JADX INFO: renamed from: b */
    public final String f352b;

    public a84(long j, String str) {
        str.getClass();
        this.f351a = j;
        this.f352b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a84)) {
            return false;
        }
        a84 a84Var = (a84) obj;
        return this.f351a == a84Var.f351a && z14.m12812k(this.f352b, a84Var.f352b);
    }

    public final int hashCode() {
        return this.f352b.hashCode() + (Long.hashCode(this.f351a) * 31);
    }

    public final String toString() {
        return "KnownPlaylistTrack(absolutePosition=" + this.f351a + ", payload=" + this.f352b + ")";
    }
}
