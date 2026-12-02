package p000;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pt2 {

    /* JADX INFO: renamed from: a */
    public final String f27848a;

    /* JADX INFO: renamed from: b */
    public final Map f27849b;

    public pt2(String str, Map map) {
        this.f27848a = str;
        this.f27849b = map;
    }

    /* JADX INFO: renamed from: a */
    public static pt2 m8496a(String str) {
        return new pt2(str, Collections.EMPTY_MAP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pt2)) {
            return false;
        }
        pt2 pt2Var = (pt2) obj;
        return this.f27848a.equals(pt2Var.f27848a) && this.f27849b.equals(pt2Var.f27849b);
    }

    public final int hashCode() {
        return this.f27849b.hashCode() + (this.f27848a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f27848a + ", properties=" + this.f27849b.values() + "}";
    }
}
