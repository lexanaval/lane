package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vw0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f37696a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ o09 f37697b;

    public /* synthetic */ vw0(o09 o09Var, byte b) {
        this.f37696a = b;
        this.f37697b = o09Var;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        byte b = this.f37696a;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        o09 o09Var = this.f37697b;
        switch (b) {
            case 0:
                Object objM5370t = iz1.m5370t(new uw0(rt6Var, o09Var, null, (byte) 0), nn1Var);
                return objM5370t == ap1Var ? objM5370t : dc9Var;
            default:
                Object objM5370t2 = iz1.m5370t(new uw0(rt6Var, o09Var, null, (byte) 1), nn1Var);
                return objM5370t2 == ap1Var ? objM5370t2 : dc9Var;
        }
    }
}
