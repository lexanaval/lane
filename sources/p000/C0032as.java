package p000;

import java.util.Map;

/* JADX INFO: renamed from: as */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0032as extends qa4 implements m83 {

    /* JADX INFO: renamed from: k */
    public static final C0032as f1579k;

    /* JADX INFO: renamed from: l */
    public static final C0032as f1580l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f1581j;

    static {
        int i = 2;
        f1579k = new C0032as(i, (byte) 0);
        f1580l = new C0032as(i, (byte) 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0032as(int i, byte b) {
        super(i);
        this.f1581j = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        switch (this.f1581j) {
            case 0:
                long j = ((x04) obj).f39501a;
                long j2 = ((x04) obj2).f39501a;
                Map map = uk9.f35825a;
                return x11.m11775L(0.0f, 400.0f, new x04(4294967297L), 1);
            default:
                ep2 ep2Var = (ep2) obj2;
                return Boolean.valueOf(((ep2) obj) == ep2Var && ep2Var == ep2.f8161k);
        }
    }
}
