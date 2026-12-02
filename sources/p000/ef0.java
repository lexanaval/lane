package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ef0 extends zw0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f7600a;

    public ef0(ArrayList arrayList) {
        this.f7600a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zw0)) {
            return false;
        }
        return this.f7600a.equals(((ef0) ((zw0) obj)).f7600a);
    }

    public final int hashCode() {
        return 1000003 ^ this.f7600a.hashCode();
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f7600a + "}";
    }
}
