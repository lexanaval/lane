package p000;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: rn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0656rn implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30770i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f30771j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f30772k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f30773l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f30774m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f30775n;

    public /* synthetic */ C0656rn(w73 w73Var, y73 y73Var, ef5 ef5Var, ef5 ef5Var2, y73 y73Var2) {
        this.f30770i = (byte) 13;
        this.f30772k = w73Var;
        this.f30771j = y73Var;
        this.f30773l = ef5Var;
        this.f30774m = ef5Var2;
        this.f30775n = y73Var2;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x025f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v5, types: [wn2] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Iterable] */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        ?? arrayList;
        String strM7661w0;
        byte b = this.f30770i;
        int i = 0;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f30775n;
        Object obj2 = this.f30774m;
        Object obj3 = this.f30773l;
        Object obj4 = this.f30771j;
        Object obj5 = this.f30772k;
        switch (b) {
            case 0:
                ((nu6) obj4).m7712o((w73) obj5, (ru6) obj3, (String) obj2, (ce4) obj);
                return dc9Var;
            case 1:
                ((y73) obj4).mo37c(new C0533oc(obj5, (r90) obj3, (m83) obj2, (db0) obj, (byte) 8));
                return dc9Var;
            case 2:
                zo1 zo1Var = (zo1) obj4;
                ef5 ef5Var = (ef5) obj5;
                ef5 ef5Var2 = (ef5) obj3;
                ef5 ef5Var3 = (ef5) obj2;
                c82 c82Var = (c82) obj;
                if (!((Boolean) ef5Var.getValue()).booleanValue() && !((d82) ef5Var2.getValue()).f5650b) {
                    ef5Var.setValue(Boolean.TRUE);
                    ef5Var3.setValue(null);
                    e65.m2776G(zo1Var, null, null, new C0594q(c82Var, ef5Var3, ef5Var, null, (byte) 29), 3);
                }
                return dc9Var;
            case 3:
                qe8 qe8Var = (qe8) obj3;
                kz2 kz2Var = (kz2) obj2;
                w73 w73Var = (w73) obj5;
                w73 w73Var2 = (w73) obj;
                if (!((Boolean) ((ef5) obj4).getValue()).booleanValue()) {
                    lq2.m6931c(qe8Var, kz2Var, w73Var, w73Var2, false);
                }
                return dc9Var;
            case 4:
                yi4 yi4Var = (yi4) obj5;
                ef5 ef5Var4 = (ef5) obj3;
                ef5 ef5Var5 = (ef5) obj2;
                ef5 ef5Var6 = (ef5) obj;
                List list = ((yi4) obj4).m12646j().f30566l;
                ArrayList arrayList2 = new ArrayList(yb1.m12566V(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((si4) it.next()).f32354k);
                }
                List list2 = yi4Var.m12646j().f30566l;
                ArrayList arrayList3 = new ArrayList(yb1.m12566V(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((si4) it2.next()).f32354k);
                }
                Set set = (Set) ef5Var4.getValue();
                set.getClass();
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj6 = arrayList2.get(i2);
                    i2++;
                    String str = obj6 instanceof String ? (String) obj6 : null;
                    if (str == null) {
                        strM7661w0 = null;
                    } else {
                        if (!ul8.m10761Y(str, "friend:", false)) {
                            str = null;
                        }
                        if (str != null) {
                            strM7661w0 = nl8.m7661w0(str, "friend:");
                        } else {
                            strM7661w0 = null;
                        }
                    }
                    if (strM7661w0 != null) {
                        arrayList4.add(strM7661w0);
                    }
                }
                if (arrayList2.contains("listening-section")) {
                    arrayList = new ArrayList();
                    int size2 = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj7 = arrayList3.get(i3);
                        i3++;
                        if (obj7 instanceof String) {
                            arrayList.add(obj7);
                        }
                    }
                } else {
                    arrayList = wn2.f38991i;
                }
                ArrayList arrayListM12073x0 = xb1.m12073x0(arrayList4, arrayList);
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayListM12073x0.size();
                while (i < size3) {
                    Object obj8 = arrayListM12073x0.get(i);
                    i++;
                    if (set.contains((String) obj8)) {
                        arrayList5.add(obj8);
                    }
                }
                return new d99(xb1.m12040T0(xb1.m12044X0(arrayList5)), (List) ef5Var5.getValue(), (List) ef5Var6.getValue());
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                el9 el9Var = (el9) obj4;
                m83 m83Var = (m83) obj3;
                w73 w73Var3 = (w73) obj5;
                bz0 bz0Var = (bz0) obj2;
                ef5 ef5Var7 = (ef5) obj;
                if (el9Var != null) {
                    m83Var.mo5o(el9Var.f7961i, new u53(bz0Var, ef5Var7, (byte) 1));
                } else {
                    w73Var3.mo240b();
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((ef5) obj5).setValue(null);
                ((r78) obj4).m9206c(new ib0((um4) obj3, (v78) obj2, null, (byte) 3), new C0946zh((byte) 4, (nn1) null, (y73) obj));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                e65.m2776G((zo1) obj4, null, null, new C0314ie((byte) 21, (nn1) null, (ef5) obj, (dk4) obj5, (um4) obj3, (y73) obj2), 3);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                hu3 hu3Var = (hu3) obj4;
                aw3 aw3Var = (aw3) obj5;
                xi5 xi5Var = (xi5) obj3;
                ef5 ef5Var8 = (ef5) obj;
                if (((xt3) ((ef5) obj2).getValue()).f40874c != null) {
                    hu3Var.m4714y((pv3) ef5Var8.getValue());
                } else if (((pv3) ef5Var8.getValue()).f27933o) {
                    jv3 jv3Var = ((pv3) ef5Var8.getValue()).f27920b;
                    if (jv3Var == null) {
                        jv3Var = jv3.SPOTIFY;
                    }
                    if (aw3Var.m657E(jv3Var)) {
                        xi5Var.m12194b(new dx4((byte) 13), new dt3(jv3Var.name()));
                    }
                } else {
                    aw3Var.m661a();
                }
                return dc9Var;
            case 9:
                sq6 sq6Var = (sq6) obj4;
                m83 m83Var2 = (m83) obj3;
                w73 w73Var4 = (w73) obj5;
                dw3 dw3Var = new dw3((ef5) obj2, (ef5) obj, (byte) 13);
                w73Var4.getClass();
                mg8 mg8Var = sq6Var.f32737c;
                rq6 rq6Var = (rq6) mg8Var.getValue();
                if (rq6Var.f31008a && !rq6Var.f31009b.isEmpty() && !rq6Var.f31012e && !rq6Var.f31011d) {
                    mg8Var.m7181m(null, rq6.m9409a(rq6Var, null, false, null, 15));
                    sq6Var.f32739e = e65.m2776G(sq6Var.f32735a, null, null, new C0280hh(m83Var2, rq6Var, sq6Var, dw3Var, w73Var4, (nn1) null, (byte) 22), 3);
                }
                return dc9Var;
            case 10:
                hm8 hm8Var = (hm8) obj4;
                e42 e42Var = (e42) obj5;
                im8 im8Var = (im8) obj3;
                im8 im8Var2 = (im8) obj2;
                ak7 ak7Var = (ak7) obj;
                ao7 ao7Var = hm8Var.f13019A;
                zl8 zl8Var = hm8Var.f13038z;
                ao7Var.getClass();
                Trace.beginSection("Compose:Styles:build");
                try {
                    ao7Var.f1411j = hm8Var;
                    ao7Var.f1410i = e42Var.mo184b();
                    im8 im8Var3 = ao7Var.f1412k;
                    im8 im8Var4 = ao7Var.f1413l;
                    if (im8Var4 != null) {
                        jm8.f16456n.m5197d(im8Var4);
                    } else {
                        im8Var4 = new im8();
                    }
                    ao7Var.f1412k = im8Var4;
                    ao7Var.f1413l = im8Var3;
                    ((yl8) zl8Var).getClass();
                    ao7Var.m521a();
                    Trace.endSection();
                    ao7Var.m523d(0, im8Var);
                    hm8Var.f13020B = im8Var;
                    hm8Var.f13021C = im8Var2;
                    ak7Var.f987i = ao7Var.m522c();
                    return dc9Var;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            case 11:
                ef5 ef5Var9 = (ef5) obj;
                if (cp4.m2027j((bz0) obj4, (pd4) obj5, (ef5) obj3, (ef5) obj2)) {
                    ((q19) ef5Var9.getValue()).mo1508i();
                }
                return dc9Var;
            case 12:
                td1 td1Var = (td1) obj4;
                qe8 qe8Var2 = (qe8) obj3;
                w73 w73Var5 = (w73) obj5;
                ef5 ef5Var10 = (ef5) obj2;
                ef5 ef5Var11 = (ef5) obj;
                if (((d39) ef5Var10.getValue()).f5440D && !((d39) ef5Var10.getValue()).f5465s && !((Boolean) ef5Var11.getValue()).booleanValue() && !td1Var.f33743e) {
                    if (qe8Var2 != null) {
                        ((u32) qe8Var2).m10600a();
                    }
                    long j = td1Var.f33740b + 1;
                    td1Var.f33740b = j;
                    td1Var.f33741c = j;
                    td1Var.f33742d = ((d39) ef5Var10.getValue()).f5439C;
                    td1Var.f33743e = true;
                    ef5Var11.setValue(Boolean.TRUE);
                    w73Var5.mo240b();
                }
                return dc9Var;
            default:
                j59.m5517k((w73) obj5, (y73) obj4, (ef5) obj3, (ef5) obj2, (y73) obj);
                return dc9Var;
        }
    }

    public /* synthetic */ C0656rn(ef5 ef5Var, qe8 qe8Var, kz2 kz2Var, w73 w73Var, w73 w73Var2) {
        this.f30770i = (byte) 3;
        this.f30771j = ef5Var;
        this.f30773l = qe8Var;
        this.f30774m = kz2Var;
        this.f30772k = w73Var;
        this.f30775n = w73Var2;
    }

    public /* synthetic */ C0656rn(Object obj, Object obj2, w73 w73Var, Object obj3, ef5 ef5Var, byte b) {
        this.f30770i = b;
        this.f30771j = obj;
        this.f30773l = obj2;
        this.f30772k = w73Var;
        this.f30774m = obj3;
        this.f30775n = ef5Var;
    }

    public /* synthetic */ C0656rn(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.f30770i = b;
        this.f30771j = obj;
        this.f30772k = obj2;
        this.f30773l = obj3;
        this.f30774m = obj4;
        this.f30775n = obj5;
    }
}
