package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class px3 {

    /* JADX INFO: renamed from: a */
    public final long f28052a;

    /* JADX INFO: renamed from: b */
    public final long f28053b;

    /* JADX INFO: renamed from: c */
    public final long f28054c;

    /* JADX INFO: renamed from: d */
    public final boolean f28055d;

    /* JADX INFO: renamed from: e */
    public final float f28056e;

    /* JADX INFO: renamed from: f */
    public final long f28057f;

    /* JADX INFO: renamed from: g */
    public final long f28058g;

    /* JADX INFO: renamed from: h */
    public final boolean f28059h;

    /* JADX INFO: renamed from: i */
    public boolean f28060i;

    public px3(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2) {
        this.f28052a = j;
        this.f28053b = j2;
        this.f28054c = j3;
        this.f28055d = z;
        this.f28056e = f;
        this.f28057f = j4;
        this.f28058g = j5;
        this.f28059h = z2;
    }

    public final String toString() {
        String strM7330b = mt6.m7330b(this.f28052a);
        String strM7697i = nq5.m7697i(this.f28054c);
        String strM7697i2 = nq5.m7697i(this.f28058g);
        boolean z = this.f28060i;
        StringBuilder sbM10177t = tc5.m10177t(this.f28053b, "IndirectPointerInputChange(id=", strM7330b, ", uptimeMillis=");
        sbM10177t.append(", position=");
        sbM10177t.append(strM7697i);
        sbM10177t.append(", pressed=");
        sbM10177t.append(this.f28055d);
        sbM10177t.append(", pressure=");
        sbM10177t.append(this.f28056e);
        sbM10177t.append(", previousUptimeMillis=");
        tc5.m10181x(sbM10177t, this.f28057f, ", previousPosition=", strM7697i2);
        sbM10177t.append(", previousPressed=");
        sbM10177t.append(this.f28059h);
        sbM10177t.append(", isConsumed=");
        sbM10177t.append(z);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
