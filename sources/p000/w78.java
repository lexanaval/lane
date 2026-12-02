package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w78 implements a88 {

    /* JADX INFO: renamed from: a */
    public final String f38344a;

    public w78(String str) {
        str.getClass();
        this.f38344a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w78) && z14.m12812k(this.f38344a, ((w78) obj).f38344a);
    }

    @Override // p000.a88
    public final String getId() {
        return this.f38344a;
    }

    public final int hashCode() {
        return this.f38344a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Album(id=", this.f38344a, ")");
    }
}
