package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wj6 implements xj6 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f38846a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f38847b;

    public wj6(ArrayList arrayList, ArrayList arrayList2) {
        this.f38846a = arrayList;
        this.f38847b = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wj6)) {
            return false;
        }
        wj6 wj6Var = (wj6) obj;
        return this.f38846a.equals(wj6Var.f38846a) && this.f38847b.equals(wj6Var.f38847b);
    }

    public final int hashCode() {
        return this.f38847b.hashCode() + (this.f38846a.hashCode() * 31);
    }

    public final String toString() {
        return "Ready(operations=" + this.f38846a + ", previewTrackIds=" + this.f38847b + ")";
    }
}
