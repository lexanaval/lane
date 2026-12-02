package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yg6 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f41857a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ef5 f41858b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f41859c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f41860d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f41861e;

    public yg6(zo1 zo1Var, ef5 ef5Var, ee5 ee5Var, ef5 ef5Var2) {
        this.f41859c = zo1Var;
        this.f41858b = ef5Var;
        this.f41860d = ee5Var;
        this.f41861e = ef5Var2;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        byte b = this.f41857a;
        Object obj = this.f41861e;
        Object obj2 = this.f41860d;
        Object obj3 = this.f41859c;
        switch (b) {
            case 0:
                return z14.m12816o(rt6Var, new jc2((mm7) obj3, (String) obj2, (ud7) obj, this.f41858b, (nn1) null, (byte) 2), nn1Var);
            default:
                ou8 ou8Var = new ou8((zo1) obj3, this.f41858b, (ee5) obj2, null, (byte) 0);
                v26 v26Var = new v26((ef5) obj, (byte) 27);
                dd2 dd2Var = pq8.f27694a;
                Object objM5370t = iz1.m5370t(new C0280hh(rt6Var, ou8Var, v26Var, new b37(rt6Var), null, (byte) 29), nn1Var);
                dc9 dc9Var = dc9.f5870a;
                ap1 ap1Var = ap1.f1423i;
                if (objM5370t != ap1Var) {
                    objM5370t = dc9Var;
                }
                return objM5370t == ap1Var ? objM5370t : dc9Var;
        }
    }

    public yg6(mm7 mm7Var, String str, ud7 ud7Var, ef5 ef5Var) {
        this.f41859c = mm7Var;
        this.f41860d = str;
        this.f41861e = ud7Var;
        this.f41858b = ef5Var;
    }
}
