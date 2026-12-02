package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mt0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f22734m = 2;

    /* JADX INFO: renamed from: n */
    public byte f22735n;

    /* JADX INFO: renamed from: o */
    public Object f22736o;

    /* JADX INFO: renamed from: p */
    public Object f22737p;

    /* JADX INFO: renamed from: q */
    public Object f22738q;

    /* JADX INFO: renamed from: r */
    public Object f22739r;

    /* JADX INFO: renamed from: s */
    public Object f22740s;

    /* JADX INFO: renamed from: t */
    public Object f22741t;

    /* JADX INFO: renamed from: u */
    public Object f22742u;

    /* JADX INFO: renamed from: v */
    public Object f22743v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ Object f22744w;

    /* JADX INFO: renamed from: x */
    public Object f22745x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ Object f22746y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt0(os7 os7Var, String str, String str2, String str3, ti7 ti7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f22742u = os7Var;
        this.f22743v = str;
        this.f22744w = str2;
        this.f22745x = str3;
        this.f22746y = ti7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f22734m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((mt0) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
            case 1:
                return ((mt0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((mt0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f22734m;
        Object obj2 = this.f22746y;
        Object obj3 = this.f22744w;
        switch (b) {
            case 0:
                mt0 mt0Var = new mt0((rs0) obj2, (zt0) this.f22740s, (ij0) obj3, (t07) this.f22742u, nn1Var);
                mt0Var.f22737p = obj;
                return mt0Var;
            case 1:
                return new mt0((sp7) obj3, (to7) this.f22745x, (String) obj2, nn1Var);
            default:
                return new mt0((os7) this.f22742u, (String) this.f22743v, (String) obj3, (String) this.f22745x, (ti7) obj2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x034f A[Catch: all -> 0x0370, TRY_ENTER, TryCatch #0 {all -> 0x0370, blocks: (B:74:0x0262, B:76:0x0276, B:78:0x0284, B:80:0x02af, B:59:0x01de, B:61:0x01f2, B:62:0x01ff, B:64:0x0203, B:65:0x0214, B:67:0x021a, B:69:0x0229, B:70:0x0231, B:71:0x0237, B:102:0x034f, B:104:0x0353, B:108:0x0368, B:109:0x036d, B:54:0x01b1, B:56:0x01bd, B:57:0x01ca), top: B:155:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0353 A[Catch: all -> 0x0370, TRY_LEAVE, TryCatch #0 {all -> 0x0370, blocks: (B:74:0x0262, B:76:0x0276, B:78:0x0284, B:80:0x02af, B:59:0x01de, B:61:0x01f2, B:62:0x01ff, B:64:0x0203, B:65:0x0214, B:67:0x021a, B:69:0x0229, B:70:0x0231, B:71:0x0237, B:102:0x034f, B:104:0x0353, B:108:0x0368, B:109:0x036d, B:54:0x01b1, B:56:0x01bd, B:57:0x01ca), top: B:155:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0368 A[Catch: all -> 0x0370, TRY_ENTER, TryCatch #0 {all -> 0x0370, blocks: (B:74:0x0262, B:76:0x0276, B:78:0x0284, B:80:0x02af, B:59:0x01de, B:61:0x01f2, B:62:0x01ff, B:64:0x0203, B:65:0x0214, B:67:0x021a, B:69:0x0229, B:70:0x0231, B:71:0x0237, B:102:0x034f, B:104:0x0353, B:108:0x0368, B:109:0x036d, B:54:0x01b1, B:56:0x01bd, B:57:0x01ca), top: B:155:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0426  */
    /* JADX WARN: Code duplicated, block: B:169:0x0231 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x01f2 A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:74:0x0262, B:76:0x0276, B:78:0x0284, B:80:0x02af, B:59:0x01de, B:61:0x01f2, B:62:0x01ff, B:64:0x0203, B:65:0x0214, B:67:0x021a, B:69:0x0229, B:70:0x0231, B:71:0x0237, B:102:0x034f, B:104:0x0353, B:108:0x0368, B:109:0x036d, B:54:0x01b1, B:56:0x01bd, B:57:0x01ca), top: B:155:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01ff A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:74:0x0262, B:76:0x0276, B:78:0x0284, B:80:0x02af, B:59:0x01de, B:61:0x01f2, B:62:0x01ff, B:64:0x0203, B:65:0x0214, B:67:0x021a, B:69:0x0229, B:70:0x0231, B:71:0x0237, B:102:0x034f, B:104:0x0353, B:108:0x0368, B:109:0x036d, B:54:0x01b1, B:56:0x01bd, B:57:0x01ca), top: B:155:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0203 A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:74:0x0262, B:76:0x0276, B:78:0x0284, B:80:0x02af, B:59:0x01de, B:61:0x01f2, B:62:0x01ff, B:64:0x0203, B:65:0x0214, B:67:0x021a, B:69:0x0229, B:70:0x0231, B:71:0x0237, B:102:0x034f, B:104:0x0353, B:108:0x0368, B:109:0x036d, B:54:0x01b1, B:56:0x01bd, B:57:0x01ca), top: B:155:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x021a A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:74:0x0262, B:76:0x0276, B:78:0x0284, B:80:0x02af, B:59:0x01de, B:61:0x01f2, B:62:0x01ff, B:64:0x0203, B:65:0x0214, B:67:0x021a, B:69:0x0229, B:70:0x0231, B:71:0x0237, B:102:0x034f, B:104:0x0353, B:108:0x0368, B:109:0x036d, B:54:0x01b1, B:56:0x01bd, B:57:0x01ca), top: B:155:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0229 A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:74:0x0262, B:76:0x0276, B:78:0x0284, B:80:0x02af, B:59:0x01de, B:61:0x01f2, B:62:0x01ff, B:64:0x0203, B:65:0x0214, B:67:0x021a, B:69:0x0229, B:70:0x0231, B:71:0x0237, B:102:0x034f, B:104:0x0353, B:108:0x0368, B:109:0x036d, B:54:0x01b1, B:56:0x01bd, B:57:0x01ca), top: B:155:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x025d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0276 A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:74:0x0262, B:76:0x0276, B:78:0x0284, B:80:0x02af, B:59:0x01de, B:61:0x01f2, B:62:0x01ff, B:64:0x0203, B:65:0x0214, B:67:0x021a, B:69:0x0229, B:70:0x0231, B:71:0x0237, B:102:0x034f, B:104:0x0353, B:108:0x0368, B:109:0x036d, B:54:0x01b1, B:56:0x01bd, B:57:0x01ca), top: B:155:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0284 A[Catch: all -> 0x0370, TryCatch #0 {all -> 0x0370, blocks: (B:74:0x0262, B:76:0x0276, B:78:0x0284, B:80:0x02af, B:59:0x01de, B:61:0x01f2, B:62:0x01ff, B:64:0x0203, B:65:0x0214, B:67:0x021a, B:69:0x0229, B:70:0x0231, B:71:0x0237, B:102:0x034f, B:104:0x0353, B:108:0x0368, B:109:0x036d, B:54:0x01b1, B:56:0x01bd, B:57:0x01ca), top: B:155:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x02af A[Catch: all -> 0x0370, TRY_LEAVE, TryCatch #0 {all -> 0x0370, blocks: (B:74:0x0262, B:76:0x0276, B:78:0x0284, B:80:0x02af, B:59:0x01de, B:61:0x01f2, B:62:0x01ff, B:64:0x0203, B:65:0x0214, B:67:0x021a, B:69:0x0229, B:70:0x0231, B:71:0x0237, B:102:0x034f, B:104:0x0353, B:108:0x0368, B:109:0x036d, B:54:0x01b1, B:56:0x01bd, B:57:0x01ca), top: B:155:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:85:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:88:0x02f9 A[Catch: all -> 0x034d, TryCatch #5 {all -> 0x034d, blocks: (B:33:0x00e4, B:86:0x02e5, B:88:0x02f9, B:89:0x0307, B:90:0x0311, B:92:0x0317, B:93:0x0327, B:94:0x032c, B:96:0x0332, B:97:0x0342, B:83:0x02bc, B:48:0x016d), top: B:164:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0307 A[Catch: all -> 0x034d, TryCatch #5 {all -> 0x034d, blocks: (B:33:0x00e4, B:86:0x02e5, B:88:0x02f9, B:89:0x0307, B:90:0x0311, B:92:0x0317, B:93:0x0327, B:94:0x032c, B:96:0x0332, B:97:0x0342, B:83:0x02bc, B:48:0x016d), top: B:164:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0317 A[Catch: all -> 0x034d, LOOP:0: B:90:0x0311->B:92:0x0317, LOOP_END, TryCatch #5 {all -> 0x034d, blocks: (B:33:0x00e4, B:86:0x02e5, B:88:0x02f9, B:89:0x0307, B:90:0x0311, B:92:0x0317, B:93:0x0327, B:94:0x032c, B:96:0x0332, B:97:0x0342, B:83:0x02bc, B:48:0x016d), top: B:164:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0332 A[Catch: all -> 0x034d, LOOP:1: B:94:0x032c->B:96:0x0332, LOOP_END, TryCatch #5 {all -> 0x034d, blocks: (B:33:0x00e4, B:86:0x02e5, B:88:0x02f9, B:89:0x0307, B:90:0x0311, B:92:0x0317, B:93:0x0327, B:94:0x032c, B:96:0x0332, B:97:0x0342, B:83:0x02bc, B:48:0x016d), top: B:164:0x00b1 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v53, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v54, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v59, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v5, types: [vf5] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        e44 e44Var;
        Object objM6230j;
        fj0 fj0Var;
        xf5 xf5Var;
        t07 t07Var;
        fj0 fj0Var2;
        String str;
        vf5 vf5Var;
        sp7 sp7Var;
        w73 w73Var;
        Object objM1439d;
        jp7 jp7Var;
        qq7 qq7Var;
        jp7 jp7Var2;
        LinkedHashMap linkedHashMap;
        my6 my6Var;
        Object objM2782O;
        w73 w73Var2;
        Map map;
        String str2;
        Object arrayList;
        Map map2;
        Object objM2782O2;
        sp7 sp7Var2;
        Map map3;
        vf5 vf5Var2;
        Map map4;
        w73 w73Var3;
        Object objM5370t;
        Map map5;
        jp7 jp7Var3;
        List list;
        Iterator it;
        int iIntValue;
        Iterator it2;
        int iIntValue2;
        String str3;
        os7 os7Var;
        ti7 ti7Var;
        xf5 xf5Var2;
        String str4;
        String str5;
        Object objM4824B;
        byte b = this.f22734m;
        Object obj2 = this.f22746y;
        ?? r3 = this.f22744w;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                ij0 ij0Var = (ij0) r3;
                zt0 zt0Var = (zt0) this.f22740s;
                rs0 rs0Var = (rs0) obj2;
                v02 v02Var = (v02) this.f22737p;
                byte b2 = this.f22735n;
                if (b2 == 0) {
                    yy4.m12769w(obj);
                    if (!z14.m12812k(v02Var.m10861e(), fp3.f9755q)) {
                        e44Var = zt0Var.f43879e;
                        this.f22737p = v02Var;
                        this.f22736o = e44Var;
                        this.f22735n = (byte) 1;
                        objM6230j = kf2.m6230j(v02Var, z81.f43002a, this);
                        if (objM6230j == ap1Var) {
                            return ap1Var;
                        }
                        e44Var.getClass();
                        fj0Var = (fj0) e44Var.m2762b(fj0.Companion.serializer(), (String) objM6230j);
                        if (z14.m12812k(fj0Var.f9492b, ij0Var.f14680a)) {
                        }
                        fr2.m3618q("Badge asset identity mismatch");
                        return null;
                    }
                    if (rs0Var == null) {
                        fr2.m3618q("Badge manifest returned 304 without a cached value");
                        return null;
                    }
                    fj0Var = rs0Var.f31067a;
                    xf5Var = zt0Var.f43880f;
                    t07Var = (t07) this.f22742u;
                    this.f22737p = v02Var;
                    this.f22736o = fj0Var;
                    this.f22738q = xf5Var;
                    this.f22739r = zt0Var;
                    this.f22741t = t07Var;
                    this.f22743v = ij0Var;
                    this.f22745x = rs0Var;
                    this.f22735n = (byte) 2;
                    if (xf5Var.mo11012f(this) != ap1Var) {
                        return ap1Var;
                    }
                    fj0Var2 = fj0Var;
                } else if (b2 == 1) {
                    e44Var = (e44) this.f22736o;
                    yy4.m12769w(obj);
                    objM6230j = obj;
                    e44Var.getClass();
                    fj0Var = (fj0) e44Var.m2762b(fj0.Companion.serializer(), (String) objM6230j);
                    if (z14.m12812k(fj0Var.f9492b, ij0Var.f14680a) || fj0Var.f9493c != ij0Var.f14681b) {
                        fr2.m3618q("Badge asset identity mismatch");
                        return null;
                    }
                    xf5Var = zt0Var.f43880f;
                    t07Var = (t07) this.f22742u;
                    this.f22737p = v02Var;
                    this.f22736o = fj0Var;
                    this.f22738q = xf5Var;
                    this.f22739r = zt0Var;
                    this.f22741t = t07Var;
                    this.f22743v = ij0Var;
                    this.f22745x = rs0Var;
                    this.f22735n = (byte) 2;
                    if (xf5Var.mo11012f(this) != ap1Var) {
                        return ap1Var;
                    }
                    fj0Var2 = fj0Var;
                } else {
                    if (b2 != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    rs0Var = (rs0) this.f22745x;
                    ij0Var = (ij0) this.f22743v;
                    t07 t07Var2 = (t07) this.f22741t;
                    zt0 zt0Var2 = (zt0) this.f22739r;
                    xf5 xf5Var3 = (xf5) this.f22738q;
                    fj0 fj0Var3 = (fj0) this.f22736o;
                    yy4.m12769w(obj);
                    t07Var = t07Var2;
                    zt0Var = zt0Var2;
                    xf5Var = xf5Var3;
                    fj0Var2 = fj0Var3;
                }
                try {
                    xk7 xk7Var = zt0.f43874x;
                    zt0Var.m13138q();
                    LinkedHashMap linkedHashMap2 = zt0Var.f43886l;
                    if (z14.m12812k(zt0Var.f43894t, t07Var)) {
                        linkedHashMap2.remove(ij0Var);
                        String strMo5733e = v02Var.mo671a().mo5733e("ETag");
                        if (strMo5733e == null) {
                            strMo5733e = rs0Var != null ? rs0Var.f31068b : null;
                        }
                        linkedHashMap2.put(ij0Var, new rs0(fj0Var2, strMo5733e, ((Number) zt0Var.f43877c.mo240b()).longValue()));
                        while (linkedHashMap2.size() > 16) {
                            Set setKeySet = linkedHashMap2.keySet();
                            setKeySet.getClass();
                            linkedHashMap2.remove(xb1.m12057h0(setKeySet));
                            break;
                        }
                    }
                    return fj0Var2;
                } finally {
                    xf5Var.mo11013g(null);
                }
            case 1:
                byte b3 = this.f22735n;
                qo1 qo1Var = this.f27540j;
                sk5 sk5Var = sk5.f32500i;
                try {
                    try {
                        if (b3 == 0) {
                            yy4.m12769w(obj);
                            sp7 sp7Var3 = (sp7) r3;
                            xf5 xf5Var4 = sp7Var3.f32719e;
                            to7 to7Var = (to7) this.f22745x;
                            str = (String) obj2;
                            this.f22736o = xf5Var4;
                            this.f22737p = to7Var;
                            this.f22738q = sp7Var3;
                            this.f22739r = str;
                            this.f22735n = (byte) 1;
                            if (xf5Var4.mo11012f(this) == ap1Var) {
                                return ap1Var;
                            }
                            vf5Var = xf5Var4;
                            sp7Var = sp7Var3;
                            w73Var = to7Var;
                        } else {
                            if (b3 != 1) {
                                if (b3 == 2) {
                                    sp7Var = (sp7) this.f22738q;
                                    w73 w73Var4 = (w73) this.f22737p;
                                    vf5 vf5Var3 = (vf5) this.f22736o;
                                    yy4.m12769w(obj);
                                    vf5Var = vf5Var3;
                                    w73Var = w73Var4;
                                    objM1439d = obj;
                                    qq7Var = (qq7) objM1439d;
                                    qo1Var.getClass();
                                    b04.m782t(qo1Var);
                                    if (!((Boolean) w73Var.mo240b()).booleanValue()) {
                                        if (qq7Var instanceof pq7) {
                                            List list2 = ((fp7) ((pq7) qq7Var).f27693a).f9776c;
                                            linkedHashMap = new LinkedHashMap();
                                            for (Object obj3 : list2) {
                                                str2 = ((cp7) obj3).f4913b;
                                                arrayList = linkedHashMap.get(str2);
                                                if (arrayList == null) {
                                                    arrayList = new ArrayList();
                                                    linkedHashMap.put(str2, arrayList);
                                                }
                                                ((List) arrayList).add(obj3);
                                            }
                                            my6Var = new my6(qo1Var, w73Var, (byte) 13);
                                            du2 du2Var = sp7Var.f32717c;
                                            this.f22736o = vf5Var;
                                            this.f22737p = w73Var;
                                            this.f22738q = sp7Var;
                                            this.f22739r = null;
                                            this.f22740s = null;
                                            this.f22741t = linkedHashMap;
                                            this.f22742u = my6Var;
                                            this.f22735n = (byte) 3;
                                            objM2782O = e65.m2782O(du2Var.f6697c, new zs0(du2Var, null, (byte) 3), this);
                                            if (objM2782O != ap1Var) {
                                                return ap1Var;
                                            }
                                            w73Var2 = w73Var;
                                            map = linkedHashMap;
                                            map2 = (Map) objM2782O;
                                            qo1Var.getClass();
                                            b04.m782t(qo1Var);
                                            if (((Boolean) w73Var2.mo240b()).booleanValue()) {
                                                du2 du2Var2 = sp7Var.f32717c;
                                                Set setKeySet2 = map.keySet();
                                                this.f22736o = vf5Var;
                                                this.f22737p = w73Var2;
                                                this.f22738q = sp7Var;
                                                this.f22739r = null;
                                                this.f22740s = null;
                                                this.f22741t = map;
                                                this.f22742u = my6Var;
                                                this.f22743v = map2;
                                                this.f22735n = (byte) 4;
                                                objM2782O2 = e65.m2782O(du2Var2.f6697c, new on0(du2Var2, my6Var, setKeySet2, null), this);
                                                if (objM2782O2 != ap1Var) {
                                                    objM2782O2 = dc9.f5870a;
                                                }
                                                if (objM2782O2 == ap1Var) {
                                                    return ap1Var;
                                                }
                                                sp7Var2 = sp7Var;
                                                map3 = map;
                                                vf5Var2 = vf5Var;
                                                map4 = map2;
                                                w73 w73Var5 = w73Var2;
                                                sf5 sf5Var = new sf5(map3, w73Var5, sp7Var2, map4, my6Var, null);
                                                w73Var3 = w73Var5;
                                                this.f22736o = vf5Var2;
                                                this.f22737p = w73Var3;
                                                this.f22738q = null;
                                                this.f22739r = null;
                                                this.f22740s = map3;
                                                this.f22741t = null;
                                                this.f22742u = null;
                                                this.f22743v = null;
                                                this.f22735n = (byte) 5;
                                                objM5370t = iz1.m5370t(sf5Var, this);
                                                if (objM5370t != ap1Var) {
                                                    return ap1Var;
                                                }
                                                map5 = map3;
                                            } else {
                                                jp7Var = new jp7(0, 0, 0, sk5Var, 7);
                                            }
                                        } else {
                                            if (qq7Var instanceof nq7) {
                                                throw new sf1();
                                            }
                                            jp7Var2 = new jp7(0, 0, 0, (uk5) ((nq7) qq7Var).f24238a, 7);
                                        }
                                        jp7Var3 = jp7Var2;
                                        vf5Var.mo11013g(null);
                                        return jp7Var3;
                                    }
                                    jp7Var = new jp7(0, 0, 0, sk5Var, 7);
                                    jp7Var3 = jp7Var;
                                    vf5Var.mo11013g(null);
                                    return jp7Var3;
                                }
                                if (b3 == 3) {
                                    my6 my6Var2 = (my6) this.f22742u;
                                    Map map6 = (Map) this.f22741t;
                                    sp7 sp7Var4 = (sp7) this.f22738q;
                                    w73 w73Var6 = (w73) this.f22737p;
                                    vf5 vf5Var4 = (vf5) this.f22736o;
                                    try {
                                        yy4.m12769w(obj);
                                        my6Var = my6Var2;
                                        sp7Var = sp7Var4;
                                        map = map6;
                                        w73Var2 = w73Var6;
                                        vf5Var = vf5Var4;
                                        objM2782O = obj;
                                        map2 = (Map) objM2782O;
                                        qo1Var.getClass();
                                        b04.m782t(qo1Var);
                                        if (((Boolean) w73Var2.mo240b()).booleanValue()) {
                                            jp7Var = new jp7(0, 0, 0, sk5Var, 7);
                                        } else {
                                            du2 du2Var3 = sp7Var.f32717c;
                                            Set setKeySet3 = map.keySet();
                                            this.f22736o = vf5Var;
                                            this.f22737p = w73Var2;
                                            this.f22738q = sp7Var;
                                            this.f22739r = null;
                                            this.f22740s = null;
                                            this.f22741t = map;
                                            this.f22742u = my6Var;
                                            this.f22743v = map2;
                                            this.f22735n = (byte) 4;
                                            objM2782O2 = e65.m2782O(du2Var3.f6697c, new on0(du2Var3, my6Var, setKeySet3, null), this);
                                            if (objM2782O2 != ap1Var) {
                                                objM2782O2 = dc9.f5870a;
                                            }
                                            if (objM2782O2 == ap1Var) {
                                                return ap1Var;
                                            }
                                            sp7Var2 = sp7Var;
                                            map3 = map;
                                            vf5Var2 = vf5Var;
                                            map4 = map2;
                                            w73 w73Var7 = w73Var2;
                                            sf5 sf5Var2 = new sf5(map3, w73Var7, sp7Var2, map4, my6Var, null);
                                            w73Var3 = w73Var7;
                                            this.f22736o = vf5Var2;
                                            this.f22737p = w73Var3;
                                            this.f22738q = null;
                                            this.f22739r = null;
                                            this.f22740s = map3;
                                            this.f22741t = null;
                                            this.f22742u = null;
                                            this.f22743v = null;
                                            this.f22735n = (byte) 5;
                                            objM5370t = iz1.m5370t(sf5Var2, this);
                                            if (objM5370t != ap1Var) {
                                                return ap1Var;
                                            }
                                            map5 = map3;
                                        }
                                        jp7Var3 = jp7Var;
                                        vf5Var.mo11013g(null);
                                        return jp7Var3;
                                    } catch (Throwable th) {
                                        th = th;
                                        r3 = vf5Var4;
                                    }
                                } else if (b3 == 4) {
                                    Map map7 = (Map) this.f22743v;
                                    my6Var = (my6) this.f22742u;
                                    Map map8 = (Map) this.f22741t;
                                    sp7 sp7Var5 = (sp7) this.f22738q;
                                    w73Var2 = (w73) this.f22737p;
                                    vf5 vf5Var5 = (vf5) this.f22736o;
                                    try {
                                        yy4.m12769w(obj);
                                        map4 = map7;
                                        map3 = map8;
                                        sp7Var2 = sp7Var5;
                                        vf5Var2 = vf5Var5;
                                        w73 w73Var8 = w73Var2;
                                        sf5 sf5Var3 = new sf5(map3, w73Var8, sp7Var2, map4, my6Var, null);
                                        w73Var3 = w73Var8;
                                        this.f22736o = vf5Var2;
                                        this.f22737p = w73Var3;
                                        this.f22738q = null;
                                        this.f22739r = null;
                                        this.f22740s = map3;
                                        this.f22741t = null;
                                        this.f22742u = null;
                                        this.f22743v = null;
                                        this.f22735n = (byte) 5;
                                        objM5370t = iz1.m5370t(sf5Var3, this);
                                        if (objM5370t != ap1Var) {
                                            return ap1Var;
                                        }
                                        map5 = map3;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r3 = vf5Var5;
                                    }
                                } else {
                                    if (b3 != 5) {
                                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    map5 = (Map) this.f22740s;
                                    w73Var3 = (w73) this.f22737p;
                                    vf5Var2 = (vf5) this.f22736o;
                                    yy4.m12769w(obj);
                                    objM5370t = obj;
                                }
                                r3.mo11013g(null);
                                throw th;
                                list = (List) objM5370t;
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                if (!((Boolean) w73Var3.mo240b()).booleanValue()) {
                                    jp7Var = new jp7(0, 0, 0, sk5Var, 7);
                                    vf5Var = vf5Var2;
                                    jp7Var3 = jp7Var;
                                    vf5Var.mo11013g(null);
                                    return jp7Var3;
                                }
                                int size = map5.size();
                                it = list.iterator();
                                iIntValue = 0;
                                while (it.hasNext()) {
                                    iIntValue += ((Number) ((ox5) it.next()).f26456i).intValue();
                                }
                                it2 = list.iterator();
                                iIntValue2 = 0;
                                while (it2.hasNext()) {
                                    iIntValue2 += ((Number) ((ox5) it2.next()).f26457j).intValue();
                                }
                                jp7Var2 = new jp7(size, iIntValue, iIntValue2, null, 8);
                                vf5Var = vf5Var2;
                                jp7Var3 = jp7Var2;
                                vf5Var.mo11013g(null);
                                return jp7Var3;
                            }
                            String str6 = (String) this.f22739r;
                            sp7 sp7Var6 = (sp7) this.f22738q;
                            w73Var = (w73) this.f22737p;
                            vf5Var = (vf5) this.f22736o;
                            yy4.m12769w(obj);
                            str = str6;
                            sp7Var = sp7Var6;
                        }
                        if (((Boolean) w73Var.mo240b()).booleanValue()) {
                            op7 op7Var = sp7Var.f32715a;
                            this.f22736o = vf5Var;
                            this.f22737p = w73Var;
                            this.f22738q = sp7Var;
                            this.f22739r = null;
                            this.f22735n = (byte) 2;
                            objM1439d = ((c22) op7Var).m1439d(str, this);
                            if (objM1439d == ap1Var) {
                                return ap1Var;
                            }
                            qq7Var = (qq7) objM1439d;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (!((Boolean) w73Var.mo240b()).booleanValue()) {
                                if (qq7Var instanceof pq7) {
                                    List list3 = ((fp7) ((pq7) qq7Var).f27693a).f9776c;
                                    linkedHashMap = new LinkedHashMap();
                                    while (r2.hasNext()) {
                                        str2 = ((cp7) obj3).f4913b;
                                        arrayList = linkedHashMap.get(str2);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            linkedHashMap.put(str2, arrayList);
                                        }
                                        ((List) arrayList).add(obj3);
                                    }
                                    my6Var = new my6(qo1Var, w73Var, (byte) 13);
                                    du2 du2Var4 = sp7Var.f32717c;
                                    this.f22736o = vf5Var;
                                    this.f22737p = w73Var;
                                    this.f22738q = sp7Var;
                                    this.f22739r = null;
                                    this.f22740s = null;
                                    this.f22741t = linkedHashMap;
                                    this.f22742u = my6Var;
                                    this.f22735n = (byte) 3;
                                    objM2782O = e65.m2782O(du2Var4.f6697c, new zs0(du2Var4, null, (byte) 3), this);
                                    if (objM2782O != ap1Var) {
                                        return ap1Var;
                                    }
                                    w73Var2 = w73Var;
                                    map = linkedHashMap;
                                    map2 = (Map) objM2782O;
                                    qo1Var.getClass();
                                    b04.m782t(qo1Var);
                                    if (((Boolean) w73Var2.mo240b()).booleanValue()) {
                                        jp7Var = new jp7(0, 0, 0, sk5Var, 7);
                                    } else {
                                        du2 du2Var5 = sp7Var.f32717c;
                                        Set setKeySet4 = map.keySet();
                                        this.f22736o = vf5Var;
                                        this.f22737p = w73Var2;
                                        this.f22738q = sp7Var;
                                        this.f22739r = null;
                                        this.f22740s = null;
                                        this.f22741t = map;
                                        this.f22742u = my6Var;
                                        this.f22743v = map2;
                                        this.f22735n = (byte) 4;
                                        objM2782O2 = e65.m2782O(du2Var5.f6697c, new on0(du2Var5, my6Var, setKeySet4, null), this);
                                        if (objM2782O2 != ap1Var) {
                                            objM2782O2 = dc9.f5870a;
                                        }
                                        if (objM2782O2 == ap1Var) {
                                            return ap1Var;
                                        }
                                        sp7Var2 = sp7Var;
                                        map3 = map;
                                        vf5Var2 = vf5Var;
                                        map4 = map2;
                                        w73 w73Var9 = w73Var2;
                                        sf5 sf5Var4 = new sf5(map3, w73Var9, sp7Var2, map4, my6Var, null);
                                        w73Var3 = w73Var9;
                                        this.f22736o = vf5Var2;
                                        this.f22737p = w73Var3;
                                        this.f22738q = null;
                                        this.f22739r = null;
                                        this.f22740s = map3;
                                        this.f22741t = null;
                                        this.f22742u = null;
                                        this.f22743v = null;
                                        this.f22735n = (byte) 5;
                                        objM5370t = iz1.m5370t(sf5Var4, this);
                                        if (objM5370t != ap1Var) {
                                            return ap1Var;
                                        }
                                        map5 = map3;
                                        list = (List) objM5370t;
                                        qo1Var.getClass();
                                        b04.m782t(qo1Var);
                                        if (!((Boolean) w73Var3.mo240b()).booleanValue()) {
                                            jp7Var = new jp7(0, 0, 0, sk5Var, 7);
                                            vf5Var = vf5Var2;
                                        } else {
                                            int size2 = map5.size();
                                            it = list.iterator();
                                            iIntValue = 0;
                                            while (it.hasNext()) {
                                                iIntValue += ((Number) ((ox5) it.next()).f26456i).intValue();
                                            }
                                            it2 = list.iterator();
                                            iIntValue2 = 0;
                                            while (it2.hasNext()) {
                                                iIntValue2 += ((Number) ((ox5) it2.next()).f26457j).intValue();
                                            }
                                            jp7Var2 = new jp7(size2, iIntValue, iIntValue2, null, 8);
                                            vf5Var = vf5Var2;
                                        }
                                    }
                                } else {
                                    if (qq7Var instanceof nq7) {
                                        throw new sf1();
                                    }
                                    jp7Var2 = new jp7(0, 0, 0, (uk5) ((nq7) qq7Var).f24238a, 7);
                                }
                                jp7Var3 = jp7Var2;
                                vf5Var.mo11013g(null);
                                return jp7Var3;
                            }
                            jp7Var = new jp7(0, 0, 0, sk5Var, 7);
                        } else {
                            jp7Var = new jp7(0, 0, 0, sk5Var, 7);
                        }
                        jp7Var3 = jp7Var;
                        vf5Var.mo11013g(null);
                        return jp7Var3;
                    } catch (Throwable th3) {
                        th = th3;
                        r3 = vf5Var;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                break;
            default:
                ?? r1 = this.f22735n;
                try {
                    if (r1 != 0) {
                        if (r1 == 1) {
                            ti7 ti7Var2 = (ti7) this.f22741t;
                            String str7 = (String) this.f22740s;
                            str3 = (String) this.f22739r;
                            String str8 = (String) this.f22737p;
                            os7 os7Var2 = (os7) this.f22736o;
                            xf5 xf5Var5 = (xf5) this.f22738q;
                            yy4.m12769w(obj);
                            ti7Var = ti7Var2;
                            str5 = str7;
                            str4 = str8;
                            os7Var = os7Var2;
                            xf5Var2 = xf5Var5;
                        } else {
                            if (r1 != 2) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            xf5 xf5Var6 = (xf5) this.f22738q;
                            yy4.m12769w(obj);
                            objM4824B = obj;
                            r1 = xf5Var6;
                        }
                        r26 r26Var = (r26) objM4824B;
                        r1.mo11013g(null);
                        return r26Var;
                    }
                    yy4.m12769w(obj);
                    os7 os7Var3 = (os7) this.f22742u;
                    xf5 xf5Var7 = os7Var3.f26184e;
                    String str9 = (String) this.f22743v;
                    str3 = (String) r3;
                    String str10 = (String) this.f22745x;
                    ti7 ti7Var3 = (ti7) obj2;
                    this.f22738q = xf5Var7;
                    this.f22736o = os7Var3;
                    this.f22737p = str9;
                    this.f22739r = str3;
                    this.f22740s = str10;
                    this.f22741t = ti7Var3;
                    this.f22735n = (byte) 1;
                    if (xf5Var7.mo11012f(this) == ap1Var) {
                        return ap1Var;
                    }
                    os7Var = os7Var3;
                    ti7Var = ti7Var3;
                    xf5Var2 = xf5Var7;
                    str4 = str9;
                    str5 = str10;
                    kb0 kb0Var = new kb0(os7Var, str4, str3, str5, ti7Var, null, (byte) 2);
                    this.f22738q = xf5Var2;
                    this.f22736o = null;
                    this.f22737p = null;
                    this.f22739r = null;
                    this.f22740s = null;
                    this.f22741t = null;
                    this.f22735n = (byte) 2;
                    objM4824B = i15.m4824B(kb0Var, this);
                    r1 = xf5Var2;
                    if (objM4824B == ap1Var) {
                        return ap1Var;
                    }
                    r26 r26Var2 = (r26) objM4824B;
                    r1.mo11013g(null);
                    return r26Var2;
                } catch (Throwable th5) {
                    r1.mo11013g(null);
                    throw th5;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt0(sp7 sp7Var, to7 to7Var, String str, nn1 nn1Var) {
        super(2, nn1Var);
        this.f22744w = sp7Var;
        this.f22745x = to7Var;
        this.f22746y = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt0(rs0 rs0Var, zt0 zt0Var, ij0 ij0Var, t07 t07Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f22746y = rs0Var;
        this.f22740s = zt0Var;
        this.f22744w = ij0Var;
        this.f22742u = t07Var;
    }
}
