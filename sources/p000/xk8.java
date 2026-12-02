package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xk8 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f40523a;

    public xk8(ArrayList arrayList) {
        this.f40523a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof xk8) && this.f40523a.equals(((xk8) obj).f40523a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f40523a.hashCode();
    }

    public final String toString() {
        return "Array(items=" + this.f40523a + ")";
    }
}
