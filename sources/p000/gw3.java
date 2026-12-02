package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gw3 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f11872a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ef5 f11873b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ef5 f11874c;

    public /* synthetic */ gw3(ef5 ef5Var, ef5 ef5Var2, byte b) {
        this.f11872a = b;
        this.f11873b = ef5Var;
        this.f11874c = ef5Var2;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        switch (this.f11872a) {
            case 0:
                return z14.m12816o(rt6Var, new wq0(this.f11873b, this.f11874c, null, (byte) 2), nn1Var);
            default:
                zj7 zj7Var = new zj7();
                return hz0.m4778j0(rt6Var, new xg6(zj7Var, (byte) 0), new C0533oc((Object) zj7Var, (Object) rt6Var, this.f11873b, (Object) this.f11874c, (byte) 18), new kc2(zj7Var, (byte) 3), nn1Var, 4);
        }
    }
}
