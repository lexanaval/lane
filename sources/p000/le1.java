package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class le1 implements oe1 {

    /* JADX INFO: renamed from: a */
    public final String f19633a;

    /* JADX INFO: renamed from: b */
    public final String f19634b;

    public le1(String str) {
        str.getClass();
        this.f19633a = str;
        this.f19634b = "loading:".concat(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof le1) && z14.m12812k(this.f19633a, ((le1) obj).f19633a);
    }

    @Override // p000.oe1
    public final String getKey() {
        return this.f19634b;
    }

    public final int hashCode() {
        return this.f19633a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Loading(parentId=", this.f19633a, ")");
    }
}
