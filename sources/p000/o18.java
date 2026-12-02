package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o18 {

    /* JADX INFO: renamed from: a */
    public long f24683a;

    /* JADX INFO: renamed from: b */
    public oi9 f24684b;

    /* JADX INFO: renamed from: c */
    public boolean f24685c;

    /* JADX INFO: renamed from: d */
    public float f24686d;

    /* JADX INFO: renamed from: e */
    public final C0292ht f24687e = new C0292ht(0.0f);

    /* JADX INFO: renamed from: f */
    public C0292ht f24688f;

    /* JADX INFO: renamed from: g */
    public long f24689g;

    /* JADX INFO: renamed from: h */
    public long f24690h;

    public final String toString() {
        long j = this.f24683a;
        oi9 oi9Var = this.f24684b;
        boolean z = this.f24685c;
        float f = this.f24686d;
        C0292ht c0292ht = this.f24688f;
        long j2 = this.f24689g;
        long j3 = this.f24690h;
        StringBuilder sb = new StringBuilder("progress nanos: ");
        sb.append(j);
        sb.append(", animationSpec: ");
        sb.append(oi9Var);
        sb.append(", isComplete: ");
        sb.append(z);
        sb.append(", value: ");
        sb.append(f);
        sb.append(", start: ");
        sb.append(this.f24687e);
        sb.append(", initialVelocity: ");
        sb.append(c0292ht);
        tc5.m10182y(sb, ", durationNanos: ", j2, ", animationSpecDuration: ");
        sb.append(j3);
        return sb.toString();
    }
}
