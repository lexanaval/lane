package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: renamed from: bl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0062bl implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f2904a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2905b;

    public /* synthetic */ C0062bl(Object obj, byte b) {
        this.f2904a = b;
        this.f2905b = obj;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        byte b = this.f2904a;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f2905b;
        switch (b) {
            case 0:
                Object objM12816o = z14.m12816o(rt6Var, new C0022al((C0098cl) obj, null, (byte) 0), nn1Var);
                return objM12816o == ap1Var ? objM12816o : dc9Var;
            case 1:
                return z14.m12816o(rt6Var, new o53(new rg2((byte) 25), (ae6) obj, null), nn1Var);
            case 2:
                Object objM5370t = iz1.m5370t(new tw3(rt6Var, (l12) obj, null, (byte) 10), nn1Var);
                return objM5370t == ap1Var ? objM5370t : dc9Var;
            case 3:
                Object objM3602n1 = ((fp8) rt6Var).m3602n1(new sw0((yn1) obj, null, (byte) 2), nn1Var);
                return objM3602n1 == ap1Var ? objM3602n1 : dc9Var;
            case 4:
                Object objM12816o2 = z14.m12816o(rt6Var, new sh4((lm8) obj, (nn1) null, (byte) 4), nn1Var);
                return objM12816o2 == ap1Var ? objM12816o2 : dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                Object objM12816o3 = z14.m12816o(rt6Var, new C0022al(new tz6(1, (zr8) obj, zr8.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0, (byte) 24), null, (byte) 1), nn1Var);
                if (objM12816o3 != ap1Var) {
                    objM12816o3 = dc9Var;
                }
                return objM12816o3 == ap1Var ? objM12816o3 : dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                Object objM5370t2 = iz1.m5370t(new yp6((ot8) obj, rt6Var, null, (byte) 8), nn1Var);
                return objM5370t2 == ap1Var ? objM5370t2 : dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                yu8 yu8Var = (yu8) obj;
                Object objM6945d = lq4.m6945d(rt6Var, yu8Var.f42406z, yu8Var.f42405y, nn1Var);
                return objM6945d == ap1Var ? objM6945d : dc9Var;
            default:
                Object objM5370t3 = iz1.m5370t(new C0872xh(rt6Var, (rs8) obj, (nn1) null, (byte) 20), nn1Var);
                if (objM5370t3 != ap1Var) {
                    objM5370t3 = dc9Var;
                }
                return objM5370t3 == ap1Var ? objM5370t3 : dc9Var;
        }
    }
}
