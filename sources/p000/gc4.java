package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gc4 implements hc4 {

    /* JADX INFO: renamed from: a */
    public final String f10849a;

    public gc4(String str) {
        this.f10849a = str;
    }

    @Override // p000.hc4
    /* JADX INFO: renamed from: a */
    public final String mo3385a() {
        return "lane://share/".concat(this.f10849a);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof gc4) && this.f10849a.equals(((gc4) obj).f10849a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f10849a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Share(id=", this.f10849a, ")");
    }
}
