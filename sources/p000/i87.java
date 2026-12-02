package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i87 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f14069a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ef5 f14070b;

    public /* synthetic */ i87(ef5 ef5Var, byte b) {
        this.f14069a = b;
        this.f14070b = ef5Var;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        byte b = this.f14069a;
        ef5 ef5Var = this.f14070b;
        switch (b) {
            case 0:
                return z14.m12816o(rt6Var, new h87(ef5Var, null, (byte) 0), nn1Var);
            case 1:
                return z14.m12816o(rt6Var, new h87(ef5Var, null, (byte) 1), nn1Var);
            case 2:
                return pq8.m8468d(rt6Var, null, null, new v26(ef5Var, (byte) 24), nn1Var, 7);
            case 3:
                return pq8.m8468d(rt6Var, null, null, new v26(ef5Var, (byte) 25), nn1Var, 7);
            default:
                return z14.m12816o(rt6Var, new C0022al(ef5Var, null, (byte) 2), nn1Var);
        }
    }
}
