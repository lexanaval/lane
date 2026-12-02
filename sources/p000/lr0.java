package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class lr0 {
    public static final kr0 Companion = new kr0();

    /* JADX INFO: renamed from: a */
    public final String f20255a;

    /* JADX INFO: renamed from: b */
    public final String f20256b;

    /* JADX INFO: renamed from: c */
    public final String f20257c;

    /* JADX INFO: renamed from: d */
    public final int f20258d;

    /* JADX INFO: renamed from: e */
    public final String f20259e;

    public /* synthetic */ lr0(int i, int i2, String str, String str2, String str3, String str4) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, jr0.f16701a.mo24e());
            throw null;
        }
        this.f20255a = str;
        this.f20256b = str2;
        this.f20257c = str3;
        this.f20258d = i2;
        if ((i & 16) == 0) {
            this.f20259e = null;
        } else {
            this.f20259e = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lr0)) {
            return false;
        }
        lr0 lr0Var = (lr0) obj;
        return z14.m12812k(this.f20255a, lr0Var.f20255a) && z14.m12812k(this.f20256b, lr0Var.f20256b) && z14.m12812k(this.f20257c, lr0Var.f20257c) && this.f20258d == lr0Var.f20258d && z14.m12812k(this.f20259e, lr0Var.f20259e);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f20258d, wv8.m11684c(wv8.m11684c(this.f20255a.hashCode() * 31, this.f20256b, 31), this.f20257c, 31), 31);
        String str = this.f20259e;
        return iM10160c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("BadgeOwner(laneId=", this.f20255a, ", displayedName=", this.f20256b, ", userName=");
        sbM7228p.append(this.f20257c);
        sbM7228p.append(", serial=");
        sbM7228p.append(this.f20258d);
        sbM7228p.append(", avatarUrl=");
        return ov6.m8187o(sbM7228p, this.f20259e, ")");
    }
}
