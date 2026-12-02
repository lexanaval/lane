package p000;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: xo */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0879xo extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f40674m;

    /* JADX INFO: renamed from: n */
    public boolean f40675n;

    /* JADX INFO: renamed from: o */
    public Object f40676o;

    /* JADX INFO: renamed from: p */
    public Object f40677p;

    /* JADX INFO: renamed from: q */
    public Object f40678q;

    /* JADX INFO: renamed from: r */
    public Object f40679r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f40680s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f40681t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0879xo(C0953zo c0953zo, w73 w73Var, Map map, String str, Bitmap bitmap, boolean z, String str2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f40674m = (byte) 0;
        this.f40676o = c0953zo;
        this.f40677p = w73Var;
        this.f40678q = map;
        this.f40679r = str;
        this.f40681t = bitmap;
        this.f40675n = z;
        this.f40680s = str2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:57:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: A */
    private final Object m12247A(Object obj) throws Throwable {
        ck7 ck7Var;
        Throwable th;
        ck7 ck7Var2;
        dn4 dn4Var;
        dn4 dn4Var2;
        dn4 dn4Var3;
        Object objM10086t;
        ap1 ap1Var;
        p34 p34Var;
        jn4 jn4Var;
        p34 p34Var2;
        jn4 jn4Var2;
        qn4 qn4Var = (qn4) this.f40678q;
        boolean z = this.f40675n;
        dc9 dc9Var = dc9.f5870a;
        if (!z) {
            yy4.m12769w(obj);
            if (qn4Var.f29073h != en4.f8023i) {
                ck7 ck7Var3 = new ck7();
                ck7 ck7Var4 = new ck7();
                try {
                    en4 en4Var = (en4) this.f40679r;
                    zo1 zo1Var = (zo1) this.f40680s;
                    m83 m83Var = (m83) this.f40681t;
                    this.f40676o = ck7Var3;
                    this.f40677p = ck7Var4;
                    this.f40675n = true;
                    t61 t61Var = new t61(1, iz1.m5335C(this));
                    t61Var.m10088v();
                    dn4.Companion.getClass();
                    int iOrdinal = en4Var.ordinal();
                    if (iOrdinal == 2) {
                        dn4Var = dn4.ON_CREATE;
                    } else if (iOrdinal != 3) {
                        dn4Var = iOrdinal != 4 ? null : dn4.ON_RESUME;
                    } else {
                        dn4Var = dn4.ON_START;
                    }
                    int iOrdinal2 = en4Var.ordinal();
                    if (iOrdinal2 == 2) {
                        dn4Var2 = dn4.ON_DESTROY;
                    } else if (iOrdinal2 != 3) {
                        if (iOrdinal2 != 4) {
                            dn4Var3 = null;
                        } else {
                            dn4Var2 = dn4.ON_PAUSE;
                        }
                        bn7 bn7Var = new bn7(dn4Var, ck7Var3, zo1Var, dn4Var3, t61Var, new xf5(), m83Var);
                        ck7Var4.f4584i = bn7Var;
                        qn4Var.m8800a(bn7Var);
                        objM10086t = t61Var.m10086t();
                        ap1Var = ap1.f1423i;
                        if (objM10086t == ap1Var) {
                            return ap1Var;
                        }
                        ck7Var = ck7Var4;
                        ck7Var2 = ck7Var3;
                        p34Var2 = (p34) ck7Var2.f4584i;
                        if (p34Var2 != null) {
                            p34Var2.mo895i(null);
                        }
                        jn4Var2 = (jn4) ck7Var.f4584i;
                        if (jn4Var2 != null) {
                            qn4Var.m8805f(jn4Var2);
                        }
                    } else {
                        dn4Var2 = dn4.ON_STOP;
                    }
                    dn4Var3 = dn4Var2;
                    bn7 bn7Var2 = new bn7(dn4Var, ck7Var3, zo1Var, dn4Var3, t61Var, new xf5(), m83Var);
                    ck7Var4.f4584i = bn7Var2;
                    qn4Var.m8800a(bn7Var2);
                    objM10086t = t61Var.m10086t();
                    ap1Var = ap1.f1423i;
                    if (objM10086t == ap1Var) {
                        return ap1Var;
                    }
                    ck7Var = ck7Var4;
                    ck7Var2 = ck7Var3;
                    p34Var2 = (p34) ck7Var2.f4584i;
                    if (p34Var2 != null) {
                        p34Var2.mo895i(null);
                    }
                    jn4Var2 = (jn4) ck7Var.f4584i;
                    if (jn4Var2 != null) {
                        qn4Var.m8805f(jn4Var2);
                    }
                } catch (Throwable th2) {
                    ck7Var = ck7Var4;
                    th = th2;
                    ck7Var2 = ck7Var3;
                    p34Var = (p34) ck7Var2.f4584i;
                    if (p34Var != null) {
                        p34Var.mo895i(null);
                    }
                    jn4Var = (jn4) ck7Var.f4584i;
                    if (jn4Var != null) {
                        throw th;
                    }
                    qn4Var.m8805f(jn4Var);
                    throw th;
                }
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ck7Var = (ck7) this.f40677p;
            ck7Var2 = (ck7) this.f40676o;
            try {
                yy4.m12769w(obj);
                p34Var2 = (p34) ck7Var2.f4584i;
                if (p34Var2 != null) {
                    p34Var2.mo895i(null);
                }
                jn4Var2 = (jn4) ck7Var.f4584i;
                if (jn4Var2 != null) {
                    qn4Var.m8805f(jn4Var2);
                }
            } catch (Throwable th3) {
                th = th3;
                p34Var = (p34) ck7Var2.f4584i;
                if (p34Var != null) {
                    p34Var.mo895i(null);
                }
                jn4Var = (jn4) ck7Var.f4584i;
                if (jn4Var != null) {
                    throw th;
                }
                qn4Var.m8805f(jn4Var);
                throw th;
            }
        }
        return dc9Var;
    }

    /* JADX INFO: renamed from: B */
    private final Object m12248B(Object obj) {
        t07 t07Var;
        r69 r69Var = (r69) this.f40678q;
        String str = ((j39) this.f40679r).f15651a;
        boolean z = this.f40675n;
        if (!z) {
            yy4.m12769w(obj);
            t07 t07Var2 = (t07) this.f40677p;
            if (r69Var != null && t07Var2 != null && !nl8.m7654p0(str)) {
                this.f40676o = t07Var2;
                this.f40675n = true;
                Object objM8662b = r69Var.f30067a.m8662b(str, false, this);
                ap1 ap1Var = ap1.f1423i;
                if (objM8662b == ap1Var) {
                    return ap1Var;
                }
                t07Var = t07Var2;
                obj = objM8662b;
            }
            return dc9.f5870a;
        }
        if (!z) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        t07Var = (t07) this.f40676o;
        yy4.m12769w(obj);
        qq7 qq7Var = (qq7) obj;
        id0 id0Var = (id0) this.f40680s;
        if (z14.m12812k(id0Var != null ? (t07) id0Var.f14322p.f32186i.getValue() : null, t07Var) && (qq7Var instanceof pq7)) {
            ((ef5) this.f40681t).setValue((l69) ((pq7) qq7Var).f27693a);
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: C */
    public static final int m12249C(hi0 hi0Var, int i, float f, float f2, float f3, float f4) {
        return j15.m5435C((((f2 * 0.28f) + (f3 * 0.72f)) * hi0Var.f12832e[i]) + hi0Var.f12831d[i] + f4 + f);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0045 A[Catch: all -> 0x01c0, TryCatch #0 {all -> 0x01c0, blocks: (B:6:0x0022, B:24:0x0090, B:26:0x0096, B:28:0x009c, B:30:0x00a0, B:12:0x003f, B:14:0x0045, B:16:0x004f, B:18:0x0055, B:20:0x007b, B:67:0x016b, B:71:0x0180, B:33:0x00c8, B:35:0x00cc, B:37:0x00d9, B:46:0x0106, B:48:0x010a, B:49:0x0112, B:50:0x0117, B:11:0x0031), top: B:94:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0148  */
    /* JADX WARN: Code duplicated, block: B:63:0x014c  */
    /* JADX WARN: Code duplicated, block: B:67:0x016b A[Catch: all -> 0x01c0, LOOP:3: B:67:0x016b->B:102:?, LOOP_START, TRY_ENTER, TryCatch #0 {all -> 0x01c0, blocks: (B:6:0x0022, B:24:0x0090, B:26:0x0096, B:28:0x009c, B:30:0x00a0, B:12:0x003f, B:14:0x0045, B:16:0x004f, B:18:0x0055, B:20:0x007b, B:67:0x016b, B:71:0x0180, B:33:0x00c8, B:35:0x00cc, B:37:0x00d9, B:46:0x0106, B:48:0x010a, B:49:0x0112, B:50:0x0117, B:11:0x0031), top: B:94:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x017a  */
    /* JADX WARN: Code duplicated, block: B:70:0x017d  */
    /* JADX WARN: Code duplicated, block: B:75:0x019b  */
    /* JADX WARN: Code duplicated, block: B:77:0x019f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x008d -> B:24:0x0090). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: y */
    private final Object m12250y(Object obj) {
        Object value;
        Iterator it;
        ck7 ck7Var;
        Object value2;
        w11 w11Var;
        Object obj2;
        uk5 uk5Var;
        boolean z;
        p34 p34Var;
        Object obj3;
        Object value3;
        String str;
        p34 p34Var2;
        Object obj4;
        Object value4;
        Object value5;
        w11 w11Var2;
        Object objMo25g;
        Object value6;
        Object value7;
        Object value8;
        w11 w11Var3;
        ck7 ck7Var2 = (ck7) this.f40681t;
        v11 v11Var = (v11) this.f40680s;
        mg8 mg8Var = v11Var.f36391h;
        boolean z2 = this.f40675n;
        try {
            if (!z2) {
                yy4.m12769w(obj);
                ck7 ck7Var3 = new ck7();
                it = ((ArrayList) this.f40678q).iterator();
                ck7Var = ck7Var3;
                if (!it.hasNext()) {
                    do {
                        value2 = mg8Var.getValue();
                        w11Var = (w11) value2;
                        obj2 = ck7Var.f4584i;
                        uk5Var = (uk5) obj2;
                        if (obj2 == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } while (!mg8Var.m7179k(value2, w11.m11231a(w11Var, null, null, null, null, false, false, z, false, uk5Var, 447)));
                    p34Var = v11Var.f36393j;
                    obj3 = ck7Var2.f4584i;
                    if (obj3 != null) {
                        if (p34Var == ((p34) obj3)) {
                            v11Var.f36393j = null;
                            do {
                                value3 = mg8Var.getValue();
                            } while (!mg8Var.m7179k(value3, w11.m11231a((w11) value3, null, null, null, null, false, false, false, false, null, 991)));
                        }
                        return dc9.f5870a;
                    }
                    z14.m12800N("request");
                    throw null;
                }
                str = (String) it.next();
                if (!v11Var.f36394k || !v11Var.m10866a()) {
                    p34Var2 = v11Var.f36393j;
                    obj4 = ck7Var2.f4584i;
                    if (obj4 != null) {
                        if (p34Var2 == ((p34) obj4)) {
                            v11Var.f36393j = null;
                            do {
                                value4 = mg8Var.getValue();
                            } while (!mg8Var.m7179k(value4, w11.m11231a((w11) value4, null, null, null, null, false, false, false, false, null, 991)));
                        }
                        return dc9.f5870a;
                    }
                    z14.m12800N("request");
                    throw null;
                }
                do {
                    value5 = mg8Var.getValue();
                    w11Var2 = (w11) value5;
                } while (!mg8Var.m7179k(value5, w11.m11231a(w11Var2, null, null, null, i15.m4849s(w11Var2.f37929d, str), false, false, false, false, null, 1015)));
                C0056bf c0056bf = v11Var.f36386c;
                List list = v11Var.f36389f;
                this.f40676o = ck7Var;
                this.f40677p = it;
                this.f40679r = str;
                this.f40675n = true;
                objMo25g = c0056bf.mo25g(str, list, this);
                ap1 ap1Var = ap1.f1423i;
                if (objMo25g == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (!z2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = (String) this.f40679r;
                it = (Iterator) this.f40677p;
                ck7Var = (ck7) this.f40676o;
                yy4.m12769w(obj);
                objMo25g = obj;
            }
            qq7 qq7Var = (qq7) objMo25g;
            if (v11Var.f36394k || !v11Var.m10866a()) {
                p34 p34Var3 = v11Var.f36393j;
                Object obj5 = ck7Var2.f4584i;
                if (obj5 != null) {
                    if (p34Var3 == ((p34) obj5)) {
                        v11Var.f36393j = null;
                        do {
                            value6 = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value6, w11.m11231a((w11) value6, null, null, null, null, false, false, false, false, null, 991)));
                    }
                    return dc9.f5870a;
                }
                z14.m12800N("request");
                throw null;
            }
            if (qq7Var instanceof pq7) {
                do {
                    value8 = mg8Var.getValue();
                    w11Var3 = (w11) value8;
                } while (!mg8Var.m7179k(value8, w11.m11231a(w11Var3, null, null, i15.m4849s(w11Var3.f37928c, str), null, false, false, false, false, null, 1019)));
            } else {
                if (!(qq7Var instanceof nq7)) {
                    throw new sf1();
                }
                if (z14.m12812k(((nq7) qq7Var).f24238a, sk5.f32500i)) {
                    v11Var.m10867b();
                    p34 p34Var4 = v11Var.f36393j;
                    Object obj6 = ck7Var2.f4584i;
                    if (obj6 != null) {
                        if (p34Var4 == ((p34) obj6)) {
                            v11Var.f36393j = null;
                            do {
                                value7 = mg8Var.getValue();
                            } while (!mg8Var.m7179k(value7, w11.m11231a((w11) value7, null, null, null, null, false, false, false, false, null, 991)));
                        }
                        return dc9.f5870a;
                    }
                    z14.m12800N("request");
                    throw null;
                }
                if (ck7Var.f4584i == null) {
                    ck7Var.f4584i = ((nq7) qq7Var).f24238a;
                }
            }
            if (!it.hasNext()) {
                str = (String) it.next();
                if (!v11Var.f36394k) {
                }
                p34Var2 = v11Var.f36393j;
                obj4 = ck7Var2.f4584i;
                if (obj4 != null) {
                    if (p34Var2 == ((p34) obj4)) {
                        v11Var.f36393j = null;
                        do {
                            value4 = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value4, w11.m11231a((w11) value4, null, null, null, null, false, false, false, false, null, 991)));
                    }
                    return dc9.f5870a;
                }
                z14.m12800N("request");
                throw null;
            }
            do {
                value2 = mg8Var.getValue();
                w11Var = (w11) value2;
                obj2 = ck7Var.f4584i;
                uk5Var = (uk5) obj2;
                if (obj2 == null) {
                    z = true;
                } else {
                    z = false;
                }
            } while (!mg8Var.m7179k(value2, w11.m11231a(w11Var, null, null, null, null, false, false, z, false, uk5Var, 447)));
            p34Var = v11Var.f36393j;
            obj3 = ck7Var2.f4584i;
            if (obj3 != null) {
                if (p34Var == ((p34) obj3)) {
                    v11Var.f36393j = null;
                    do {
                        value3 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value3, w11.m11231a((w11) value3, null, null, null, null, false, false, false, false, null, 991)));
                }
                return dc9.f5870a;
            }
            z14.m12800N("request");
            throw null;
        } catch (Throwable th) {
            p34 p34Var5 = v11Var.f36393j;
            Object obj7 = ck7Var2.f4584i;
            if (obj7 != null) {
                if (p34Var5 == ((p34) obj7)) {
                    v11Var.f36393j = null;
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, w11.m11231a((w11) value, null, null, null, null, false, false, false, false, null, 991)));
                }
                throw th;
            }
        }
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f40674m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((C0879xo) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 1:
                return ((C0879xo) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((C0879xo) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((C0879xo) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((C0879xo) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0879xo) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0879xo) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0879xo) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0879xo) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((C0879xo) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                return ((C0879xo) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 11:
                return ((C0879xo) mo6u((nn1) obj2, (t07) obj)).mo7w(dc9Var);
            case 12:
                return ((C0879xo) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 13:
                ((C0879xo) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1.f1423i;
            case 14:
                return ((C0879xo) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 15:
                return ((C0879xo) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 16:
                return ((C0879xo) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((C0879xo) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f40674m;
        Object obj2 = this.f40681t;
        Object obj3 = this.f40680s;
        switch (b) {
            case 0:
                return new C0879xo((C0953zo) this.f40676o, (w73) this.f40677p, (Map) this.f40678q, (String) this.f40679r, (Bitmap) obj2, this.f40675n, (String) obj3, nn1Var);
            case 1:
                C0879xo c0879xo = new C0879xo(this.f40678q, this.f40679r, obj3, obj2, nn1Var, (byte) 1);
                c0879xo.f40677p = obj;
                return c0879xo;
            case 2:
                C0879xo c0879xo2 = new C0879xo((C0700su) this.f40679r, (C0552ov) obj3, (ff1) obj2, nn1Var);
                c0879xo2.f40678q = obj;
                return c0879xo2;
            case 3:
                return new C0879xo((String) obj3, (lx5) this.f40677p, (e42) this.f40678q, (ce4) obj2, nn1Var);
            case 4:
                C0879xo c0879xo3 = new C0879xo((List) obj3, (List) obj2, nn1Var);
                c0879xo3.f40679r = obj;
                return c0879xo3;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0879xo(this.f40676o, this.f40677p, this.f40678q, this.f40679r, obj3, obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0879xo c0879xo4 = new C0879xo(this.f40678q, this.f40679r, obj3, obj2, nn1Var, (byte) 6);
                c0879xo4.f40677p = obj;
                return c0879xo4;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0879xo((ArrayList) this.f40678q, (v11) obj3, (ck7) obj2, nn1Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0879xo(this.f40676o, this.f40677p, this.f40678q, this.f40679r, obj3, obj2, nn1Var, (byte) 8);
            case 9:
                return new C0879xo((String) this.f40679r, (an4) this.f40676o, (r78) this.f40677p, (ef5) this.f40678q, (ef5) obj3, (ef5) obj2, nn1Var);
            case 10:
                C0879xo c0879xo5 = new C0879xo(this.f40677p, this.f40678q, this.f40679r, obj3, obj2, nn1Var, (byte) 10);
                c0879xo5.f40676o = obj;
                return c0879xo5;
            case 11:
                C0879xo c0879xo6 = new C0879xo(this.f40677p, this.f40678q, this.f40679r, obj3, obj2, nn1Var, (byte) 11);
                c0879xo6.f40676o = obj;
                return c0879xo6;
            case 12:
                return new C0879xo(this.f40676o, this.f40677p, this.f40678q, this.f40679r, obj3, obj2, nn1Var, (byte) 12);
            case 13:
                return new C0879xo(this.f40676o, this.f40677p, this.f40678q, this.f40679r, obj3, obj2, nn1Var, (byte) 13);
            case 14:
                return new C0879xo(this.f40678q, this.f40679r, obj3, obj2, nn1Var, (byte) 14);
            case 15:
                C0879xo c0879xo7 = new C0879xo((a29) this.f40677p, (String) this.f40679r, (String) obj3, (String) this.f40678q, (String) obj2, nn1Var);
                c0879xo7.f40676o = obj;
                return c0879xo7;
            case 16:
                return new C0879xo(this.f40677p, this.f40678q, this.f40679r, obj3, obj2, nn1Var, (byte) 16);
            default:
                return new C0879xo(this.f40678q, this.f40679r, obj3, obj2, nn1Var, (byte) 17);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:279:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:282:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:284:0x070d  */
    /* JADX WARN: Code duplicated, block: B:285:0x070f  */
    /* JADX WARN: Code duplicated, block: B:321:0x087c  */
    /* JADX WARN: Code duplicated, block: B:340:0x08c4  */
    /* JADX WARN: Type inference failed for: r1v17, types: [b44, zo1] */
    /* JADX WARN: Type inference failed for: r2v9, types: [b44, boolean] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [cp1, nn1, qo1] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:278:0x06f3 -> B:280:0x06f7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0879xo.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0879xo(C0700su c0700su, C0552ov c0552ov, ff1 ff1Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f40674m = (byte) 2;
        this.f40679r = c0700su;
        this.f40680s = c0552ov;
        this.f40681t = ff1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0879xo(a29 a29Var, String str, String str2, String str3, String str4, nn1 nn1Var) {
        super(2, nn1Var);
        this.f40674m = (byte) 15;
        this.f40677p = a29Var;
        this.f40679r = str;
        this.f40680s = str2;
        this.f40678q = str3;
        this.f40681t = str4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0879xo(Object obj, Object obj2, Object obj3, Object obj4, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f40674m = b;
        this.f40678q = obj;
        this.f40679r = obj2;
        this.f40680s = obj3;
        this.f40681t = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0879xo(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f40674m = b;
        this.f40677p = obj;
        this.f40678q = obj2;
        this.f40679r = obj3;
        this.f40680s = obj4;
        this.f40681t = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0879xo(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f40674m = b;
        this.f40676o = obj;
        this.f40677p = obj2;
        this.f40678q = obj3;
        this.f40679r = obj4;
        this.f40680s = obj5;
        this.f40681t = obj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0879xo(String str, an4 an4Var, r78 r78Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f40674m = (byte) 9;
        this.f40679r = str;
        this.f40676o = an4Var;
        this.f40677p = r78Var;
        this.f40678q = ef5Var;
        this.f40680s = ef5Var2;
        this.f40681t = ef5Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0879xo(String str, lx5 lx5Var, e42 e42Var, ce4 ce4Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f40674m = (byte) 3;
        this.f40680s = str;
        this.f40677p = lx5Var;
        this.f40678q = e42Var;
        this.f40681t = ce4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0879xo(ArrayList arrayList, v11 v11Var, ck7 ck7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f40674m = (byte) 7;
        this.f40678q = arrayList;
        this.f40680s = v11Var;
        this.f40681t = ck7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0879xo(List list, List list2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f40674m = (byte) 4;
        this.f40680s = list;
        this.f40681t = list2;
    }
}
