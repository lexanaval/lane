package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ig9 {

    /* JADX INFO: renamed from: a */
    public final tx9 f14551a;

    /* JADX INFO: renamed from: b */
    public final id0 f14552b;

    /* JADX INFO: renamed from: c */
    public final i84 f14553c;

    /* JADX INFO: renamed from: d */
    public final mg8 f14554d;

    /* JADX INFO: renamed from: e */
    public final se7 f14555e;

    /* JADX INFO: renamed from: f */
    public final e88 f14556f;

    /* JADX INFO: renamed from: g */
    public final qe7 f14557g;

    /* JADX INFO: renamed from: h */
    public final ek3 f14558h;

    /* JADX INFO: renamed from: i */
    public final ex2 f14559i;

    /* JADX INFO: renamed from: j */
    public final nl4 f14560j;

    /* JADX INFO: renamed from: k */
    public final xg1 f14561k;

    /* JADX INFO: renamed from: l */
    public final xf5 f14562l;

    /* JADX INFO: renamed from: m */
    public final xf5 f14563m;

    /* JADX INFO: renamed from: n */
    public final LinkedHashMap f14564n;

    /* JADX INFO: renamed from: o */
    public String f14565o;

    /* JADX INFO: renamed from: p */
    public long f14566p;

    public ig9(tx9 tx9Var, id0 id0Var, aw1 aw1Var, C0249gn c0249gn, i84 i84Var, fs7 fs7Var, f84 f84Var) {
        this.f14551a = tx9Var;
        this.f14552b = id0Var;
        this.f14553c = i84Var;
        mg8 mg8VarM51e = a25.m51e(0L);
        this.f14554d = mg8VarM51e;
        this.f14555e = ni0.m7572t(mg8VarM51e);
        e88 e88VarM5364k = iz1.m5364k(16, 1, v01.f36343j);
        this.f14556f = e88VarM5364k;
        this.f14557g = new qe7(e88VarM5364k);
        ek3 ek3Var = new ek3(new gf9(this, (byte) 0), new gf9(this, (byte) 1), new q84(this, null, (byte) 3), aw1Var);
        this.f14558h = ek3Var;
        this.f14559i = iz1.m5373w(new C0203fe(id0Var.f14322p, (se7) ek3Var.f7869b, new c52(this, null, (byte) 2), (byte) 2));
        this.f14560j = new nl4(new gf9(this, (byte) 2), new gf9(this, (byte) 3), new q84(this, null, (byte) 4), fs7Var, f84Var);
        this.f14561k = new xg1(new gf9(this, (byte) 4), new C0868xd(this, null, (byte) 10), new xf9(this, null, (byte) 0), new xf9(this, null, (byte) 1), new gf9(this, (byte) 5));
        this.f14562l = new xf5();
        this.f14563m = new xf5();
        this.f14564n = new LinkedHashMap();
        this.f14566p = -1L;
    }

    /* JADX INFO: renamed from: h */
    public static Object m5070h(ig9 ig9Var, nn1 nn1Var) {
        return ig9Var.f14558h.m2967e(false, nn1Var);
    }

    /* JADX INFO: renamed from: w */
    public static Object m5071w(ig9 ig9Var, dg7 dg7Var, String str, boolean z, zo8 zo8Var) {
        return ig9Var.m5097v(dg7Var, str, z, (t07) ig9Var.f14552b.f14322p.f32186i.getValue(), zo8Var);
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m5072y(ig9 ig9Var, String str, long j) {
        return z14.m12812k(ig9Var.f14552b.m5004m(), str) && ig9Var.f14552b.m5005n() == j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: A */
    public final Object m5073A(nn1 nn1Var) {
        fg9 fg9Var;
        long jM5005n;
        String str;
        C0561p3 c0561p3;
        String str2;
        long j;
        mg8 mg8Var;
        Object value;
        if (nn1Var instanceof fg9) {
            fg9Var = (fg9) nn1Var;
            int i = fg9Var.f9409q;
            if ((i & Integer.MIN_VALUE) != 0) {
                fg9Var.f9409q = i - Integer.MIN_VALUE;
            } else {
                fg9Var = new fg9(this, nn1Var);
            }
        } else {
            fg9Var = new fg9(this, nn1Var);
        }
        Object obj = fg9Var.f9407o;
        int i2 = fg9Var.f9409q;
        ek3 ek3Var = this.f14558h;
        id0 id0Var = this.f14552b;
        sk5 sk5Var = sk5.f32500i;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            String strM5004m = id0Var.m5004m();
            if (strM5004m == null) {
                return new nq7(sk5Var);
            }
            jM5005n = id0Var.m5005n();
            fg9Var.f9404l = strM5004m;
            fg9Var.f9406n = jM5005n;
            fg9Var.f9409q = 1;
            Object objM2964b = ek3Var.m2964b(fg9Var);
            if (objM2964b != ap1Var) {
                str = strM5004m;
                obj = objM2964b;
            }
            return ap1Var;
        }
        if (i2 == 1) {
            jM5005n = fg9Var.f9406n;
            str = fg9Var.f9404l;
            yy4.m12769w(obj);
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = fg9Var.f9406n;
            c0561p3 = fg9Var.f9405m;
            str2 = fg9Var.f9404l;
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        qo1 qo1Var = fg9Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (z14.m12812k(id0Var.m5004m(), str2) || id0Var.m5005n() != j) {
            return new nq7(sk5Var);
        }
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        bu1 bu1Var = (bu1) ((pq7) qq7Var).f27693a;
        if (bu1Var.f3240b != du1.f6692j) {
            return new nq7(qk5.f28926i);
        }
        if (!z14.m12812k(c0561p3, bu1Var.f3239a)) {
            do {
                mg8Var = this.f14554d;
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, new Long(((Number) value).longValue() + 1)));
        }
        return new pq7(bu1Var.f3239a);
        C0561p3 c0561p4 = (C0561p3) obj;
        if (!z14.m12812k(id0Var.m5004m(), str) || id0Var.m5005n() != jM5005n) {
            return new nq7(sk5Var);
        }
        fg9Var.f9404l = str;
        fg9Var.f9405m = c0561p4;
        fg9Var.f9406n = jM5005n;
        fg9Var.f9409q = 2;
        Object objM2968f = ek3Var.m2968f(true, true, fg9Var);
        if (objM2968f != ap1Var) {
            String str3 = str;
            c0561p3 = c0561p4;
            obj = objM2968f;
            str2 = str3;
            j = jM5005n;
            qq7 qq7Var2 = (qq7) obj;
            qo1 qo1Var2 = fg9Var.f27540j;
            qo1Var2.getClass();
            b04.m782t(qo1Var2);
            if (z14.m12812k(id0Var.m5004m(), str2)) {
            }
            return new nq7(sk5Var);
        }
        return ap1Var;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0101  */
    /* JADX WARN: Code duplicated, block: B:54:0x0109  */
    /* JADX WARN: Code duplicated, block: B:57:0x010e  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008e, code lost:
    
        if (r10 != r7) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d0, code lost:
    
        if (r10 != r7) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e9, code lost:
    
        if (r10 == r7) goto L47;
     */
    /* JADX INFO: renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m5074B(p000.pn1 r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ig9.m5074B(pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Code duplicated, block: B:38:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc  */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00bc, please report this as an issue */
    /* JADX INFO: renamed from: C */
    public final Object m5075C(pn1 pn1Var, String str, byte[] bArr) {
        String str2;
        boolean zContains;
        String lowerCase = nl8.m7639L0(nl8.m7634G0(str, ';')).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        if (iHashCode == -1487394660) {
            if (lowerCase.equals("image/jpeg")) {
                str2 = "jpg";
                if (bArr.length > 5242880) {
                    return e72.m2823q("PHOTO_TOO_LARGE", "Image exceeds the 5 MiB limit");
                }
                if (bArr.length < 8) {
                    return e72.m2823q("INCOMPLETE_PHOTO_UPLOAD", "Incomplete image data");
                }
                if (lowerCase.equals("image/jpeg")) {
                    if (bArr[0] == -1) {
                        zContains = true;
                        if (bArr[1] == -40) {
                            zContains = false;
                        } else {
                            zContains = false;
                        }
                    } else {
                        zContains = false;
                    }
                } else if (lowerCase.equals("image/png")) {
                    zContains = Arrays.equals(Arrays.copyOf(bArr, 8), e72.f7263p);
                } else {
                    zContains = r00.m9108q0(new String[]{"GIF87a", "GIF89a"}).contains(ul8.m10751O(Arrays.copyOf(bArr, 6)));
                }
                if (!zContains) {
                    return e72.m2823q("INVALID_PHOTO_FILE", "Image data does not match its type");
                }
                ArrayList arrayList = new ArrayList();
                ze3 ze3Var = bf3.f2580a;
                cf3 cf3Var = new cf3((byte) 0);
                cf3Var.m5282S0("Content-Type", lowerCase);
                cf3Var.m5282S0("Content-Disposition", "filename=\"profile." + str2 + "\"");
                arrayList.add(new x13(bArr, cf3Var.m1697G1()));
                x13[] x13VarArr = (x13[]) arrayList.toArray(new x13[0]);
                return m5076D(new ld5(yb4.m12589s((x13[]) Arrays.copyOf(x13VarArr, x13VarArr.length))), pn1Var);
            }
            return e72.m2823q("INVALID_PHOTO_FILE", "Only JPEG, PNG and GIF images are supported");
        }
        if (iHashCode == -879267568) {
            if (lowerCase.equals("image/gif")) {
                str2 = "gif";
                if (bArr.length > 5242880) {
                    return e72.m2823q("PHOTO_TOO_LARGE", "Image exceeds the 5 MiB limit");
                }
                if (bArr.length < 8) {
                    return e72.m2823q("INCOMPLETE_PHOTO_UPLOAD", "Incomplete image data");
                }
                if (lowerCase.equals("image/jpeg")) {
                    if (bArr[0] == -1) {
                        zContains = true;
                        if (bArr[1] == -40) {
                            zContains = false;
                        } else {
                            zContains = false;
                        }
                    } else {
                        zContains = false;
                    }
                } else if (lowerCase.equals("image/png")) {
                    zContains = Arrays.equals(Arrays.copyOf(bArr, 8), e72.f7263p);
                } else {
                    zContains = r00.m9108q0(new String[]{"GIF87a", "GIF89a"}).contains(ul8.m10751O(Arrays.copyOf(bArr, 6)));
                }
                if (!zContains) {
                    return e72.m2823q("INVALID_PHOTO_FILE", "Image data does not match its type");
                }
                ArrayList arrayList2 = new ArrayList();
                ze3 ze3Var2 = bf3.f2580a;
                cf3 cf3Var2 = new cf3((byte) 0);
                cf3Var2.m5282S0("Content-Type", lowerCase);
                cf3Var2.m5282S0("Content-Disposition", "filename=\"profile." + str2 + "\"");
                arrayList2.add(new x13(bArr, cf3Var2.m1697G1()));
                x13[] x13VarArr2 = (x13[]) arrayList2.toArray(new x13[0]);
                return m5076D(new ld5(yb4.m12589s((x13[]) Arrays.copyOf(x13VarArr2, x13VarArr2.length))), pn1Var);
            }
            return e72.m2823q("INVALID_PHOTO_FILE", "Only JPEG, PNG and GIF images are supported");
        }
        if (iHashCode == -879258763 && lowerCase.equals("image/png")) {
            str2 = "png";
            if (bArr.length > 5242880) {
                return e72.m2823q("PHOTO_TOO_LARGE", "Image exceeds the 5 MiB limit");
            }
            if (bArr.length < 8) {
                return e72.m2823q("INCOMPLETE_PHOTO_UPLOAD", "Incomplete image data");
            }
            if (lowerCase.equals("image/jpeg")) {
                if (bArr[0] == -1) {
                    zContains = true;
                    if (bArr[1] == -40 || bArr[2] != -1) {
                        zContains = false;
                    }
                } else {
                    zContains = false;
                }
            } else if (lowerCase.equals("image/png")) {
                zContains = Arrays.equals(Arrays.copyOf(bArr, 8), e72.f7263p);
            } else {
                zContains = r00.m9108q0(new String[]{"GIF87a", "GIF89a"}).contains(ul8.m10751O(Arrays.copyOf(bArr, 6)));
            }
            if (!zContains) {
                return e72.m2823q("INVALID_PHOTO_FILE", "Image data does not match its type");
            }
            ArrayList arrayList3 = new ArrayList();
            ze3 ze3Var3 = bf3.f2580a;
            cf3 cf3Var3 = new cf3((byte) 0);
            cf3Var3.m5282S0("Content-Type", lowerCase);
            cf3Var3.m5282S0("Content-Disposition", "filename=\"profile." + str2 + "\"");
            arrayList3.add(new x13(bArr, cf3Var3.m1697G1()));
            x13[] x13VarArr3 = (x13[]) arrayList3.toArray(new x13[0]);
            return m5076D(new ld5(yb4.m12589s((x13[]) Arrays.copyOf(x13VarArr3, x13VarArr3.length))), pn1Var);
        }
        return e72.m2823q("INVALID_PHOTO_FILE", "Only JPEG, PNG and GIF images are supported");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: D */
    public final Object m5076D(ld5 ld5Var, nn1 nn1Var) {
        hg9 hg9Var;
        String str;
        long j;
        if (nn1Var instanceof hg9) {
            hg9Var = (hg9) nn1Var;
            int i = hg9Var.f12787p;
            if ((i & Integer.MIN_VALUE) != 0) {
                hg9Var.f12787p = i - Integer.MIN_VALUE;
            } else {
                hg9Var = new hg9(this, nn1Var);
            }
        } else {
            hg9Var = new hg9(this, nn1Var);
        }
        hg9 hg9Var2 = hg9Var;
        Object objM5079c = hg9Var2.f12785n;
        int i2 = hg9Var2.f12787p;
        sk5 sk5Var = sk5.f32500i;
        id0 id0Var = this.f14552b;
        if (i2 == 0) {
            yy4.m12769w(objM5079c);
            String strM5004m = id0Var.m5004m();
            if (strM5004m == null) {
                return new nq7(sk5Var);
            }
            long jM5005n = id0Var.m5005n();
            m83 j27Var = new j27(this, ld5Var, (nn1) null, (byte) 24);
            m83 c0768uo = new C0768uo(2, (nn1) null, (byte) 18);
            hg9Var2.f12783l = strM5004m;
            hg9Var2.f12784m = jM5005n;
            hg9Var2.f12787p = 1;
            objM5079c = m5079c(strM5004m, j27Var, null, c0768uo, hg9Var2);
            Object obj = ap1.f1423i;
            if (objM5079c == obj) {
                return obj;
            }
            str = strM5004m;
            j = jM5005n;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = hg9Var2.f12784m;
            str = hg9Var2.f12783l;
            yy4.m12769w(objM5079c);
        }
        qq7 qq7Var = (qq7) objM5079c;
        qo1 qo1Var = hg9Var2.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        return (z14.m12812k(id0Var.m5004m(), str) && id0Var.m5005n() == j) ? qq7Var : new nq7(sk5Var);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5077a() {
        id0 id0Var = this.f14552b;
        String strM5004m = id0Var.m5004m();
        long jM5005n = id0Var.m5005n();
        if (!z14.m12812k(strM5004m, this.f14565o) || jM5005n != this.f14566p) {
            this.f14564n.clear();
            this.f14565o = strM5004m;
            this.f14566p = jM5005n;
        }
        return strM5004m != null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r9 != r6) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0085, code lost:
    
        if (r9 != r6) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0098, code lost:
    
        if (r9 == r6) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009a, code lost:
    
        return r6;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m5078b(java.lang.String r8, p000.nn1 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p000.if9
            if (r0 == 0) goto L13
            r0 = r9
            if9 r0 = (p000.if9) r0
            int r1 = r0.f14506n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14506n = r1
            goto L18
        L13:
            if9 r0 = new if9
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f14504l
            int r1 = r0.f14506n
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            ap1 r6 = p000.ap1.f1423i
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L38
            if (r1 == r4) goto L34
            if (r1 != r3) goto L2e
            p000.yy4.m12769w(r9)
            goto L87
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r2
        L34:
            p000.yy4.m12769w(r9)
            goto L9b
        L38:
            p000.yy4.m12769w(r9)     // Catch: java.lang.Exception -> L54 p000.m48 -> L60 java.io.IOException -> L74 p000.m58 -> L7c p000.qa1 -> L8f p000.kd0 -> La3 java.util.concurrent.CancellationException -> Lac
            goto L49
        L3c:
            p000.yy4.m12769w(r9)
            tx9 r7 = r7.f14551a     // Catch: java.lang.Exception -> L54 p000.m48 -> L60 java.io.IOException -> L74 p000.m58 -> L7c p000.qa1 -> L8f p000.kd0 -> La3 java.util.concurrent.CancellationException -> Lac
            r0.f14506n = r5     // Catch: java.lang.Exception -> L54 p000.m48 -> L60 java.io.IOException -> L74 p000.m58 -> L7c p000.qa1 -> L8f p000.kd0 -> La3 java.util.concurrent.CancellationException -> Lac
            java.lang.Object r9 = r7.m10524h(r8, r0)     // Catch: java.lang.Exception -> L54 p000.m48 -> L60 java.io.IOException -> L74 p000.m58 -> L7c p000.qa1 -> L8f p000.kd0 -> La3 java.util.concurrent.CancellationException -> Lac
            if (r9 == r6) goto L9a
        L49:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Exception -> L54 p000.m48 -> L60 java.io.IOException -> L74 p000.m58 -> L7c p000.qa1 -> L8f p000.kd0 -> La3 java.util.concurrent.CancellationException -> Lac
            r9.getClass()     // Catch: java.lang.Exception -> L54 p000.m48 -> L60 java.io.IOException -> L74 p000.m58 -> L7c p000.qa1 -> L8f p000.kd0 -> La3 java.util.concurrent.CancellationException -> Lac
            pq7 r7 = new pq7     // Catch: java.lang.Exception -> L54 p000.m48 -> L60 java.io.IOException -> L74 p000.m58 -> L7c p000.qa1 -> L8f p000.kd0 -> La3 java.util.concurrent.CancellationException -> Lac
            r7.<init>(r9)     // Catch: java.lang.Exception -> L54 p000.m48 -> L60 java.io.IOException -> L74 p000.m58 -> L7c p000.qa1 -> L8f p000.kd0 -> La3 java.util.concurrent.CancellationException -> Lac
            return r7
        L54:
            r7 = move-exception
            nq7 r8 = new nq7
            tk5 r9 = new tk5
            r9.<init>(r7)
            r8.<init>(r9)
            goto Lab
        L60:
            r7 = move-exception
            nq7 r8 = new nq7
            rk5 r9 = new rk5
            java.lang.String r7 = r7.getMessage()
            if (r7 != 0) goto L6d
            java.lang.String r7 = "Unknown serialization error"
        L6d:
            r9.<init>(r7)
            r8.<init>(r9)
            goto Lab
        L74:
            nq7 r8 = new nq7
            qk5 r7 = p000.qk5.f28926i
            r8.<init>(r7)
            goto Lab
        L7c:
            r7 = move-exception
            r0.f14506n = r3
            v02 r7 = r7.f13224i
            java.lang.Object r9 = p000.AbstractC0405kw.m6409a(r7, r2, r0)
            if (r9 == r6) goto L9a
        L87:
            ny r9 = (p000.InterfaceC0518ny) r9
            nq7 r8 = new nq7
            r8.<init>(r9)
            goto Lab
        L8f:
            r7 = move-exception
            r0.f14506n = r4
            v02 r7 = r7.f13224i
            java.lang.Object r9 = p000.AbstractC0405kw.m6409a(r7, r2, r0)
            if (r9 != r6) goto L9b
        L9a:
            return r6
        L9b:
            ny r9 = (p000.InterfaceC0518ny) r9
            nq7 r8 = new nq7
            r8.<init>(r9)
            goto Lab
        La3:
            r7 = move-exception
            nq7 r8 = new nq7
            uk5 r7 = r7.f17620i
            r8.<init>(r7)
        Lab:
            return r8
        Lac:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ig9.m5078b(java.lang.String, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0127  */
    /* JADX WARN: Code duplicated, block: B:70:0x012b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0132  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0093, code lost:
    
        if (r14 != r8) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b1, code lost:
    
        if (r14 != r8) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f6, code lost:
    
        if (r14 != r8) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010f, code lost:
    
        if (r14 == r8) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m5079c(java.lang.String r10, p000.m83 r11, p000.C0239gd r12, p000.m83 r13, p000.nn1 r14) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ig9.m5079c(java.lang.String, m83, gd, m83, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX INFO: renamed from: d */
    public final Object m5080d(km2 km2Var, nn1 nn1Var) {
        kf9 kf9Var;
        String str;
        long j;
        qq7 qq7Var;
        String str2;
        long j2;
        qq7 qq7Var2;
        qq7 qq7Var3;
        km2 km2Var2 = km2Var;
        if (nn1Var instanceof kf9) {
            kf9Var = (kf9) nn1Var;
            int i = kf9Var.f17793r;
            if ((i & Integer.MIN_VALUE) != 0) {
                kf9Var.f17793r = i - Integer.MIN_VALUE;
            } else {
                kf9Var = new kf9(this, nn1Var);
            }
        } else {
            kf9Var = new kf9(this, nn1Var);
        }
        kf9 kf9Var2 = kf9Var;
        Object objM2782O = kf9Var2.f17791p;
        int i2 = kf9Var2.f17793r;
        sk5 sk5Var = sk5.f32500i;
        id0 id0Var = this.f14552b;
        Object obj = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objM2782O);
            String strM5004m = id0Var.m5004m();
            if (strM5004m == null) {
                return new nq7(sk5Var);
            }
            long jM5005n = id0Var.m5005n();
            m83 j27Var = new j27(this, km2Var2, (nn1) null, (byte) 22);
            m83 y19Var = new y19(2, null, (byte) 1);
            kf9Var2.f17787l = km2Var2;
            kf9Var2.f17788m = strM5004m;
            kf9Var2.f17790o = jM5005n;
            kf9Var2.f17793r = 1;
            Object objM5079c = m5079c(strM5004m, j27Var, null, y19Var, kf9Var2);
            if (objM5079c != obj) {
                str = strM5004m;
                objM2782O = objM5079c;
                j = jM5005n;
            }
            return obj;
        }
        if (i2 == 1) {
            long j3 = kf9Var2.f17790o;
            String str3 = kf9Var2.f17788m;
            km2Var2 = kf9Var2.f17787l;
            yy4.m12769w(objM2782O);
            str = str3;
            j = j3;
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = kf9Var2.f17790o;
            qq7Var2 = kf9Var2.f17789n;
            str2 = kf9Var2.f17788m;
            yy4.m12769w(objM2782O);
        }
        qq7Var3 = (qq7) objM2782O;
        if (qq7Var3 instanceof nq7) {
            return qq7Var3;
        }
        str = str2;
        j = j2;
        qq7Var = qq7Var2;
        return (z14.m12812k(id0Var.m5004m(), str) || id0Var.m5005n() != j) ? new nq7(sk5Var) : qq7Var;
        km2 km2Var3 = km2Var2;
        qq7Var = (qq7) objM2782O;
        qo1 qo1Var = kf9Var2.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (!z14.m12812k(id0Var.m5004m(), str) || id0Var.m5005n() != j) {
            return new nq7(sk5Var);
        }
        if (qq7Var instanceof pq7) {
            om5 om5Var = om5.f25906j;
            k86 k86Var = new k86(this, km2Var3, str, j, (nn1) null);
            kf9Var2.f17787l = null;
            kf9Var2.f17788m = str;
            kf9Var2.f17789n = (pq7) qq7Var;
            kf9Var2.f17790o = j;
            kf9Var2.f17793r = 2;
            objM2782O = e65.m2782O(om5Var, k86Var, kf9Var2);
            if (objM2782O != obj) {
                long j4 = j;
                str2 = str;
                j2 = j4;
                qq7Var2 = qq7Var;
                qq7Var3 = (qq7) objM2782O;
                if (qq7Var3 instanceof nq7) {
                    return qq7Var3;
                }
                str = str2;
                j = j2;
                qq7Var = qq7Var2;
            }
            return obj;
        }
        if (z14.m12812k(id0Var.m5004m(), str)) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: e */
    public final Object m5081e(List list, pn1 pn1Var) {
        lf9 lf9Var;
        String str;
        long j;
        if (pn1Var instanceof lf9) {
            lf9Var = (lf9) pn1Var;
            int i = lf9Var.f19706p;
            if ((i & Integer.MIN_VALUE) != 0) {
                lf9Var.f19706p = i - Integer.MIN_VALUE;
            } else {
                lf9Var = new lf9(this, pn1Var);
            }
        } else {
            lf9Var = new lf9(this, pn1Var);
        }
        lf9 lf9Var2 = lf9Var;
        Object objM5079c = lf9Var2.f19704n;
        int i2 = lf9Var2.f19706p;
        sk5 sk5Var = sk5.f32500i;
        id0 id0Var = this.f14552b;
        if (i2 == 0) {
            yy4.m12769w(objM5079c);
            String strM5004m = id0Var.m5004m();
            if (strM5004m == null) {
                return new nq7(sk5Var);
            }
            long jM5005n = id0Var.m5005n();
            m83 j27Var = new j27(this, list, (nn1) null, (byte) 23);
            m83 y19Var = new y19(2, null, (byte) 2);
            lf9Var2.f19702l = strM5004m;
            lf9Var2.f19703m = jM5005n;
            lf9Var2.f19706p = 1;
            objM5079c = m5079c(strM5004m, j27Var, null, y19Var, lf9Var2);
            Object obj = ap1.f1423i;
            if (objM5079c == obj) {
                return obj;
            }
            str = strM5004m;
            j = jM5005n;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = lf9Var2.f19703m;
            str = lf9Var2.f19702l;
            yy4.m12769w(objM5079c);
        }
        qq7 qq7Var = (qq7) objM5079c;
        qo1 qo1Var = lf9Var2.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        return (z14.m12812k(id0Var.m5004m(), str) && id0Var.m5005n() == j) ? qq7Var : new nq7(sk5Var);
    }

    /* JADX INFO: renamed from: f */
    public final Object m5082f(nn1 nn1Var) {
        ek3 ek3Var = this.f14558h;
        C0561p3 c0561p3M2970h = ek3Var.m2970h();
        return c0561p3M2970h != null ? c0561p3M2970h : ek3Var.m2964b(nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m5083g(String str, nn1 nn1Var) {
        mf9 mf9Var;
        xf5 xf5Var;
        hf9 hf9Var;
        if (nn1Var instanceof mf9) {
            mf9Var = (mf9) nn1Var;
            int i = mf9Var.f22172p;
            if ((i & Integer.MIN_VALUE) != 0) {
                mf9Var.f22172p = i - Integer.MIN_VALUE;
            } else {
                mf9Var = new mf9(this, nn1Var);
            }
        } else {
            mf9Var = new mf9(this, nn1Var);
        }
        Object obj = mf9Var.f22170n;
        int i2 = mf9Var.f22172p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            mf9Var.f22168l = str;
            xf5Var = this.f14562l;
            mf9Var.f22169m = xf5Var;
            mf9Var.f22172p = 1;
            Object objMo11012f = xf5Var.mo11012f(mf9Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5 xf5Var2 = mf9Var.f22169m;
            String str2 = mf9Var.f22168l;
            yy4.m12769w(obj);
            xf5Var = xf5Var2;
            str = str2;
        }
        try {
            return (!m5077a() || (hf9Var = (hf9) this.f14564n.get(str)) == null) ? null : hf9Var.f12731a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m5084i(nn1 nn1Var) {
        nf9 nf9Var;
        if (nn1Var instanceof nf9) {
            nf9Var = (nf9) nn1Var;
            int i = nf9Var.f23765n;
            if ((i & Integer.MIN_VALUE) != 0) {
                nf9Var.f23765n = i - Integer.MIN_VALUE;
            } else {
                nf9Var = new nf9(this, nn1Var);
            }
        } else {
            nf9Var = new nf9(this, nn1Var);
        }
        Object objM2968f = nf9Var.f23763l;
        int i2 = nf9Var.f23765n;
        if (i2 == 0) {
            yy4.m12769w(objM2968f);
            nf9Var.f23765n = 1;
            objM2968f = this.f14558h.m2968f(true, false, nf9Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM2968f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM2968f);
        }
        qq7 qq7Var = (qq7) objM2968f;
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        bu1 bu1Var = (bu1) ((pq7) qq7Var).f27693a;
        af9 af9Var = bu1Var.f3239a.f26726u;
        if (bu1Var.f3240b == du1.f6693k) {
            return new nq7(qk5.f28926i);
        }
        return ((af9Var.f717h == null && af9Var.f718i == null && af9Var.f719j == null && af9Var.f720k == null && af9Var.f721l == null) || af9Var.m288a()) ? new pq7(af9Var) : new nq7(new rk5("Incomplete privacy audiences"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (r10 != r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008f, code lost:
    
        if (r10 != r6) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a6, code lost:
    
        if (r10 == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a8, code lost:
    
        return r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m5085j(int r8, int r9, p000.pn1 r10, java.lang.String r11) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof p000.of9
            if (r0 == 0) goto L13
            r0 = r10
            of9 r0 = (p000.of9) r0
            int r1 = r0.f25328p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25328p = r1
            goto L18
        L13:
            of9 r0 = new of9
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f25326n
            int r1 = r0.f25328p
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            ap1 r6 = p000.ap1.f1423i
            if (r1 == 0) goto L41
            if (r1 == r5) goto L39
            if (r1 == r4) goto L34
            if (r1 != r3) goto L2e
            p000.yy4.m12769w(r10)
            goto L91
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r2
        L34:
            p000.yy4.m12769w(r10)
            goto La9
        L39:
            byte r9 = r0.f25325m
            boolean r8 = r0.f25324l
            p000.yy4.m12769w(r10)     // Catch: java.lang.Exception -> L5a p000.m48 -> L66 java.io.IOException -> L7a p000.m58 -> L82 p000.qa1 -> L99 p000.kd0 -> Lb1 java.util.concurrent.CancellationException -> Lba
            goto L52
        L41:
            p000.yy4.m12769w(r10)
            tx9 r7 = r7.f14551a     // Catch: java.lang.Exception -> L5a p000.m48 -> L66 java.io.IOException -> L7a p000.m58 -> L82 p000.qa1 -> L99 p000.kd0 -> Lb1 java.util.concurrent.CancellationException -> Lba
            r0.f25324l = r8     // Catch: java.lang.Exception -> L5a p000.m48 -> L66 java.io.IOException -> L7a p000.m58 -> L82 p000.qa1 -> L99 p000.kd0 -> Lb1 java.util.concurrent.CancellationException -> Lba
            r0.f25325m = r9     // Catch: java.lang.Exception -> L5a p000.m48 -> L66 java.io.IOException -> L7a p000.m58 -> L82 p000.qa1 -> L99 p000.kd0 -> Lb1 java.util.concurrent.CancellationException -> Lba
            r0.f25328p = r5     // Catch: java.lang.Exception -> L5a p000.m48 -> L66 java.io.IOException -> L7a p000.m58 -> L82 p000.qa1 -> L99 p000.kd0 -> Lb1 java.util.concurrent.CancellationException -> Lba
            java.lang.Object r10 = r7.m10548p0(r8, r9, r0, r11)     // Catch: java.lang.Exception -> L5a p000.m48 -> L66 java.io.IOException -> L7a p000.m58 -> L82 p000.qa1 -> L99 p000.kd0 -> Lb1 java.util.concurrent.CancellationException -> Lba
            if (r10 == r6) goto La8
        L52:
            kx5 r10 = (p000.kx5) r10     // Catch: java.lang.Exception -> L5a p000.m48 -> L66 java.io.IOException -> L7a p000.m58 -> L82 p000.qa1 -> L99 p000.kd0 -> Lb1 java.util.concurrent.CancellationException -> Lba
            pq7 r7 = new pq7     // Catch: java.lang.Exception -> L5a p000.m48 -> L66 java.io.IOException -> L7a p000.m58 -> L82 p000.qa1 -> L99 p000.kd0 -> Lb1 java.util.concurrent.CancellationException -> Lba
            r7.<init>(r10)     // Catch: java.lang.Exception -> L5a p000.m48 -> L66 java.io.IOException -> L7a p000.m58 -> L82 p000.qa1 -> L99 p000.kd0 -> Lb1 java.util.concurrent.CancellationException -> Lba
            return r7
        L5a:
            r7 = move-exception
            nq7 r8 = new nq7
            tk5 r9 = new tk5
            r9.<init>(r7)
            r8.<init>(r9)
            goto Lb9
        L66:
            r7 = move-exception
            nq7 r8 = new nq7
            rk5 r9 = new rk5
            java.lang.String r7 = r7.getMessage()
            if (r7 != 0) goto L73
            java.lang.String r7 = "Unknown serialization error"
        L73:
            r9.<init>(r7)
            r8.<init>(r9)
            goto Lb9
        L7a:
            nq7 r8 = new nq7
            qk5 r7 = p000.qk5.f28926i
            r8.<init>(r7)
            goto Lb9
        L82:
            r7 = move-exception
            r0.f25324l = r8
            r0.f25325m = r9
            r0.f25328p = r3
            v02 r7 = r7.f13224i
            java.lang.Object r10 = p000.AbstractC0405kw.m6409a(r7, r2, r0)
            if (r10 == r6) goto La8
        L91:
            ny r10 = (p000.InterfaceC0518ny) r10
            nq7 r8 = new nq7
            r8.<init>(r10)
            goto Lb9
        L99:
            r7 = move-exception
            r0.f25324l = r8
            r0.f25325m = r9
            r0.f25328p = r4
            v02 r7 = r7.f13224i
            java.lang.Object r10 = p000.AbstractC0405kw.m6409a(r7, r2, r0)
            if (r10 != r6) goto La9
        La8:
            return r6
        La9:
            ny r10 = (p000.InterfaceC0518ny) r10
            nq7 r8 = new nq7
            r8.<init>(r10)
            goto Lb9
        Lb1:
            r7 = move-exception
            nq7 r8 = new nq7
            uk5 r7 = r7.f17620i
            r8.<init>(r7)
        Lb9:
            return r8
        Lba:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ig9.m5085j(int, int, pn1, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m5086k(boolean z, pn1 pn1Var) {
        pf9 pf9Var;
        if (pn1Var instanceof pf9) {
            pf9Var = (pf9) pn1Var;
            int i = pf9Var.f27239n;
            if ((i & Integer.MIN_VALUE) != 0) {
                pf9Var.f27239n = i - Integer.MIN_VALUE;
            } else {
                pf9Var = new pf9(this, pn1Var);
            }
        } else {
            pf9Var = new pf9(this, pn1Var);
        }
        Object objM2967e = pf9Var.f27237l;
        int i2 = pf9Var.f27239n;
        String str = null;
        if (i2 == 0) {
            yy4.m12769w(objM2967e);
            pf9Var.f27239n = 1;
            objM2967e = this.f14558h.m2967e(z, pf9Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM2967e == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM2967e);
        }
        qq7 qq7Var = (qq7) objM2967e;
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        String str2 = ((C0561p3) ((pq7) qq7Var).f27693a).f26721p;
        if (str2 != null && !nl8.m7654p0(str2)) {
            str = str2;
        }
        return new pq7(str);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:68:0x0111  */
    /* JADX WARN: Code duplicated, block: B:75:0x0136  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: l */
    public final Object m5087l(String str, nn1 nn1Var) {
        qf9 qf9Var;
        String strM5004m;
        String str2;
        long j;
        Object nq7Var;
        String str3;
        String message;
        if (nn1Var instanceof qf9) {
            qf9Var = (qf9) nn1Var;
            int i = qf9Var.f28723q;
            if ((i & Integer.MIN_VALUE) != 0) {
                qf9Var.f28723q = i - Integer.MIN_VALUE;
            } else {
                qf9Var = new qf9(this, nn1Var);
            }
        } else {
            qf9Var = new qf9(this, nn1Var);
        }
        qf9 qf9Var2 = qf9Var;
        Object objM3704a = qf9Var2.f28721o;
        int i2 = qf9Var2.f28723q;
        sk5 sk5Var = sk5.f32500i;
        id0 id0Var = this.f14552b;
        Object obj = null;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM3704a);
                if (nl8.m7654p0(str)) {
                    return new nq7(new pk5(400, "Invalid track", null, null, 12));
                }
                strM5004m = id0Var.m5004m();
                if (strM5004m == null) {
                    return new nq7(sk5Var);
                }
                long jM5005n = id0Var.m5005n();
                try {
                    gf9 gf9Var = new gf9(this, (byte) 6);
                    oh8 oh8Var = new oh8(this, str, null, (byte) 6);
                    qf9Var2.f28718l = str;
                    qf9Var2.f28719m = strM5004m;
                    qf9Var2.f28720n = jM5005n;
                    qf9Var2.f28723q = 1;
                    objM3704a = AbstractC0221fw.m3704a(gf9Var, oh8Var, qf9Var2);
                    if (objM3704a != ap1Var) {
                        str2 = str;
                        j = jM5005n;
                    }
                } catch (kd0 e) {
                    e = e;
                    str2 = str;
                    j = jM5005n;
                    nq7Var = new nq7(e.f17620i);
                } catch (IOException unused) {
                    str2 = str;
                    j = jM5005n;
                    nq7Var = new nq7(qk5.f28926i);
                } catch (m48 e2) {
                    e = e2;
                    str2 = str;
                    j = jM5005n;
                    message = e.getMessage();
                    if (message == null) {
                        message = "Unknown serialization error";
                    }
                    nq7Var = new nq7(new rk5(message));
                } catch (m58 e3) {
                    e = e3;
                    str2 = str;
                    j = jM5005n;
                    qf9Var2.f28718l = str2;
                    qf9Var2.f28719m = strM5004m;
                    qf9Var2.f28720n = j;
                    qf9Var2.f28723q = 3;
                    objM3704a = AbstractC0405kw.m6409a(e.f13224i, null, qf9Var2);
                    if (objM3704a != ap1Var) {
                        str3 = str2;
                        nq7Var = new nq7((InterfaceC0518ny) objM3704a);
                        str2 = str3;
                        qo1 qo1Var = qf9Var2.f27540j;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (z14.m12812k(id0Var.m5004m(), strM5004m)) {
                        }
                        return new nq7(sk5Var);
                    }
                } catch (qa1 e4) {
                    e = e4;
                    str2 = str;
                    j = jM5005n;
                    qf9Var2.f28718l = str2;
                    qf9Var2.f28719m = strM5004m;
                    qf9Var2.f28720n = j;
                    qf9Var2.f28723q = 2;
                    objM3704a = AbstractC0405kw.m6409a(e.f13224i, null, qf9Var2);
                    if (objM3704a != ap1Var) {
                        str3 = str2;
                        nq7Var = new nq7((InterfaceC0518ny) objM3704a);
                        str2 = str3;
                        qo1 qo1Var2 = qf9Var2.f27540j;
                        qo1Var2.getClass();
                        b04.m782t(qo1Var2);
                        if (z14.m12812k(id0Var.m5004m(), strM5004m)) {
                        }
                        return new nq7(sk5Var);
                    }
                } catch (Exception e5) {
                    e = e5;
                    str2 = str;
                    j = jM5005n;
                    nq7Var = new nq7(new tk5(e));
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    j = qf9Var2.f28720n;
                    strM5004m = qf9Var2.f28719m;
                    str3 = qf9Var2.f28718l;
                    yy4.m12769w(objM3704a);
                    nq7Var = new nq7((InterfaceC0518ny) objM3704a);
                    str2 = str3;
                    qo1 qo1Var3 = qf9Var2.f27540j;
                    qo1Var3.getClass();
                    b04.m782t(qo1Var3);
                    if (z14.m12812k(id0Var.m5004m(), strM5004m)) {
                    }
                    return new nq7(sk5Var);
                }
                if (i2 != 3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = qf9Var2.f28720n;
                strM5004m = qf9Var2.f28719m;
                str3 = qf9Var2.f28718l;
                yy4.m12769w(objM3704a);
                nq7Var = new nq7((InterfaceC0518ny) objM3704a);
                str2 = str3;
                qo1 qo1Var4 = qf9Var2.f27540j;
                qo1Var4.getClass();
                b04.m782t(qo1Var4);
                if (z14.m12812k(id0Var.m5004m(), strM5004m) || id0Var.m5005n() != j) {
                    return new nq7(sk5Var);
                }
                if (!(nq7Var instanceof pq7)) {
                    if (nq7Var instanceof nq7) {
                        return nq7Var;
                    }
                    fr2.m3615n();
                    return null;
                }
                for (Object obj2 : (Iterable) ((pq7) nq7Var).f27693a) {
                    if (z14.m12812k(((j39) obj2).f15651a, str2)) {
                        obj = obj2;
                        break;
                    }
                }
                j39 j39Var = (j39) obj;
                return j39Var != null ? new pq7(j39Var) : new nq7(new pk5(404, "Track is unavailable", null, null, 12));
            }
            j = qf9Var2.f28720n;
            strM5004m = qf9Var2.f28719m;
            str2 = qf9Var2.f28718l;
            try {
                yy4.m12769w(objM3704a);
            } catch (kd0 e6) {
                e = e6;
                nq7Var = new nq7(e.f17620i);
            } catch (IOException unused2) {
                nq7Var = new nq7(qk5.f28926i);
            } catch (m48 e7) {
                e = e7;
                message = e.getMessage();
                if (message == null) {
                    message = "Unknown serialization error";
                }
                nq7Var = new nq7(new rk5(message));
            } catch (m58 e8) {
                e = e8;
                qf9Var2.f28718l = str2;
                qf9Var2.f28719m = strM5004m;
                qf9Var2.f28720n = j;
                qf9Var2.f28723q = 3;
                objM3704a = AbstractC0405kw.m6409a(e.f13224i, null, qf9Var2);
                if (objM3704a != ap1Var) {
                    str3 = str2;
                    nq7Var = new nq7((InterfaceC0518ny) objM3704a);
                    str2 = str3;
                }
                return ap1Var;
            } catch (qa1 e9) {
                e = e9;
                qf9Var2.f28718l = str2;
                qf9Var2.f28719m = strM5004m;
                qf9Var2.f28720n = j;
                qf9Var2.f28723q = 2;
                objM3704a = AbstractC0405kw.m6409a(e.f13224i, null, qf9Var2);
                if (objM3704a != ap1Var) {
                    str3 = str2;
                    nq7Var = new nq7((InterfaceC0518ny) objM3704a);
                    str2 = str3;
                }
                return ap1Var;
            } catch (Exception e10) {
                e = e10;
                nq7Var = new nq7(new tk5(e));
            }
            nq7Var = new pq7((List) objM3704a);
            qo1 qo1Var5 = qf9Var2.f27540j;
            qo1Var5.getClass();
            b04.m782t(qo1Var5);
            if (z14.m12812k(id0Var.m5004m(), strM5004m)) {
            }
            return new nq7(sk5Var);
        } catch (CancellationException e11) {
            throw e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:70:0x0111  */
    /* JADX WARN: Code duplicated, block: B:84:0x0153  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x012c, code lost:
    
        if (r0 == r8) goto L77;
     */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m5088m(java.util.List r13, p000.nn1 r14) {
        /*
            Method dump skipped, instruction units count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ig9.m5088m(java.util.List, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: n */
    public final Object m5089n(String str, boolean z, int i, nn1 nn1Var) {
        sf9 sf9Var;
        sf9 sf9Var2;
        String str2;
        long j;
        if (nn1Var instanceof sf9) {
            sf9Var = (sf9) nn1Var;
            int i2 = sf9Var.f32231p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sf9Var.f32231p = i2 - Integer.MIN_VALUE;
            } else {
                sf9Var = new sf9(this, nn1Var);
            }
        } else {
            sf9Var = new sf9(this, nn1Var);
        }
        sf9 sf9Var3 = sf9Var;
        Object obj = sf9Var3.f32229n;
        int i3 = sf9Var3.f32231p;
        sk5 sk5Var = sk5.f32500i;
        id0 id0Var = this.f14552b;
        if (i3 == 0) {
            yy4.m12769w(obj);
            if (nl8.m7654p0(str) || i < 1) {
                return new nq7(new pk5(400, "Invalid user list", null, null, 12));
            }
            String strM5004m = id0Var.m5004m();
            if (strM5004m == null) {
                return new nq7(sk5Var);
            }
            long jM5005n = id0Var.m5005n();
            String str3 = z ? "User has hidden their followers" : "User has hidden their following list";
            m83 e07Var = new e07(z, this, str, i, null);
            C0239gd c0239gd = new C0239gd(str3, (byte) 25);
            m83 c0768uo = new C0768uo(2, (nn1) null, (byte) 14);
            sf9Var3.f32227l = strM5004m;
            sf9Var3.f32228m = jM5005n;
            sf9Var3.f32231p = 1;
            sf9Var2 = sf9Var3;
            Object objM5079c = m5079c(strM5004m, e07Var, c0239gd, c0768uo, sf9Var2);
            Object obj2 = ap1.f1423i;
            if (objM5079c == obj2) {
                return obj2;
            }
            obj = objM5079c;
            str2 = strM5004m;
            j = jM5005n;
        } else {
            if (i3 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = sf9Var3.f32228m;
            str2 = sf9Var3.f32227l;
            yy4.m12769w(obj);
            sf9Var2 = sf9Var3;
        }
        qq7 qq7Var = (qq7) obj;
        qo1 qo1Var = sf9Var2.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        return (z14.m12812k(id0Var.m5004m(), str2) && id0Var.m5005n() == j) ? qq7Var : new nq7(sk5Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public final Object m5090o(String str, boolean z, pn1 pn1Var) throws Throwable {
        tf9 tf9Var;
        if (pn1Var instanceof tf9) {
            tf9Var = (tf9) pn1Var;
            int i = tf9Var.f33902n;
            if ((i & Integer.MIN_VALUE) != 0) {
                tf9Var.f33902n = i - Integer.MIN_VALUE;
            } else {
                tf9Var = new tf9(this, pn1Var);
            }
        } else {
            tf9Var = new tf9(this, pn1Var);
        }
        Object objM5091p = tf9Var.f33900l;
        int i2 = tf9Var.f33902n;
        if (i2 == 0) {
            yy4.m12769w(objM5091p);
            tf9Var.f33902n = 1;
            objM5091p = m5091p(str, z, tf9Var);
            Object obj = ap1.f1423i;
            if (objM5091p == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM5091p);
        }
        qq7 qq7Var = (qq7) objM5091p;
        if (qq7Var instanceof pq7) {
            return new pq7(((ef9) ((pq7) qq7Var).f27693a).f7630a);
        }
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        fr2.m3615n();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:128:0x0340 A[Catch: all -> 0x0576, TryCatch #24 {all -> 0x0576, blocks: (B:126:0x0336, B:128:0x0340, B:130:0x0348, B:132:0x034c, B:134:0x0355, B:137:0x035b, B:139:0x0361, B:140:0x0364, B:143:0x0373, B:145:0x0386, B:147:0x038c, B:150:0x03a1, B:151:0x03b5, B:152:0x03dc, B:154:0x03e6, B:158:0x03f6, B:218:0x052e, B:220:0x053a, B:221:0x053d, B:222:0x0558, B:223:0x055d, B:224:0x055e, B:42:0x0100, B:122:0x031f, B:87:0x0272, B:101:0x0294, B:104:0x02a3, B:107:0x02af, B:120:0x0301, B:125:0x032e, B:109:0x02b9, B:67:0x0201, B:69:0x0207, B:70:0x020e, B:73:0x0229, B:75:0x0233, B:77:0x023b, B:80:0x024d, B:82:0x0251, B:84:0x0255), top: B:239:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0421 A[Catch: Exception -> 0x0432, m48 -> 0x0434, m58 -> 0x0436, qa1 -> 0x043e, kd0 -> 0x0447, CancellationException -> 0x044a, IOException -> 0x047a, all -> 0x0570, TRY_ENTER, TryCatch #16 {all -> 0x0570, blocks: (B:194:0x04a4, B:206:0x04e5, B:210:0x04ed, B:212:0x04f1, B:213:0x0525, B:214:0x052a, B:201:0x04d0, B:162:0x0421, B:163:0x042a, B:164:0x0431, B:179:0x0451, B:182:0x0461, B:186:0x046f, B:191:0x0485, B:197:0x04b0, B:205:0x04de, B:217:0x052d, B:188:0x047a, B:39:0x00cc, B:116:0x02ed, B:114:0x02cf, B:229:0x056f), top: B:239:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:163:0x042a A[Catch: Exception -> 0x0432, m48 -> 0x0434, m58 -> 0x0436, qa1 -> 0x043e, kd0 -> 0x0447, CancellationException -> 0x044a, IOException -> 0x047a, all -> 0x0570, TryCatch #16 {all -> 0x0570, blocks: (B:194:0x04a4, B:206:0x04e5, B:210:0x04ed, B:212:0x04f1, B:213:0x0525, B:214:0x052a, B:201:0x04d0, B:162:0x0421, B:163:0x042a, B:164:0x0431, B:179:0x0451, B:182:0x0461, B:186:0x046f, B:191:0x0485, B:197:0x04b0, B:205:0x04de, B:217:0x052d, B:188:0x047a, B:39:0x00cc, B:116:0x02ed, B:114:0x02cf, B:229:0x056f), top: B:239:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:184:0x046b  */
    /* JADX WARN: Code duplicated, block: B:185:0x046e  */
    /* JADX WARN: Code duplicated, block: B:193:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:200:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:208:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:210:0x04ed A[Catch: all -> 0x0570, TryCatch #16 {all -> 0x0570, blocks: (B:194:0x04a4, B:206:0x04e5, B:210:0x04ed, B:212:0x04f1, B:213:0x0525, B:214:0x052a, B:201:0x04d0, B:162:0x0421, B:163:0x042a, B:164:0x0431, B:179:0x0451, B:182:0x0461, B:186:0x046f, B:191:0x0485, B:197:0x04b0, B:205:0x04de, B:217:0x052d, B:188:0x047a, B:39:0x00cc, B:116:0x02ed, B:114:0x02cf, B:229:0x056f), top: B:239:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:212:0x04f1 A[Catch: all -> 0x0570, TryCatch #16 {all -> 0x0570, blocks: (B:194:0x04a4, B:206:0x04e5, B:210:0x04ed, B:212:0x04f1, B:213:0x0525, B:214:0x052a, B:201:0x04d0, B:162:0x0421, B:163:0x042a, B:164:0x0431, B:179:0x0451, B:182:0x0461, B:186:0x046f, B:191:0x0485, B:197:0x04b0, B:205:0x04de, B:217:0x052d, B:188:0x047a, B:39:0x00cc, B:116:0x02ed, B:114:0x02cf, B:229:0x056f), top: B:239:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:213:0x0525 A[Catch: all -> 0x0570, TryCatch #16 {all -> 0x0570, blocks: (B:194:0x04a4, B:206:0x04e5, B:210:0x04ed, B:212:0x04f1, B:213:0x0525, B:214:0x052a, B:201:0x04d0, B:162:0x0421, B:163:0x042a, B:164:0x0431, B:179:0x0451, B:182:0x0461, B:186:0x046f, B:191:0x0485, B:197:0x04b0, B:205:0x04de, B:217:0x052d, B:188:0x047a, B:39:0x00cc, B:116:0x02ed, B:114:0x02cf, B:229:0x056f), top: B:239:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:224:0x055e A[Catch: all -> 0x0576, TRY_LEAVE, TryCatch #24 {all -> 0x0576, blocks: (B:126:0x0336, B:128:0x0340, B:130:0x0348, B:132:0x034c, B:134:0x0355, B:137:0x035b, B:139:0x0361, B:140:0x0364, B:143:0x0373, B:145:0x0386, B:147:0x038c, B:150:0x03a1, B:151:0x03b5, B:152:0x03dc, B:154:0x03e6, B:158:0x03f6, B:218:0x052e, B:220:0x053a, B:221:0x053d, B:222:0x0558, B:223:0x055d, B:224:0x055e, B:42:0x0100, B:122:0x031f, B:87:0x0272, B:101:0x0294, B:104:0x02a3, B:107:0x02af, B:120:0x0301, B:125:0x032e, B:109:0x02b9, B:67:0x0201, B:69:0x0207, B:70:0x020e, B:73:0x0229, B:75:0x0233, B:77:0x023b, B:80:0x024d, B:82:0x0251, B:84:0x0255), top: B:239:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0207 A[Catch: all -> 0x0576, TryCatch #24 {all -> 0x0576, blocks: (B:126:0x0336, B:128:0x0340, B:130:0x0348, B:132:0x034c, B:134:0x0355, B:137:0x035b, B:139:0x0361, B:140:0x0364, B:143:0x0373, B:145:0x0386, B:147:0x038c, B:150:0x03a1, B:151:0x03b5, B:152:0x03dc, B:154:0x03e6, B:158:0x03f6, B:218:0x052e, B:220:0x053a, B:221:0x053d, B:222:0x0558, B:223:0x055d, B:224:0x055e, B:42:0x0100, B:122:0x031f, B:87:0x0272, B:101:0x0294, B:104:0x02a3, B:107:0x02af, B:120:0x0301, B:125:0x032e, B:109:0x02b9, B:67:0x0201, B:69:0x0207, B:70:0x020e, B:73:0x0229, B:75:0x0233, B:77:0x023b, B:80:0x024d, B:82:0x0251, B:84:0x0255), top: B:239:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:70:0x020e A[Catch: all -> 0x0576, TryCatch #24 {all -> 0x0576, blocks: (B:126:0x0336, B:128:0x0340, B:130:0x0348, B:132:0x034c, B:134:0x0355, B:137:0x035b, B:139:0x0361, B:140:0x0364, B:143:0x0373, B:145:0x0386, B:147:0x038c, B:150:0x03a1, B:151:0x03b5, B:152:0x03dc, B:154:0x03e6, B:158:0x03f6, B:218:0x052e, B:220:0x053a, B:221:0x053d, B:222:0x0558, B:223:0x055d, B:224:0x055e, B:42:0x0100, B:122:0x031f, B:87:0x0272, B:101:0x0294, B:104:0x02a3, B:107:0x02af, B:120:0x0301, B:125:0x032e, B:109:0x02b9, B:67:0x0201, B:69:0x0207, B:70:0x020e, B:73:0x0229, B:75:0x0233, B:77:0x023b, B:80:0x024d, B:82:0x0251, B:84:0x0255), top: B:239:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0249  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x0251 A[Catch: Exception -> 0x0290, m48 -> 0x029f, IOException -> 0x02b6, m58 -> 0x02c5, qa1 -> 0x02fe, kd0 -> 0x032a, CancellationException -> 0x056d, all -> 0x0576, TryCatch #22 {CancellationException -> 0x056d, blocks: (B:87:0x0272, B:80:0x024d, B:82:0x0251, B:84:0x0255), top: B:242:0x024d }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0254  */
    /* JADX WARN: Code duplicated, block: B:86:0x026e  */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02eb, code lost:
    
        if (r0 != r11) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x031d, code lost:
    
        if (r0 != r11) goto L122;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v13, types: [id0] */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24 */
    /* JADX WARN: Type inference failed for: r17v25 */
    /* JADX WARN: Type inference failed for: r17v26 */
    /* JADX WARN: Type inference failed for: r17v27 */
    /* JADX WARN: Type inference failed for: r17v28 */
    /* JADX WARN: Type inference failed for: r17v29 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v30 */
    /* JADX WARN: Type inference failed for: r17v31 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [id0] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v90, types: [id0] */
    /* JADX WARN: Type inference failed for: r2v91, types: [id0] */
    /* JADX WARN: Type inference failed for: r2v92, types: [id0] */
    /* JADX INFO: renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m5091p(java.lang.String r26, boolean r27, p000.pn1 r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ig9.m5091p(java.lang.String, boolean, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public final Object m5092q(nn1 nn1Var) {
        vf9 vf9Var;
        xf5 xf5Var;
        if (nn1Var instanceof vf9) {
            vf9Var = (vf9) nn1Var;
            int i = vf9Var.f37013o;
            if ((i & Integer.MIN_VALUE) != 0) {
                vf9Var.f37013o = i - Integer.MIN_VALUE;
            } else {
                vf9Var = new vf9(this, nn1Var);
            }
        } else {
            vf9Var = new vf9(this, nn1Var);
        }
        Object obj = vf9Var.f37011m;
        int i2 = vf9Var.f37013o;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            vf9Var.f37013o = 1;
            if (this.f14558h.m2969g(vf9Var) != ap1Var) {
            }
            return ap1Var;
        }
        if (i2 == 1) {
            yy4.m12769w(obj);
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5Var = vf9Var.f37010l;
            yy4.m12769w(obj);
        }
        try {
            this.f14564n.clear();
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
        xf5 xf5Var2 = this.f14562l;
        vf9Var.f37010l = xf5Var2;
        vf9Var.f37013o = 2;
        if (xf5Var2.mo11012f(vf9Var) != ap1Var) {
            xf5Var = xf5Var2;
            this.f14564n.clear();
            return dc9.f5870a;
        }
        return ap1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: r */
    public final Object m5093r(String str, pn1 pn1Var) {
        wf9 wf9Var;
        xf5 xf5Var;
        if (pn1Var instanceof wf9) {
            wf9Var = (wf9) pn1Var;
            int i = wf9Var.f38645p;
            if ((i & Integer.MIN_VALUE) != 0) {
                wf9Var.f38645p = i - Integer.MIN_VALUE;
            } else {
                wf9Var = new wf9(this, pn1Var);
            }
        } else {
            wf9Var = new wf9(this, pn1Var);
        }
        Object obj = wf9Var.f38643n;
        int i2 = wf9Var.f38645p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            wf9Var.f38641l = str;
            xf5Var = this.f14562l;
            wf9Var.f38642m = xf5Var;
            wf9Var.f38645p = 1;
            Object objMo11012f = xf5Var.mo11012f(wf9Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5 xf5Var2 = wf9Var.f38642m;
            String str2 = wf9Var.f38641l;
            yy4.m12769w(obj);
            xf5Var = xf5Var2;
            str = str2;
        }
        try {
            m5077a();
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r8v1, types: [fm4, java.lang.String] */
    /* JADX INFO: renamed from: s */
    public final Object m5094s(fm4 fm4Var, String str, pn1 pn1Var) {
        zf9 zf9Var;
        Object obj;
        zf9 zf9Var2;
        String str2;
        String str3;
        Object obj2;
        long j;
        fm4 fm4Var2;
        qq7 qq7Var;
        long j2;
        qq7 qq7Var2;
        if (pn1Var instanceof zf9) {
            zf9Var = (zf9) pn1Var;
            int i = zf9Var.f43327s;
            if ((i & Integer.MIN_VALUE) != 0) {
                zf9Var.f43327s = i - Integer.MIN_VALUE;
            } else {
                zf9Var = new zf9(this, pn1Var);
            }
        } else {
            zf9Var = new zf9(this, pn1Var);
        }
        zf9 zf9Var3 = zf9Var;
        Object obj3 = zf9Var3.f43325q;
        int i2 = zf9Var3.f43327s;
        sk5 sk5Var = sk5.f32500i;
        id0 id0Var = this.f14552b;
        Object obj4 = ap1.f1423i;
        if (i2 != 0) {
            if (i2 == 1) {
                j = zf9Var3.f43324p;
                String str4 = zf9Var3.f43322n;
                str2 = zf9Var3.f43321m;
                fm4 fm4Var3 = zf9Var3.f43320l;
                yy4.m12769w(obj3);
                zf9Var2 = zf9Var3;
                obj = null;
                str3 = str4;
                obj2 = obj3;
                fm4Var2 = fm4Var3;
            } else {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = zf9Var3.f43324p;
                qq7Var2 = zf9Var3.f43323o;
                str3 = zf9Var3.f43322n;
                yy4.m12769w(obj3);
            }
            j = j2;
            qq7Var = qq7Var2;
            return (z14.m12812k(id0Var.m5004m(), str3) || id0Var.m5005n() != j) ? new nq7(sk5Var) : qq7Var;
        }
        yy4.m12769w(obj3);
        if (nl8.m7654p0(str) || fm4Var == fm4.f9596l) {
            return new nq7(new pk5(400, "Unsupported library item", null, null, 12));
        }
        String strM5004m = id0Var.m5004m();
        if (strM5004m == null) {
            return new nq7(sk5Var);
        }
        long jM5005n = id0Var.m5005n();
        m83 zs0Var = new zs0((Object) fm4Var, (Object) this, str, (nn1) null, (byte) 20);
        m83 y19Var = new y19(2, null, (byte) 4);
        zf9Var3.f43320l = fm4Var;
        zf9Var3.f43321m = str;
        zf9Var3.f43322n = strM5004m;
        zf9Var3.f43324p = jM5005n;
        zf9Var3.f43327s = 1;
        obj = null;
        Object objM5079c = m5079c(strM5004m, zs0Var, null, y19Var, zf9Var3);
        zf9Var2 = zf9Var3;
        if (objM5079c != obj4) {
            str2 = str;
            str3 = strM5004m;
            obj2 = objM5079c;
            j = jM5005n;
            fm4Var2 = fm4Var;
        }
        return obj4;
        qq7Var = (qq7) obj2;
        qo1 qo1Var = zf9Var2.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (!z14.m12812k(id0Var.m5004m(), str3) || id0Var.m5005n() != j) {
            return new nq7(sk5Var);
        }
        if (qq7Var instanceof pq7) {
            om5 om5Var = om5.f25906j;
            zf9 zf9Var4 = zf9Var2;
            long j3 = j;
            ?? r8 = obj;
            C0455m8 c0455m8 = new C0455m8(this, fm4Var2, str2, str3, j3, (nn1) null, (byte) 11);
            zf9Var4.f43320l = r8;
            zf9Var4.f43321m = r8;
            zf9Var4.f43322n = str3;
            zf9Var4.f43323o = (pq7) qq7Var;
            zf9Var4.f43324p = j3;
            zf9Var4.f43327s = 2;
            if (e65.m2782O(om5Var, c0455m8, zf9Var4) != obj4) {
                j2 = j3;
                qq7Var2 = qq7Var;
                j = j2;
                qq7Var = qq7Var2;
            }
            return obj4;
        }
        if (z14.m12812k(id0Var.m5004m(), str3)) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x011e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e0, code lost:
    
        if (r13 != r8) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f8, code lost:
    
        if (r13 == r8) goto L64;
     */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m5095t(java.lang.String r12, p000.nn1 r13) {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ig9.m5095t(java.lang.String, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:43:0x011a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0127  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [fm4, java.lang.String] */
    /* JADX INFO: renamed from: u */
    public final Object m5096u(fm4 fm4Var, String str, boolean z, pn1 pn1Var) {
        bg9 bg9Var;
        Object obj;
        bg9 bg9Var2;
        boolean z2;
        long j;
        String str2;
        fm4 fm4Var2;
        String str3;
        bg9 bg9Var3;
        Object obj2;
        Object objM5079c;
        boolean z3;
        long j2;
        String str4;
        qq7 nq7Var;
        dm4 dm4Var;
        boolean z4;
        String str5;
        ?? r9;
        long j3;
        String str6;
        long j4;
        if (pn1Var instanceof bg9) {
            bg9Var = (bg9) pn1Var;
            int i = bg9Var.f2632s;
            if ((i & Integer.MIN_VALUE) != 0) {
                bg9Var.f2632s = i - Integer.MIN_VALUE;
            } else {
                bg9Var = new bg9(this, pn1Var);
            }
        } else {
            bg9Var = new bg9(this, pn1Var);
        }
        bg9 bg9Var4 = bg9Var;
        Object obj3 = bg9Var4.f2630q;
        int i2 = bg9Var4.f2632s;
        sk5 sk5Var = sk5.f32500i;
        id0 id0Var = this.f14552b;
        Object obj4 = ap1.f1423i;
        if (i2 != 0) {
            if (i2 == 1) {
                long j5 = bg9Var4.f2629p;
                boolean z5 = bg9Var4.f2628o;
                str4 = bg9Var4.f2627n;
                str2 = bg9Var4.f2626m;
                fm4Var2 = bg9Var4.f2625l;
                yy4.m12769w(obj3);
                j2 = j5;
                objM5079c = obj3;
                z3 = z5;
                bg9Var3 = bg9Var4;
                obj2 = null;
                nq7Var = (qq7) objM5079c;
                if (!(nq7Var instanceof nq7)) {
                    if (nq7Var instanceof pq7) {
                        fr2.m3615n();
                        return r9;
                    }
                    dm4Var = (dm4) ((pq7) nq7Var).f27693a;
                    if (dm4Var.f6369a == fm4Var2 || !z14.m12812k(dm4Var.f6370b, str2)) {
                        nq7Var = new nq7(new rk5("Unexpected library pin"));
                    } else {
                        nq7Var = new pq7(new Long(dm4Var.f6371c));
                    }
                }
                z4 = z3;
                bg9Var2 = bg9Var3;
                str5 = str4;
                r9 = obj2;
                j3 = j2;
            } else if (i2 == 2) {
                j = bg9Var4.f2629p;
                z2 = bg9Var4.f2628o;
                str3 = bg9Var4.f2627n;
                str2 = bg9Var4.f2626m;
                fm4Var2 = bg9Var4.f2625l;
                yy4.m12769w(obj3);
                bg9Var2 = bg9Var4;
                obj = null;
                z4 = z2;
                str5 = str3;
                j3 = j;
                nq7Var = (qq7) obj3;
                r9 = obj;
            } else {
                if (i2 != 3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4 = bg9Var4.f2629p;
                str6 = bg9Var4.f2627n;
                yy4.m12769w(obj3);
            }
            return (z14.m12812k(id0Var.m5004m(), str6) || id0Var.m5005n() != j4) ? new nq7(sk5Var) : new pq7(dc9.f5870a);
        }
        yy4.m12769w(obj3);
        if (nl8.m7654p0(str)) {
            return new nq7(new pk5(400, "Invalid library item", null, null, 12));
        }
        String strM5004m = id0Var.m5004m();
        if (strM5004m == null) {
            return new nq7(sk5Var);
        }
        long jM5005n = id0Var.m5005n();
        String lowerCase = fm4Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (z) {
            m83 yf9Var = new yf9(this, lowerCase, str, null, (byte) 2);
            m83 c0768uo = new C0768uo(2, (nn1) null, (byte) 17);
            bg9Var4.f2625l = fm4Var;
            bg9Var4.f2626m = str;
            bg9Var4.f2627n = strM5004m;
            bg9Var4.f2628o = z;
            bg9Var4.f2629p = jM5005n;
            bg9Var4.f2632s = 1;
            bg9Var3 = bg9Var4;
            obj2 = null;
            objM5079c = m5079c(strM5004m, yf9Var, null, c0768uo, bg9Var3);
            if (objM5079c != obj4) {
                z3 = z;
                j2 = jM5005n;
                str2 = str;
                fm4Var2 = fm4Var;
                str4 = strM5004m;
                nq7Var = (qq7) objM5079c;
                if (!(nq7Var instanceof nq7)) {
                    if (nq7Var instanceof pq7) {
                        fr2.m3615n();
                        return r9;
                    }
                    dm4Var = (dm4) ((pq7) nq7Var).f27693a;
                    if (dm4Var.f6369a == fm4Var2) {
                        nq7Var = new nq7(new rk5("Unexpected library pin"));
                    } else {
                        nq7Var = new nq7(new rk5("Unexpected library pin"));
                    }
                }
                z4 = z3;
                bg9Var2 = bg9Var3;
                str5 = str4;
                r9 = obj2;
                j3 = j2;
            }
        } else {
            m83 yf9Var2 = new yf9(this, lowerCase, str, null, (byte) 1);
            m83 y19Var = new y19(2, null, (byte) 5);
            bg9Var4.f2625l = fm4Var;
            bg9Var4.f2626m = str;
            bg9Var4.f2627n = strM5004m;
            bg9Var4.f2628o = z;
            bg9Var4.f2629p = jM5005n;
            bg9Var4.f2632s = 2;
            obj = null;
            Object objM5079c2 = m5079c(strM5004m, yf9Var2, null, y19Var, bg9Var4);
            bg9Var2 = bg9Var4;
            if (objM5079c2 != obj4) {
                obj3 = objM5079c2;
                z2 = z;
                j = jM5005n;
                str2 = str;
                fm4Var2 = fm4Var;
                str3 = strM5004m;
                z4 = z2;
                str5 = str3;
                j3 = j;
                nq7Var = (qq7) obj3;
                r9 = obj;
            }
        }
        return obj4;
        String str7 = str2;
        long j6 = j3;
        qo1 qo1Var = bg9Var2.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (!z14.m12812k(id0Var.m5004m(), str5) || id0Var.m5005n() != j6) {
            return new nq7(sk5Var);
        }
        if (nq7Var instanceof nq7) {
            return nq7Var;
        }
        if (!(nq7Var instanceof pq7)) {
            fr2.m3615n();
            return r9;
        }
        om5 om5Var = om5.f25906j;
        C0160e8 c0160e8 = new C0160e8(this, fm4Var2, str7, (pq7) nq7Var, str5, j6, (nn1) null);
        bg9Var2.f2625l = r9;
        bg9Var2.f2626m = r9;
        bg9Var2.f2627n = str5;
        bg9Var2.f2628o = z4;
        bg9Var2.f2629p = j6;
        bg9Var2.f2632s = 3;
        if (e65.m2782O(om5Var, c0160e8, bg9Var2) != obj4) {
            str6 = str5;
            j4 = j6;
            if (z14.m12812k(id0Var.m5004m(), str6)) {
            }
        }
        return obj4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: v */
    public final Object m5097v(dg7 dg7Var, String str, boolean z, t07 t07Var, pn1 pn1Var) {
        cg9 cg9Var;
        qq7 qq7Var;
        id0 id0Var = this.f14552b;
        se7 se7Var = id0Var.f14322p;
        if (pn1Var instanceof cg9) {
            cg9Var = (cg9) pn1Var;
            int i = cg9Var.f4267r;
            if ((i & Integer.MIN_VALUE) != 0) {
                cg9Var.f4267r = i - Integer.MIN_VALUE;
            } else {
                cg9Var = new cg9(this, pn1Var);
            }
        } else {
            cg9Var = new cg9(this, pn1Var);
        }
        Object obj = cg9Var.f4265p;
        int i2 = cg9Var.f4267r;
        sk5 sk5Var = sk5.f32500i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (id0Var.f14301A || !z14.m12812k(se7Var.f32186i.getValue(), t07Var)) {
                return new nq7(sk5Var);
            }
            ap1 ap1Var = ap1.f1423i;
            xg1 xg1Var = this.f14561k;
            if (z) {
                cg9Var.f4261l = dg7Var;
                cg9Var.f4262m = str;
                cg9Var.f4263n = t07Var;
                cg9Var.f4264o = z;
                cg9Var.f4267r = 1;
                Object objM12128g = xg1Var.m12128g(dg7Var, str, t07Var, cg9Var);
                if (objM12128g != ap1Var) {
                    obj = objM12128g;
                    qq7Var = (qq7) obj;
                }
            } else {
                cg9Var.f4261l = dg7Var;
                cg9Var.f4262m = str;
                cg9Var.f4263n = t07Var;
                cg9Var.f4264o = z;
                cg9Var.f4267r = 2;
                Object objM12138r = xg1Var.m12138r(dg7Var, str, t07Var, cg9Var);
                if (objM12138r != ap1Var) {
                    obj = objM12138r;
                    qq7Var = (qq7) obj;
                }
            }
            return ap1Var;
        }
        if (i2 == 1) {
            z = cg9Var.f4264o;
            t07Var = cg9Var.f4263n;
            str = cg9Var.f4262m;
            dg7Var = cg9Var.f4261l;
            yy4.m12769w(obj);
            qq7Var = (qq7) obj;
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = cg9Var.f4264o;
            t07Var = cg9Var.f4263n;
            str = cg9Var.f4262m;
            dg7Var = cg9Var.f4261l;
            yy4.m12769w(obj);
            qq7Var = (qq7) obj;
        }
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (id0Var.f14301A || !z14.m12812k(se7Var.f32186i.getValue(), t07Var)) {
            return new nq7(sk5Var);
        }
        i84 i84Var = this.f14553c;
        if (z) {
            i84Var.mo5o(dg7Var == dg7.f6138k ? "artist" : "track", str);
        } else {
            i84Var.mo5o(null, null);
        }
        if (t07Var != null) {
            this.f14556f.mo1154i(new bg7(dg7Var, str, z, t07Var));
        }
        return qq7Var;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00f0 A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:43:0x00df, B:45:0x00f0, B:46:0x00f6, B:48:0x00fa, B:37:0x00b0, B:39:0x00b6, B:40:0x00bd), top: B:74:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f6 A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:43:0x00df, B:45:0x00f0, B:46:0x00f6, B:48:0x00fa, B:37:0x00b0, B:39:0x00b6, B:40:0x00bd), top: B:74:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fa A[Catch: all -> 0x014f, TRY_LEAVE, TryCatch #1 {all -> 0x014f, blocks: (B:43:0x00df, B:45:0x00f0, B:46:0x00f6, B:48:0x00fa, B:37:0x00b0, B:39:0x00b6, B:40:0x00bd), top: B:74:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0120  */
    /* JADX WARN: Code duplicated, block: B:54:0x012d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0130  */
    /* JADX WARN: Code duplicated, block: B:57:0x0137  */
    /* JADX WARN: Code duplicated, block: B:60:0x013e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141 A[Catch: all -> 0x014b, TRY_LEAVE, TryCatch #0 {all -> 0x014b, blocks: (B:15:0x003c, B:52:0x0127, B:58:0x0138, B:61:0x0141, B:20:0x004f), top: B:72:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [vf5] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [vf5] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX INFO: renamed from: x */
    public final Object m5098x(String str, nn1 nn1Var) throws Throwable {
        dg9 dg9Var;
        String str2;
        String str3;
        xf5 xf5Var;
        long j;
        long j2;
        qq7 nq7Var;
        xf5 xf5Var2;
        String str4;
        qq7 qq7Var;
        String str5;
        long j3;
        xf5 xf5Var3;
        qq7 qq7Var2;
        ?? r11;
        ?? r6;
        qq7 qq7Var3;
        ig9 ig9Var = this;
        if (nn1Var instanceof dg9) {
            dg9Var = (dg9) nn1Var;
            int i = dg9Var.f6150s;
            if ((i & Integer.MIN_VALUE) != 0) {
                dg9Var.f6150s = i - Integer.MIN_VALUE;
            } else {
                dg9Var = new dg9(ig9Var, nn1Var);
            }
        } else {
            dg9Var = new dg9(ig9Var, nn1Var);
        }
        dg9 dg9Var2 = dg9Var;
        Object objM5079c = dg9Var2.f6148q;
        int i2 = dg9Var2.f6150s;
        ?? r7 = 2;
        sk5 sk5Var = sk5.f32500i;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                if (i2 == 0) {
                    yy4.m12769w(objM5079c);
                    if (str != null && nl8.m7654p0(str)) {
                        return new nq7(new pk5(400, "Invalid status track", null, null, 12));
                    }
                    id0 id0Var = ig9Var.f14552b;
                    String strM5004m = id0Var.m5004m();
                    if (strM5004m == null) {
                        return new nq7(sk5Var);
                    }
                    long jM5005n = id0Var.m5005n();
                    dg9Var2.f6143l = str;
                    dg9Var2.f6144m = strM5004m;
                    xf5 xf5Var4 = ig9Var.f14563m;
                    dg9Var2.f6145n = xf5Var4;
                    dg9Var2.f6147p = jM5005n;
                    dg9Var2.f6150s = 1;
                    if (xf5Var4.mo11012f(dg9Var2) != ap1Var) {
                        str2 = str;
                        str3 = strM5004m;
                        xf5Var = xf5Var4;
                        j = jM5005n;
                    }
                    return ap1Var;
                }
                if (i2 == 1) {
                    long j4 = dg9Var2.f6147p;
                    xf5 xf5Var5 = dg9Var2.f6145n;
                    String str6 = dg9Var2.f6144m;
                    str2 = dg9Var2.f6143l;
                    yy4.m12769w(objM5079c);
                    xf5Var = xf5Var5;
                    str3 = str6;
                    j = j4;
                } else {
                    if (i2 == 2) {
                        long j5 = dg9Var2.f6147p;
                        xf5 xf5Var6 = dg9Var2.f6145n;
                        str3 = dg9Var2.f6144m;
                        String str7 = dg9Var2.f6143l;
                        yy4.m12769w(objM5079c);
                        str2 = str7;
                        j2 = j5;
                        xf5Var2 = xf5Var6;
                        str4 = str3;
                        qq7Var = (qq7) objM5079c;
                        qo1 qo1Var = dg9Var2.f27540j;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (m5072y(ig9Var, str4, j2)) {
                            if (qq7Var instanceof pq7) {
                                om5 om5Var = om5.f25906j;
                                k86 k86Var = new k86(this, str2, str4, j2, (nn1) null);
                                ig9Var = this;
                                dg9Var2.f6143l = null;
                                dg9Var2.f6144m = str4;
                                dg9Var2.f6145n = xf5Var2;
                                dg9Var2.f6146o = (pq7) qq7Var;
                                dg9Var2.f6147p = j2;
                                dg9Var2.f6150s = 3;
                                objM5079c = e65.m2782O(om5Var, k86Var, dg9Var2);
                                if (objM5079c != ap1Var) {
                                    str5 = str4;
                                    j3 = j2;
                                    xf5Var3 = xf5Var2;
                                    qq7Var2 = qq7Var;
                                }
                                return ap1Var;
                            }
                            r7 = xf5Var2;
                            if (m5072y(ig9Var, str4, j2)) {
                                r11 = r7;
                                nq7Var = qq7Var;
                            } else {
                                nq7Var = new nq7(sk5Var);
                                r6 = r7;
                                r11 = r6;
                            }
                        } else {
                            nq7Var = new nq7(sk5Var);
                            r11 = xf5Var2;
                        }
                        r11.mo11013g(null);
                        return nq7Var;
                    }
                    if (i2 != 3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j3 = dg9Var2.f6147p;
                    qq7Var2 = dg9Var2.f6146o;
                    xf5 xf5Var7 = dg9Var2.f6145n;
                    str5 = dg9Var2.f6144m;
                    yy4.m12769w(objM5079c);
                    xf5Var3 = xf5Var7;
                }
                qq7Var3 = (qq7) objM5079c;
                if (!(qq7Var3 instanceof nq7)) {
                    long j6 = j3;
                    str4 = str5;
                    j2 = j6;
                    qq7Var = qq7Var2;
                    r7 = xf5Var3;
                    if (m5072y(ig9Var, str4, j2)) {
                        r11 = r7;
                        nq7Var = qq7Var;
                    } else {
                        nq7Var = new nq7(sk5Var);
                        r6 = r7;
                    }
                    r11.mo11013g(null);
                    return nq7Var;
                }
                nq7Var = qq7Var3;
                r6 = xf5Var3;
                r11 = r6;
                r11.mo11013g(null);
                return nq7Var;
                if (m5072y(ig9Var, str3, j)) {
                    C0177ep c0177ep = new C0177ep(str2, ig9Var, null, (byte) 26);
                    y19 y19Var = new y19(2, null, (byte) 6);
                    dg9Var2.f6143l = str2;
                    dg9Var2.f6144m = str3;
                    dg9Var2.f6145n = xf5Var;
                    dg9Var2.f6147p = j;
                    dg9Var2.f6150s = 2;
                    objM5079c = ig9Var.m5079c(str3, c0177ep, null, y19Var, dg9Var2);
                    if (objM5079c != ap1Var) {
                        j2 = j;
                        xf5Var2 = xf5Var;
                        str4 = str3;
                        qq7Var = (qq7) objM5079c;
                        qo1 qo1Var2 = dg9Var2.f27540j;
                        qo1Var2.getClass();
                        b04.m782t(qo1Var2);
                        if (m5072y(ig9Var, str4, j2)) {
                            nq7Var = new nq7(sk5Var);
                            r11 = xf5Var2;
                        } else {
                            if (qq7Var instanceof pq7) {
                                om5 om5Var2 = om5.f25906j;
                                k86 k86Var2 = new k86(this, str2, str4, j2, (nn1) null);
                                ig9Var = this;
                                dg9Var2.f6143l = null;
                                dg9Var2.f6144m = str4;
                                dg9Var2.f6145n = xf5Var2;
                                dg9Var2.f6146o = (pq7) qq7Var;
                                dg9Var2.f6147p = j2;
                                dg9Var2.f6150s = 3;
                                objM5079c = e65.m2782O(om5Var2, k86Var2, dg9Var2);
                                if (objM5079c != ap1Var) {
                                    str5 = str4;
                                    j3 = j2;
                                    xf5Var3 = xf5Var2;
                                    qq7Var2 = qq7Var;
                                    qq7Var3 = (qq7) objM5079c;
                                    if (!(qq7Var3 instanceof nq7)) {
                                        nq7Var = qq7Var3;
                                        r6 = xf5Var3;
                                    } else {
                                        long j7 = j3;
                                        str4 = str5;
                                        j2 = j7;
                                        qq7Var = qq7Var2;
                                        r7 = xf5Var3;
                                    }
                                    r11 = r6;
                                }
                            } else {
                                r7 = xf5Var2;
                            }
                            if (m5072y(ig9Var, str4, j2)) {
                                r11 = r7;
                                nq7Var = qq7Var;
                            } else {
                                nq7Var = new nq7(sk5Var);
                                r6 = r7;
                                r11 = r6;
                            }
                        }
                    }
                    return ap1Var;
                }
                nq7Var = new nq7(sk5Var);
                r11 = xf5Var;
                r11.mo11013g(null);
                return nq7Var;
            } catch (Throwable th) {
                th = th;
                r7 = xf5Var;
                r7.mo11013g(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01ff A[Catch: all -> 0x0272, TryCatch #15 {all -> 0x0272, blocks: (B:107:0x01ed, B:109:0x01ff, B:111:0x0207, B:114:0x020f, B:116:0x0213, B:118:0x0223, B:120:0x0240, B:126:0x0263, B:127:0x0268, B:128:0x0269, B:23:0x0067), top: B:149:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0269 A[Catch: all -> 0x0272, TRY_LEAVE, TryCatch #15 {all -> 0x0272, blocks: (B:107:0x01ed, B:109:0x01ff, B:111:0x0207, B:114:0x020f, B:116:0x0213, B:118:0x0223, B:120:0x0240, B:126:0x0263, B:127:0x0268, B:128:0x0269, B:23:0x0067), top: B:149:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x027a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0171  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0285: MOVE (r1 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:646), block:B:142:0x0285 */
    /* JADX WARN: Type inference failed for: r1v0, types: [ig9] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX INFO: renamed from: z */
    public final Object m5099z(String str, boolean z, nn1 nn1Var) throws Throwable {
        eg9 eg9Var;
        Object obj;
        long jM5005n;
        xf5 xf5Var;
        String str2;
        boolean z2;
        String str3;
        Object nq7Var;
        String str4;
        String str5;
        eg9 eg9Var2;
        Object nq7Var2;
        String str6;
        String str7;
        String message;
        xf5 xf5Var2;
        long j;
        boolean z3;
        String str8;
        String str9;
        xf5 xf5Var3;
        ?? r1 = this;
        if (nn1Var instanceof eg9) {
            eg9Var = (eg9) nn1Var;
            int i = eg9Var.f7667t;
            if ((i & Integer.MIN_VALUE) != 0) {
                eg9Var.f7667t = i - Integer.MIN_VALUE;
            } else {
                eg9Var = new eg9(r1, nn1Var);
            }
        } else {
            eg9Var = new eg9(r1, nn1Var);
        }
        eg9 eg9Var3 = eg9Var;
        Object objM10461J1 = eg9Var3.f7665r;
        int i2 = eg9Var3.f7667t;
        sk5 sk5Var = sk5.f32500i;
        id0 id0Var = r1.f14552b;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                switch (i2) {
                    case 0:
                        yy4.m12769w(objM10461J1);
                        if (nl8.m7654p0(str)) {
                            return new nq7(new pk5(400, "Invalid user", null, null, 12));
                        }
                        String strM5004m = id0Var.m5004m();
                        if (strM5004m == null) {
                            return new nq7(sk5Var);
                        }
                        jM5005n = id0Var.m5005n();
                        eg9Var3.f7659l = str;
                        eg9Var3.f7660m = strM5004m;
                        xf5Var = r1.f14562l;
                        eg9Var3.f7661n = xf5Var;
                        eg9Var3.f7663p = z;
                        eg9Var3.f7664q = jM5005n;
                        eg9Var3.f7667t = 1;
                        if (xf5Var.mo11012f(eg9Var3) != ap1Var) {
                            str2 = str;
                            z2 = z;
                            str3 = strM5004m;
                            if (!z14.m12812k(id0Var.m5004m(), str3) && id0Var.m5005n() == jM5005n) {
                                if (r1.m5077a()) {
                                    try {
                                        try {
                                            String strM6760m = ld0.m6760m(id0Var, str3);
                                            tx9 tx9Var = r1.f14551a;
                                            if (z2) {
                                                eg9Var3.f7659l = str2;
                                                eg9Var3.f7660m = str3;
                                                eg9Var3.f7661n = xf5Var;
                                                eg9Var3.f7662o = eg9Var3;
                                                eg9Var3.f7663p = z2;
                                                eg9Var3.f7664q = jM5005n;
                                                eg9Var3.f7667t = 2;
                                                objM10461J1 = tx9Var.m10456I(str2, strM6760m, eg9Var3);
                                                if (objM10461J1 == ap1Var) {
                                                }
                                                str4 = str2;
                                                str5 = str3;
                                                eg9Var2 = eg9Var3;
                                                try {
                                                    nq7Var2 = new pq7((v02) objM10461J1);
                                                } catch (kd0 e) {
                                                    e = e;
                                                    nq7Var2 = new nq7(e.f17620i);
                                                } catch (IOException unused) {
                                                    nq7Var2 = new nq7(qk5.f28926i);
                                                } catch (m48 e2) {
                                                    e = e2;
                                                    message = e.getMessage();
                                                    if (message == null) {
                                                        message = "Unknown serialization error";
                                                    }
                                                    nq7Var2 = new nq7(new rk5(message));
                                                } catch (m58 e3) {
                                                    e = e3;
                                                    v02 v02Var = e.f13224i;
                                                    eg9Var3.f7659l = str4;
                                                    eg9Var3.f7660m = str5;
                                                    eg9Var3.f7661n = xf5Var;
                                                    eg9Var3.f7662o = null;
                                                    eg9Var3.f7663p = z2;
                                                    eg9Var3.f7664q = jM5005n;
                                                    eg9Var3.f7667t = 5;
                                                    objM10461J1 = AbstractC0405kw.m6409a(v02Var, null, eg9Var2);
                                                    if (objM10461J1 != ap1Var) {
                                                        str6 = str5;
                                                        str7 = str4;
                                                        nq7Var2 = new nq7((InterfaceC0518ny) objM10461J1);
                                                        j = jM5005n;
                                                        z3 = z2;
                                                        str8 = str6;
                                                        str9 = str7;
                                                        xf5Var2 = xf5Var;
                                                        long j2 = j;
                                                        qo1 qo1Var = eg9Var3.f27540j;
                                                        qo1Var.getClass();
                                                        b04.m782t(qo1Var);
                                                        if (z14.m12812k(id0Var.m5004m(), str8)) {
                                                            m5077a();
                                                            nq7Var = new nq7(sk5Var);
                                                            xf5Var = xf5Var2;
                                                        } else {
                                                            m5077a();
                                                            nq7Var = new nq7(sk5Var);
                                                            xf5Var = xf5Var2;
                                                        }
                                                        xf5Var.mo11013g(null);
                                                        return nq7Var;
                                                    }
                                                    return ap1Var;
                                                } catch (qa1 e4) {
                                                    e = e4;
                                                    v02 v02Var2 = e.f13224i;
                                                    eg9Var3.f7659l = str4;
                                                    eg9Var3.f7660m = str5;
                                                    eg9Var3.f7661n = xf5Var;
                                                    eg9Var3.f7662o = null;
                                                    eg9Var3.f7663p = z2;
                                                    eg9Var3.f7664q = jM5005n;
                                                    eg9Var3.f7667t = 4;
                                                    objM10461J1 = AbstractC0405kw.m6409a(v02Var2, null, eg9Var2);
                                                    if (objM10461J1 != ap1Var) {
                                                        str6 = str5;
                                                        str7 = str4;
                                                        nq7Var2 = new nq7((InterfaceC0518ny) objM10461J1);
                                                        j = jM5005n;
                                                        z3 = z2;
                                                        str8 = str6;
                                                        str9 = str7;
                                                        xf5Var2 = xf5Var;
                                                        long j3 = j;
                                                        qo1 qo1Var2 = eg9Var3.f27540j;
                                                        qo1Var2.getClass();
                                                        b04.m782t(qo1Var2);
                                                        if (z14.m12812k(id0Var.m5004m(), str8)) {
                                                            m5077a();
                                                            nq7Var = new nq7(sk5Var);
                                                            xf5Var = xf5Var2;
                                                        } else {
                                                            m5077a();
                                                            nq7Var = new nq7(sk5Var);
                                                            xf5Var = xf5Var2;
                                                        }
                                                        xf5Var.mo11013g(null);
                                                        return nq7Var;
                                                    }
                                                    return ap1Var;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    nq7Var2 = new nq7(new tk5(e));
                                                }
                                                xf5Var2 = xf5Var;
                                                j = jM5005n;
                                                z3 = z2;
                                                str8 = str5;
                                                str9 = str4;
                                                long j4 = j;
                                                qo1 qo1Var3 = eg9Var3.f27540j;
                                                qo1Var3.getClass();
                                                b04.m782t(qo1Var3);
                                                if (z14.m12812k(id0Var.m5004m(), str8) || id0Var.m5005n() != j4) {
                                                    m5077a();
                                                    nq7Var = new nq7(sk5Var);
                                                } else if (nq7Var2 instanceof nq7) {
                                                    xf5Var = xf5Var2;
                                                    nq7Var = nq7Var2;
                                                } else {
                                                    if (!(nq7Var2 instanceof pq7)) {
                                                        throw new sf1();
                                                    }
                                                    v02 v02Var3 = (v02) ((pq7) nq7Var2).f27693a;
                                                    if (kg3.m6270E(v02Var3.m10861e())) {
                                                        om5 om5Var = om5.f25906j;
                                                        C0572pe c0572pe = new C0572pe((ig9) r1, str8, j4, str9, z3, (nn1) null);
                                                        eg9Var3.f7659l = null;
                                                        eg9Var3.f7660m = null;
                                                        eg9Var3.f7661n = xf5Var2;
                                                        eg9Var3.f7662o = null;
                                                        eg9Var3.f7663p = z3;
                                                        eg9Var3.f7664q = j4;
                                                        eg9Var3.f7667t = 6;
                                                        objM10461J1 = e65.m2782O(om5Var, c0572pe, eg9Var3);
                                                        if (objM10461J1 != ap1Var) {
                                                            xf5Var3 = xf5Var2;
                                                            nq7Var = (qq7) objM10461J1;
                                                            xf5Var = xf5Var3;
                                                        }
                                                    } else {
                                                        nq7Var = new nq7(new pk5(v02Var3.m10861e().f9762i, v02Var3.m10861e().f9763j, null, null, 12));
                                                    }
                                                }
                                                xf5Var = xf5Var2;
                                                break;
                                            } else {
                                                eg9Var3.f7659l = str2;
                                                eg9Var3.f7660m = str3;
                                                eg9Var3.f7661n = xf5Var;
                                                eg9Var3.f7662o = eg9Var3;
                                                eg9Var3.f7663p = z2;
                                                eg9Var3.f7664q = jM5005n;
                                                eg9Var3.f7667t = 3;
                                                objM10461J1 = tx9Var.m10461J1(str2, strM6760m, eg9Var3);
                                                if (objM10461J1 == ap1Var) {
                                                    break;
                                                } else {
                                                    str4 = str2;
                                                    str5 = str3;
                                                    eg9Var2 = eg9Var3;
                                                    nq7Var2 = new pq7((v02) objM10461J1);
                                                    xf5Var2 = xf5Var;
                                                    j = jM5005n;
                                                    z3 = z2;
                                                    str8 = str5;
                                                    str9 = str4;
                                                    long j5 = j;
                                                    qo1 qo1Var4 = eg9Var3.f27540j;
                                                    qo1Var4.getClass();
                                                    b04.m782t(qo1Var4);
                                                    if (z14.m12812k(id0Var.m5004m(), str8)) {
                                                        m5077a();
                                                        nq7Var = new nq7(sk5Var);
                                                        xf5Var = xf5Var2;
                                                    } else {
                                                        m5077a();
                                                        nq7Var = new nq7(sk5Var);
                                                        xf5Var = xf5Var2;
                                                    }
                                                }
                                            }
                                        } catch (kd0 e6) {
                                            e = e6;
                                            str4 = str2;
                                            str5 = str3;
                                            nq7Var2 = new nq7(e.f17620i);
                                            xf5Var2 = xf5Var;
                                            j = jM5005n;
                                            z3 = z2;
                                            str8 = str5;
                                            str9 = str4;
                                            long j6 = j;
                                            qo1 qo1Var5 = eg9Var3.f27540j;
                                            qo1Var5.getClass();
                                            b04.m782t(qo1Var5);
                                            if (z14.m12812k(id0Var.m5004m(), str8)) {
                                                m5077a();
                                                nq7Var = new nq7(sk5Var);
                                                xf5Var = xf5Var2;
                                            } else {
                                                m5077a();
                                                nq7Var = new nq7(sk5Var);
                                                xf5Var = xf5Var2;
                                            }
                                            xf5Var.mo11013g(null);
                                            return nq7Var;
                                        } catch (IOException unused2) {
                                            str4 = str2;
                                            str5 = str3;
                                            nq7Var2 = new nq7(qk5.f28926i);
                                            xf5Var2 = xf5Var;
                                            j = jM5005n;
                                            z3 = z2;
                                            str8 = str5;
                                            str9 = str4;
                                            long j7 = j;
                                            qo1 qo1Var6 = eg9Var3.f27540j;
                                            qo1Var6.getClass();
                                            b04.m782t(qo1Var6);
                                            if (z14.m12812k(id0Var.m5004m(), str8)) {
                                                m5077a();
                                                nq7Var = new nq7(sk5Var);
                                                xf5Var = xf5Var2;
                                            } else {
                                                m5077a();
                                                nq7Var = new nq7(sk5Var);
                                                xf5Var = xf5Var2;
                                            }
                                            xf5Var.mo11013g(null);
                                            return nq7Var;
                                        } catch (m48 e7) {
                                            e = e7;
                                            str4 = str2;
                                            str5 = str3;
                                            message = e.getMessage();
                                            if (message == null) {
                                                message = "Unknown serialization error";
                                            }
                                            nq7Var2 = new nq7(new rk5(message));
                                            xf5Var2 = xf5Var;
                                            j = jM5005n;
                                            z3 = z2;
                                            str8 = str5;
                                            str9 = str4;
                                            long j8 = j;
                                            qo1 qo1Var7 = eg9Var3.f27540j;
                                            qo1Var7.getClass();
                                            b04.m782t(qo1Var7);
                                            if (z14.m12812k(id0Var.m5004m(), str8)) {
                                                m5077a();
                                                nq7Var = new nq7(sk5Var);
                                                xf5Var = xf5Var2;
                                            } else {
                                                m5077a();
                                                nq7Var = new nq7(sk5Var);
                                                xf5Var = xf5Var2;
                                            }
                                            xf5Var.mo11013g(null);
                                            return nq7Var;
                                        } catch (m58 e8) {
                                            e = e8;
                                            str4 = str2;
                                            str5 = str3;
                                            eg9Var2 = eg9Var3;
                                            v02 v02Var4 = e.f13224i;
                                            eg9Var3.f7659l = str4;
                                            eg9Var3.f7660m = str5;
                                            eg9Var3.f7661n = xf5Var;
                                            eg9Var3.f7662o = null;
                                            eg9Var3.f7663p = z2;
                                            eg9Var3.f7664q = jM5005n;
                                            eg9Var3.f7667t = 5;
                                            objM10461J1 = AbstractC0405kw.m6409a(v02Var4, null, eg9Var2);
                                            if (objM10461J1 != ap1Var) {
                                                str6 = str5;
                                                str7 = str4;
                                                nq7Var2 = new nq7((InterfaceC0518ny) objM10461J1);
                                                j = jM5005n;
                                                z3 = z2;
                                                str8 = str6;
                                                str9 = str7;
                                                xf5Var2 = xf5Var;
                                                long j9 = j;
                                                qo1 qo1Var8 = eg9Var3.f27540j;
                                                qo1Var8.getClass();
                                                b04.m782t(qo1Var8);
                                                if (z14.m12812k(id0Var.m5004m(), str8)) {
                                                    m5077a();
                                                    nq7Var = new nq7(sk5Var);
                                                    xf5Var = xf5Var2;
                                                } else {
                                                    m5077a();
                                                    nq7Var = new nq7(sk5Var);
                                                    xf5Var = xf5Var2;
                                                }
                                                xf5Var.mo11013g(null);
                                                return nq7Var;
                                            }
                                            return ap1Var;
                                        } catch (qa1 e9) {
                                            e = e9;
                                            str4 = str2;
                                            str5 = str3;
                                            eg9Var2 = eg9Var3;
                                            v02 v02Var5 = e.f13224i;
                                            eg9Var3.f7659l = str4;
                                            eg9Var3.f7660m = str5;
                                            eg9Var3.f7661n = xf5Var;
                                            eg9Var3.f7662o = null;
                                            eg9Var3.f7663p = z2;
                                            eg9Var3.f7664q = jM5005n;
                                            eg9Var3.f7667t = 4;
                                            objM10461J1 = AbstractC0405kw.m6409a(v02Var5, null, eg9Var2);
                                            if (objM10461J1 != ap1Var) {
                                                str6 = str5;
                                                str7 = str4;
                                                nq7Var2 = new nq7((InterfaceC0518ny) objM10461J1);
                                                j = jM5005n;
                                                z3 = z2;
                                                str8 = str6;
                                                str9 = str7;
                                                xf5Var2 = xf5Var;
                                                long j10 = j;
                                                qo1 qo1Var9 = eg9Var3.f27540j;
                                                qo1Var9.getClass();
                                                b04.m782t(qo1Var9);
                                                if (z14.m12812k(id0Var.m5004m(), str8)) {
                                                    m5077a();
                                                    nq7Var = new nq7(sk5Var);
                                                    xf5Var = xf5Var2;
                                                } else {
                                                    m5077a();
                                                    nq7Var = new nq7(sk5Var);
                                                    xf5Var = xf5Var2;
                                                }
                                                xf5Var.mo11013g(null);
                                                return nq7Var;
                                            }
                                            return ap1Var;
                                        } catch (Exception e10) {
                                            e = e10;
                                            str4 = str2;
                                            str5 = str3;
                                            nq7Var2 = new nq7(new tk5(e));
                                            xf5Var2 = xf5Var;
                                            j = jM5005n;
                                            z3 = z2;
                                            str8 = str5;
                                            str9 = str4;
                                            long j11 = j;
                                            qo1 qo1Var10 = eg9Var3.f27540j;
                                            qo1Var10.getClass();
                                            b04.m782t(qo1Var10);
                                            if (z14.m12812k(id0Var.m5004m(), str8)) {
                                                m5077a();
                                                nq7Var = new nq7(sk5Var);
                                                xf5Var = xf5Var2;
                                            } else {
                                                m5077a();
                                                nq7Var = new nq7(sk5Var);
                                                xf5Var = xf5Var2;
                                            }
                                            xf5Var.mo11013g(null);
                                            return nq7Var;
                                        }
                                    } catch (CancellationException e11) {
                                        throw e11;
                                    }
                                } else {
                                    nq7Var = new nq7(sk5Var);
                                }
                            }
                            xf5Var.mo11013g(null);
                            return nq7Var;
                        }
                        return ap1Var;
                    case 1:
                        jM5005n = eg9Var3.f7664q;
                        z2 = eg9Var3.f7663p;
                        xf5Var = eg9Var3.f7661n;
                        str3 = eg9Var3.f7660m;
                        str2 = eg9Var3.f7659l;
                        yy4.m12769w(objM10461J1);
                        nq7Var = !z14.m12812k(id0Var.m5004m(), str3) ? new nq7(sk5Var) : new nq7(sk5Var);
                        xf5Var.mo11013g(null);
                        return nq7Var;
                    case 2:
                    case 3:
                        jM5005n = eg9Var3.f7664q;
                        z2 = eg9Var3.f7663p;
                        eg9 eg9Var4 = eg9Var3.f7662o;
                        xf5 xf5Var4 = eg9Var3.f7661n;
                        str5 = eg9Var3.f7660m;
                        str4 = eg9Var3.f7659l;
                        try {
                            try {
                                yy4.m12769w(objM10461J1);
                                eg9Var2 = eg9Var4;
                                xf5Var = xf5Var4;
                                nq7Var2 = new pq7((v02) objM10461J1);
                                break;
                            } catch (CancellationException e12) {
                                throw e12;
                            } catch (kd0 e13) {
                                e = e13;
                                xf5Var = xf5Var4;
                                nq7Var2 = new nq7(e.f17620i);
                                xf5Var2 = xf5Var;
                                j = jM5005n;
                                z3 = z2;
                                str8 = str5;
                                str9 = str4;
                                long j12 = j;
                                qo1 qo1Var11 = eg9Var3.f27540j;
                                qo1Var11.getClass();
                                b04.m782t(qo1Var11);
                                if (z14.m12812k(id0Var.m5004m(), str8)) {
                                    m5077a();
                                    nq7Var = new nq7(sk5Var);
                                    xf5Var = xf5Var2;
                                } else {
                                    m5077a();
                                    nq7Var = new nq7(sk5Var);
                                    xf5Var = xf5Var2;
                                }
                                xf5Var.mo11013g(null);
                                return nq7Var;
                            } catch (IOException unused3) {
                                xf5Var = xf5Var4;
                                nq7Var2 = new nq7(qk5.f28926i);
                                xf5Var2 = xf5Var;
                                j = jM5005n;
                                z3 = z2;
                                str8 = str5;
                                str9 = str4;
                                long j13 = j;
                                qo1 qo1Var12 = eg9Var3.f27540j;
                                qo1Var12.getClass();
                                b04.m782t(qo1Var12);
                                if (z14.m12812k(id0Var.m5004m(), str8)) {
                                    m5077a();
                                    nq7Var = new nq7(sk5Var);
                                    xf5Var = xf5Var2;
                                } else {
                                    m5077a();
                                    nq7Var = new nq7(sk5Var);
                                    xf5Var = xf5Var2;
                                }
                                xf5Var.mo11013g(null);
                                return nq7Var;
                            } catch (m48 e14) {
                                e = e14;
                                xf5Var = xf5Var4;
                                message = e.getMessage();
                                if (message == null) {
                                    message = "Unknown serialization error";
                                }
                                nq7Var2 = new nq7(new rk5(message));
                                xf5Var2 = xf5Var;
                                j = jM5005n;
                                z3 = z2;
                                str8 = str5;
                                str9 = str4;
                                long j14 = j;
                                qo1 qo1Var13 = eg9Var3.f27540j;
                                qo1Var13.getClass();
                                b04.m782t(qo1Var13);
                                if (z14.m12812k(id0Var.m5004m(), str8)) {
                                    m5077a();
                                    nq7Var = new nq7(sk5Var);
                                    xf5Var = xf5Var2;
                                } else {
                                    m5077a();
                                    nq7Var = new nq7(sk5Var);
                                    xf5Var = xf5Var2;
                                }
                                xf5Var.mo11013g(null);
                                return nq7Var;
                            } catch (m58 e15) {
                                e = e15;
                                eg9Var2 = eg9Var4;
                                xf5Var = xf5Var4;
                                v02 v02Var6 = e.f13224i;
                                eg9Var3.f7659l = str4;
                                eg9Var3.f7660m = str5;
                                eg9Var3.f7661n = xf5Var;
                                eg9Var3.f7662o = null;
                                eg9Var3.f7663p = z2;
                                eg9Var3.f7664q = jM5005n;
                                eg9Var3.f7667t = 5;
                                objM10461J1 = AbstractC0405kw.m6409a(v02Var6, null, eg9Var2);
                                if (objM10461J1 != ap1Var) {
                                    str6 = str5;
                                    str7 = str4;
                                    nq7Var2 = new nq7((InterfaceC0518ny) objM10461J1);
                                    j = jM5005n;
                                    z3 = z2;
                                    str8 = str6;
                                    str9 = str7;
                                    xf5Var2 = xf5Var;
                                    long j15 = j;
                                    qo1 qo1Var14 = eg9Var3.f27540j;
                                    qo1Var14.getClass();
                                    b04.m782t(qo1Var14);
                                    if (z14.m12812k(id0Var.m5004m(), str8)) {
                                        m5077a();
                                        nq7Var = new nq7(sk5Var);
                                        xf5Var = xf5Var2;
                                    } else {
                                        m5077a();
                                        nq7Var = new nq7(sk5Var);
                                        xf5Var = xf5Var2;
                                    }
                                    xf5Var.mo11013g(null);
                                    return nq7Var;
                                }
                                return ap1Var;
                            } catch (qa1 e16) {
                                e = e16;
                                eg9Var2 = eg9Var4;
                                xf5Var = xf5Var4;
                                v02 v02Var7 = e.f13224i;
                                eg9Var3.f7659l = str4;
                                eg9Var3.f7660m = str5;
                                eg9Var3.f7661n = xf5Var;
                                eg9Var3.f7662o = null;
                                eg9Var3.f7663p = z2;
                                eg9Var3.f7664q = jM5005n;
                                eg9Var3.f7667t = 4;
                                objM10461J1 = AbstractC0405kw.m6409a(v02Var7, null, eg9Var2);
                                if (objM10461J1 != ap1Var) {
                                    str6 = str5;
                                    str7 = str4;
                                    nq7Var2 = new nq7((InterfaceC0518ny) objM10461J1);
                                    j = jM5005n;
                                    z3 = z2;
                                    str8 = str6;
                                    str9 = str7;
                                    xf5Var2 = xf5Var;
                                    long j16 = j;
                                    qo1 qo1Var15 = eg9Var3.f27540j;
                                    qo1Var15.getClass();
                                    b04.m782t(qo1Var15);
                                    if (z14.m12812k(id0Var.m5004m(), str8)) {
                                        m5077a();
                                        nq7Var = new nq7(sk5Var);
                                        xf5Var = xf5Var2;
                                    } else {
                                        m5077a();
                                        nq7Var = new nq7(sk5Var);
                                        xf5Var = xf5Var2;
                                    }
                                    xf5Var.mo11013g(null);
                                    return nq7Var;
                                }
                                return ap1Var;
                            } catch (Exception e17) {
                                e = e17;
                                xf5Var = xf5Var4;
                                nq7Var2 = new nq7(new tk5(e));
                                xf5Var2 = xf5Var;
                                j = jM5005n;
                                z3 = z2;
                                str8 = str5;
                                str9 = str4;
                                long j17 = j;
                                qo1 qo1Var16 = eg9Var3.f27540j;
                                qo1Var16.getClass();
                                b04.m782t(qo1Var16);
                                if (z14.m12812k(id0Var.m5004m(), str8)) {
                                    m5077a();
                                    nq7Var = new nq7(sk5Var);
                                    xf5Var = xf5Var2;
                                } else {
                                    m5077a();
                                    nq7Var = new nq7(sk5Var);
                                    xf5Var = xf5Var2;
                                }
                                xf5Var.mo11013g(null);
                                return nq7Var;
                            }
                            xf5Var2 = xf5Var;
                            j = jM5005n;
                            z3 = z2;
                            str8 = str5;
                            str9 = str4;
                            long j18 = j;
                            qo1 qo1Var17 = eg9Var3.f27540j;
                            qo1Var17.getClass();
                            b04.m782t(qo1Var17);
                            if (z14.m12812k(id0Var.m5004m(), str8)) {
                                m5077a();
                                nq7Var = new nq7(sk5Var);
                                xf5Var = xf5Var2;
                            } else {
                                m5077a();
                                nq7Var = new nq7(sk5Var);
                                xf5Var = xf5Var2;
                            }
                            xf5Var.mo11013g(null);
                            return nq7Var;
                        } catch (Throwable th) {
                            th = th;
                            r1 = xf5Var4;
                            r1.mo11013g(null);
                            throw th;
                        }
                    case 4:
                        jM5005n = eg9Var3.f7664q;
                        z2 = eg9Var3.f7663p;
                        xf5Var = eg9Var3.f7661n;
                        str6 = eg9Var3.f7660m;
                        str7 = eg9Var3.f7659l;
                        yy4.m12769w(objM10461J1);
                        nq7Var2 = new nq7((InterfaceC0518ny) objM10461J1);
                        j = jM5005n;
                        z3 = z2;
                        str8 = str6;
                        str9 = str7;
                        xf5Var2 = xf5Var;
                        long j19 = j;
                        qo1 qo1Var18 = eg9Var3.f27540j;
                        qo1Var18.getClass();
                        b04.m782t(qo1Var18);
                        if (z14.m12812k(id0Var.m5004m(), str8)) {
                            m5077a();
                            nq7Var = new nq7(sk5Var);
                            xf5Var = xf5Var2;
                        } else {
                            m5077a();
                            nq7Var = new nq7(sk5Var);
                            xf5Var = xf5Var2;
                        }
                        xf5Var.mo11013g(null);
                        return nq7Var;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        jM5005n = eg9Var3.f7664q;
                        z2 = eg9Var3.f7663p;
                        xf5Var = eg9Var3.f7661n;
                        str6 = eg9Var3.f7660m;
                        str7 = eg9Var3.f7659l;
                        yy4.m12769w(objM10461J1);
                        nq7Var2 = new nq7((InterfaceC0518ny) objM10461J1);
                        j = jM5005n;
                        z3 = z2;
                        str8 = str6;
                        str9 = str7;
                        xf5Var2 = xf5Var;
                        long j110 = j;
                        qo1 qo1Var19 = eg9Var3.f27540j;
                        qo1Var19.getClass();
                        b04.m782t(qo1Var19);
                        if (z14.m12812k(id0Var.m5004m(), str8)) {
                            m5077a();
                            nq7Var = new nq7(sk5Var);
                            xf5Var = xf5Var2;
                        } else {
                            m5077a();
                            nq7Var = new nq7(sk5Var);
                            xf5Var = xf5Var2;
                        }
                        xf5Var.mo11013g(null);
                        return nq7Var;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        xf5Var3 = eg9Var3.f7661n;
                        yy4.m12769w(objM10461J1);
                        nq7Var = (qq7) objM10461J1;
                        xf5Var = xf5Var3;
                        xf5Var.mo11013g(null);
                        return nq7Var;
                    default:
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            r1 = obj;
        }
    }
}
