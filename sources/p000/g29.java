package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g29 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10404i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f10405j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f10406k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f10407l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f10408m;

    public /* synthetic */ g29(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f10404i = b;
        this.f10405j = obj;
        this.f10406k = obj2;
        this.f10407l = obj3;
        this.f10408m = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [nn1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3 */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        pd4 pd4Var;
        byte b = this.f10404i;
        Object obj = 0;
        obj = 0;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f10408m;
        Object obj3 = this.f10407l;
        Object obj4 = this.f10406k;
        Object obj5 = this.f10405j;
        switch (b) {
            case 0:
                ie1 ie1Var = (ie1) obj4;
                List list = (List) obj3;
                yi4 yi4Var = (yi4) obj2;
                String str = ((d39) obj5).f5438B;
                if (!z14.m12812k(ie1Var.f14419a, str)) {
                    ie1Var.f14419a = str;
                    if (str != null) {
                        Object objM12060k0 = xb1.m12060k0(list);
                        je1 je1Var = objM12060k0 instanceof je1 ? (je1) objM12060k0 : null;
                        if (je1Var != null && (pd4Var = je1Var.f16094a) != null) {
                            obj = pd4Var.f27138a;
                        }
                        if (z14.m12812k(obj, str) && yi4Var.m12644h() == 0 && yi4Var.m12645i() == 0) {
                            yi4Var.m12648l(0, 0);
                        }
                    }
                }
                break;
            case 1:
                ((r78) obj5).m9206c(new u49((j39) obj4, (ef5) obj3, null, (byte) 1), new C0946zh((byte) 5, (nn1) obj, (y73) obj2));
                break;
            case 2:
                ef5 ef5Var = (ef5) obj3;
                if (j59.m5515i((bz0) obj5, (m83) obj4, ef5Var, (ef5) obj2)) {
                    ef5Var.setValue(Boolean.TRUE);
                }
                break;
            default:
                ep9 ep9Var = (ep9) obj5;
                ep9 ep9Var2 = (ep9) obj4;
                y73 y73Var = (y73) obj3;
                ((ef5) obj2).setValue(Boolean.FALSE);
                if (ep9Var != ep9Var2) {
                    y73Var.mo37c(ep9Var);
                }
                break;
        }
        return dc9Var;
    }
}
