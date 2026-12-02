package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cv2 {

    /* JADX INFO: renamed from: a */
    public final int f5140a;

    /* JADX INFO: renamed from: b */
    public final ch2 f5141b;

    public cv2(int i, ch2 ch2Var) {
        this.f5140a = i;
        this.f5141b = ch2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cv2)) {
            return false;
        }
        cv2 cv2Var = (cv2) obj;
        return this.f5140a == cv2Var.f5140a && this.f5141b.equals(cv2Var.f5141b);
    }

    public final int hashCode() {
        return this.f5141b.hashCode() + (Integer.hashCode(this.f5140a) * 31);
    }

    public final String toString() {
        return "FinaleCover(image=" + this.f5140a + ", pose=" + this.f5141b + ")";
    }
}
