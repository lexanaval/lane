package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class c20 {
    public static final b20 Companion = new b20();

    /* JADX INFO: renamed from: a */
    public final String f3541a;

    public /* synthetic */ c20(int i, String str) {
        if (1 == (i & 1)) {
            this.f3541a = str;
        } else {
            s85.m9651F(i, 1, a20.f50a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c20) && z14.m12812k(this.f3541a, ((c20) obj).f3541a);
    }

    public final int hashCode() {
        return this.f3541a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("ArtistMemorialRoute(artistId=", this.f3541a, ")");
    }

    public c20(String str) {
        this.f3541a = str;
    }
}
