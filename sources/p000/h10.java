package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h10 implements i10 {

    /* JADX INFO: renamed from: a */
    public final List f12015a;

    /* JADX INFO: renamed from: b */
    public final String f12016b;

    public h10(List list, String str) {
        str.getClass();
        this.f12015a = list;
        this.f12016b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h10)) {
            return false;
        }
        h10 h10Var = (h10) obj;
        return this.f12015a.equals(h10Var.f12015a) && z14.m12812k(this.f12016b, h10Var.f12016b);
    }

    public final int hashCode() {
        return this.f12016b.hashCode() + (this.f12015a.hashCode() * 961);
    }

    public final String toString() {
        return "PlayRecentQueue(tracks=" + this.f12015a + ", startIndex=0, artistId=" + this.f12016b + ")";
    }
}
