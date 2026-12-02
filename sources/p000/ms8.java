package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ms8 {

    /* JADX INFO: renamed from: b */
    public static final ms8 f22727b = new ms8(0);

    /* JADX INFO: renamed from: c */
    public static final ms8 f22728c = new ms8(1);

    /* JADX INFO: renamed from: d */
    public static final ms8 f22729d = new ms8(2);

    /* JADX INFO: renamed from: a */
    public final int f22730a;

    public ms8(int i) {
        this.f22730a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ms8) {
            return this.f22730a == ((ms8) obj).f22730a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f22730a;
    }

    public final String toString() {
        int i = this.f22730a;
        if (i == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() != 1) {
            return ml1.m7224l("TextDecoration[", rp4.m9372a(arrayList, ", ", null, 62), "]");
        }
        return "TextDecoration." + arrayList.get(0);
    }
}
