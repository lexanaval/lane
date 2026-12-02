package p000;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: f5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0194f5 {

    /* JADX INFO: renamed from: a */
    public Object f8818a;

    /* JADX INFO: renamed from: b */
    public Serializable f8819b;

    /* JADX INFO: renamed from: c */
    public Object f8820c;

    /* JADX INFO: renamed from: d */
    public Serializable f8821d;

    /* JADX INFO: renamed from: e */
    public Serializable f8822e;

    /* JADX INFO: renamed from: f */
    public Serializable f8823f;

    /* JADX INFO: renamed from: g */
    public Object f8824g;

    /* JADX INFO: renamed from: h */
    public Object f8825h;

    /* JADX INFO: renamed from: i */
    public Object f8826i;

    /* JADX INFO: renamed from: j */
    public Object f8827j;

    /* JADX INFO: renamed from: k */
    public Object f8828k;

    /* JADX INFO: renamed from: l */
    public Object f8829l;

    /* JADX INFO: renamed from: a */
    public final void m3303a(String str, String str2) {
        HashMap map = (HashMap) this.f8823f;
        if (map != null) {
            map.put(str, str2);
        } else {
            fr2.m3619r("Property \"autoMetadata\" has not been set");
        }
    }

    /* JADX INFO: renamed from: b */
    public final jf0 m3304b() {
        String strConcat = ((String) this.f8818a) == null ? " transportName" : "";
        if (((do2) this.f8820c) == null) {
            strConcat = strConcat.concat(" encodedPayload");
        }
        if (((Long) this.f8821d) == null) {
            strConcat = strConcat.concat(" eventMillis");
        }
        if (((Long) this.f8822e) == null) {
            strConcat = strConcat.concat(" uptimeMillis");
        }
        if (((HashMap) this.f8823f) == null) {
            strConcat = strConcat.concat(" autoMetadata");
        }
        if (strConcat.isEmpty()) {
            return new jf0((String) this.f8818a, (Integer) this.f8819b, (do2) this.f8820c, ((Long) this.f8821d).longValue(), ((Long) this.f8822e).longValue(), (HashMap) this.f8823f, (Integer) this.f8824g, (String) this.f8825h, (byte[]) this.f8826i, (byte[]) this.f8827j, (ArrayList) this.f8828k, (String) this.f8829l);
        }
        fr2.m3619r("Missing required properties:".concat(strConcat));
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3305c(t06 t06Var, C0785v4 c0785v4, boolean z) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f8826i;
        C0308i8 c0308i8 = (C0308i8) this.f8822e;
        xf5 xf5Var = (xf5) this.f8825h;
        if (!m3306d() || !z14.m12812k(((C0673s3) this.f8819b).mo240b(), c0785v4)) {
            c0308i8.mo5o("ACTIVITY_ADMISSION_SESSION_CHANGED", t06Var.mo7032b());
            return false;
        }
        if (!AbstractC0454m7.m7110e(t06Var, ((Number) ((w73) this.f8824g).mo240b()).longValue())) {
            c0308i8.mo5o("ACTIVITY_ADMISSION_REJECTED_LOCAL", t06Var.mo7032b());
            return false;
        }
        int length = ul8.m10753Q(AbstractC0454m7.f20948a.m2764d(t06.Companion.serializer(), t06Var)).length;
        if (!xf5Var.m12124e()) {
            c0308i8.mo5o("ACTIVITY_ADMISSION_CAPACITY_REACHED", t06Var.mo7032b());
            return false;
        }
        try {
            m3308f();
            C0822w4 c0822w4 = new C0822w4(c0785v4, t06Var.mo7032b());
            C0859x4 c0859x4 = (C0859x4) linkedHashMap.get(c0822w4);
            if (c0859x4 != null) {
                if (c0859x4.f39690b.equals(t06Var)) {
                    if (z) {
                        c0859x4.f39692d = true;
                    } else if (c0859x4.f39692d) {
                    }
                    m3309g();
                    return true;
                }
                return false;
            }
            if (length <= 262144 && linkedHashMap.size() < 32) {
                Collection collectionValues = linkedHashMap.values();
                collectionValues.getClass();
                Iterator it = collectionValues.iterator();
                int i = 0;
                while (it.hasNext()) {
                    i += ((C0859x4) it.next()).f39691c;
                }
                if (i + length <= 1048576) {
                    linkedHashMap.put(c0822w4, new C0859x4(c0785v4, t06Var, length, z));
                    m3309g();
                    return true;
                }
            }
            c0308i8.mo5o("ACTIVITY_ADMISSION_CAPACITY_REACHED", t06Var.mo7032b());
            return false;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3306d() {
        xf8 xf8Var = (xf8) this.f8829l;
        return xf8Var != null && xf8Var.mo892g();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: e */
    public final Object m3307e(C0859x4 c0859x4, pn1 pn1Var) {
        C0896y4 c0896y4;
        xf5 xf5Var;
        Object value;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f8826i;
        if (pn1Var instanceof C0896y4) {
            c0896y4 = (C0896y4) pn1Var;
            int i = c0896y4.f41266p;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0896y4.f41266p = i - Integer.MIN_VALUE;
            } else {
                c0896y4 = new C0896y4(this, pn1Var);
            }
        } else {
            c0896y4 = new C0896y4(this, pn1Var);
        }
        Object obj = c0896y4.f41264n;
        int i2 = c0896y4.f41266p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            xf5Var = (xf5) this.f8825h;
            c0896y4.f41262l = c0859x4;
            c0896y4.f41263m = xf5Var;
            c0896y4.f41266p = 1;
            Object objMo11012f = xf5Var.mo11012f(c0896y4);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5 xf5Var2 = c0896y4.f41263m;
            C0859x4 c0859x5 = c0896y4.f41262l;
            yy4.m12769w(obj);
            xf5Var = xf5Var2;
            c0859x4 = c0859x5;
        }
        try {
            C0822w4 c0822w4 = new C0822w4(c0859x4.f39689a, c0859x4.f39690b.mo7032b());
            if (linkedHashMap.get(c0822w4) == c0859x4) {
                linkedHashMap.remove(c0822w4);
            }
            mg8 mg8Var = (mg8) this.f8828k;
            do {
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, new Long(((Number) value).longValue() + 1)));
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3308f() {
        C0785v4 c0785v4 = (C0785v4) ((C0673s3) this.f8819b).mo240b();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f8826i;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!z14.m12812k(((C0859x4) entry.getValue()).f39689a, c0785v4)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap2.keySet().iterator();
        while (it.hasNext()) {
            C0859x4 c0859x4 = (C0859x4) linkedHashMap.remove((C0822w4) it.next());
            if (c0859x4 != null) {
                if (!c0859x4.f39692d) {
                    c0859x4 = null;
                }
                if (c0859x4 != null) {
                    ((C0308i8) this.f8822e).mo5o("ACTIVITY_ADMISSION_SESSION_CHANGED", c0859x4.f39690b.mo7032b());
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3309g() {
        Object value;
        mg8 mg8Var = (mg8) this.f8828k;
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, Long.valueOf(((Number) value).longValue() + 1)));
        ((f11) this.f8827j).mo3253d(dc9.f5870a);
    }
}
