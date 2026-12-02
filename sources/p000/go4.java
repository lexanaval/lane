package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class go4 {

    /* JADX INFO: renamed from: b */
    public static final List f11565b = zl5.m13005E(new go4(1), new go4(2), new go4(4));

    /* JADX INFO: renamed from: a */
    public final byte f11566a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ go4(int i) {
        this.f11566a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof go4) {
            return this.f11566a == ((go4) obj).f11566a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11566a);
    }

    public final String toString() {
        byte b = this.f11566a;
        if (b == 1) {
            return "CR";
        }
        if (b == 2) {
            return "LF";
        }
        if (b == 4) {
            return "CRLF";
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : f11565b) {
            if ((((go4) obj).f11566a | b) == b) {
                arrayList.add(obj);
            }
        }
        return arrayList.toString();
    }
}
