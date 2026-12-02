package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fw0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f10132a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pv8 f10133b;

    public /* synthetic */ fw0(pv8 pv8Var, byte b) {
        this.f10132a = b;
        this.f10133b = pv8Var;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        byte b = this.f10132a;
        ap1 ap1Var = ap1.f1423i;
        nn1 nn1Var2 = null;
        pv8 pv8Var = this.f10133b;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                Object objM5370t = iz1.m5370t(new yp6(pv8Var, rt6Var, nn1Var2, (byte) 9), nn1Var);
                if (objM5370t != ap1Var) {
                    objM5370t = dc9Var;
                }
                return objM5370t == ap1Var ? objM5370t : dc9Var;
            case 1:
                Object objM5370t2 = iz1.m5370t(new j27(pv8Var, rt6Var, true, (nn1) null), nn1Var);
                if (objM5370t2 != ap1Var) {
                    objM5370t2 = dc9Var;
                }
                return objM5370t2 == ap1Var ? objM5370t2 : dc9Var;
            default:
                Object objM5370t3 = iz1.m5370t(new j27(pv8Var, rt6Var, false, (nn1) null), nn1Var);
                if (objM5370t3 != ap1Var) {
                    objM5370t3 = dc9Var;
                }
                return objM5370t3 == ap1Var ? objM5370t3 : dc9Var;
        }
    }
}
