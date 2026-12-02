package p000;

/* JADX INFO: renamed from: rz */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class C0668rz {
    public static final C0630qz Companion = new C0630qz();

    /* JADX INFO: renamed from: a */
    public final String f31328a;

    /* JADX INFO: renamed from: b */
    public final String f31329b;

    /* JADX INFO: renamed from: c */
    public final int f31330c;

    /* JADX INFO: renamed from: d */
    public final int f31331d;

    /* JADX INFO: renamed from: e */
    public final int f31332e;

    /* JADX INFO: renamed from: f */
    public final Long f31333f;

    public /* synthetic */ C0668rz(int i, String str, String str2, int i2, int i3, int i4, Long l) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, C0593pz.f28140a.mo24e());
            throw null;
        }
        this.f31328a = str;
        this.f31329b = str2;
        this.f31330c = i2;
        this.f31331d = i3;
        this.f31332e = i4;
        if ((i & 32) == 0) {
            this.f31333f = null;
        } else {
            this.f31333f = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0668rz)) {
            return false;
        }
        C0668rz c0668rz = (C0668rz) obj;
        return z14.m12812k(this.f31328a, c0668rz.f31328a) && z14.m12812k(this.f31329b, c0668rz.f31329b) && this.f31330c == c0668rz.f31330c && this.f31331d == c0668rz.f31331d && this.f31332e == c0668rz.f31332e && z14.m12812k(this.f31333f, c0668rz.f31333f);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f31332e, tc5.m10160c(this.f31331d, tc5.m10160c(this.f31330c, wv8.m11684c(this.f31328a.hashCode() * 31, this.f31329b, 31), 31), 31), 31);
        Long l = this.f31333f;
        return iM10160c + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ApplyPlatformImportResponse(importId=", this.f31328a, ", playlistId=", this.f31329b, ", addedTracks=");
        sbM7228p.append(this.f31330c);
        sbM7228p.append(", alreadyPresentTracks=");
        sbM7228p.append(this.f31331d);
        sbM7228p.append(", tracksCount=");
        sbM7228p.append(this.f31332e);
        sbM7228p.append(", tracksVersion=");
        sbM7228p.append(this.f31333f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
