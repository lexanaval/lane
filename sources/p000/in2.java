package p000;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class in2 {

    /* JADX INFO: renamed from: a */
    public byte f14887a = 1;

    /* JADX INFO: renamed from: b */
    public final la5 f14888b;

    /* JADX INFO: renamed from: c */
    public la5 f14889c;

    /* JADX INFO: renamed from: d */
    public la5 f14890d;

    /* JADX INFO: renamed from: e */
    public int f14891e;

    /* JADX INFO: renamed from: f */
    public int f14892f;

    public in2(la5 la5Var) {
        this.f14888b = la5Var;
        this.f14889c = la5Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m5221a() {
        this.f14887a = (byte) 1;
        this.f14889c = this.f14888b;
        this.f14892f = 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5222b() {
        ia5 ia5VarM12554b = this.f14889c.f19460b.m12554b();
        int iM3227a = ia5VarM12554b.m3227a(6);
        return !(iM3227a == 0 || ((ByteBuffer) ia5VarM12554b.f8666l).get(iM3227a + ia5VarM12554b.f8663i) == 0) || this.f14891e == 65039;
    }
}
