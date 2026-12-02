package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xq0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f40757a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40758b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40759c;

    public /* synthetic */ xq0(Object obj, Object obj2, byte b) {
        this.f40757a = b;
        this.f40758b = obj;
        this.f40759c = obj2;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        byte b = this.f40757a;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f40759c;
        Object obj2 = this.f40758b;
        switch (b) {
            case 0:
                return z14.m12816o(rt6Var, new wq0((ChoreographerFrameCallbackC0539oi) obj2, (Float) obj, null, (byte) 0), nn1Var);
            case 1:
                Object objM5370t = iz1.m5370t(new C0240ge((Object) rt6Var, obj2, obj, (nn1) null, (byte) 1), nn1Var);
                return objM5370t == ap1Var ? objM5370t : dc9Var;
            case 2:
                return !((y77) obj2).m12492b() ? z14.m12816o(rt6Var, new sw0((w73) obj, null, (byte) 1), nn1Var) : dc9Var;
            default:
                Object objM5370t2 = iz1.m5370t(new j27((Object) rt6Var, obj2, obj, (nn1) null, (byte) 13), nn1Var);
                return objM5370t2 == ap1Var ? objM5370t2 : dc9Var;
        }
    }
}
