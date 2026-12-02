package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kr1 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f18503a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public Object mo6377a(jr1 jr1Var) {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kr1) {
            return this.f18503a.equals(((kr1) obj).f18503a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f18503a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.f18503a + ')';
    }
}
