package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class x36 {
    public static final w36 Companion = new w36();

    /* JADX INFO: renamed from: a */
    public final String f39672a;

    /* JADX INFO: renamed from: b */
    public final String f39673b;

    /* JADX INFO: renamed from: c */
    public final String f39674c;

    /* JADX INFO: renamed from: d */
    public final String f39675d;

    /* JADX INFO: renamed from: e */
    public final int f39676e;

    /* JADX INFO: renamed from: f */
    public final int f39677f;

    /* JADX INFO: renamed from: g */
    public final Integer f39678g;

    /* JADX INFO: renamed from: h */
    public final int f39679h;

    /* JADX INFO: renamed from: i */
    public final int f39680i;

    /* JADX INFO: renamed from: j */
    public final long f39681j;

    /* JADX INFO: renamed from: k */
    public final long f39682k;

    /* JADX INFO: renamed from: l */
    public final long f39683l;

    /* JADX INFO: renamed from: m */
    public final String f39684m;

    public /* synthetic */ x36(int i, String str, String str2, String str3, String str4, int i2, int i3, Integer num, int i4, int i5, long j, long j2, long j3, String str5) {
        if (4095 != (i & 4095)) {
            s85.m9651F(i, 4095, v36.f36504a.mo24e());
            throw null;
        }
        this.f39672a = str;
        this.f39673b = str2;
        this.f39674c = str3;
        this.f39675d = str4;
        this.f39676e = i2;
        this.f39677f = i3;
        this.f39678g = num;
        this.f39679h = i4;
        this.f39680i = i5;
        this.f39681j = j;
        this.f39682k = j2;
        this.f39683l = j3;
        if ((i & 4096) == 0) {
            this.f39684m = null;
        } else {
            this.f39684m = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x36)) {
            return false;
        }
        x36 x36Var = (x36) obj;
        return z14.m12812k(this.f39672a, x36Var.f39672a) && z14.m12812k(this.f39673b, x36Var.f39673b) && z14.m12812k(this.f39674c, x36Var.f39674c) && z14.m12812k(this.f39675d, x36Var.f39675d) && this.f39676e == x36Var.f39676e && this.f39677f == x36Var.f39677f && z14.m12812k(this.f39678g, x36Var.f39678g) && this.f39679h == x36Var.f39679h && this.f39680i == x36Var.f39680i && this.f39681j == x36Var.f39681j && this.f39682k == x36Var.f39682k && this.f39683l == x36Var.f39683l && z14.m12812k(this.f39684m, x36Var.f39684m);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f39677f, tc5.m10160c(this.f39676e, wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f39672a.hashCode() * 31, this.f39673b, 31), this.f39674c, 31), this.f39675d, 31), 31), 31);
        Integer num = this.f39678g;
        int iM10161d = tc5.m10161d(tc5.m10161d(tc5.m10161d(tc5.m10160c(this.f39680i, tc5.m10160c(this.f39679h, (iM10160c + (num == null ? 0 : num.hashCode())) * 31, 31), 31), 31, this.f39681j), 31, this.f39682k), 31, this.f39683l);
        String str = this.f39684m;
        return iM10161d + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlatformImportProgress(importId=", this.f39672a, ", platform=", this.f39673b, ", status=");
        ml1.m7235w(sbM7228p, this.f39674c, ", stage=", this.f39675d, ", progressPercent=");
        sbM7228p.append(this.f39676e);
        sbM7228p.append(", processedTracks=");
        sbM7228p.append(this.f39677f);
        sbM7228p.append(", totalTracks=");
        sbM7228p.append(this.f39678g);
        sbM7228p.append(", importedTracks=");
        sbM7228p.append(this.f39679h);
        sbM7228p.append(", skippedTracks=");
        sbM7228p.append(this.f39680i);
        sbM7228p.append(", sequence=");
        sbM7228p.append(this.f39681j);
        tc5.m10182y(sbM7228p, ", createdAt=", this.f39682k, ", updatedAt=");
        tc5.m10181x(sbM7228p, this.f39683l, ", errorCode=", this.f39684m);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
