package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hb6 {

    /* JADX INFO: renamed from: a */
    public final String f12494a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f12495b;

    /* JADX INFO: renamed from: c */
    public final String f12496c;

    /* JADX INFO: renamed from: d */
    public final String f12497d;

    /* JADX INFO: renamed from: e */
    public final String f12498e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f12499f;

    /* JADX INFO: renamed from: g */
    public final long f12500g;

    public hb6(String str, ArrayList arrayList, String str2, String str3, String str4, LinkedHashMap linkedHashMap, long j) {
        tc5.m10180w(str, str2, str3);
        this.f12494a = str;
        this.f12495b = arrayList;
        this.f12496c = str2;
        this.f12497d = str3;
        this.f12498e = str4;
        this.f12499f = linkedHashMap;
        this.f12500g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hb6)) {
            return false;
        }
        hb6 hb6Var = (hb6) obj;
        return z14.m12812k(this.f12494a, hb6Var.f12494a) && this.f12495b.equals(hb6Var.f12495b) && z14.m12812k(this.f12496c, hb6Var.f12496c) && z14.m12812k(this.f12497d, hb6Var.f12497d) && z14.m12812k(this.f12498e, hb6Var.f12498e) && this.f12499f.equals(hb6Var.f12499f) && this.f12500g == hb6Var.f12500g;
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c((this.f12495b.hashCode() + (this.f12494a.hashCode() * 31)) * 31, this.f12496c, 31), this.f12497d, 31);
        String str = this.f12498e;
        return Long.hashCode(this.f12500g) + ((this.f12499f.hashCode() + ((iM11684c + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackWave(playlistId=");
        sb.append(this.f12494a);
        sb.append(", tracks=");
        sb.append(this.f12495b);
        sb.append(", waveId=");
        ml1.m7235w(sb, this.f12496c, ", cursor=", this.f12497d, ", nextCursor=");
        sb.append(this.f12498e);
        sb.append(", trackingByTrackId=");
        sb.append(this.f12499f);
        sb.append(", expiresAt=");
        return ml1.m7223k(this.f12500g, ")", sb);
    }
}
