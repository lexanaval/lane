package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ll3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19999i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f20000j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f20001k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f20002l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f20003m;

    public /* synthetic */ ll3(pl3 pl3Var, int i, s01 s01Var, int i2, boolean z) {
        this.f19999i = (byte) 0;
        this.f20002l = pl3Var;
        this.f20000j = i;
        this.f20003m = s01Var;
        this.f20001k = i2;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f19999i) {
            case 0:
                pl3 pl3Var = (pl3) this.f20002l;
                int i = this.f20000j;
                s01 s01Var = (s01) this.f20003m;
                int i2 = this.f20001k;
                try {
                    pl3Var.f27443s.getClass();
                    s01Var.m9461K(i2);
                    pl3Var.f27430E.m12230t(i, zq2.f43751p);
                    synchronized (pl3Var) {
                        pl3Var.f27432G.remove(Integer.valueOf(i));
                    }
                } catch (IOException unused) {
                }
                return dc9.f5870a;
            case 1:
                p36 p36Var = (p36) this.f20002l;
                String str = (String) this.f20003m;
                int i3 = this.f20000j;
                return "Expected " + p36Var.f26747a + " but got " + str.subSequence(i3, this.f20001k + i3 + 1).toString();
            default:
                e65.m2776G((zo1) this.f20002l, null, null, new fc6((l12) this.f20003m, this.f20000j, this.f20001k, null), 3);
                return dc9.f5870a;
        }
    }

    public /* synthetic */ ll3(Object obj, Object obj2, int i, int i2, byte b) {
        this.f19999i = b;
        this.f20002l = obj;
        this.f20003m = obj2;
        this.f20000j = i;
        this.f20001k = i2;
    }
}
