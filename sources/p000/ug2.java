package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ug2 {
    public static final tg2 Companion = new tg2();

    /* JADX INFO: renamed from: a */
    public final String f35636a;

    /* JADX INFO: renamed from: b */
    public final long f35637b;

    public /* synthetic */ ug2(long j, int i, String str) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, sg2.f32238a.mo24e());
            throw null;
        }
        this.f35636a = str;
        this.f35637b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ug2)) {
            return false;
        }
        ug2 ug2Var = (ug2) obj;
        return z14.m12812k(this.f35636a, ug2Var.f35636a) && this.f35637b == ug2Var.f35637b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f35637b) + (this.f35636a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f35637b, "EchoMemoryData(trackId=", this.f35636a, ", returnCount=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
