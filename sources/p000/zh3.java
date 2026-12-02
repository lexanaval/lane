package p000;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zh3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43384i;

    public /* synthetic */ zh3(byte b) {
        this.f43384i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f43384i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return new dq2("com.skiy.lane.ui.navigation.HomeRoute", ai3.INSTANCE, new Annotation[0]);
            case 1:
                throw new IllegalStateException("CompositionLocal LocalHostDefaultProvider not present");
            case 2:
                return new xj1();
            case 3:
                return ov6.m8182j(c04.f3512a);
            case 4:
                return new ArrayList();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new ArrayList();
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new LinkedHashMap();
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                f22 f22Var = p92.f26968a;
                return sv4.f32931a.f10964n;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return (cf7) oh9.f25402a.getValue();
            case 9:
                return zl5.m13025d(1, 1, 0, 28);
            case 10:
                return new or3("emptyImageVector", 1.0f, 1.0f, 1.0f, 1.0f, 0L, 0, false, 224).m8125e();
            case 11:
                return new ux0((C0765ul) hr3.f13248a.getValue());
            case 12:
                return (C0765ul) hr3.f13248a.getValue();
            case 13:
                return (lx5) hr3.f13250c.getValue();
            case 14:
                return (pr3) hr3.f13249b.getValue();
            case 15:
                return i15.m4847q("");
            case 16:
                return new dq2("com.skiy.lane.ui.navigation.ImportProfileUrlRoute", vu3.INSTANCE, new Annotation[0]);
            case 17:
                return new dq2("com.skiy.lane.ui.navigation.ImportRoute", gv3.INSTANCE, new Annotation[0]);
            case 18:
                return i15.m4847q(null);
            case 19:
                return dc9Var;
            case 20:
                return f95.m3330B().toString();
            case 21:
                return ov6.m8182j(c04.f3512a);
            case 22:
                return ov6.m8182j(c04.f3512a);
            case 23:
                we2 we2Var = kx3.f18693a;
                return h02.f11983a;
            case 24:
                return new dq2("com.skiy.lane.ui.navigation.InformationSupportRoute", ey3.INSTANCE, new Annotation[0]);
            case 25:
                return null;
            case 26:
                return new gb2(48.0f);
            case 27:
            case 28:
                return dc9Var;
            default:
                return new h00(hl8.f12990a, (byte) 0);
        }
    }
}
