package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y07 implements b17 {

    /* JADX INFO: renamed from: i */
    public final String f41113i;

    public y07(String str) {
        this.f41113i = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof y07) && this.f41113i.equals(((y07) obj).f41113i);
        }
        return true;
    }

    public final int hashCode() {
        return this.f41113i.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("InvalidResponse(message=", this.f41113i, ")");
    }
}
