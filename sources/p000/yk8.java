package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yk8 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f42001a;

    public yk8(LinkedHashMap linkedHashMap) {
        this.f42001a = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof yk8) && this.f42001a.equals(((yk8) obj).f42001a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f42001a.hashCode();
    }

    public final String toString() {
        return "Plurals(items=" + this.f42001a + ")";
    }
}
