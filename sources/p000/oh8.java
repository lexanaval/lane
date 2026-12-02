package p000;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oh8 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f25398m;

    /* JADX INFO: renamed from: n */
    public boolean f25399n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f25400o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f25401p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oh8(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f25398m = b;
        this.f25400o = obj;
        this.f25401p = obj2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f25398m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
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
        }
        return ((oh8) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f25398m;
        Object obj = this.f25401p;
        Object obj2 = this.f25400o;
        switch (b) {
            case 0:
                return new oh8((wo6) obj2, (eb2) obj, nn1Var, (byte) 0);
            case 1:
                return new oh8((xh8) obj2, (ih8) obj, nn1Var, (byte) 1);
            case 2:
                return new oh8((zz1) obj2, (po7) obj, nn1Var, (byte) 2);
            case 3:
                return new oh8((c39) obj2, (pd4) obj, nn1Var, (byte) 3);
            case 4:
                return new oh8((c39) obj2, (x29) obj, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new oh8((r39) obj2, (j39) obj, nn1Var, (byte) 5);
            default:
                return new oh8((ig9) obj2, (String) obj, nn1Var, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0186 A[Catch: all -> 0x0190, TRY_LEAVE, TryCatch #0 {all -> 0x0190, blocks: (B:71:0x0179, B:73:0x0181, B:76:0x0186), top: B:135:0x0179 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x018e A[LOOP:4: B:75:0x0184->B:78:0x018e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x019d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        int i;
        Object obj2;
        int i2;
        Object next;
        String string;
        Object nq7Var;
        byte b = this.f25398m;
        Object obj3 = this.f25401p;
        Object obj4 = this.f25400o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f25399n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                wo6 wo6Var = (wo6) obj4;
                jk4 jk4Var = ((eb2) obj3).f7411a;
                String str = jk4Var.f16351a;
                if (str == null) {
                    str = "";
                }
                String str2 = jk4Var.f16358h;
                this.f25399n = true;
                Object objM11665w = wo6Var.m11665w(str, str2, this);
                return objM11665w == ap1Var ? ap1Var : objM11665w;
            case 1:
                boolean z2 = this.f25399n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                b18 b18Var = ((xh8) obj4).f40321d;
                Long lM5105a = ((ih8) obj3).m5105a();
                this.f25399n = true;
                Object objMo5o = b18Var.mo5o(lM5105a, this);
                return objMo5o == ap1Var ? ap1Var : objMo5o;
            case 2:
                boolean z3 = this.f25399n;
                if (!z3) {
                    yy4.m12769w(obj);
                    po7 po7Var = (po7) obj3;
                    String str3 = po7Var.f27603b;
                    long j = po7Var.f27604c;
                    long j2 = po7Var.f27605d;
                    this.f25399n = true;
                    ((zz1) obj4).getClass();
                    InputStream inputStreamM13177a = zz1.m13177a(str3);
                    int i3 = (int) j2;
                    byte[] bArr = new byte[i3];
                    long j3 = 0;
                    while (j3 < j) {
                        try {
                            long jSkip = inputStreamM13177a.skip(j - j3);
                            if (jSkip != 0) {
                                j3 += jSkip;
                            } else {
                                i = 0;
                                while (i < i3) {
                                    i2 = inputStreamM13177a.read(bArr, i, i3 - i);
                                    if (i2 > 0) {
                                        i += i2;
                                    } else {
                                        inputStreamM13177a.close();
                                        if (bArr != ap1Var) {
                                            return ap1Var;
                                        }
                                        obj2 = bArr;
                                    }
                                }
                                inputStreamM13177a.close();
                                if (bArr != ap1Var) {
                                    return ap1Var;
                                }
                                obj2 = bArr;
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                b04.m775m(inputStreamM13177a, th);
                                throw th2;
                            }
                        }
                    }
                    i = 0;
                    while (i < i3) {
                        i2 = inputStreamM13177a.read(bArr, i, i3 - i);
                        if (i2 > 0) {
                            i += i2;
                        } else {
                            inputStreamM13177a.close();
                            if (bArr != ap1Var) {
                                return ap1Var;
                            }
                            obj2 = bArr;
                        }
                    }
                    inputStreamM13177a.close();
                    if (bArr != ap1Var) {
                        return ap1Var;
                    }
                    obj2 = bArr;
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    obj2 = obj;
                }
                List listM7664z0 = nl8.m7664z0(ul8.m10751O((byte[]) obj2), new char[]{'|'});
                String str4 = (String) xb1.m12058i0(listM7664z0);
                String str5 = (String) xb1.m12067r0(listM7664z0);
                if (!z14.m12812k(str4, "plurals")) {
                    if (!z14.m12812k(str4, "string-array")) {
                        xk7 xk7Var = gl8.f11456a;
                        return new zk8(ul8.m10751O(cv0.m2151a(cv0.f5129e, str5, 0, 6)));
                    }
                    xk7 xk7Var2 = gl8.f11456a;
                    List listM7628A0 = nl8.m7628A0(str5, new String[]{","});
                    ArrayList arrayList = new ArrayList(yb1.m12566V(listM7628A0, 10));
                    Iterator it = listM7628A0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(ul8.m10751O(cv0.m2151a(cv0.f5129e, (String) it.next(), 0, 6)));
                    }
                    return new xk8(arrayList);
                }
                xk7 xk7Var3 = gl8.f11456a;
                List<String> listM7628A1 = nl8.m7628A0(str5, new String[]{","});
                int iM9521t = s05.m9521t(yb1.m12566V(listM7628A1, 10));
                if (iM9521t < 16) {
                    iM9521t = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t);
                for (String str6 : listM7628A1) {
                    String strM7634G0 = nl8.m7634G0(str6, ':');
                    String strM7632E0 = nl8.m7632E0(str6, ':');
                    qs6.f29291i.getClass();
                    Iterator it2 = qs6.f29299q.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                        }
                        next = it2.next();
                        break;
                    } while (!ul8.m10755S(((qs6) next).name(), strM7634G0, true));
                    qs6 qs6Var = (qs6) next;
                    qs6Var.getClass();
                    linkedHashMap.put(qs6Var, ul8.m10751O(cv0.m2151a(cv0.f5129e, strM7632E0, 0, 6)));
                }
                return new yk8(linkedHashMap);
            case 3:
                boolean z4 = this.f25399n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                t29 t29Var = ((c39) obj4).f3650b;
                String str7 = ((pd4) obj3).f27138a;
                this.f25399n = true;
                a29 a29Var = (a29) t29Var;
                Object objM839a = !b29.f1992a.m12222d(str7) ? b29.m839a() : a29Var.m78d(new j27(a29Var, str7, (nn1) null, (byte) 19), new C0006a5(2, null, (byte) 28), this);
                return objM839a == ap1Var ? ap1Var : objM839a;
            case 4:
                boolean z5 = this.f25399n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                t29 t29Var2 = ((c39) obj4).f3650b;
                x29 x29Var = (x29) obj3;
                String str8 = x29Var.f39647a;
                yd1 yd1Var = x29Var.f39648b;
                String str9 = x29Var.f39649c;
                this.f25399n = true;
                a29 a29Var2 = (a29) t29Var2;
                if (b29.f1992a.m12222d(str8)) {
                    if (str9 == null || (string = nl8.m7639L0(str9).toString()) == null || string.length() <= 0) {
                        string = null;
                    }
                    if (string == null || string.length() <= 1000) {
                        qo1 qo1Var = this.f27540j;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        t19 t19VarM77c = a29Var2.m77c();
                        nq7Var = t19VarM77c == null ? new nq7(sk5.f32500i) : a29Var2.m80f(t19VarM77c, new rh6(a29Var2, str8, c54.m1591g(e44.f7100d.m2763c(gn7.Companion.serializer(), new gn7(yd1Var, string))), null, (byte) 12), new C0006a5(2, null, (byte) 29), this);
                    } else {
                        nq7Var = b29.m839a();
                    }
                } else {
                    nq7Var = b29.m839a();
                }
                Object obj5 = nq7Var;
                return obj5 == ap1Var ? ap1Var : obj5;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.f25399n;
                if (!z6) {
                    yy4.m12769w(obj);
                    u84 u84Var = ((r39) obj4).f29932j;
                    ArrayList arrayListM7308p = mr9.m7308p((j39) obj3);
                    this.f25399n = true;
                    if (u84Var.mo5o(arrayListM7308p, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z6) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return new pq7(dc9.f5870a);
            default:
                boolean z7 = this.f25399n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = ((ig9) obj4).f14551a;
                z39 z39Var = new z39(zl5.m13004D((String) obj3));
                this.f25399n = true;
                Object objM10477P0 = tx9Var.m10477P0(z39Var, "false", this);
                return objM10477P0 == ap1Var ? ap1Var : objM10477P0;
        }
    }
}
