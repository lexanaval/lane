package p000;

import android.content.ContentResolver;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f90 implements w92 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f8996a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8997b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8998c;

    public /* synthetic */ f90(Object obj, Object obj2, byte b) {
        this.f8996a = b;
        this.f8997b = obj;
        this.f8998c = obj2;
    }

    @Override // p000.w92
    /* JADX INFO: renamed from: a */
    public final void mo2278a() throws Exception {
        byte b = this.f8996a;
        Object obj = this.f8998c;
        Object obj2 = this.f8997b;
        switch (b) {
            case 0:
                ((ContentResolver) obj2).unregisterContentObserver((e90) obj);
                break;
            case 1:
                ((xh0) obj2).m12143b((sh1) obj);
                break;
            case 2:
                ((ef5) obj2).setValue(Boolean.FALSE);
                ((eq1) obj).f8193b.m2050f();
                break;
            case 3:
                ((bi5) obj2).f2697p.f7762j.m8805f((i82) obj);
                break;
            case 4:
                ((ef5) obj2).setValue(Boolean.FALSE);
                ((hm2) obj).f13003b.m2050f();
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                nb3 nb3Var = (nb3) obj2;
                if (nb3Var != null) {
                    obj.getClass();
                    nb3Var.f23500c.remove(obj);
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                xv4 xv4Var = (xv4) obj2;
                if (xv4Var != null) {
                    yi4 yi4Var = (yi4) obj;
                    yi4Var.getClass();
                    fe8 fe8Var = xv4Var.f40959a;
                    vv4 vv4Var = vv4.f37614i;
                    wv4 wv4Var = (wv4) fe8Var.get(vv4Var);
                    if ((wv4Var != null ? wv4Var.f39340a : null) == yi4Var) {
                        fe8Var.remove(vv4Var);
                    }
                }
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((qn4) obj2).m8805f((vs3) obj);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((cy3) obj2).f5262a.m6256j((by3) obj);
                break;
            case 9:
                ((cj4) obj2).f4396k.m12620k(obj);
                break;
            case 10:
                ef5 ef5Var = (ef5) obj;
                if (z14.m12812k((String) ef5Var.getValue(), ((bi5) obj2).f2695n)) {
                    ef5Var.setValue(null);
                }
                break;
            case 11:
                Iterator it = ((List) ((jg8) obj2).getValue()).iterator();
                while (it.hasNext()) {
                    ((zh1) obj).m10322b().m4107c((bi5) it.next());
                }
                break;
            case 12:
                xf8 xf8Var = ((jq5) obj2).f16687a;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                hq5 hq5Var = (hq5) obj;
                if (!hq5Var.f13215j) {
                    hq5Var.f13215j = true;
                    hq5Var.f13214i = false;
                    xf8 xf8Var2 = hq5Var.f13218m;
                    if (xf8Var2 != null) {
                        xf8Var2.mo895i(null);
                    }
                    hq5Var.f13218m = null;
                    hq5Var.m4658a();
                }
                break;
            case 13:
                ((ud7) obj2).f35517a = null;
                mm7 mm7Var = (mm7) obj;
                mm7Var.m7240b();
                xf8 xf8Var3 = mm7Var.f22488m;
                if (xf8Var3 != null) {
                    xf8Var3.mo895i(null);
                }
                mm7Var.f22483h.setValue(null);
                break;
            case 14:
                gs1 gs1Var = (gs1) obj;
                hi6 hi6Var = (hi6) obj2;
                hi6Var.f12850a = false;
                b45 b45Var = hi6Var.f12851b;
                if (b45Var != null) {
                    if (gs1Var.f11704b.f32186i.getValue() != b45Var) {
                        b45Var = null;
                    }
                    if (b45Var != null) {
                        gs1Var.m4264a(null);
                    }
                }
                hi6Var.f12851b = null;
                break;
            case 15:
                ((jo5) obj2).m5775t(((nk6) obj).f23997a);
                break;
            case 16:
                sq6 sq6Var = (sq6) obj2;
                xf8 xf8Var4 = sq6Var.f32739e;
                if (xf8Var4 != null) {
                    xf8Var4.mo895i(null);
                }
                sq6Var.f32739e = null;
                sq6Var.f32740f = null;
                ((y73) ((ef5) obj).getValue()).mo37c(Boolean.FALSE);
                break;
            case 17:
                ((xh0) obj2).m12143b((ei1) obj);
                break;
            case 18:
                ((qn4) obj2).m8805f((dr0) obj);
                break;
            case 19:
                gs1 gs1Var2 = (gs1) obj;
                k87 k87Var = (k87) obj2;
                k87Var.f17425a = false;
                b45 b45Var2 = k87Var.f17426b;
                if (b45Var2 != null) {
                    if (gs1Var2.f11704b.f32186i.getValue() != b45Var2) {
                        b45Var2 = null;
                    }
                    if (b45Var2 != null) {
                        gs1Var2.m4264a(null);
                    }
                }
                break;
            case 20:
                ((ContentResolver) obj2).unregisterContentObserver((e90) obj);
                break;
            case 21:
                ef5 ef5Var2 = (ef5) obj2;
                d37 d37Var = (d37) ef5Var2.getValue();
                if (d37Var != null) {
                    c37 c37Var = new c37(d37Var);
                    ee5 ee5Var = (ee5) obj;
                    if (ee5Var != null) {
                        ee5Var.m2886b(c37Var);
                    }
                    ef5Var2.setValue(null);
                }
                break;
            case 22:
                ((ww8) obj2).f39371c.remove((y73) obj);
                break;
            case 23:
                ((td1) obj2).f33739a = false;
                c39 c39Var = ((g39) obj).f10452b;
                c39Var.m1540r();
                c39Var.f3665q = false;
                c39Var.f3666r = null;
                c39Var.f3667s = false;
                c39Var.f3668t = false;
                mg8 mg8Var = c39Var.f3658j;
                d39 d39VarM1542t = c39Var.m1542t(null);
                mg8Var.getClass();
                mg8Var.m7181m(null, d39VarM1542t);
                break;
            case 24:
                ((b89) obj2).f2284k.remove((b89) obj);
                break;
            case 25:
                b89 b89Var = (b89) obj2;
                b89Var.getClass();
                t79 t79Var = (t79) ((u79) obj).f35262b.getValue();
                if (t79Var != null) {
                    b89Var.f2283j.remove(t79Var.f33496i);
                }
                break;
            case 26:
                ((b89) obj2).f2283j.remove((y79) obj);
                break;
            default:
                nn9 nn9Var = (nn9) obj2;
                View view = (View) obj;
                int i = nn9Var.f24138u - 1;
                nn9Var.f24138u = i;
                if (i == 0) {
                    Field field = xj9.f40499a;
                    rj9.m9303c(view, null);
                    pm9.m8453a(view, null);
                    view.removeOnAttachStateChangeListener(nn9Var.f24139v);
                }
                break;
        }
    }
}
