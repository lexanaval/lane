package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o82 {

    /* JADX INFO: renamed from: a */
    public final boolean f24974a;

    /* JADX INFO: renamed from: b */
    public final boolean f24975b;

    /* JADX INFO: renamed from: c */
    public final l18 f24976c;

    /* JADX INFO: renamed from: d */
    public final boolean f24977d;

    /* JADX INFO: renamed from: e */
    public final boolean f24978e;

    /* JADX INFO: renamed from: f */
    public final String f24979f;

    /* JADX INFO: renamed from: g */
    public final byte f24980g;

    public o82(int i, boolean z, boolean z2) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0, true, 224);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o82)) {
            return false;
        }
        o82 o82Var = (o82) obj;
        return this.f24974a == o82Var.f24974a && this.f24975b == o82Var.f24975b && this.f24976c == o82Var.f24976c && this.f24977d == o82Var.f24977d && this.f24978e == o82Var.f24978e && this.f24980g == o82Var.f24980g;
    }

    public final int hashCode() {
        return (wv8.m11683b(wv8.m11683b((this.f24976c.hashCode() + wv8.m11683b(Boolean.hashCode(this.f24974a) * 31, 31, this.f24975b)) * 31, 31, this.f24977d), 31, this.f24978e) + this.f24980g) * 31;
    }

    public o82(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        this.f24974a = (i & 1) != 0 ? true : z;
        this.f24975b = z2;
        this.f24976c = l18.f18942i;
        this.f24977d = z3;
        this.f24978e = z4;
        this.f24979f = "";
        this.f24980g = (byte) 2;
    }
}
