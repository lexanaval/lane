package p000;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cn3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4670i;

    public /* synthetic */ cn3(byte b) {
        this.f4670i = b;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0295  */
    /* JADX WARN: Code duplicated, block: B:108:0x029f  */
    /* JADX WARN: Code duplicated, block: B:113:0x02be  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:122:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:125:0x0307  */
    /* JADX WARN: Code duplicated, block: B:155:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0337 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0342 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:? A[LOOP:5: B:106:0x0299->B:161:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Set setKeySet;
        Iterator it;
        String string;
        StringBuilder sb;
        double d;
        byte b = this.f4670i;
        boolean z = true;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17273c = true;
                k44Var.f17271a = true;
                k44Var.f17272b = false;
                return dc9Var;
            case 1:
                na1 na1Var = (na1) obj;
                na1Var.getClass();
                vn3 vn3Var = (vn3) na1Var.f23473b;
                LinkedHashMap linkedHashMap = vn3Var.f37329b;
                LinkedHashMap linkedHashMap2 = vn3Var.f37329b;
                LinkedHashSet linkedHashSet = vn3Var.f37328a;
                int size = linkedHashMap.size();
                List listM13004D = wn2.f38991i;
                if (size != 0) {
                    Iterator it2 = linkedHashMap.entrySet().iterator();
                    if (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        if (it2.hasNext()) {
                            ArrayList arrayList = new ArrayList(linkedHashMap.size());
                            arrayList.add(new ox5(entry.getKey(), entry.getValue()));
                            do {
                                Map.Entry entry2 = (Map.Entry) it2.next();
                                arrayList.add(new ox5(entry2.getKey(), entry2.getValue()));
                            } while (it2.hasNext());
                            listM13004D = arrayList;
                        } else {
                            listM13004D = zl5.m13004D(new ox5(entry.getKey(), entry.getValue()));
                        }
                    }
                }
                List<ox5> listM12032L0 = xb1.m12032L0(listM13004D, new c03((byte) 25));
                Charset charset = vn3Var.f37330c;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : linkedHashSet) {
                    if (!linkedHashMap2.containsKey((Charset) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                List<Charset> listM12032L1 = xb1.m12032L0(arrayList2, new c03((byte) 24));
                if (linkedHashSet.isEmpty()) {
                    setKeySet = linkedHashMap2.keySet();
                    if (setKeySet instanceof Collection) {
                        it = setKeySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!z14.m12812k((Charset) it.next(), z81.f43002a)) {
                                    sb = new StringBuilder();
                                    for (Charset charset2 : listM12032L1) {
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        charset2.getClass();
                                        String strName = charset2.name();
                                        strName.getClass();
                                        sb.append(strName);
                                    }
                                    for (ox5 ox5Var : listM12032L0) {
                                        Charset charset3 = (Charset) ox5Var.f26456i;
                                        float fFloatValue = ((Number) ox5Var.f26457j).floatValue();
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        d = fFloatValue;
                                        if (0.0d <= d) {
                                        }
                                        fr2.m3619r("Check failed.");
                                        return null;
                                    }
                                    string = sb.toString();
                                }
                            }
                        }
                    } else {
                        it = setKeySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!z14.m12812k((Charset) it.next(), z81.f43002a)) {
                                    sb = new StringBuilder();
                                    while (r4.hasNext()) {
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        charset2.getClass();
                                        String strName2 = charset2.name();
                                        strName2.getClass();
                                        sb.append(strName2);
                                    }
                                    while (r4.hasNext()) {
                                        Charset charset4 = (Charset) ox5Var.f26456i;
                                        float fFloatValue2 = ((Number) ox5Var.f26457j).floatValue();
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        d = fFloatValue2;
                                        if (0.0d <= d) {
                                        }
                                        fr2.m3619r("Check failed.");
                                        return null;
                                    }
                                    string = sb.toString();
                                }
                            }
                        }
                    }
                    string = null;
                } else {
                    Iterator it3 = linkedHashSet.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            setKeySet = linkedHashMap2.keySet();
                            if ((setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!z14.m12812k((Charset) it.next(), z81.f43002a)) {
                                        }
                                    }
                                }
                            }
                            string = null;
                        } else if (!z14.m12812k((Charset) it3.next(), z81.f43002a)) {
                        }
                        sb = new StringBuilder();
                        while (r4.hasNext()) {
                            if (sb.length() > 0) {
                                sb.append(",");
                            }
                            charset2.getClass();
                            String strName3 = charset2.name();
                            strName3.getClass();
                            sb.append(strName3);
                        }
                        while (r4.hasNext()) {
                            Charset charset5 = (Charset) ox5Var.f26456i;
                            float fFloatValue3 = ((Number) ox5Var.f26457j).floatValue();
                            if (sb.length() > 0) {
                                sb.append(",");
                            }
                            d = fFloatValue3;
                            if (0.0d <= d || d > 1.0d) {
                                fr2.m3619r("Check failed.");
                                return null;
                            }
                            double dM5435C = ((double) j15.m5435C(100.0f * fFloatValue3)) / 100.0d;
                            charset5.getClass();
                            String strName4 = charset5.name();
                            strName4.getClass();
                            sb.append(strName4 + ";q=" + dM5435C);
                        }
                        string = sb.toString();
                    }
                }
                Charset charset6 = (Charset) xb1.m12060k0(listM12032L1);
                if (charset6 == null) {
                    ox5 ox5Var2 = (ox5) xb1.m12060k0(listM12032L0);
                    charset6 = ox5Var2 != null ? (Charset) ox5Var2.f26456i : null;
                    if (charset6 == null) {
                        charset6 = z81.f43002a;
                    }
                }
                na1Var.m7452a(hf3.f12675F, new xn3(string, charset6, null));
                na1Var.m7452a(hf3.f12681L, new yn3(charset, null));
                return dc9Var;
            case 2:
                na1 na1Var2 = (na1) obj;
                na1Var2.getClass();
                ((co3) na1Var2.f23473b).getClass();
                na1Var2.m7452a(hf3.f12677H, new C0383ka(na1Var2, null, (byte) 3));
                return dc9Var;
            case 3:
                na1 na1Var3 = (na1) obj;
                na1Var3.getClass();
                na1Var3.m7452a(fv7.f10099d0, new C0961zw(na1Var3, null));
                return dc9Var;
            case 4:
                na1 na1Var4 = (na1) obj;
                na1Var4.getClass();
                hp3 hp3Var = (hp3) na1Var4.f23473b;
                na1Var4.m7452a(hf3.f12677H, new jp3(hp3Var.f13156a, hp3Var.f13157b, hp3Var.f13158c, null, (byte) 0));
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ox5 ox5Var3 = (ox5) obj;
                ox5Var3.getClass();
                String strM6163e = kb1.m6163e((String) ox5Var3.f26456i, true);
                Object obj3 = ox5Var3.f26457j;
                if (obj3 == null) {
                    return strM6163e;
                }
                return strM6163e + '=' + kb1.m6163e(String.valueOf(obj3), true);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((byte[]) obj).getClass();
                throw new IllegalStateException("Android platform doesn't support SVG format.");
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((us8) obj).m10799f(null);
                return dc9Var;
            case 9:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, jd4.m5641b(mc4.f21653e0, new Object[0]));
                return dc9Var;
            case 10:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7093k(o38Var2, 0);
                return dc9Var;
            case 11:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7093k(o38Var3, 0);
                return dc9Var;
            case 12:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7093k(o38Var4, 0);
                return dc9Var;
            case 13:
                ((md2) obj).getClass();
                return dc9Var;
            case 14:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7084b(o38Var5);
                return dc9Var;
            case 15:
                jk4 jk4Var = (jk4) obj;
                jk4Var.getClass();
                String str = jk4Var.f16351a;
                if (str != null) {
                    return str;
                }
                fr2.m3618q("Required value was null.");
                return null;
            case 16:
                InterfaceC0180es interfaceC0180es = (InterfaceC0180es) obj;
                interfaceC0180es.getClass();
                return interfaceC0180es.mo3159a(iz1.m5348R(op2.m8103h(x11.m11775L(1.0f, 400.0f, null, 4), new cn3((byte) 18)).m10355a(op2.m8099d(x11.m11780Q(200, 0, null, 6), 2)), op2.m8105j(x11.m11780Q(200, 0, null, 6), new cn3((byte) 19)).m6384a(op2.m8100e(x11.m11780Q(150, 0, null, 6), 2))), new rb8(false, new tu3((byte) 2)));
            case 17:
                mw3 mw3Var = (mw3) obj;
                if (mw3Var != null) {
                    return mw3Var.f22859a;
                }
                return null;
            case 18:
            case 19:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 20:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7093k(o38Var6, 0);
                return dc9Var;
            case 21:
                ((o38) obj).getClass();
                return dc9Var;
            case 22:
                if (((Character) obj).charValue() != '-') {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 23:
                if (((Character) obj).charValue() != '-') {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 24:
                char cCharValue = ((Character) obj).charValue();
                if (cCharValue != 'T' && cCharValue != 't') {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 25:
                if (((Character) obj).charValue() != ':') {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 26:
                if (((Character) obj).charValue() != ':') {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 27:
                char cCharValue2 = ((Character) obj).charValue();
                if ('0' > cCharValue2 || cCharValue2 >= ':') {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 28:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7084b(o38Var7);
                return dc9Var;
            default:
                re9 re9Var = (re9) obj;
                re9Var.getClass();
                return re9Var.f30389g;
        }
    }
}
