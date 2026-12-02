package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fx8 {

    /* JADX INFO: renamed from: a */
    public final long f10202a;

    /* JADX INFO: renamed from: b */
    public final long f10203b;

    public fx8(long j, long j2) {
        this.f10202a = j;
        this.f10203b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fx8)) {
            return false;
        }
        fx8 fx8Var = (fx8) obj;
        long j = fx8Var.f10202a;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f10202a, j) && ua9.m10669a(this.f10203b, fx8Var.f10203b);
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return Long.hashCode(this.f10203b) + (Long.hashCode(this.f10202a) * 31);
    }

    public final String toString() {
        return tc5.m10170m("SelectionColors(selectionHandleColor=", bc1.m1011i(this.f10202a), ", selectionBackgroundColor=", bc1.m1011i(this.f10203b), ")");
    }
}
