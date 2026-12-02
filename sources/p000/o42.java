package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o42 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f24810i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f24811j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f24812k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f24813l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f24814m;

    public /* synthetic */ o42(zj7 zj7Var, ef5 ef5Var, int i, zj7 zj7Var2) {
        this.f24810i = (byte) 4;
        this.f24812k = zj7Var;
        this.f24813l = ef5Var;
        this.f24811j = i;
        this.f24814m = zj7Var2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f24810i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f24814m;
        Object obj3 = this.f24813l;
        int i = this.f24811j;
        Object obj4 = this.f24812k;
        switch (b) {
            case 0:
                u04 u04Var = (u04) obj3;
                le5 le5Var = (le5) obj2;
                if (obj == ((q42) obj4)) {
                    fr2.m3619r("A derived state calculation cannot read itself");
                    return null;
                }
                if (obj instanceof sg8) {
                    int i2 = u04Var.f34938a - i;
                    int iM6779d = le5Var.m6779d(obj);
                    le5Var.m6783h(Math.min(i2, iM6779d >= 0 ? le5Var.f19641c[iM6779d] : Integer.MAX_VALUE), obj);
                }
                return dc9Var;
            case 1:
                mk3 mk3Var = (mk3) obj4;
                u15 u15Var = (u15) obj3;
                l36 l36Var = (l36) obj2;
                k36 k36Var = (k36) obj;
                int i3 = mk3Var.f22371j;
                ru8 ru8Var = mk3Var.f22370i;
                m79 m79Var = mk3Var.f22372k;
                tw8 tw8Var = (tw8) mk3Var.f22373l.mo240b();
                ru8Var.m9420a(bv5.f3295j, m15.m7058s(k36Var, i3, m79Var, tw8Var != null ? tw8Var.f34799a : null, u15Var.getLayoutDirection() == ce4.f4131j, l36Var.f19043i), i, l36Var.f19043i);
                k36.m5998j(k36Var, l36Var, Math.round(-ru8Var.f31163a.m4324h()), 0);
                return dc9Var;
            case 2:
                jv3 jv3Var = (jv3) obj4;
                jv3 jv3Var2 = (jv3) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                ve4 ve4Var = (ve4) obj;
                ve4Var.getClass();
                if (jv3Var == jv3Var2 || ((Number) ((jg8) arrayList.get(i)).getValue()).floatValue() > 0.0f) {
                    ve4Var.m11009a();
                }
                return dc9Var;
            case 3:
                rv4 rv4Var = (rv4) obj4;
                rv4 rv4Var2 = (rv4) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ve4 ve4Var2 = (ve4) obj;
                ve4Var2.getClass();
                if (rv4Var == rv4Var2 || ((Number) ((jg8) arrayList2.get(i)).getValue()).floatValue() > 0.0f) {
                    ve4Var2.m11009a();
                }
                return dc9Var;
            case 4:
                ((zj7) obj4).f43474i = ((Number) ((s86) ((ef5) obj3).getValue()).f31794a.get(i)).floatValue();
                ((zj7) obj2).f43474i = 0.0f;
                return dc9Var;
            default:
                String str = (String) obj3;
                String str2 = (String) obj2;
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, tc5.m10170m("https://beta.laneapi.com/badge-assets/", kb1.m6164f(3, String.valueOf((String) obj4)), "/versions/", kb1.m6164f(3, String.valueOf(i)), "/manifest"));
                cf3 cf3Var = ho3Var.f13110c;
                if (str != null) {
                    cf3Var.m5282S0("If-None-Match", str);
                }
                cf3Var.m5282S0("Authorization", str2);
                return dc9Var;
        }
    }

    public /* synthetic */ o42(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.f24810i = b;
        this.f24812k = obj;
        this.f24813l = obj2;
        this.f24814m = obj3;
        this.f24811j = i;
    }

    public /* synthetic */ o42(tx9 tx9Var, String str, int i, String str2, String str3) {
        this.f24810i = (byte) 5;
        this.f24812k = str;
        this.f24811j = i;
        this.f24813l = str2;
        this.f24814m = str3;
    }
}
