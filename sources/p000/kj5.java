package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kj5 {

    /* JADX INFO: renamed from: a */
    public final int f17993a;

    /* JADX INFO: renamed from: b */
    public final float f17994b;

    /* JADX INFO: renamed from: c */
    public final float f17995c;

    /* JADX INFO: renamed from: d */
    public final float f17996d;

    /* JADX INFO: renamed from: e */
    public final long f17997e;

    public kj5(int i, float f, float f2, float f3, long j) {
        this.f17993a = i;
        this.f17994b = f;
        this.f17995c = f2;
        this.f17996d = f3;
        this.f17997e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kj5.class == obj.getClass()) {
            kj5 kj5Var = (kj5) obj;
            return this.f17995c == kj5Var.f17995c && this.f17996d == kj5Var.f17996d && this.f17994b == kj5Var.f17994b && this.f17993a == kj5Var.f17993a && this.f17997e == kj5Var.f17997e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f17997e) + tc5.m10160c(this.f17993a, ml1.m7213a(this.f17994b, ml1.m7213a(this.f17996d, Float.hashCode(this.f17995c) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "NavigationEvent(touchX=" + this.f17995c + ", touchY=" + this.f17996d + ", progress=" + this.f17994b + ", swipeEdge=" + this.f17993a + ", frameTimeMillis=" + this.f17997e + ')';
    }
}
