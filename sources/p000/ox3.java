package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ox3 {

    /* JADX INFO: renamed from: a */
    public final int f26449a;

    public final boolean equals(Object obj) {
        if (obj instanceof ox3) {
            return this.f26449a == ((ox3) obj).f26449a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26449a);
    }

    public final String toString() {
        return tc5.m10168k(this.f26449a, "IndirectPointerEventPrimaryDirectionalMotionAxis(value=", ")");
    }
}
