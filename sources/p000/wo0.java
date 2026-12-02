package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wo0 implements zo0 {

    /* JADX INFO: renamed from: i */
    public final String f39023i;

    public wo0(String str) {
        this.f39023i = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof wo0) && this.f39023i.equals(((wo0) obj).f39023i);
        }
        return true;
    }

    public final int hashCode() {
        return this.f39023i.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("InvalidResponse(message=", this.f39023i, ")");
    }
}
