package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class l69 {
    public static final k69 Companion = new k69();

    /* JADX INFO: renamed from: f */
    public static final kf4[] f19227f = {null, null, o99.m7840K(hj4.f12910j, new w39((byte) 5)), null, null};

    /* JADX INFO: renamed from: a */
    public final long f19228a;

    /* JADX INFO: renamed from: b */
    public final long f19229b;

    /* JADX INFO: renamed from: c */
    public final List f19230c;

    /* JADX INFO: renamed from: d */
    public final boolean f19231d;

    /* JADX INFO: renamed from: e */
    public final String f19232e;

    public /* synthetic */ l69(int i, long j, long j2, List list, boolean z, String str) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, j69.f15787a.mo24e());
            throw null;
        }
        this.f19228a = j;
        this.f19229b = j2;
        if ((i & 4) == 0) {
            this.f19230c = wn2.f38991i;
        } else {
            this.f19230c = list;
        }
        z = (i & 8) == 0 ? false : z;
        this.f19231d = z;
        if ((i & 16) == 0) {
            this.f19232e = z ? "available" : "unknown";
        } else {
            this.f19232e = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l69)) {
            return false;
        }
        l69 l69Var = (l69) obj;
        return this.f19228a == l69Var.f19228a && this.f19229b == l69Var.f19229b && z14.m12812k(this.f19230c, l69Var.f19230c) && this.f19231d == l69Var.f19231d && z14.m12812k(this.f19232e, l69Var.f19232e);
    }

    public final int hashCode() {
        return this.f19232e.hashCode() + wv8.m11683b(wv8.m11682a(tc5.m10161d(Long.hashCode(this.f19228a) * 31, 31, this.f19229b), 31, this.f19230c), 31, this.f19231d);
    }

    public final String toString() {
        StringBuilder sbM10176s = tc5.m10176s(this.f19228a, "TrackStats(likesCount=", ", commentsCount=");
        sbM10176s.append(this.f19229b);
        sbM10176s.append(", artistDetails=");
        sbM10176s.append(this.f19230c);
        sbM10176s.append(", hasLyrics=");
        sbM10176s.append(this.f19231d);
        sbM10176s.append(", lyricsStatus=");
        sbM10176s.append(this.f19232e);
        sbM10176s.append(")");
        return sbM10176s.toString();
    }

    public l69(long j, long j2, List list, boolean z, String str) {
        this.f19228a = j;
        this.f19229b = j2;
        this.f19230c = list;
        this.f19231d = z;
        this.f19232e = str;
    }
}
