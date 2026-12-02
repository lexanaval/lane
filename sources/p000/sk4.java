package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sk4 {

    /* JADX INFO: renamed from: a */
    public final um4 f32491a;

    /* JADX INFO: renamed from: b */
    public final uj7 f32492b;

    /* JADX INFO: renamed from: c */
    public final w73 f32493c;

    /* JADX INFO: renamed from: d */
    public final C0656rn f32494d;

    /* JADX INFO: renamed from: e */
    public final C0007a6 f32495e;

    /* JADX INFO: renamed from: f */
    public final hm4 f32496f;

    /* JADX INFO: renamed from: g */
    public final vp1 f32497g;

    /* JADX INFO: renamed from: h */
    public final hm4 f32498h;

    /* JADX INFO: renamed from: i */
    public final C0656rn f32499i;

    public sk4(um4 um4Var, uj7 uj7Var, w73 w73Var, C0656rn c0656rn, C0007a6 c0007a6, hm4 hm4Var, vp1 vp1Var, hm4 hm4Var2, C0656rn c0656rn2) {
        this.f32491a = um4Var;
        this.f32492b = uj7Var;
        this.f32493c = w73Var;
        this.f32494d = c0656rn;
        this.f32495e = c0007a6;
        this.f32496f = hm4Var;
        this.f32497g = vp1Var;
        this.f32498h = hm4Var2;
        this.f32499i = c0656rn2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sk4) {
            sk4 sk4Var = (sk4) obj;
            if (this.f32491a.equals(sk4Var.f32491a) && this.f32492b.equals(sk4Var.f32492b) && this.f32493c.equals(sk4Var.f32493c) && z14.m12812k(this.f32494d, sk4Var.f32494d) && z14.m12812k(this.f32495e, sk4Var.f32495e) && this.f32496f == sk4Var.f32496f && z14.m12812k(this.f32497g, sk4Var.f32497g) && z14.m12812k(this.f32498h, sk4Var.f32498h) && z14.m12812k(this.f32499i, sk4Var.f32499i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f32493c.hashCode() + ((this.f32492b.hashCode() + (this.f32491a.hashCode() * 31)) * 31)) * 31;
        C0656rn c0656rn = this.f32494d;
        int iHashCode2 = (iHashCode + (c0656rn == null ? 0 : c0656rn.hashCode())) * 31;
        C0007a6 c0007a6 = this.f32495e;
        int iHashCode3 = (hashCode() + ((iHashCode2 + (c0007a6 == null ? 0 : c0007a6.hashCode())) * 31)) * 31;
        vp1 vp1Var = this.f32497g;
        int iHashCode4 = (iHashCode3 + (vp1Var == null ? 0 : vp1Var.hashCode())) * 31;
        hm4 hm4Var = this.f32498h;
        int iHashCode5 = (iHashCode4 + (hm4Var == null ? 0 : hm4Var.hashCode())) * 31;
        C0656rn c0656rn2 = this.f32499i;
        return iHashCode5 + (c0656rn2 != null ? c0656rn2.hashCode() : 0);
    }

    public final String toString() {
        return "LibraryContextMenuRequest(item=" + this.f32491a + ", rowBounds=" + this.f32492b + ", onOpenItem=" + this.f32493c + ", onOpenArtist=" + this.f32494d + ", loadArtistAvatarUrl=" + this.f32495e + ", onTogglePin=" + this.f32496f + ", onAddToQueue=" + this.f32497g + ", onRemove=" + this.f32498h + ", onShare=" + this.f32499i + ")";
    }
}
