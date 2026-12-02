package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nt6 {

    /* JADX INFO: renamed from: a */
    public final long f24343a;

    /* JADX INFO: renamed from: b */
    public final long f24344b;

    /* JADX INFO: renamed from: c */
    public final long f24345c;

    /* JADX INFO: renamed from: d */
    public final boolean f24346d;

    /* JADX INFO: renamed from: e */
    public final float f24347e;

    /* JADX INFO: renamed from: f */
    public final long f24348f;

    /* JADX INFO: renamed from: g */
    public final long f24349g;

    /* JADX INFO: renamed from: h */
    public final boolean f24350h;

    /* JADX INFO: renamed from: i */
    public final byte f24351i;

    /* JADX INFO: renamed from: j */
    public final long f24352j;

    /* JADX INFO: renamed from: k */
    public final float f24353k;

    /* JADX INFO: renamed from: l */
    public final long f24354l;

    /* JADX INFO: renamed from: m */
    public final ArrayList f24355m;

    /* JADX INFO: renamed from: n */
    public final long f24356n;

    /* JADX INFO: renamed from: o */
    public boolean f24357o;

    /* JADX INFO: renamed from: p */
    public boolean f24358p;

    /* JADX INFO: renamed from: q */
    public nt6 f24359q;

    /* JADX WARN: Multi-variable type inference failed */
    public nt6(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6, float f2, long j7) {
        this.f24343a = j;
        this.f24344b = j2;
        this.f24345c = j3;
        this.f24346d = z;
        this.f24347e = f;
        this.f24348f = j4;
        this.f24349g = j5;
        this.f24350h = z2;
        this.f24351i = i;
        this.f24352j = j6;
        this.f24353k = f2;
        this.f24354l = j7;
        this.f24356n = 0L;
        this.f24357o = z3;
        this.f24358p = z3;
    }

    /* JADX INFO: renamed from: a */
    public final void m7707a() {
        nt6 nt6Var = this.f24359q;
        if (nt6Var == null) {
            this.f24357o = true;
            this.f24358p = true;
        } else if (nt6Var != null) {
            nt6Var.m7707a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final List m7708b() {
        ArrayList arrayList = this.f24355m;
        return arrayList == null ? wn2.f38991i : arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7709c() {
        nt6 nt6Var = this.f24359q;
        if (nt6Var != null) {
            return nt6Var.m7709c();
        }
        return this.f24357o || this.f24358p;
    }

    public final String toString() {
        String strM7330b = mt6.m7330b(this.f24343a);
        String strM7697i = nq5.m7697i(this.f24345c);
        String strM7697i2 = nq5.m7697i(this.f24349g);
        boolean zM7709c = m7709c();
        String strM11106a = vt6.m11106a(this.f24351i);
        List listM7708b = m7708b();
        String strM7697i3 = nq5.m7697i(this.f24352j);
        String strM7697i4 = nq5.m7697i(this.f24354l);
        StringBuilder sbM10177t = tc5.m10177t(this.f24344b, "PointerInputChange(id=", strM7330b, ", uptimeMillis=");
        sbM10177t.append(", position=");
        sbM10177t.append(strM7697i);
        sbM10177t.append(", pressed=");
        sbM10177t.append(this.f24346d);
        sbM10177t.append(", pressure=");
        sbM10177t.append(this.f24347e);
        sbM10177t.append(", previousUptimeMillis=");
        tc5.m10181x(sbM10177t, this.f24348f, ", previousPosition=", strM7697i2);
        sbM10177t.append(", previousPressed=");
        sbM10177t.append(this.f24350h);
        sbM10177t.append(", isConsumed=");
        sbM10177t.append(zM7709c);
        sbM10177t.append(", type=");
        sbM10177t.append(strM11106a);
        sbM10177t.append(", historical=");
        sbM10177t.append(listM7708b);
        sbM10177t.append(", scrollDelta=");
        sbM10177t.append(strM7697i3);
        sbM10177t.append(", scaleFactor=");
        sbM10177t.append(this.f24353k);
        return tc5.m10173p(sbM10177t, ", panOffset=", strM7697i4, ")");
    }

    public nt6(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, int i, ArrayList arrayList, long j6, float f2, long j7, long j8) {
        this(j, j2, j3, z, f, j4, j5, z2, false, i, j6, f2, j7);
        this.f24355m = arrayList;
        this.f24356n = j8;
    }
}
