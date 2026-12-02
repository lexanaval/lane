package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ct5 implements gt5 {

    /* JADX INFO: renamed from: a */
    public final String f5077a;

    public ct5(String str) {
        str.getClass();
        this.f5077a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ct5) && z14.m12812k(this.f5077a, ((ct5) obj).f5077a);
    }

    public final int hashCode() {
        return this.f5077a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Error(message=", this.f5077a, ")");
    }
}
