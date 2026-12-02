package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ru0 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31139i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f31140j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f31141k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f31142l;

    public /* synthetic */ ru0(int i, String str, aq2 aq2Var) {
        this.f31139i = (byte) 1;
        this.f31140j = i;
        this.f31141k = str;
        this.f31142l = aq2Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        float fM10301e;
        Object value;
        byte b = this.f31139i;
        int i = 0;
        z = false;
        boolean z = false;
        i = 0;
        dc9 dc9Var = dc9.f5870a;
        qr6 qr6Var = null;
        byte b2 = 1;
        Object obj = this.f31142l;
        int i2 = this.f31140j;
        Object obj2 = this.f31141k;
        switch (b) {
            case 0:
                ef5 ef5Var = (ef5) obj;
                try {
                    fM10301e = ((c98) obj2).f3937e.m10301e();
                    break;
                } catch (IllegalStateException unused) {
                    fM10301e = i2;
                }
                return Float.valueOf(((Number) ef5Var.getValue()).intValue() > 0 ? nv4.m7751j((i2 - fM10301e) / ((Number) ef5Var.getValue()).intValue(), 0.0f, 1.0f) : 0.0f);
            case 1:
                String str = (String) obj2;
                aq2 aq2Var = (aq2) obj;
                g48[] g48VarArr = new g48[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    g48VarArr[i3] = sd5.m9750w(str + '.' + aq2Var.f27780e[i3], wl8.f38942g, new g48[0]);
                }
                return g48VarArr;
            case 2:
                ((bz0) obj2).m1383c(true, new w50(i2, (ef5) obj, b2));
                return dc9Var;
            case 3:
                pl3 pl3Var = (pl3) obj2;
                try {
                    pl3Var.f27430E.m12230t(i2, (zq2) obj);
                    break;
                } catch (IOException e) {
                    zq2 zq2Var = zq2.f43747l;
                    pl3Var.m8442f(zq2Var, zq2Var, e);
                }
                return dc9Var;
            case 4:
                e65.m2776G((zo1) obj2, null, null, new cx5((l12) obj, i2, null, (byte) 1), 3);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                String str2 = (String) obj;
                vm7 vm7Var = ((zm7) obj2).f43600d;
                vm7Var.getClass();
                mg8 mg8Var = vm7Var.f37306e;
                xm7 xm7Var = (xm7) mg8Var.getValue();
                boolean zM12241b = xm7Var.m12241b();
                List list = xm7Var.f40612c;
                if (!zM12241b || !list.contains(str2) || i2 < 0 || i2 >= list.size()) {
                    return dc9Var;
                }
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (z14.m12812k((String) it.next(), str2) && (i = i + 1) < 0) {
                            zl5.m13017Q();
                            throw null;
                        }
                    }
                }
                if (i == 1) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        if (!z14.m12812k((String) obj3, str2)) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    if (i2 >= 0 && i2 <= arrayList2.size()) {
                        String str3 = (String) xb1.m12061l0(i2, arrayList2);
                        arrayList2.add(i2, str2);
                        if (!arrayList2.equals(list)) {
                            qr6.Companion.getClass();
                            qr6Var = new qr6("move", str2, str3);
                        }
                        if (qr6Var == null) {
                            return dc9Var;
                        }
                        vm7Var.f37310i = xb1.m12074y0(vm7Var.f37310i, qr6Var);
                        do {
                            value = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value, xm7.m12240a((xm7) value, null, null, arrayList2, null, false, false, false, false, false, false, null, null, 6139)));
                        xm7 xm7Var2 = (xm7) mg8Var.getValue();
                        if (!z14.m12812k(xm7Var2.f40612c, xm7Var2.f40611b)) {
                            return dc9Var;
                        }
                        vm7Var.f37310i = wn2.f38991i;
                        return dc9Var;
                    }
                    fr2.m3618q("Failed requirement.");
                } else {
                    fr2.m3618q("Failed requirement.");
                }
                return null;
            default:
                jy7 jy7Var = (jy7) obj2;
                hy5 hy5Var = (hy5) obj;
                if (hy5Var.m4727h() > 0 && jy7Var.f17010a.m4727h() >= hy5Var.m4727h() + i2) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ ru0(Object obj, int i, Object obj2, byte b) {
        this.f31139i = b;
        this.f31141k = obj;
        this.f31140j = i;
        this.f31142l = obj2;
    }

    public /* synthetic */ ru0(Object obj, Object obj2, int i, byte b) {
        this.f31139i = b;
        this.f31141k = obj;
        this.f31142l = obj2;
        this.f31140j = i;
    }
}
