package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wn8 implements ir3 {

    /* JADX INFO: renamed from: a */
    public final oq3 f39005a;

    /* JADX INFO: renamed from: b */
    public final br3 f39006b;

    /* JADX INFO: renamed from: c */
    public final cv1 f39007c;

    /* JADX INFO: renamed from: d */
    public final x85 f39008d;

    /* JADX INFO: renamed from: e */
    public final String f39009e;

    /* JADX INFO: renamed from: f */
    public final boolean f39010f;

    /* JADX INFO: renamed from: g */
    public final boolean f39011g;

    public wn8(oq3 oq3Var, br3 br3Var, cv1 cv1Var, x85 x85Var, String str, boolean z, boolean z2) {
        this.f39005a = oq3Var;
        this.f39006b = br3Var;
        this.f39007c = cv1Var;
        this.f39008d = x85Var;
        this.f39009e = str;
        this.f39010f = z;
        this.f39011g = z2;
    }

    @Override // p000.ir3
    /* JADX INFO: renamed from: a */
    public final oq3 mo2060a() {
        return this.f39005a;
    }

    @Override // p000.ir3
    /* JADX INFO: renamed from: b */
    public final br3 mo2061b() {
        return this.f39006b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wn8)) {
            return false;
        }
        wn8 wn8Var = (wn8) obj;
        return z14.m12812k(this.f39005a, wn8Var.f39005a) && this.f39006b.equals(wn8Var.f39006b) && this.f39007c == wn8Var.f39007c && z14.m12812k(this.f39008d, wn8Var.f39008d) && z14.m12812k(this.f39009e, wn8Var.f39009e) && this.f39010f == wn8Var.f39010f && this.f39011g == wn8Var.f39011g;
    }

    public final int hashCode() {
        int iHashCode = (this.f39007c.hashCode() + ((this.f39006b.hashCode() + (this.f39005a.hashCode() * 31)) * 31)) * 31;
        x85 x85Var = this.f39008d;
        int iHashCode2 = (iHashCode + (x85Var == null ? 0 : x85Var.hashCode())) * 31;
        String str = this.f39009e;
        return Boolean.hashCode(this.f39011g) + wv8.m11683b((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f39010f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuccessResult(image=");
        sb.append(this.f39005a);
        sb.append(", request=");
        sb.append(this.f39006b);
        sb.append(", dataSource=");
        sb.append(this.f39007c);
        sb.append(", memoryCacheKey=");
        sb.append(this.f39008d);
        sb.append(", diskCacheKey=");
        tc5.m10183z(sb, this.f39009e, ", isSampled=", this.f39010f, ", isPlaceholderCached=");
        return tc5.m10174q(sb, this.f39011g, ")");
    }
}
