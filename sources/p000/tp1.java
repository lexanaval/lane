package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class tp1 {
    public static final sp1 Companion = new sp1();

    /* JADX INFO: renamed from: g */
    public static final kf4[] f34475g = {null, null, null, o99.m7840K(hj4.f12910j, new mj1((byte) 22)), null, null};

    /* JADX INFO: renamed from: a */
    public final String f34476a;

    /* JADX INFO: renamed from: b */
    public final String f34477b;

    /* JADX INFO: renamed from: c */
    public final String f34478c;

    /* JADX INFO: renamed from: d */
    public final List f34479d;

    /* JADX INFO: renamed from: e */
    public final String f34480e;

    /* JADX INFO: renamed from: f */
    public final boolean f34481f;

    public /* synthetic */ tp1(int i, String str, String str2, String str3, List list, String str4, boolean z) {
        if (16 != (i & 16)) {
            s85.m9651F(i, 16, rp1.f30912a.mo24e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f34476a = "";
        } else {
            this.f34476a = str;
        }
        if ((i & 2) == 0) {
            this.f34477b = "";
        } else {
            this.f34477b = str2;
        }
        if ((i & 4) == 0) {
            this.f34478c = "";
        } else {
            this.f34478c = str3;
        }
        if ((i & 8) == 0) {
            this.f34479d = wn2.f38991i;
        } else {
            this.f34479d = list;
        }
        this.f34480e = str4;
        if ((i & 32) == 0) {
            this.f34481f = true;
        } else {
            this.f34481f = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tp1)) {
            return false;
        }
        tp1 tp1Var = (tp1) obj;
        return z14.m12812k(this.f34476a, tp1Var.f34476a) && z14.m12812k(this.f34477b, tp1Var.f34477b) && z14.m12812k(this.f34478c, tp1Var.f34478c) && z14.m12812k(this.f34479d, tp1Var.f34479d) && z14.m12812k(this.f34480e, tp1Var.f34480e) && this.f34481f == tp1Var.f34481f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f34481f) + wv8.m11684c(wv8.m11682a(wv8.m11684c(wv8.m11684c(this.f34476a.hashCode() * 31, this.f34477b, 31), this.f34478c, 31), 31, this.f34479d), this.f34480e, 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("CreatePlaylist(playlistImageUrl=", this.f34476a, ", playlistName=", this.f34477b, ", playlistDescription=");
        sbM7228p.append(this.f34478c);
        sbM7228p.append(", playlistTracks=");
        sbM7228p.append(this.f34479d);
        sbM7228p.append(", creatorLid=");
        sbM7228p.append(this.f34480e);
        sbM7228p.append(", allowCollaboratorInvites=");
        sbM7228p.append(this.f34481f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public tp1(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f34476a = str;
        this.f34477b = str2;
        this.f34478c = str3;
        this.f34479d = wn2.f38991i;
        this.f34480e = str4;
        this.f34481f = true;
    }
}
