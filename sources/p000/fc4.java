package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fc4 implements hc4 {

    /* JADX INFO: renamed from: a */
    public final String f9189a;

    public fc4(String str) {
        this.f9189a = str;
    }

    @Override // p000.hc4
    /* JADX INFO: renamed from: a */
    public final String mo3385a() {
        return "lane://playlist-invites/".concat(this.f9189a);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof fc4) && this.f9189a.equals(((fc4) obj).f9189a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f9189a.hashCode();
    }

    public final String toString() {
        return "LaneLink.Invite";
    }
}
