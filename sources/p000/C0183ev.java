package p000;

import android.content.Context;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: ev */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0183ev extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f8426m;

    /* JADX INFO: renamed from: n */
    public boolean f8427n;

    /* JADX INFO: renamed from: o */
    public Object f8428o;

    /* JADX INFO: renamed from: p */
    public Object f8429p;

    /* JADX INFO: renamed from: q */
    public Object f8430q;

    /* JADX INFO: renamed from: r */
    public Object f8431r;

    /* JADX INFO: renamed from: s */
    public Object f8432s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f8433t;

    /* JADX INFO: renamed from: u */
    public /* synthetic */ Object f8434u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0183ev(to2 to2Var, br3 br3Var, Object obj, yu5 yu5Var, hf3 hf3Var, x85 x85Var, if7 if7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f8426m = (byte) 3;
        this.f8428o = to2Var;
        this.f8429p = br3Var;
        this.f8434u = obj;
        this.f8430q = yu5Var;
        this.f8431r = hf3Var;
        this.f8432s = x85Var;
        this.f8433t = if7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f8426m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
        }
        return ((C0183ev) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f8426m;
        Object obj2 = this.f8433t;
        switch (b) {
            case 0:
                C0183ev c0183ev = new C0183ev((C0552ov) this.f8431r, (C0811vu) obj2, nn1Var);
                c0183ev.f8434u = obj;
                return c0183ev;
            case 1:
                return new C0183ev((dj2) this.f8429p, (t07) this.f8430q, (j07) this.f8431r, (ef5) this.f8432s, (ef5) obj2, (ef5) this.f8434u, nn1Var, (byte) 1);
            case 2:
                return new C0183ev((to2) this.f8428o, (ck7) this.f8429p, (ck7) this.f8430q, (br3) this.f8431r, this.f8434u, (ck7) this.f8432s, (hf3) obj2, nn1Var);
            case 3:
                return new C0183ev((to2) this.f8428o, (br3) this.f8429p, this.f8434u, (yu5) this.f8430q, (hf3) this.f8431r, (x85) this.f8432s, (if7) obj2, nn1Var);
            case 4:
                return new C0183ev((du2) this.f8432s, (w73) obj2, (String) this.f8434u, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0183ev c0183ev2 = new C0183ev((gz4) this.f8428o, (se7) this.f8429p, (se7) this.f8430q, (t07) this.f8431r, (ep3) this.f8432s, (String) obj2, nn1Var);
                c0183ev2.f8434u = obj;
                return c0183ev2;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0183ev((String) this.f8429p, (e42) this.f8430q, (ce4) this.f8431r, (m83) this.f8432s, (ef5) obj2, (ef5) this.f8434u, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0183ev((ms6) this.f8428o, (wo6) this.f8429p, (l86) this.f8430q, (ef5) this.f8431r, (ef5) this.f8432s, (ef5) obj2, (ef5) this.f8434u, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0183ev((qn4) this.f8428o, (zz6) this.f8429p, (ef5) this.f8430q, (ef5) this.f8431r, (ef5) this.f8432s, (ef5) obj2, (ef5) this.f8434u, nn1Var, (byte) 8);
            case 9:
                return new C0183ev((ch0) this.f8430q, (e42) this.f8431r, (ce4) this.f8432s, (ef5) obj2, (ef5) this.f8434u, nn1Var);
            case 10:
                return new C0183ev((t07) this.f8428o, (ig9) this.f8429p, (id4) this.f8430q, (ef5) this.f8431r, (ef5) this.f8432s, (ef5) obj2, (ef5) this.f8434u, nn1Var, (byte) 10);
            case 11:
                return new C0183ev((oo7) this.f8432s, (mo7) obj2, (String) this.f8434u, nn1Var, (byte) 11);
            default:
                return new C0183ev((q69) this.f8432s, (n69) obj2, (ff1) this.f8434u, nn1Var, (byte) 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:236:0x0556  */
    /* JADX WARN: Code duplicated, block: B:247:0x058c  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        C0552ov c0552ov;
        xf5 xf5Var;
        zo1 zo1Var;
        C0811vu c0811vu;
        gi2 gi2Var;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Object objM10349c;
        boolean z;
        jf7 jf7VarM3495c;
        du2 du2Var;
        xf5 xf5Var2;
        w73 w73Var;
        String str;
        String str2;
        lx5 lx5Var;
        Object objM346o;
        String str3;
        lx5 lx5Var2;
        ef5 ef5Var;
        ef5 ef5Var2;
        Object objM346o2;
        oo7 oo7Var;
        xf5 xf5Var3;
        mo7 mo7Var;
        String str4;
        q69 q69Var;
        xf5 xf5Var4;
        n69 n69Var;
        ff1 ff1Var;
        boolean z2 = false;
        bc1 bc1Var = null;
        switch (this.f8426m) {
            case 0:
                zo1 zo1Var2 = (zo1) this.f8434u;
                ap1 ap1Var = ap1.f1423i;
                boolean z3 = this.f8427n;
                if (!z3) {
                    yy4.m12769w(obj);
                    C0552ov c0552ov2 = (C0552ov) this.f8431r;
                    xf5 xf5Var5 = c0552ov2.f26315m;
                    C0811vu c0811vu2 = (C0811vu) this.f8433t;
                    this.f8434u = null;
                    this.f8428o = zo1Var2;
                    this.f8429p = xf5Var5;
                    this.f8430q = c0552ov2;
                    this.f8432s = c0811vu2;
                    this.f8427n = true;
                    if (xf5Var5.mo11012f(this) == ap1Var) {
                        return ap1Var;
                    }
                    c0552ov = c0552ov2;
                    xf5Var = xf5Var5;
                    zo1Var = zo1Var2;
                    c0811vu = c0811vu2;
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c0811vu = (C0811vu) this.f8432s;
                    c0552ov = (C0552ov) this.f8430q;
                    xf5Var = (xf5) this.f8429p;
                    zo1Var = (zo1) this.f8428o;
                    yy4.m12769w(obj);
                }
                try {
                    C0811vu c0811vu3 = c0552ov.f26325w;
                    mg8 mg8Var = c0552ov.f26317o;
                    if (c0811vu3 == c0811vu && ((mo2) mg8Var.getValue()).f22543a == c0811vu.f37569a && !z14.m12812k(((mo2) mg8Var.getValue()).f22544b, Boolean.FALSE)) {
                        c0811vu.f37572d = zo1Var;
                        Iterator it = xb1.m12040T0(c0811vu.f37570b).iterator();
                        while (it.hasNext()) {
                            e65.m2776G(zo1Var, null, null, new C0922yu(c0552ov, (C0663ru) it.next(), c0811vu, null), 3);
                        }
                    }
                    return dc9.f5870a;
                } finally {
                    xf5Var.mo11013g(null);
                }
            case 1:
                ef5 ef5Var3 = (ef5) this.f8434u;
                dc9 dc9Var = dc9.f5870a;
                t07 t07Var = (t07) this.f8430q;
                dj2 dj2Var = (dj2) this.f8429p;
                ap1 ap1Var2 = ap1.f1423i;
                boolean z4 = this.f8427n;
                if (!z4) {
                    yy4.m12769w(obj);
                    if (((Boolean) dj2Var.f6240b.mo37c(t07Var)).booleanValue()) {
                        gi2 gi2Var2 = new gi2(dj2Var, (wh2) dj2Var.f6239a.mo240b(), t07Var, (j07) this.f8431r);
                        try {
                            iw1 iw1VarM9492G = s05.m9492G(new zq0((ef5) this.f8432s, (byte) 15));
                            w60 w60Var = new w60(gi2Var2, (ef5) this.f8433t, (nn1) null);
                            this.f8428o = gi2Var2;
                            this.f8427n = true;
                            if (jo7.m5810q(iw1VarM9492G, w60Var, this) == ap1Var2) {
                                return ap1Var2;
                            }
                            gi2Var = gi2Var2;
                            zBooleanValue2 = ((Boolean) ((w73) ef5Var3.getValue()).mo240b()).booleanValue();
                            if (!gi2Var.f11148l) {
                                gi2Var.f11148l = true;
                                wh2 wh2Var = gi2Var.f11138b;
                                if (zBooleanValue2) {
                                    z2 = true;
                                }
                                ((ai2) wh2Var).m310b(z2);
                            }
                        } catch (Throwable th) {
                            th = th;
                            gi2Var = gi2Var2;
                            zBooleanValue = ((Boolean) ((w73) ef5Var3.getValue()).mo240b()).booleanValue();
                            if (!gi2Var.f11148l) {
                                gi2Var.f11148l = true;
                                wh2 wh2Var2 = gi2Var.f11138b;
                                if (zBooleanValue) {
                                    z2 = true;
                                }
                                ((ai2) wh2Var2).m310b(z2);
                            }
                            throw th;
                        }
                    }
                } else {
                    if (!z4) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gi2Var = (gi2) this.f8428o;
                    try {
                        yy4.m12769w(obj);
                        zBooleanValue2 = ((Boolean) ((w73) ef5Var3.getValue()).mo240b()).booleanValue();
                        if (!gi2Var.f11148l) {
                            gi2Var.f11148l = true;
                            wh2 wh2Var3 = gi2Var.f11138b;
                            if (zBooleanValue2 && ((Boolean) gi2Var.f11137a.f6240b.mo37c(gi2Var.f11139c)).booleanValue()) {
                                z2 = true;
                            }
                            ((ai2) wh2Var3).m310b(z2);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        zBooleanValue = ((Boolean) ((w73) ef5Var3.getValue()).mo240b()).booleanValue();
                        if (!gi2Var.f11148l) {
                            gi2Var.f11148l = true;
                            wh2 wh2Var4 = gi2Var.f11138b;
                            if (zBooleanValue && ((Boolean) gi2Var.f11137a.f6240b.mo37c(gi2Var.f11139c)).booleanValue()) {
                                z2 = true;
                            }
                            ((ai2) wh2Var4).m310b(z2);
                        }
                        throw th;
                    }
                }
                return dc9Var;
            case 2:
                ap1 ap1Var3 = ap1.f1423i;
                boolean z5 = this.f8427n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                to2 to2Var = (to2) this.f8428o;
                cf8 cf8Var = (cf8) ((ck7) this.f8429p).f4584i;
                ug1 ug1Var = (ug1) ((ck7) this.f8430q).f4584i;
                br3 br3Var = (br3) this.f8431r;
                Object obj2 = this.f8434u;
                yu5 yu5Var = (yu5) ((ck7) this.f8432s).f4584i;
                hf3 hf3Var = (hf3) this.f8433t;
                this.f8427n = true;
                Object objM10348b = to2Var.m10348b(cf8Var, ug1Var, br3Var, obj2, yu5Var, hf3Var, this);
                return objM10348b == ap1Var3 ? ap1Var3 : objM10348b;
            case 3:
                Object wn8Var = ap1.f1423i;
                boolean z6 = this.f8427n;
                if (!z6) {
                    yy4.m12769w(obj);
                    to2 to2Var2 = (to2) this.f8428o;
                    br3 br3Var2 = (br3) this.f8429p;
                    Object obj3 = this.f8434u;
                    yu5 yu5Var2 = (yu5) this.f8430q;
                    hf3 hf3Var2 = (hf3) this.f8431r;
                    this.f8427n = true;
                    objM10349c = to2Var2.m10349c(br3Var2, obj3, yu5Var2, hf3Var2, this);
                    if (objM10349c != wn8Var) {
                    }
                    return wn8Var;
                }
                if (!z6) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                objM10349c = obj;
                oo2 oo2Var = (oo2) objM10349c;
                C0917yp c0917yp = ((to2) this.f8428o).f34438b;
                synchronized (c0917yp) {
                    ff7 ff7Var = (ff7) ((WeakReference) c0917yp.f42171b).get();
                    if (ff7Var == null) {
                        c0917yp.m12701h();
                    } else if (((Context) c0917yp.f42174e) == null) {
                        Context context = ff7Var.f9312a.f6057a;
                        c0917yp.f42174e = context;
                        context.registerComponentCallbacks((ComponentCallbacks2C0654rl) c0917yp.f42173d);
                    }
                }
                jl9 jl9Var = ((to2) this.f8428o).f34440d;
                x85 x85Var = (x85) this.f8432s;
                br3 br3Var3 = (br3) this.f8429p;
                if (x85Var == null || !br3Var3.f3167k.f38105j || !oo2Var.f25987a.mo3995c() || (jf7VarM3495c = ((ff7) jl9Var.f16407j).m3495c()) == null) {
                    z = false;
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("coil#is_sampled", Boolean.valueOf(oo2Var.f25988b));
                    String str5 = oo2Var.f25990d;
                    if (str5 != null) {
                        linkedHashMap.put("coil#disk_cache_key", str5);
                    }
                    oq3 oq3Var = oo2Var.f25987a;
                    Map mapM3807Q = fy5.m3807Q(linkedHashMap);
                    synchronized (jf7VarM3495c.f16166c) {
                        long jMo3997e = oq3Var.mo3997e();
                        if (jMo3997e < 0) {
                            throw new IllegalStateException(("Image size must be non-negative: " + jMo3997e).toString());
                        }
                        jf7VarM3495c.f16164a.m4718d(x85Var, oq3Var, mapM3807Q, jMo3997e);
                    }
                    z = true;
                }
                oq3 oq3Var2 = oo2Var.f25987a;
                br3 br3Var4 = (br3) this.f8429p;
                cv1 cv1Var = oo2Var.f25989c;
                x85 x85Var2 = z ? (x85) this.f8432s : null;
                String str6 = oo2Var.f25990d;
                boolean z7 = oo2Var.f25988b;
                if7 if7Var = (if7) this.f8433t;
                wn8Var = new wn8(oq3Var2, br3Var4, cv1Var, x85Var2, str6, z7, if7Var != null && if7Var.f14495a);
                return wn8Var;
            case 4:
                Object objValueOf = ap1.f1423i;
                boolean z8 = this.f8427n;
                try {
                    if (!z8) {
                        yy4.m12769w(obj);
                        du2Var = (du2) this.f8432s;
                        xf5Var2 = du2Var.f6698d;
                        w73Var = (w73) this.f8433t;
                        String str7 = (String) this.f8434u;
                        this.f8429p = xf5Var2;
                        this.f8428o = w73Var;
                        this.f8430q = du2Var;
                        this.f8431r = str7;
                        this.f8427n = true;
                        if (xf5Var2.mo11012f(this) != objValueOf) {
                            str = str7;
                        }
                        return objValueOf;
                    }
                    if (!z8) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = (String) this.f8431r;
                    du2Var = (du2) this.f8430q;
                    w73Var = (w73) this.f8428o;
                    xf5Var2 = (xf5) this.f8429p;
                    yy4.m12769w(obj);
                    qo1 qo1Var = this.f27540j;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (((Boolean) w73Var.mo240b()).booleanValue()) {
                        try {
                            hz5 hz5Var = du2Var.f6696b;
                            o64 o64Var = du2Var.f6695a;
                            hz5 hz5VarM4804e = hz5Var.m4804e(du2.m2527b(str));
                            o64Var.mo3980p(hz5VarM4804e, false);
                            b04.m782t(qo1Var);
                            if (((Boolean) w73Var.mo240b()).booleanValue()) {
                                boolean zM6397u = o64Var.m6397u(hz5VarM4804e);
                                b04.m782t(qo1Var);
                                if (!zM6397u && ((Boolean) w73Var.mo240b()).booleanValue()) {
                                    z2 = true;
                                }
                            }
                        } catch (IOException unused) {
                        }
                    }
                    objValueOf = Boolean.valueOf(z2);
                    return objValueOf;
                } finally {
                    xf5Var2.mo11013g(null);
                }
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                zo1 zo1Var3 = (zo1) this.f8434u;
                ap1 ap1Var4 = ap1.f1423i;
                boolean z9 = this.f8427n;
                if (!z9) {
                    yy4.m12769w(obj);
                    e65.m2776G(zo1Var3, null, cp1.f4897l, new C0280hh((se7) this.f8429p, (se7) this.f8430q, (t07) this.f8431r, (ep3) this.f8432s, (String) this.f8433t, (nn1) null, (byte) 13), 1);
                    gz4 gz4Var = (gz4) this.f8428o;
                    this.f8434u = null;
                    this.f8427n = true;
                    if (gz4Var.mo37c(this) == ap1Var4) {
                        return ap1Var4;
                    }
                } else {
                    if (!z9) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ef5 ef5Var4 = (ef5) this.f8433t;
                dc9 dc9Var2 = dc9.f5870a;
                ap1 ap1Var5 = ap1.f1423i;
                boolean z10 = this.f8427n;
                try {
                    if (!z10) {
                        yy4.m12769w(obj);
                        if (!((Boolean) ef5Var4.getValue()).booleanValue() && (str2 = (String) this.f8429p) != null && (lx5Var = (lx5) ((ef5) this.f8434u).getValue()) != null) {
                            try {
                                e42 e42Var = (e42) this.f8430q;
                                ce4 ce4Var = (ce4) this.f8431r;
                                this.f8428o = str2;
                                this.f8427n = true;
                                objM346o = AbstractC0021ak.m346o(AbstractC0021ak.m325C(lx5Var, e42Var, ce4Var, 48), this);
                                if (objM346o == ap1Var5) {
                                    return ap1Var5;
                                }
                            } catch (Exception unused2) {
                                str3 = str2;
                                str2 = str3;
                            }
                        }
                        return dc9Var2;
                    }
                    if (!z10) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str3 = (String) this.f8428o;
                    try {
                        yy4.m12769w(obj);
                        str2 = str3;
                        objM346o = obj;
                    } catch (Exception unused3) {
                        str2 = str3;
                    }
                    bc1Var = (bc1) objM346o;
                    ef5Var4.setValue(Boolean.TRUE);
                    ((m83) this.f8432s).mo5o(str2, bc1Var);
                    return dc9Var2;
                } catch (CancellationException e) {
                    throw e;
                }
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ap1 ap1Var6 = ap1.f1423i;
                boolean z11 = this.f8427n;
                if (!z11) {
                    yy4.m12769w(obj);
                    ms6 ms6Var = (ms6) this.f8428o;
                    v71 v71Var = ms6Var.f22717j;
                    ig3 ig3Var = new ig3(ms6Var, (wo6) this.f8429p, (l86) this.f8430q, (ef5) this.f8431r, (ef5) this.f8432s, (ef5) this.f8433t, (ef5) this.f8434u, (byte) 1);
                    this.f8427n = true;
                    if (v71Var.mo418a(ig3Var, this) == ap1Var6) {
                        return ap1Var6;
                    }
                } else {
                    if (!z11) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ap1 ap1Var7 = ap1.f1423i;
                boolean z12 = this.f8427n;
                if (!z12) {
                    yy4.m12769w(obj);
                    qn4 qn4Var = (qn4) this.f8428o;
                    en4 en4Var = en4.f8027m;
                    C0879xo c0879xo = new C0879xo((zz6) this.f8429p, (ef5) this.f8430q, (ef5) this.f8431r, (ef5) this.f8432s, (ef5) this.f8433t, (ef5) this.f8434u, (nn1) null, (byte) 13);
                    this.f8427n = true;
                    if (jt4.m5870r(qn4Var, en4Var, c0879xo, this) == ap1Var7) {
                        return ap1Var7;
                    }
                } else {
                    if (!z12) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
            case 9:
                dc9 dc9Var3 = dc9.f5870a;
                ap1 ap1Var8 = ap1.f1423i;
                boolean z13 = this.f8427n;
                try {
                    if (!z13) {
                        yy4.m12769w(obj);
                        if (((ch0) this.f8430q).f4273a == eh0.f7670k && (lx5Var2 = (lx5) ((ef5) this.f8433t).getValue()) != null) {
                            ef5Var = (ef5) this.f8434u;
                            try {
                                e42 e42Var2 = (e42) this.f8431r;
                                ce4 ce4Var2 = (ce4) this.f8432s;
                                this.f8428o = ef5Var;
                                this.f8429p = ef5Var;
                                this.f8427n = true;
                                objM346o2 = AbstractC0021ak.m346o(AbstractC0021ak.m325C(lx5Var2, e42Var2, ce4Var2, 48), this);
                                if (objM346o2 == ap1Var8) {
                                    return ap1Var8;
                                }
                                ef5Var2 = ef5Var;
                            } catch (Exception unused4) {
                                ef5Var2 = ef5Var;
                                ef5Var = ef5Var2;
                            }
                        }
                        return dc9Var3;
                    }
                    if (!z13) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ef5 ef5Var5 = (ef5) this.f8429p;
                    ef5Var2 = (ef5) this.f8428o;
                    try {
                        yy4.m12769w(obj);
                        ef5Var = ef5Var5;
                        objM346o2 = obj;
                    } catch (Exception unused5) {
                        ef5Var = ef5Var2;
                    }
                    bc1Var = (bc1) objM346o2;
                    ef5Var.setValue(bc1Var);
                    return dc9Var3;
                } catch (CancellationException e2) {
                    throw e2;
                }
            case 10:
                ap1 ap1Var9 = ap1.f1423i;
                boolean z14 = this.f8427n;
                if (z14) {
                    if (z14) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                t07 t07Var2 = (t07) this.f8428o;
                if (t07Var2 == null) {
                    return dc9.f5870a;
                }
                ig9 ig9Var = (ig9) this.f8429p;
                qe7 qe7Var = ig9Var.f14557g;
                ig3 ig3Var2 = new ig3(t07Var2, (id4) this.f8430q, (ef5) this.f8431r, (ef5) this.f8432s, (ef5) this.f8433t, ig9Var, (ef5) this.f8434u, (byte) 2);
                this.f8427n = true;
                qe7Var.f28695i.mo418a(ig3Var2, this);
                return ap1Var9;
            case 11:
                ap1 ap1Var10 = ap1.f1423i;
                boolean z15 = this.f8427n;
                if (!z15) {
                    yy4.m12769w(obj);
                    oo7Var = (oo7) this.f8432s;
                    xf5Var3 = oo7Var.f26016b;
                    mo7Var = (mo7) this.f8433t;
                    String str8 = (String) this.f8434u;
                    this.f8429p = xf5Var3;
                    this.f8428o = mo7Var;
                    this.f8430q = oo7Var;
                    this.f8431r = str8;
                    this.f8427n = true;
                    if (xf5Var3.mo11012f(this) == ap1Var10) {
                        return ap1Var10;
                    }
                    str4 = str8;
                } else {
                    if (!z15) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str4 = (String) this.f8431r;
                    oo7Var = (oo7) this.f8430q;
                    mo7Var = (mo7) this.f8428o;
                    xf5Var3 = (xf5) this.f8429p;
                    yy4.m12769w(obj);
                }
                try {
                    int i = mo7Var.f22572b - 1;
                    mo7Var.f22572b = i;
                    if (i == 0) {
                        oo7Var.f26017c.remove(str4);
                        break;
                    }
                    return dc9.f5870a;
                } finally {
                    xf5Var3.mo11013g(null);
                }
            default:
                Object objValueOf2 = ap1.f1423i;
                boolean z16 = this.f8427n;
                try {
                    if (!z16) {
                        yy4.m12769w(obj);
                        q69Var = (q69) this.f8432s;
                        xf5Var4 = q69Var.f28442e;
                        n69Var = (n69) this.f8433t;
                        ff1 ff1Var2 = (ff1) this.f8434u;
                        this.f8429p = xf5Var4;
                        this.f8428o = q69Var;
                        this.f8430q = n69Var;
                        this.f8431r = ff1Var2;
                        this.f8427n = true;
                        if (xf5Var4.mo11012f(this) != objValueOf2) {
                            ff1Var = ff1Var2;
                        }
                        return objValueOf2;
                    }
                    if (!z16) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ff1Var = (ff1) this.f8431r;
                    n69Var = (n69) this.f8430q;
                    q69Var = (q69) this.f8428o;
                    xf5Var4 = (xf5) this.f8429p;
                    yy4.m12769w(obj);
                    q69Var.f28444g.remove(n69Var);
                    objValueOf2 = Boolean.valueOf(ff1Var.m889d0(null));
                    return objValueOf2;
                } finally {
                    xf5Var4.mo11013g(null);
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0183ev(ch0 ch0Var, e42 e42Var, ce4 ce4Var, ef5 ef5Var, ef5 ef5Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f8426m = (byte) 9;
        this.f8430q = ch0Var;
        this.f8431r = e42Var;
        this.f8432s = ce4Var;
        this.f8433t = ef5Var;
        this.f8434u = ef5Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0183ev(C0552ov c0552ov, C0811vu c0811vu, nn1 nn1Var) {
        super(2, nn1Var);
        this.f8426m = (byte) 0;
        this.f8431r = c0552ov;
        this.f8433t = c0811vu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0183ev(to2 to2Var, ck7 ck7Var, ck7 ck7Var2, br3 br3Var, Object obj, ck7 ck7Var3, hf3 hf3Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f8426m = (byte) 2;
        this.f8428o = to2Var;
        this.f8429p = ck7Var;
        this.f8430q = ck7Var2;
        this.f8431r = br3Var;
        this.f8434u = obj;
        this.f8432s = ck7Var3;
        this.f8433t = hf3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0183ev(gz4 gz4Var, se7 se7Var, se7 se7Var2, t07 t07Var, ep3 ep3Var, String str, nn1 nn1Var) {
        super(2, nn1Var);
        this.f8426m = (byte) 5;
        this.f8428o = gz4Var;
        this.f8429p = se7Var;
        this.f8430q = se7Var2;
        this.f8431r = t07Var;
        this.f8432s = ep3Var;
        this.f8433t = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0183ev(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f8426m = b;
        this.f8432s = obj;
        this.f8433t = obj2;
        this.f8434u = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0183ev(Object obj, Object obj2, Object obj3, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f8426m = b;
        this.f8428o = obj;
        this.f8429p = obj2;
        this.f8430q = obj3;
        this.f8431r = ef5Var;
        this.f8432s = ef5Var2;
        this.f8433t = ef5Var3;
        this.f8434u = ef5Var4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0183ev(Object obj, Object obj2, Object obj3, Object obj4, ef5 ef5Var, ef5 ef5Var2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f8426m = b;
        this.f8429p = obj;
        this.f8430q = obj2;
        this.f8431r = obj3;
        this.f8432s = obj4;
        this.f8433t = ef5Var;
        this.f8434u = ef5Var2;
    }
}
