package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tx7 implements sd7 {

    /* JADX INFO: renamed from: i */
    public final String f34833i;

    public tx7(String str) {
        str.getClass();
        this.f34833i = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tx7.class != obj.getClass()) {
            return false;
        }
        return z14.m12812k(this.f34833i, ((tx7) obj).f34833i);
    }

    public final int hashCode() {
        return this.f34833i.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("ScriptQualifier(script='", this.f34833i, "')");
    }
}
