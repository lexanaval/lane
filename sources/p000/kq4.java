package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kq4 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f18478a;

    /* JADX INFO: renamed from: b */
    public final int f18479b;

    public kq4(int i, ArrayList arrayList) {
        this.f18478a = arrayList;
        this.f18479b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kq4)) {
            return false;
        }
        kq4 kq4Var = (kq4) obj;
        return this.f18478a.equals(kq4Var.f18478a) && this.f18479b == kq4Var.f18479b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f18479b) + (this.f18478a.hashCode() * 31);
    }

    public final String toString() {
        return "ListeningHistoryPlaybackSelection(tracks=" + this.f18478a + ", startIndex=" + this.f18479b + ")";
    }
}
