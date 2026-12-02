package p000;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g12 implements jn4 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10341i;

    /* JADX INFO: renamed from: j */
    public final Object f10342j;

    /* JADX INFO: renamed from: k */
    public final Object f10343k;

    public g12(ln4 ln4Var) {
        this.f10341i = (byte) 3;
        this.f10342j = ln4Var;
        u91 u91Var = u91.f35299c;
        Class<?> cls = ln4Var.getClass();
        s91 s91Var = (s91) u91Var.f35300a.get(cls);
        this.f10343k = s91Var == null ? u91Var.m10661a(cls, null) : s91Var;
    }

    @Override // p000.jn4
    /* JADX INFO: renamed from: i */
    public final void mo1224i(mn4 mn4Var, dn4 dn4Var) {
        byte b = this.f10341i;
        Object obj = this.f10342j;
        Object obj2 = this.f10343k;
        switch (b) {
            case 0:
                e12 e12Var = (e12) obj;
                switch (f12.f8696a[dn4Var.ordinal()]) {
                    case 1:
                    case 4:
                        break;
                    case 2:
                        e12Var.mo2726g(mn4Var);
                        break;
                    case 3:
                        e12Var.mo2728l(mn4Var);
                        break;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        e12Var.mo2725f(mn4Var);
                        break;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        e12Var.mo2727j(mn4Var);
                        break;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        fr2.m3618q("ON_ANY must not been send by anybody");
                        break;
                    default:
                        fr2.m3615n();
                        break;
                }
                jn4 jn4Var = (jn4) obj2;
                if (jn4Var != null) {
                    jn4Var.mo1224i(mn4Var, dn4Var);
                }
                break;
            case 1:
                if (dn4Var == dn4.ON_START) {
                    ((qn4) obj).m8805f(this);
                    ((ep3) obj2).m3111Y();
                }
                break;
            case 2:
                pr5 pr5Var = (pr5) obj;
                int i = tr5.f34574a[dn4Var.ordinal()];
                if (i == 1) {
                    pr5Var.m8483g(true);
                } else if (i == 2) {
                    pr5Var.m8483g(false);
                } else if (i == 3) {
                    pr5Var.m7208e();
                    ((qn4) obj2).m8805f(this);
                }
                break;
            default:
                ln4 ln4Var = (ln4) obj;
                HashMap map = ((s91) obj2).f31810a;
                s91.m9705a((List) map.get(dn4Var), mn4Var, dn4Var, ln4Var);
                s91.m9705a((List) map.get(dn4.ON_ANY), mn4Var, dn4Var, ln4Var);
                break;
        }
    }

    public /* synthetic */ g12(Object obj, Object obj2, byte b) {
        this.f10341i = b;
        this.f10342j = obj;
        this.f10343k = obj2;
    }

    public g12(pr5 pr5Var, ur5 ur5Var, qn4 qn4Var) {
        this.f10341i = (byte) 2;
        this.f10342j = pr5Var;
        this.f10343k = qn4Var;
    }
}
