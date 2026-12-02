package p000;

import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xd5 {

    /* JADX INFO: renamed from: a */
    public static final j41 f40150a;

    /* JADX INFO: renamed from: b */
    public static final j41 f40151b;

    static {
        byte[] bArrM10880L = v15.m10880L("\r\n", z81.f43002a);
        f40150a = new j41(bArrM10880L, 0, bArrM10880L.length);
        f40151b = new j41(new byte[]{45, 45});
    }

    /* JADX INFO: renamed from: a */
    public static final void m12092a(ak7 ak7Var, byte[] bArr, byte b) throws IOException {
        int i = ak7Var.f987i;
        if (i >= bArr.length) {
            bf2.m1141l("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
        } else {
            ak7Var.f987i = i + 1;
            bArr[i] = b;
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0189  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a7, code lost:
    
        if (r5.mo3912c(r6) == r11) goto L72;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m12093b(p000.j41 r29, p000.n31 r30, p000.l41 r31, p000.mn3 r32, long r33, p000.pn1 r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.xd5.m12093b(j41, n31, l41, mn3, long, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0076 A[LOOP:0: B:35:0x0074->B:36:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m12094c(n31 n31Var, pn1 pn1Var) throws Throwable {
        vd5 vd5Var;
        Throwable th;
        l81 l81Var;
        dp5 dp5Var;
        ArrayList arrayList;
        char[] cArr;
        int size;
        int i;
        if (pn1Var instanceof vd5) {
            vd5Var = (vd5) pn1Var;
            int i2 = vd5Var.f36894n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vd5Var.f36894n = i2 - Integer.MIN_VALUE;
            } else {
                vd5Var = new vd5(pn1Var);
            }
        } else {
            vd5Var = new vd5(pn1Var);
        }
        Object obj = vd5Var.f36893m;
        int i3 = vd5Var.f36894n;
        if (i3 == 0) {
            yy4.m12769w(obj);
            l81 l81Var2 = new l81();
            try {
                vd5Var.f36892l = l81Var2;
                vd5Var.f36894n = 1;
                Set set = un3.f35916a;
                xs2 xs2Var = new xs2((byte) 1);
                xs2Var.f40830j = 0;
                xs2Var.f40831k = 0;
                Object objM10773c = un3.m10773c(n31Var, l81Var2, xs2Var, vd5Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM10773c == ap1Var) {
                    return ap1Var;
                }
                obj = objM10773c;
                l81Var = l81Var2;
            } catch (Throwable th2) {
                th = th2;
                l81Var = l81Var2;
                dp5Var = l81Var.f19286i;
                arrayList = l81Var.f19287j;
                if (arrayList != null) {
                    l81Var.f19288k = null;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        dp5Var.mo2439Q(arrayList.get(i));
                    }
                } else {
                    cArr = l81Var.f19288k;
                    if (cArr != null) {
                        dp5Var.mo2439Q(cArr);
                    }
                    l81Var.f19288k = null;
                }
                l81Var.f19290m = true;
                l81Var.f19287j = null;
                l81Var.f19289l = null;
                l81Var.f19292o = 0;
                l81Var.f19291n = 0;
                throw th;
            }
        } else {
            if (i3 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l81Var = vd5Var.f36892l;
            try {
                yy4.m12769w(obj);
            } catch (Throwable th3) {
                th = th3;
                dp5Var = l81Var.f19286i;
                arrayList = l81Var.f19287j;
                if (arrayList != null) {
                    l81Var.f19288k = null;
                    size = arrayList.size();
                    while (i < size) {
                        dp5Var.mo2439Q(arrayList.get(i));
                    }
                } else {
                    cArr = l81Var.f19288k;
                    if (cArr != null) {
                        dp5Var.mo2439Q(cArr);
                    }
                    l81Var.f19288k = null;
                }
                l81Var.f19290m = true;
                l81Var.f19287j = null;
                l81Var.f19289l = null;
                l81Var.f19292o = 0;
                l81Var.f19291n = 0;
                throw th;
            }
        }
        mn3 mn3Var = (mn3) obj;
        if (mn3Var != null) {
            return mn3Var;
        }
        throw new EOFException("Failed to parse multipart headers: unexpected end of stream");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m12095d(n31 n31Var, j41 j41Var, pn1 pn1Var) {
        wd5 wd5Var;
        if (pn1Var instanceof wd5) {
            wd5Var = (wd5) pn1Var;
            int i = wd5Var.f38594n;
            if ((i & Integer.MIN_VALUE) != 0) {
                wd5Var.f38594n = i - Integer.MIN_VALUE;
            } else {
                wd5Var = new wd5(pn1Var);
            }
        } else {
            wd5Var = new wd5(pn1Var);
        }
        Object objM7551h0 = wd5Var.f38593m;
        int i2 = wd5Var.f38594n;
        if (i2 == 0) {
            yy4.m12769w(objM7551h0);
            wd5Var.f38592l = j41Var;
            wd5Var.f38594n = 1;
            objM7551h0 = ni0.m7551h0(n31Var, j41Var, wd5Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM7551h0 == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j41Var = wd5Var.f38592l;
            yy4.m12769w(objM7551h0);
        }
        return new Long(((Boolean) objM7551h0).booleanValue() ? j41Var.f15675i.length : 0L);
    }
}
