package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ih6 {

    /* JADX INFO: renamed from: a */
    public final j39 f14586a;

    /* JADX INFO: renamed from: b */
    public final String f14587b;

    /* JADX INFO: renamed from: c */
    public final List f14588c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f14589d;

    public ih6(j39 j39Var, String str, List list, ArrayList arrayList) {
        j39Var.getClass();
        str.getClass();
        list.getClass();
        this.f14586a = j39Var;
        this.f14587b = str;
        this.f14588c = list;
        this.f14589d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ih6)) {
            return false;
        }
        ih6 ih6Var = (ih6) obj;
        return z14.m12812k(this.f14586a, ih6Var.f14586a) && z14.m12812k(this.f14587b, ih6Var.f14587b) && z14.m12812k(this.f14588c, ih6Var.f14588c) && this.f14589d.equals(ih6Var.f14589d);
    }

    public final int hashCode() {
        return this.f14589d.hashCode() + wv8.m11682a(wv8.m11684c(this.f14586a.hashCode() * 31, this.f14587b, 31), 31, this.f14588c);
    }

    public final String toString() {
        return "PlayerTrackMetadata(track=" + this.f14586a + ", artistsDisplayedName=" + this.f14587b + ", artistAvatars=" + this.f14588c + ", artists=" + this.f14589d + ")";
    }
}
