package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class rb6 implements vb6 {
    public static final qb6 Companion = new qb6();

    /* JADX INFO: renamed from: a */
    public final String f30270a;

    public /* synthetic */ rb6(int i, String str) {
        if (1 == (i & 1)) {
            this.f30270a = str;
        } else {
            s85.m9651F(i, 1, pb6.f27082a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rb6) && z14.m12812k(this.f30270a, ((rb6) obj).f30270a);
    }

    public final int hashCode() {
        return this.f30270a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Playlist(id=", this.f30270a, ")");
    }

    public rb6(String str) {
        this.f30270a = str;
    }
}
