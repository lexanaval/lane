package p000;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.Base64;
import android.util.Xml;
import com.skiy.lane.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kg3 implements z18 {

    /* JADX INFO: renamed from: K */
    public static pr3 f17830K;

    /* JADX INFO: renamed from: L */
    public static pr3 f17831L;

    /* JADX INFO: renamed from: i */
    public static final C0853wz f17832i = new C0853wz((byte) 0);

    /* JADX INFO: renamed from: j */
    public static final C0853wz f17833j = new C0853wz((byte) 1);

    /* JADX INFO: renamed from: k */
    public static final bh1 f17834k = new bh1(-338795691, false, new C0044b3((byte) 24));

    /* JADX INFO: renamed from: l */
    public static final bh1 f17835l = new bh1(1732700552, false, new lh1((byte) 2));

    /* JADX INFO: renamed from: m */
    public static final bh1 f17836m = new bh1(1538144247, false, new mh1((byte) 26));

    /* JADX INFO: renamed from: n */
    public static final bh1 f17837n = new bh1(-1895568905, false, new mh1((byte) 27));

    /* JADX INFO: renamed from: o */
    public static final bh1 f17838o = new bh1(580713038, false, new mh1((byte) 28));

    /* JADX INFO: renamed from: p */
    public static final bh1 f17839p = new bh1(-570981645, false, new mh1((byte) 29));

    /* JADX INFO: renamed from: q */
    public static final bh1 f17840q = new bh1(-1508906312, false, new nh1((byte) 0));

    /* JADX INFO: renamed from: r */
    public static final bh1 f17841r = new bh1(597241036, false, new lh1((byte) 15));

    /* JADX INFO: renamed from: s */
    public static final bh1 f17842s = new bh1(362780780, false, new lh1((byte) 16));

    /* JADX INFO: renamed from: t */
    public static final bh1 f17843t = new bh1(1333192905, false, new nh1((byte) 1));

    /* JADX INFO: renamed from: u */
    public static final bh1 f17844u = new bh1(-507946050, false, new nh1((byte) 2));

    /* JADX INFO: renamed from: v */
    public static final bh1 f17845v = new bh1(343910643, false, new ph1((byte) 26));

    /* JADX INFO: renamed from: w */
    public static final bh1 f17846w = new bh1(1372020538, false, new ph1((byte) 27));

    /* JADX INFO: renamed from: x */
    public static final C0878xn f17847x = new C0878xn((byte) 6);

    /* JADX INFO: renamed from: y */
    public static final yy6 f17848y = new yy6((byte) 18);

    /* JADX INFO: renamed from: z */
    public static final hh1 f17849z = new hh1((byte) 2);

    /* JADX INFO: renamed from: A */
    public static final long[] f17820A = new long[0];

    /* JADX INFO: renamed from: B */
    public static final l99 f17821B = new l99(new z59((byte) 26), new ei9((byte) 13));

    /* JADX INFO: renamed from: C */
    public static final l99 f17822C = new l99(new z59((byte) 27), new z59((byte) 28));

    /* JADX INFO: renamed from: D */
    public static final l99 f17823D = new l99(new z59((byte) 29), new ei9((byte) 0));

    /* JADX INFO: renamed from: E */
    public static final l99 f17824E = new l99(new ei9((byte) 1), new ei9((byte) 2));

    /* JADX INFO: renamed from: F */
    public static final l99 f17825F = new l99(new ei9((byte) 3), new ei9((byte) 4));

    /* JADX INFO: renamed from: G */
    public static final l99 f17826G = new l99(new ei9((byte) 5), new ei9((byte) 6));

    /* JADX INFO: renamed from: H */
    public static final l99 f17827H = new l99(new ei9((byte) 7), new ei9((byte) 8));

    /* JADX INFO: renamed from: I */
    public static final l99 f17828I = new l99(new ei9((byte) 9), new ei9((byte) 10));

    /* JADX INFO: renamed from: J */
    public static final l99 f17829J = new l99(new ei9((byte) 11), new ei9((byte) 12));

    /* JADX INFO: renamed from: A */
    public static final C0699st m6266A(h38 h38Var) {
        Object objM12116g = h38Var.f12124d.f3627i.m12116g(l38.f19058G);
        if (objM12116g == null) {
            objM12116g = null;
        }
        C0699st c0699st = (C0699st) objM12116g;
        Object objM12116g2 = h38Var.f12124d.f3627i.m12116g(l38.f19054C);
        if (objM12116g2 == null) {
            objM12116g2 = null;
        }
        List list = (List) objM12116g2;
        return c0699st == null ? list != null ? (C0699st) xb1.m12060k0(list) : null : c0699st;
    }

    /* JADX INFO: renamed from: B */
    public static final String m6267B(int i, yi3 yi3Var) {
        yi3Var.getClass();
        return i + ":" + yi3Var.f41909a.f16236a;
    }

    /* JADX INFO: renamed from: C */
    public static final int m6268C(p00 p00Var, Object obj, int i) {
        int i2 = p00Var.f26546k;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iM5451g = j15.m5451g(i2, i, p00Var.f26544i);
            if (iM5451g < 0 || z14.m12812k(obj, p00Var.f26545j[iM5451g])) {
                return iM5451g;
            }
            int i3 = iM5451g + 1;
            while (i3 < i2 && p00Var.f26544i[i3] == i) {
                if (z14.m12812k(obj, p00Var.f26545j[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iM5451g - 1; i4 >= 0 && p00Var.f26544i[i4] == i; i4--) {
                if (z14.m12812k(obj, p00Var.f26545j[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: D */
    public static final boolean m6269D(h38 h38Var, Resources resources) {
        if (C0860x5.m11834C(h38Var)) {
            return false;
        }
        c38 c38Var = h38Var.f12124d;
        if (c38Var.f3629k) {
            return true;
        }
        Object objM12116g = c38Var.f3627i.m12116g(l38.f19071a);
        if (objM12116g == null) {
            objM12116g = null;
        }
        List list = (List) objM12116g;
        return !((list != null ? (String) xb1.m12060k0(list) : null) == null && m6266A(h38Var) == null && m6303z(h38Var, resources) == null && !m6302y(h38Var)) && m6271F(h38Var);
    }

    /* JADX INFO: renamed from: E */
    public static final boolean m6270E(fp3 fp3Var) {
        fp3Var.getClass();
        int i = fp3Var.f9762i;
        return 200 <= i && i < 300;
    }

    /* JADX INFO: renamed from: F */
    public static final boolean m6271F(h38 h38Var) {
        if (!h38Var.m4375n()) {
            List listM4371i = h38Var.m4371i((4 & 1) != 0 ? !h38Var.f12122b : false, (4 & 2) == 0);
            int size = listM4371i.size();
            for (int i = 0; i < size; i++) {
                if (qu4.m8961q((h38) listM4371i.get(i))) {
                }
            }
            te4 te4VarM10252u = h38Var.f12123c.m10252u();
            while (true) {
                if (te4VarM10252u == null) {
                    te4VarM10252u = null;
                    break;
                }
                c38 c38VarM10254w = te4VarM10252u.m10254w();
                if (c38VarM10254w != null && c38VarM10254w.f3629k) {
                    break;
                }
                te4VarM10252u = te4VarM10252u.m10252u();
            }
            return !(te4VarM10252u != null);
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public static final int m6272G(oh4 oh4Var, boolean z) {
        int iMo2397i;
        int iMo2389a;
        if (z) {
            iMo2397i = oh4Var.mo2391c();
            iMo2389a = oh4Var.mo2394f();
        } else {
            iMo2397i = oh4Var.mo2397i();
            iMo2389a = oh4Var.mo2389a();
        }
        return iMo2389a + iMo2397i;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x011e A[Catch: all -> 0x0158, TryCatch #3 {all -> 0x0158, blocks: (B:65:0x011a, B:67:0x011e, B:69:0x0122, B:71:0x012b, B:73:0x0131, B:76:0x0137, B:81:0x0145, B:79:0x013e, B:82:0x014d, B:83:0x0151), top: B:151:0x011a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0122 A[Catch: all -> 0x0158, TryCatch #3 {all -> 0x0158, blocks: (B:65:0x011a, B:67:0x011e, B:69:0x0122, B:71:0x012b, B:73:0x0131, B:76:0x0137, B:81:0x0145, B:79:0x013e, B:82:0x014d, B:83:0x0151), top: B:151:0x011a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x014d A[Catch: all -> 0x0158, TryCatch #3 {all -> 0x0158, blocks: (B:65:0x011a, B:67:0x011e, B:69:0x0122, B:71:0x012b, B:73:0x0131, B:76:0x0137, B:81:0x0145, B:79:0x013e, B:82:0x014d, B:83:0x0151), top: B:151:0x011a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0151 A[Catch: all -> 0x0158, TRY_LEAVE, TryCatch #3 {all -> 0x0158, blocks: (B:65:0x011a, B:67:0x011e, B:69:0x0122, B:71:0x012b, B:73:0x0131, B:76:0x0137, B:81:0x0145, B:79:0x013e, B:82:0x014d, B:83:0x0151), top: B:151:0x011a, inners: #4 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX INFO: renamed from: I */
    public static c13 m6273I(XmlResourceParser xmlResourceParser, Resources resources) {
        int next;
        int i;
        ?? r4;
        long j;
        Throwable th;
        ?? r5;
        ExecutorService executorService;
        boolean zIsTerminated;
        boolean zIsTerminated2;
        TimeUnit timeUnit = TimeUnit.DAYS;
        do {
            next = xmlResourceParser.next();
            int i2 = 2;
            if (next == 2) {
                xmlResourceParser.require(2, null, "font-family");
                if (!xmlResourceParser.getName().equals("font-family")) {
                    m6277N(xmlResourceParser);
                    return null;
                }
                TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), vd7.f36913b);
                int i3 = 0;
                String string = typedArrayObtainAttributes.getString(0);
                String string2 = typedArrayObtainAttributes.getString(5);
                String string3 = typedArrayObtainAttributes.getString(6);
                String string4 = typedArrayObtainAttributes.getString(2);
                int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
                int i4 = 3;
                int integer = typedArrayObtainAttributes.getInteger(3, 1);
                int integer2 = typedArrayObtainAttributes.getInteger(4, 500);
                String string5 = typedArrayObtainAttributes.getString(7);
                typedArrayObtainAttributes.recycle();
                if (string == null || string2 == null) {
                    ArrayList arrayList = new ArrayList();
                    while (xmlResourceParser.next() != 3) {
                        if (xmlResourceParser.getEventType() == 2) {
                            if (xmlResourceParser.getName().equals("font")) {
                                TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), vd7.f36914c);
                                int i5 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                                boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                                int i6 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                                String string6 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                                int i7 = typedArrayObtainAttributes2.getInt(i6, 0);
                                int i8 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                                int resourceId2 = typedArrayObtainAttributes2.getResourceId(i8, 0);
                                String string7 = typedArrayObtainAttributes2.getString(i8);
                                typedArrayObtainAttributes2.recycle();
                                while (xmlResourceParser.next() != 3) {
                                    m6277N(xmlResourceParser);
                                }
                                arrayList.add(new e13(i5, i7, resourceId2, string7, string6, z));
                            } else {
                                m6277N(xmlResourceParser);
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    return new d13((e13[]) arrayList.toArray(new e13[0]));
                }
                List listM6274K = m6274K(resources, resourceId);
                ArrayList arrayList2 = new ArrayList();
                while (xmlResourceParser.next() != i4) {
                    if (xmlResourceParser.getEventType() == i2) {
                        if (xmlResourceParser.getName().equals("fallback")) {
                            TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), vd7.f36915d);
                            int i9 = integer;
                            try {
                                String string8 = typedArrayObtainAttributes3.getString(i3);
                                String string9 = typedArrayObtainAttributes3.getString(1);
                                String string10 = typedArrayObtainAttributes3.getString(i2);
                                if (string8 == null) {
                                    r4 = typedArrayObtainAttributes3;
                                    j = 1;
                                    throw new XmlPullParserException("query attribute must be set in fallback element");
                                }
                                while (xmlResourceParser.next() != 3) {
                                    try {
                                        m6277N(xmlResourceParser);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r5 = typedArrayObtainAttributes3;
                                        j = 1;
                                    }
                                }
                                try {
                                    r4 = typedArrayObtainAttributes3;
                                    i = i9;
                                    j = 1;
                                    try {
                                        u03 u03Var = new u03(string, string2, string8, listM6274K, string9, string10);
                                        if (r4 instanceof AutoCloseable) {
                                            ((AutoCloseable) r4).close();
                                        } else if (r4 instanceof ExecutorService) {
                                            ExecutorService executorService2 = (ExecutorService) r4;
                                            if (executorService2 != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService2.isTerminated())) {
                                                executorService2.shutdown();
                                                boolean z2 = false;
                                                while (!zIsTerminated2) {
                                                    try {
                                                        zIsTerminated2 = executorService2.awaitTermination(1L, timeUnit);
                                                    } catch (InterruptedException unused) {
                                                        if (!z2) {
                                                            executorService2.shutdownNow();
                                                            z2 = true;
                                                        }
                                                    }
                                                }
                                                if (z2) {
                                                    Thread.currentThread().interrupt();
                                                }
                                            }
                                        } else {
                                            r4.recycle();
                                        }
                                        arrayList2.add(u03Var);
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    r4 = typedArrayObtainAttributes3;
                                    j = 1;
                                    th = th;
                                    r5 = r4;
                                    if (r5 != 0) {
                                        throw th;
                                    }
                                    try {
                                        if (!(r5 instanceof AutoCloseable)) {
                                            ((AutoCloseable) r5).close();
                                            throw th;
                                        }
                                        if (r5 instanceof ExecutorService) {
                                            r5.recycle();
                                            throw th;
                                        }
                                        executorService = (ExecutorService) r5;
                                        if (executorService != ForkJoinPool.commonPool()) {
                                            throw th;
                                        }
                                        throw th;
                                    } catch (Throwable th5) {
                                        th.addSuppressed(th5);
                                        throw th;
                                    }
                                }
                                th = th3;
                            } catch (Throwable th6) {
                                th = th6;
                                r4 = typedArrayObtainAttributes3;
                            }
                            th = th;
                            r5 = r4;
                            if (r5 != 0) {
                                throw th;
                            }
                            if (!(r5 instanceof AutoCloseable)) {
                                ((AutoCloseable) r5).close();
                                throw th;
                            }
                            if (r5 instanceof ExecutorService) {
                                r5.recycle();
                                throw th;
                            }
                            executorService = (ExecutorService) r5;
                            if (executorService != ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                                throw th;
                            }
                            executorService.shutdown();
                            boolean z3 = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(j, timeUnit);
                                } catch (InterruptedException unused2) {
                                    if (!z3) {
                                        executorService.shutdownNow();
                                        z3 = true;
                                    }
                                }
                            }
                            if (!z3) {
                                throw th;
                            }
                            Thread.currentThread().interrupt();
                            throw th;
                        }
                        i = integer;
                        m6277N(xmlResourceParser);
                        integer = i;
                        integer2 = integer2;
                        string5 = string5;
                        i2 = 2;
                        i3 = 0;
                        i4 = 3;
                    }
                }
                int i10 = integer2;
                String str = string5;
                int i11 = integer;
                if (!arrayList2.isEmpty()) {
                    return new f13(arrayList2, i11, i10, str);
                }
                if (string3 == null) {
                    fr2.m3618q("The provider font XML requires query attribute or fallback children.");
                    return null;
                }
                arrayList2.add(new u03(string, string2, string3, listM6274K, null, null));
                if (string4 != null) {
                    arrayList2.add(new u03(string, string2, string4, listM6274K, null, null));
                }
                return new f13(arrayList2, i11, i10, str);
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: renamed from: K */
    public static List m6274K(Resources resources, int i) {
        if (i == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: L */
    public static dl5 m6275L(ue7 ue7Var) {
        int i = Integer.parseInt(ue7Var.m10710w(Long.MAX_VALUE));
        long j = Long.parseLong(ue7Var.m10710w(Long.MAX_VALUE));
        long j2 = Long.parseLong(ue7Var.m10710w(Long.MAX_VALUE));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = Integer.parseInt(ue7Var.m10710w(Long.MAX_VALUE));
        for (int i3 = 0; i3 < i2; i3++) {
            String strM10710w = ue7Var.m10710w(Long.MAX_VALUE);
            int iM7651m0 = nl8.m7651m0(strM10710w, ':', 0, 6);
            if (iM7651m0 == -1) {
                fr2.m3611j("Unexpected header: ".concat(strM10710w));
                return null;
            }
            String string = nl8.m7639L0(strM10710w.substring(0, iM7651m0)).toString();
            String strSubstring = strM10710w.substring(iM7651m0 + 1);
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object arrayList = linkedHashMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lowerCase, arrayList);
            }
            ((List) arrayList).add(strSubstring);
        }
        return new dl5(i, j, j2, new bl5(s05.m9497L(linkedHashMap)), null, null);
    }

    /* JADX INFO: renamed from: M */
    public static final long m6276M(float f, long j) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j >> 32)) - f);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j & 4294967295L)) - f);
        return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: N */
    public static void m6277N(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [iv0, pe7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX INFO: renamed from: O */
    public static final ArrayList m6278O(fc8 fc8Var, int i, Integer num) {
        ?? pe7Var = new pe7(fc8Var);
        i = fc8Var.m3402q(i);
        e93 e93VarM3386a = fc8Var.m3386a(i);
        while (i >= 0) {
            pe7Var.m5303o1(fc8Var.m3394i(i), fc8Var.m3396k(i) ? fc8Var.m3401p(fc8Var.f9200b, i) : ti1.f33974a, fc8Var.f9199a.m4017i(i), num);
            if (i >= 0) {
                e93 e93Var = e93VarM3386a;
                e93VarM3386a = fc8Var.m3386a(i);
                i = fc8Var.m3402q(i);
                num = e93Var;
            } else {
                num = e93VarM3386a;
            }
        }
        return (ArrayList) pe7Var.f15247i;
    }

    /* JADX INFO: renamed from: P */
    public static final CharSequence m6279P(CharSequence charSequence) {
        if (charSequence.length() <= 5000) {
            return charSequence;
        }
        return (Character.isHighSurrogate(charSequence.charAt(4999)) && Character.isLowSurrogate(charSequence.charAt(5000))) ? nl8.m7636I0(charSequence, 4999) : nl8.m7636I0(charSequence, 5000);
    }

    /* JADX INFO: renamed from: Q */
    public static final List m6280Q(int i, int i2, ArrayList arrayList, List list) {
        if (arrayList.isEmpty()) {
            return wn2.f38991i;
        }
        ArrayList arrayList2 = new ArrayList(list);
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            oh4 oh4Var = (oh4) arrayList.get(i3);
            int index = oh4Var.getIndex();
            if (i <= index && index <= i2) {
                arrayList2.add(oh4Var);
            }
        }
        ac1.m224X(arrayList2, f17847x);
        return arrayList2;
    }

    /* JADX INFO: renamed from: R */
    public static void m6281R(dl5 dl5Var, te7 te7Var) {
        te7Var.m10271l(dl5Var.f6335a);
        te7Var.writeByte(10);
        te7Var.m10271l(dl5Var.f6336b);
        te7Var.writeByte(10);
        te7Var.m10271l(dl5Var.f6337c);
        te7Var.writeByte(10);
        Set<Map.Entry> setEntrySet = dl5Var.f6338d.f2916a.entrySet();
        Iterator it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        te7Var.m10271l(size);
        te7Var.writeByte(10);
        for (Map.Entry entry : setEntrySet) {
            for (String str : (List) entry.getValue()) {
                te7Var.mo4819D((String) entry.getKey());
                te7Var.mo4819D(":");
                te7Var.mo4819D(str);
                te7Var.writeByte(10);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m6282e(w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, float f, C0120d4 c0120d4, k93 k93Var, int i) {
        C0120d4 c0120d5;
        int i2;
        C0120d4 c0120d6;
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        k93Var.m6067d0(1948330375);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6074h(w73Var2) ? 32 : 16) | (k93Var.m6074h(w73Var3) ? 256 : 128) | (k93Var.m6074h(w73Var4) ? 2048 : 1024) | (k93Var.m6064c(f) ? 16384 : 8192) | 65536;
        if (k93Var.m6053T(i3 & 1, (74899 & i3) != 74898)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-458753);
                    c0120d6 = (C0120d4) x11.m11772I(fk7.m3566a(C0120d4.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                }
            } else {
                k93Var.m6056W();
                i2 = i3 & (-458753);
                c0120d6 = c0120d4;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(c0120d6.f5483j, k93Var, 0);
            boolean zM6074h = k93Var.m6074h(c0120d6);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6074h || objM6051Q == c0769up) {
                objM6051Q = new m41(c0120d6, (byte) 4);
                k93Var.m6083l0(objM6051Q);
            }
            fy5.m3817f(c0120d6, null, (y73) objM6051Q, k93Var, 8);
            C0932z3 c0932z3 = (C0932z3) ef5VarM3832u.getValue();
            boolean zM6074h2 = k93Var.m6074h(c0120d6);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q2 == c0769up) {
                C0673s3 c0673s3 = new C0673s3(0, c0120d6, C0120d4.class, "load", "load()V", 0, (byte) 0);
                k93Var.m6083l0(c0673s3);
                objM6051Q2 = c0673s3;
            }
            int i4 = i2 << 3;
            int i5 = i2 << 6;
            AbstractC0895y3.m12428a(c0932z3, w73Var, (w73) ((x83) objM6051Q2), w73Var2, w73Var3, f, null, null, w73Var4, k93Var, C0932z3.f42774d | (i4 & 112) | (i5 & 7168) | (i5 & 57344) | (i4 & 458752) | ((i2 << 15) & 234881024));
            c0120d5 = c0120d6;
        } else {
            k93Var.m6056W();
            c0120d5 = c0120d4;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0635r3(w73Var, w73Var2, w73Var3, w73Var4, f, c0120d5, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m6283f(w73 w73Var, float f, d52 d52Var, c82 c82Var, ly6 ly6Var, k93 k93Var, int i) {
        d52 d52Var2;
        c82 c82Var2;
        ly6 ly6Var2;
        c82 c82Var3;
        ly6 ly6Var3;
        int i2;
        d52 d52Var3;
        Object obj;
        Object obj2;
        ly6 ly6Var4;
        ef5 ef5Var;
        c82 c82Var4;
        w73Var.getClass();
        k93Var.m6067d0(-142133605);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | 9344;
        if (k93Var.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            k93Var.m6058Y();
            int i4 = i & 1;
            Object obj3 = ti1.f33974a;
            if (i4 == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                d52 d52Var4 = (d52) x11.m11772I(fk7.m3566a(d52.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == obj3) {
                    objM6051Q = ov6.m8183k(c82.class, qx7VarM1626a, null, null, k93Var);
                }
                c82Var3 = (c82) objM6051Q;
                qx7 qx7VarM1626a2 = c84.m1626a(k93Var);
                boolean zM6070f2 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a2);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6070f2 || objM6051Q2 == obj3) {
                    objM6051Q2 = ov6.m8183k(ly6.class, qx7VarM1626a2, null, null, k93Var);
                }
                ly6Var3 = (ly6) objM6051Q2;
                i2 = i3 & (-65409);
                d52Var3 = d52Var4;
            } else {
                k93Var.m6056W();
                i2 = i3 & (-65409);
                d52Var3 = d52Var;
                c82Var3 = c82Var;
                ly6Var3 = ly6Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(d52Var3.f5528d, k93Var, 0);
            ef5 ef5VarM3832u2 = fy5.m3832u(c82Var3.f3844J, k93Var, 0);
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj3) {
                objM6051Q3 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q3);
            }
            ef5 ef5Var2 = (ef5) objM6051Q3;
            Object objM6051Q4 = k93Var.m6051Q();
            if (objM6051Q4 == obj3) {
                objM6051Q4 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q4);
            }
            ef5 ef5Var3 = (ef5) objM6051Q4;
            Object objM6051Q5 = k93Var.m6051Q();
            if (objM6051Q5 == obj3) {
                objM6051Q5 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q5);
            }
            Object obj4 = (zo1) objM6051Q5;
            Object objM8835D = qp4.m8835D(k93Var);
            boolean zM6074h = k93Var.m6074h(d52Var3);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6074h || objM6051Q6 == obj3) {
                objM6051Q6 = new C0935z6(d52Var3, null, (byte) 9);
                k93Var.m6083l0(objM6051Q6);
            }
            ni0.m7556k((m83) objM6051Q6, k93Var, d52Var3);
            b52 b52Var = (b52) ef5VarM3832u.getValue();
            boolean zM6074h2 = k93Var.m6074h(d52Var3);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q7 == obj3) {
                obj = objM8835D;
                obj2 = obj4;
                objM6051Q7 = new C0557p(1, d52Var3, d52.class, "setPreferredOrigin", "setPreferredOrigin(Ljava/lang/String;)V", 0, (byte) 28);
                k93Var.m6083l0(objM6051Q7);
            } else {
                obj2 = obj4;
                obj = objM8835D;
            }
            w83 w83Var = (x83) objM6051Q7;
            boolean zM6074h3 = k93Var.m6074h(d52Var3);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q8 == obj3) {
                Object e60Var = new e60(0, d52Var3, d52.class, "retry", "retry()V", 0, (byte) 16);
                k93Var.m6083l0(e60Var);
                objM6051Q8 = e60Var;
            }
            w83 w83Var2 = (x83) objM6051Q8;
            boolean zM6074h4 = k93Var.m6074h(ly6Var3);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6074h4 || objM6051Q9 == obj3) {
                ly6 ly6Var5 = ly6Var3;
                objM6051Q9 = new e60(0, ly6Var5, ly6.class, "showPreview", "showPreview()V", 0, (byte) 17);
                ly6Var4 = ly6Var5;
                k93Var.m6083l0(objM6051Q9);
            } else {
                ly6Var4 = ly6Var3;
            }
            w83 w83Var3 = (x83) objM6051Q9;
            boolean z = ((Boolean) ef5Var3.getValue()).booleanValue() || ((d82) ef5VarM3832u2.getValue()).f5650b;
            String str = (String) ef5Var2.getValue();
            y73 y73Var = (y73) w83Var;
            w73 w73Var2 = (w73) w83Var2;
            boolean zM6070f3 = k93Var.m6070f(ef5VarM3832u2) | k93Var.m6074h(obj2) | k93Var.m6074h(c82Var3);
            int i5 = i2;
            Object objM6051Q10 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q10 == obj3) {
                ef5Var = ef5Var2;
                objM6051Q10 = new C0656rn(obj2, ef5Var3, ef5VarM3832u2, ef5Var, c82Var3, (byte) 2);
                k93Var.m6083l0(objM6051Q10);
            } else {
                ef5Var = ef5Var2;
            }
            w73 w73Var3 = (w73) objM6051Q10;
            boolean zM6074h5 = k93Var.m6074h(obj2) | k93Var.m6074h(c82Var3) | k93Var.m6070f(obj);
            Object objM6051Q11 = k93Var.m6051Q();
            if (zM6074h5 || objM6051Q11 == obj3) {
                c82Var4 = c82Var3;
                objM6051Q11 = new C0533oc(obj2, (Object) c82Var4, obj, ef5Var, (byte) 12);
                k93Var.m6083l0(objM6051Q11);
            } else {
                c82Var4 = c82Var3;
            }
            int i6 = i5 << 9;
            a52.m125d(b52Var, y73Var, w73Var2, w73Var, f, null, null, w73Var3, (w73) objM6051Q11, z, str, (w73) w83Var3, k93Var, 8 | (i6 & 7168) | (i6 & 57344));
            d52Var2 = d52Var3;
            c82Var2 = c82Var4;
            ly6Var2 = ly6Var4;
        } else {
            k93Var.m6056W();
            d52Var2 = d52Var;
            c82Var2 = c82Var;
            ly6Var2 = ly6Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new w42(w73Var, f, d52Var2, c82Var2, ly6Var2, i);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m6284g(el2 el2Var, t07 t07Var, fh2 fh2Var, j07 j07Var, boolean z, boolean z2, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, k93 k93Var, int i) {
        int i2;
        w73 w73Var5;
        w73 w73Var6;
        w73 w73Var7;
        w73 w73Var8;
        boolean z3;
        el2 el2Var2 = el2Var;
        t07 t07Var2 = t07Var;
        k93 k93Var2 = k93Var;
        el2Var2.getClass();
        t07Var2.getClass();
        fh2Var.getClass();
        j07Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        k93Var2.m6067d0(1768850946);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(el2Var2) : k93Var2.m6074h(el2Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var2.m6070f(t07Var2) : k93Var2.m6074h(t07Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? k93Var2.m6070f(fh2Var) : k93Var2.m6074h(fh2Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? k93Var2.m6070f(j07Var) : k93Var2.m6074h(j07Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6072g(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var2.m6072g(z2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            w73Var5 = w73Var;
            i2 |= k93Var2.m6074h(w73Var5) ? 1048576 : 524288;
        } else {
            w73Var5 = w73Var;
        }
        if ((12582912 & i) == 0) {
            w73Var6 = w73Var2;
            i2 |= k93Var2.m6074h(w73Var6) ? 8388608 : 4194304;
        } else {
            w73Var6 = w73Var2;
        }
        if ((100663296 & i) == 0) {
            w73Var7 = w73Var3;
            i2 |= k93Var2.m6074h(w73Var7) ? 67108864 : 33554432;
        } else {
            w73Var7 = w73Var3;
        }
        if ((805306368 & i) == 0) {
            w73Var8 = w73Var4;
            i2 |= k93Var2.m6074h(w73Var8) ? 536870912 : 268435456;
        } else {
            w73Var8 = w73Var4;
        }
        int i3 = i2;
        if (!k93Var2.m6053T(i3 & 1, (i3 & 306783379) != 306783378)) {
            k93Var2.m6056W();
        } else {
            if (z) {
                k93Var2.m6065c0(885106264);
                oi8 oi8Var = oi8.f25508f;
                lk2.m6864b(fh2Var, w73Var5, w73Var7, null, j07Var.f15473g, k93Var2, ((i3 >> 18) & 896) | ((i3 >> 6) & 14) | ((i3 >> 15) & 112));
                k93Var2.m6090p(false);
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new ph2(el2Var2, t07Var2, fh2Var, j07Var, z, z2, w73Var, w73Var6, w73Var3, w73Var8, i, (byte) 0);
                    return;
                }
                return;
            }
            k93Var2.m6065c0(885206208);
            k93Var2.m6090p(false);
            sh2 sh2Var = fh2Var.f9421a;
            k93Var2.m6061a0(-941273708, k93Var2.m6042H(k93Var2.m6042H(k93Var2.m6042H(t07Var2, Integer.valueOf(sh2Var.f32274d)), sh2Var.f32272b), sh2Var.f32273c));
            Object[] objArr = new Object[0];
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new td2((byte) 15);
                k93Var2.m6083l0(objM6051Q);
            }
            iy5 iy5Var = (iy5) cp4.m2007N(objArr, (w73) objM6051Q, k93Var2, 48);
            int i4 = i3 & 14;
            int i5 = i3 & 112;
            boolean zM6070f = k93Var2.m6070f(iy5Var) | ((i3 & 458752) == 131072) | (i4 == 4 || ((i3 & 8) != 0 && k93Var2.m6074h(el2Var2))) | (i5 == 32 || ((i3 & 64) != 0 && k93Var2.m6074h(t07Var2))) | k93Var2.m6074h(sh2Var);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (zM6070f || objM6051Q2 == c0769up) {
                r72 r72Var = new r72(z2, el2Var2, t07Var2, sh2Var, iy5Var, (nn1) null);
                el2Var2 = el2Var2;
                t07Var2 = t07Var2;
                k93Var2.m6083l0(r72Var);
                objM6051Q2 = r72Var;
            }
            ef5 ef5VarM11208v = vz4.m11208v((m83) objM6051Q2, k93Var2, null);
            ob5 ob5VarM11969p = C0863x8.m11969p(ob8.m7960d(lb5.f19503i, 1.0f), bc1.f2448b, e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11969p);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            Long l = (Long) ef5VarM11208v.getValue();
            if (l == null) {
                k93Var2.m6065c0(-492741263);
                k93Var2.m6090p(false);
                z3 = true;
            } else {
                k93Var2.m6065c0(-492741262);
                long jLongValue = l.longValue();
                ak2 ak2Var = fh2Var.f9422b;
                Long l2 = ak2Var.f959a;
                Map map = ak2Var.f964f;
                boolean zM6070f2 = k93Var2.m6070f(iy5Var) | (i4 == 4 || ((i3 & 8) != 0 && k93Var2.m6074h(el2Var2))) | (i5 == 32 || ((i3 & 64) != 0 && k93Var2.m6074h(t07Var2))) | k93Var2.m6074h(sh2Var);
                Object objM6051Q3 = k93Var2.m6051Q();
                if (zM6070f2 || objM6051Q3 == c0769up) {
                    d20 d20Var = new d20(el2Var2, t07Var2, sh2Var, iy5Var, (byte) 8);
                    sh2Var = sh2Var;
                    k93Var2.m6083l0(d20Var);
                    objM6051Q3 = d20Var;
                }
                rh2 rh2Var = sh2.Companion;
                z3 = true;
                r00.m9077b(sh2Var, w73Var, w73Var2, null, jLongValue, l2, map, t07Var, j07Var, w73Var4, (m83) objM6051Q3, k93Var2, ((i3 >> 15) & 1008) | ((i3 << 18) & 29360128) | (j07.f15466m << 24) | ((i3 << 15) & 234881024) | (i3 & 1879048192));
                k93Var2 = k93Var2;
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(z3);
            k93Var2.m6090p(false);
        }
        hj7 hj7VarM6095u2 = k93Var2.m6095u();
        if (hj7VarM6095u2 != null) {
            hj7VarM6095u2.f12920d = new ph2(el2Var, t07Var, fh2Var, j07Var, z, z2, w73Var, w73Var2, w73Var3, w73Var4, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m6285h(String str, y73 y73Var, boolean z, if4 if4Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-1824104328);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6070f(if4Var) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            long j = bc1.f2451e;
            lx8 lx8Var = new lx8(j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0, 0, 0L, null, 16777180);
            te8 te8Var = new te8(j);
            ob5 ob5VarM6292o = m6292o(C0863x8.m11969p(e72.m2814h(ob8.m7966j(ob8.m7962f(if4Var, 1.0f), 56.0f, 0.0f, 2), ot7.m8136b(30.0f)), tb1.f33636c, e65.f7205r), 0.7f, bc1.m1005c(0.1f, j), ot7.m8136b(30.0f));
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new q24((byte) 1);
                k93Var.m6083l0(objM6051Q);
            }
            gw0.m4313b(str, y73Var, e38.m2744b(ob5VarM6292o, false, (y73) objM6051Q), z, lx8Var, null, null, true, 0, 0, null, null, null, te8Var, e72.m2831y(-1597589989, new C0793vc(str, (byte) 10), k93Var), k93Var, (i2 & 14) | 100663296 | (i2 & 112) | ((i2 << 3) & 7168), 221184, 16080);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0608qd((byte) 2, i, str, y73Var, if4Var, z);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m6286i(List list, yi4 yi4Var, String str, String str2, boolean z, k93 k93Var, int i) {
        Object[] objArr;
        list.getClass();
        yi4Var.getClass();
        k93Var.m6067d0(-409456086);
        int i2 = i | (k93Var.m6070f(list) ? 4 : 2) | (k93Var.m6070f(yi4Var) ? 32 : 16) | (k93Var.m6070f(str) ? 256 : 128) | (k93Var.m6070f(str2) ? 2048 : 1024) | (k93Var.m6072g(z) ? 16384 : 8192);
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            Context context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
            ff7 ff7VarM217a = ab8.m217a(context);
            e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            qn4 qn4VarMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
            ef5 ef5VarM11127m = vv6.m11127m(qn4VarMo1185g, k93Var);
            int i3 = i2 & 14;
            ef5 ef5VarM4851u = i15.m4851u(list, k93Var);
            boolean z2 = i3 == 4;
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (z2 || objM6051Q == obj) {
                ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                int i4 = 0;
                for (Object obj2 : list) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        zl5.m13018R();
                        throw null;
                    }
                    arrayList.add(new ox5(m6267B(i4, (yi3) obj2), Integer.valueOf(i4)));
                    i4 = i5;
                }
                objM6051Q = s05.m9496K(arrayList);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5VarM4851u2 = i15.m4851u((Map) objM6051Q, k93Var);
            int i6 = i2 & 896;
            int i7 = i2 & 7168;
            boolean zM6070f = k93Var.m6070f(ff7VarM217a) | (i6 == 256) | (i7 == 2048) | k93Var.m6070f(e42Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj) {
                objM6051Q2 = new LinkedHashSet();
                k93Var.m6083l0(objM6051Q2);
            }
            LinkedHashSet linkedHashSet = (LinkedHashSet) objM6051Q2;
            Object[] objArr2 = {context, ff7VarM217a, yi4Var, str, str2, e42Var, Boolean.valueOf(z), qn4VarMo1185g, (en4) ef5VarM11127m.getValue()};
            boolean zM6070f2 = ((i2 & 57344) == 16384) | k93Var.m6070f(ef5VarM11127m) | (i6 == 256) | (i7 == 2048) | ((i2 & 112) == 32) | k93Var.m6070f(ef5VarM4851u2) | k93Var.m6070f(ef5VarM4851u) | k93Var.m6074h(linkedHashSet) | k93Var.m6074h(context) | k93Var.m6070f(e42Var) | k93Var.m6074h(ff7VarM217a);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == obj) {
                objArr = objArr2;
                Object jg3Var = new jg3(z, str, str2, ef5VarM11127m, yi4Var, ef5VarM4851u2, ef5VarM4851u, linkedHashSet, context, e42Var, ff7VarM217a, null);
                k93Var.m6083l0(jg3Var);
                objM6051Q3 = jg3Var;
            } else {
                objArr = objArr2;
            }
            ni0.m7562n(objArr, (m83) objM6051Q3, k93Var);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new gg3(list, yi4Var, str, str2, z, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m6287j(List list, long j, k93 k93Var, int i) {
        k93 k93Var2;
        k93 k93Var3;
        lb5 lb5Var;
        int i2;
        boolean z;
        k93 k93Var4 = k93Var;
        nk3 nk3Var = e65.f7205r;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        k93Var4.m6067d0(-1434734890);
        int i3 = i | (k93Var4.m6070f(list) ? 4 : 2) | (k93Var4.m6068e(j) ? 32 : 16);
        if (k93Var4.m6053T(i3 & 1, (i3 & 19) != 18)) {
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var2, 64.0f), ot7.m8136b(14.0f)), jo7.m5801h(4280295456L), nk3Var);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l = k93Var4.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var4, ob5VarM11969p);
            ni1.f23866d.getClass();
            k93Var4.m6071f0();
            boolean z2 = k93Var4.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var4.m6080k(dc4Var);
            } else {
                k93Var4.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var4, s15VarM9036c);
            tt4.m10372G(qh1Var3, k93Var4, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var4, qh1Var2, k93Var4);
            tt4.m10372G(qh1Var, k93Var4, ob5VarM11941P);
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = ((h46) it.next()).f12165b;
                if (str == null || nl8.m7654p0(str)) {
                    str = null;
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            List listM12033M0 = xb1.m12033M0(xb1.m12040T0(xb1.m12044X0(arrayList)), 4);
            int size = listM12033M0.size();
            C0769up c0769up = tm1.f34371a;
            if (size > 1) {
                k93Var4.m6065c0(1643079095);
                xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var4, 0);
                int iHashCode2 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l2 = k93Var4.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var4, lb5Var2);
                ni1.f23866d.getClass();
                k93Var4.m6071f0();
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(dc4Var);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var4, xc1VarM11457a);
                tt4.m10372G(qh1Var3, k93Var4, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var4, qh1Var2, k93Var4);
                tt4.m10372G(qh1Var, k93Var4, ob5VarM11941P2);
                k93Var4.m6065c0(-1759507353);
                lb5Var = lb5Var2;
                int i4 = 0;
                int i5 = 2;
                while (i4 < i5) {
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10114s, k93Var4, 0);
                    int iHashCode3 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l3 = k93Var4.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var4, lb5Var);
                    ni1.f23866d.getClass();
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var4, cu7VarM628a);
                    tt4.m10372G(qh1Var3, k93Var4, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var4, qh1Var2, k93Var4);
                    tt4.m10372G(qh1Var, k93Var4, ob5VarM11941P3);
                    k93Var4.m6065c0(1977416062);
                    int i6 = 0;
                    i5 = 2;
                    while (i6 < i5) {
                        int i7 = (i4 << 1) + i6;
                        int i8 = i6;
                        C0769up c0769up2 = c0769up;
                        k93 k93Var5 = k93Var4;
                        l14.m6457d((String) ((i7 < 0 || i7 >= listM12033M0.size()) ? (String) xb1.m12058i0(listM12033M0) : listM12033M0.get(i7)), null, ob8.m7970n(lb5Var, 32.0f), null, null, null, c0769up2, 0.0f, null, 0, false, null, k93Var5, 12583344, 0, 8056);
                        k93Var4 = k93Var5;
                        c0769up = c0769up2;
                        qh1Var4 = qh1Var4;
                        dc4Var = dc4Var;
                        listM12033M0 = listM12033M0;
                        qh1Var = qh1Var;
                        qh1Var3 = qh1Var3;
                        i5 = i5;
                        i6 = i8 + 1;
                        qh1Var2 = qh1Var2;
                    }
                    qh1 qh1Var5 = qh1Var;
                    k93 k93Var6 = k93Var4;
                    k93Var6.m6090p(false);
                    k93Var6.m6090p(true);
                    i4++;
                    k93Var4 = k93Var6;
                    qh1Var2 = qh1Var2;
                    qh1Var = qh1Var5;
                }
                k93Var3 = k93Var4;
                i2 = 18;
                ov6.m8196x(k93Var3, false, true, false);
                z = true;
            } else {
                k93Var3 = k93Var4;
                lb5Var = lb5Var2;
                i2 = 18;
                if (listM12033M0.isEmpty()) {
                    z = true;
                    k93Var3.m6065c0(-603704462);
                    k93Var3.m6090p(false);
                } else {
                    k93Var3.m6065c0(-603837080);
                    z = true;
                    l14.m6457d((String) xb1.m12058i0(listM12033M0), null, ob8.m7960d(lb5Var, 1.0f), null, null, null, c0769up, 0.0f, null, 0, false, null, k93Var3, 12583344, 0, 8056);
                    k93Var3 = k93Var3;
                    k93Var3.m6090p(false);
                }
            }
            qz0.m9034a(C0863x8.m11969p(ob8.m7960d(lb5Var, 1.0f), bc1.m1005c(0.45f, bc1.f2448b), nk3Var), k93Var3, 6);
            k93 k93Var7 = k93Var3;
            pw8.m8565b(j > 99 ? "99+" : String.valueOf(j), null, bc1.f2451e, qu4.m8959o(i2), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var7, 24960, 0, 261994);
            k93Var2 = k93Var7;
            k93Var2.m6090p(z);
        } else {
            k93Var2 = k93Var4;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0430lk(list, j, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m6288k(pv3 pv3Var, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, w73 w73Var5, y73 y73Var, ob5 ob5Var, k93 k93Var, int i) {
        ob5 ob5Var2;
        long jLongValue;
        yi4 yi4Var;
        Object ty0Var;
        dc4 dc4Var;
        float f;
        qh1 qh1Var;
        long j;
        pv3 pv3Var2 = pv3Var;
        k93 k93Var2 = k93Var;
        boolean z = pv3Var2.f27938t;
        boolean z2 = pv3Var2.f27934p;
        int i2 = pv3Var2.f27930l;
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        w73Var5.getClass();
        y73Var.getClass();
        k93Var2.m6067d0(-2120512354);
        int i3 = i | (k93Var2.m6070f(pv3Var2) ? 4 : 2) | (k93Var2.m6074h(w73Var) ? 32 : 16) | (k93Var2.m6074h(w73Var2) ? 256 : 128) | (k93Var2.m6074h(w73Var3) ? 2048 : 1024) | (k93Var2.m6074h(w73Var4) ? 16384 : 8192) | (k93Var2.m6074h(w73Var5) ? 131072 : 65536) | (k93Var2.m6074h(y73Var) ? 1048576 : 524288) | 12582912;
        if (k93Var2.m6053T(i3 & 1, (i3 & 4793491) != 4793490)) {
            yi4 yi4VarM322a = aj4.m322a(0, 0, 3, k93Var2);
            Long lValueOf = Long.valueOf(pv3Var2.f27927i);
            if (i2 <= 0) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                x36 x36Var = pv3Var2.f27921c;
                jLongValue = x36Var != null ? x36Var.f39679h : 0L;
            }
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean zM6070f = k93Var2.m6070f(yi4VarM322a);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                objM6051Q = new uu3(yi4VarM322a, null, (byte) 0);
                k93Var2.m6083l0(objM6051Q);
            }
            ni0.m7556k((m83) objM6051Q, k93Var2, boolValueOf);
            Object[] objArr = {yi4VarM322a, pv3Var2.f27929k, Integer.valueOf(pv3Var2.f27926h.size()), Boolean.valueOf(pv3Var2.f27931m), pv3Var2.f27932n};
            int i4 = i3 & 14;
            boolean zM6070f2 = k93Var2.m6070f(yi4VarM322a) | (i4 == 4) | ((i3 & 896) == 256);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (zM6070f2 || objM6051Q2 == c0769up) {
                objM6051Q2 = new x42(yi4VarM322a, pv3Var, w73Var2, (nn1) null, (byte) 11);
                yi4Var = yi4VarM322a;
                k93Var2.m6083l0(objM6051Q2);
            } else {
                yi4Var = yi4VarM322a;
            }
            ni0.m7562n(objArr, (m83) objM6051Q2, k93Var2);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            long j2 = iv3.f15262a;
            nk3 nk3Var = e65.f7205r;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM7960d, j2, nk3Var);
            WeakHashMap weakHashMap = nn9.f24117w;
            ob5 ob5VarM12570D = yb4.m12570D(ob5VarM11969p, s05.m9513l(k93Var2).f24129l);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM12570D);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z3 = k93Var2.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z3) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var2 = fv7.f10075F;
            tt4.m10372G(qh1Var2, k93Var2, xc1VarM11457a);
            qh1 qh1Var3 = fv7.f10074E;
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var4 = fv7.f10076G;
            tt4.m10372G(qh1Var4, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var5 = fv7.f10073D;
            tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P);
            ob5 ob5VarM7530Q = ni0.m7530Q(ob8.m7962f(lb5Var, 1.0f), 20.0f, 16.0f);
            yi4 yi4Var2 = yi4Var;
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10114s, k93Var2, 0);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var2, k93Var2, cu7VarM628a);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var4, k93Var2);
            tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P2);
            int i5 = i3 >> 3;
            fv3.m3676a(i5 & 14, w73Var, k93Var2, null);
            k93Var2.m6090p(true);
            if4 if4Var = new if4(1.0f, true);
            iw5 iw5VarM7564o = ni0.m7564o(2, 20.0f);
            boolean zM6068e = (i4 == 4) | k93Var2.m6068e(jLongValue) | ((i3 & 3670016) == 1048576) | ((i3 & 458752) == 131072);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (zM6068e || objM6051Q3 == c0769up) {
                dc4Var = dc4Var2;
                f = 1.0f;
                qh1Var = qh1Var4;
                j = jLongValue;
                ty0Var = new ty0(pv3Var, j, y73Var, w73Var5);
                k93Var2.m6083l0(ty0Var);
            } else {
                dc4Var = dc4Var2;
                ty0Var = objM6051Q3;
                f = 1.0f;
                qh1Var = qh1Var4;
                j = jLongValue;
            }
            y73 y73Var2 = (y73) ty0Var;
            qh1 qh1Var6 = qh1Var;
            dc4 dc4Var3 = dc4Var;
            float f2 = f;
            long j3 = j;
            zl5.m13026e(if4Var, yi4Var2, iw5VarM7564o, null, null, null, false, null, y73Var2, k93Var, 384, 504);
            ob5 ob5VarM7530Q2 = ni0.m7530Q(ob8.m7962f(lb5Var, f2), 20.0f, 14.0f);
            cu7 cu7VarM628a2 = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7530Q2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var3);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var2, k93Var, cu7VarM628a2);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var6, k93Var);
            tt4.m10372G(qh1Var5, k93Var, ob5VarM11941P3);
            pv3Var2 = pv3Var;
            fv3.m3677b(ec4.m2880a((dl8) bk8.f2839R.getValue(), new Object[]{jd4.m5644e(j3)}, k93Var), j3 > 0 && i2 > 0 && !z, pv3Var2.f27938t, w73Var4, new if4(f2, true), k93Var, i5 & 7168, 0);
            boolean z4 = !z && pv3Var2.f27939u == null && pv3Var2.m8514c();
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 56.0f);
            mt7 mt7Var = ot7.f26218a;
            z14.m12806d(w73Var3, m6292o(C0863x8.m11969p(e72.m2814h(ob5VarM7970n, mt7Var), jo7.m5801h(4279900698L), nk3Var), f2, bc1.m1005c(z2 ? 0.6f : 0.1f, bc1.f2451e), mt7Var), z4, null, null, b04.f1915m, k93Var, ((i3 >> 9) & 14) | 1572864, 56);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            ob5Var2 = lb5Var;
        } else {
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new su3(pv3Var2, w73Var, w73Var2, w73Var3, w73Var4, w73Var5, y73Var, ob5Var2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: l */
    public static final void m6289l(h46 h46Var, k93 k93Var, int i) {
        byte b;
        qh1 qh1Var;
        qh1 qh1Var2;
        lb5 lb5Var;
        lx0 lx0Var;
        C0853wz c0853wz;
        int i2;
        k93 k93Var2;
        dc4 dc4Var;
        String lowerCase;
        boolean z;
        h46 h46Var2 = h46Var;
        k93 k93Var3 = k93Var;
        k93Var3.m6067d0(-1586811524);
        int i3 = i | (k93Var3.m6070f(h46Var2) ? 4 : 2);
        if (k93Var3.m6053T(i3 & 1, (i3 & 3) != 2)) {
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5Var2, 1.0f), 0.0f, 8.0f, 1);
            lx0 lx0Var2 = fv7.f10115t;
            C0853wz c0853wz2 = r00.f29640a;
            cu7 cu7VarM628a = au7.m628a(c0853wz2, lx0Var2, k93Var3, 48);
            int iHashCode = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l = k93Var3.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            boolean z2 = k93Var3.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z2) {
                k93Var3.m6080k(dc4Var2);
            } else {
                k93Var3.m6089o0();
            }
            qh1 qh1Var3 = fv7.f10075F;
            tt4.m10372G(qh1Var3, k93Var3, cu7VarM628a);
            qh1 qh1Var4 = fv7.f10074E;
            tt4.m10372G(qh1Var4, k93Var3, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var5 = fv7.f10076G;
            tt4.m10372G(qh1Var5, k93Var3, numValueOf);
            tt4.m10369D(k93Var3);
            qh1 qh1Var6 = fv7.f10073D;
            tt4.m10372G(qh1Var6, k93Var3, ob5VarM11941P);
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var2, 44.0f), ot7.m8136b(10.0f)), jo7.m5801h(4280558628L), e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l2 = k93Var3.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM11969p);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var2);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var3, k93Var3, s15VarM9036c);
            tt4.m10372G(qh1Var4, k93Var3, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var3, qh1Var5, k93Var3);
            tt4.m10372G(qh1Var6, k93Var3, ob5VarM11941P2);
            pr3 pr3VarM12763q = yy4.m12763q();
            long j = nv3.f24433a;
            lq3.m6935a(pr3VarM12763q, null, ob8.m7970n(lb5Var2, 20.0f), j, k93Var3, 432, 0);
            String str = h46Var2.f12165b;
            if (str == null || nl8.m7654p0(str)) {
                qh1Var = qh1Var3;
                qh1Var2 = qh1Var4;
                lb5Var = lb5Var2;
                lx0Var = lx0Var2;
                c0853wz = c0853wz2;
                i2 = 0;
                k93Var2 = k93Var3;
                k93Var2.m6065c0(-144074532);
                k93Var2.m6090p(false);
            } else {
                k93Var3.m6065c0(-144210994);
                c0853wz = c0853wz2;
                qh1Var = qh1Var3;
                qh1Var2 = qh1Var4;
                lb5Var = lb5Var2;
                lx0Var = lx0Var2;
                i2 = 0;
                k93Var2 = k93Var;
                l14.m6457d(h46Var2.f12165b, null, ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, 12583344, 0, 8056);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            if (1.0f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            ob5 ob5VarM7533T = ni0.m7533T(new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 12.0f, 0.0f, 0.0f, 0.0f, 14);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, i2);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7533T);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                dc4Var = dc4Var2;
                k93Var2.m6080k(dc4Var);
            } else {
                dc4Var = 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01ae: MOVE (r5v5 'dc4Var' dc4) = (r13v2 dc4) (LINE:431) in method: kg3.l(h46, k93, int):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v2 dc4
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 907
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p000.kg3.m6289l(h46, k93, int):void");
            }

            /* JADX INFO: renamed from: m */
            public static final void m6290m(re9 re9Var, z24 z24Var, y73 y73Var, y73 y73Var2, k93 k93Var, int i) {
                z24 z24Var2;
                y73 y73Var3;
                k93 k93Var2;
                boolean z;
                boolean z2;
                lb5 lb5Var;
                int i2;
                String str;
                boolean z3;
                float f;
                ob5 ob5VarM2744b;
                k93 k93Var3 = k93Var;
                k93Var3.m6067d0(-257007136);
                int i3 = i | ((i & 8) == 0 ? k93Var3.m6070f(re9Var) : k93Var3.m6074h(re9Var) ? 4 : 2) | (k93Var3.m6070f(z24Var) ? 32 : 16) | (k93Var3.m6074h(y73Var) ? 256 : 128) | (k93Var3.m6074h(y73Var2) ? 2048 : 1024);
                if (k93Var3.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
                    Set set = z24Var.f42745f;
                    String str2 = re9Var.f30389g;
                    String str3 = re9Var.f30383a;
                    boolean zContains = set.contains(str2);
                    boolean zContains2 = z24Var.f42746g.contains(str2);
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var2, 1.0f);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, 0);
                    int iHashCode = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l = k93Var3.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM7962f);
                    ni1.f23866d.getClass();
                    k93Var3.m6071f0();
                    boolean z4 = k93Var3.f17469S;
                    dc4 dc4Var = te4.f33812a0;
                    if (z4) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var3, numValueOf);
                    tt4.m10369D(k93Var3);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P);
                    ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var2, 1.0f), 64.0f, 0.0f, 2);
                    lx0 lx0Var = fv7.f10115t;
                    C0853wz c0853wz = r00.f29640a;
                    cu7 cu7VarM628a = au7.m628a(c0853wz, lx0Var, k93Var3, 48);
                    int iHashCode2 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l2 = k93Var3.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM7966j);
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var3, cu7VarM628a);
                    tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var3, qh1Var3, k93Var3);
                    tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P2);
                    if (1.0f <= 0.0d) {
                        qy3.m9032a("invalid weight; must be greater than zero");
                    }
                    if4 if4Var = new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    String strM5641b = jd4.m5641b(mc4.f21832p9, str3);
                    tr7 tr7Var = new tr7(0);
                    int i4 = i3 & 14;
                    boolean z5 = ((i3 & 896) == 256) | (i4 == 4 || ((i3 & 8) != 0 && k93Var3.m6074h(re9Var)));
                    Object objM6051Q = k93Var3.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (z5 || objM6051Q == c0769up) {
                        objM6051Q = new s24(y73Var, re9Var, (byte) 0);
                        k93Var3.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM7531R = ni0.m7531R(qp4.m8834C(if4Var, 0.985f, false, strM5641b, tr7Var, (w73) objM6051Q, 2), 0.0f, 8.0f, 1);
                    cu7 cu7VarM628a2 = au7.m628a(c0853wz, lx0Var, k93Var3, 48);
                    int iHashCode3 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l3 = k93Var3.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, ob5VarM7531R);
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var3, cu7VarM628a2);
                    tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var3, qh1Var3, k93Var3);
                    tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P3);
                    int i5 = re9.f30381p | i4;
                    tb1.m10133a(re9Var, null, 0.0f, k93Var3, i5, 6);
                    xo4.m12268c(k93Var3, ob8.m7974r(lb5Var2, 14.0f));
                    if (1.0f <= 0.0d) {
                        qy3.m9032a("invalid weight; must be greater than zero");
                    }
                    tb1.m10136d(re9Var, new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), k93Var3, i5, 0);
                    k93Var3.m6090p(true);
                    if (zContains) {
                        k93Var3.m6065c0(294156789);
                        f = 8.0f;
                        str = str2;
                        z2 = zContains;
                        z = false;
                        z3 = zContains2;
                        lb5Var = lb5Var2;
                        i2 = i4;
                        pw8.m8565b(ec4.m2880a((dl8) gj8.f11227F.getValue(), new Object[0], k93Var3), ni0.m7533T(lb5Var2, 8.0f, 0.0f, 0.0f, 0.0f, 14), tb1.f33635b, qu4.m8959o(12), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 24624, 0, 261992);
                        k93Var2 = k93Var3;
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2 = k93Var3;
                        z = false;
                        z2 = zContains;
                        lb5Var = lb5Var2;
                        i2 = i4;
                        str = str2;
                        z3 = zContains2;
                        f = 8.0f;
                        k93Var2.m6065c0(294328808);
                        k93Var2.m6090p(false);
                    }
                    boolean zM12868a = z24Var.m12868a(str);
                    String strM5641b2 = jd4.m5641b(mc4.f21435P6, str3);
                    ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 48.0f);
                    if (z2 || z3) {
                        k93Var2.m6065c0(425145160);
                        boolean zM6072g = k93Var2.m6072g(z2);
                        Object objM6051Q2 = k93Var2.m6051Q();
                        if (zM6072g || objM6051Q2 == c0769up) {
                            objM6051Q2 = new h20((byte) 11, z2);
                            k93Var2.m6083l0(objM6051Q2);
                        }
                        ob5VarM2744b = e38.m2744b(lb5Var, z, (y73) objM6051Q2);
                        k93Var2.m6090p(z);
                    } else {
                        k93Var2.m6065c0(425150754);
                        k93Var2.m6090p(z);
                        ob5VarM2744b = lb5Var;
                    }
                    ob5 ob5VarMo6714D = ob5VarM7970n.mo6714D(ob5VarM2744b);
                    boolean z6 = ((i3 & 7168) == 2048 ? true : z) | ((i2 == 4 || ((i3 & 8) != 0 && k93Var2.m6074h(re9Var))) ? true : z);
                    Object objM6051Q3 = k93Var2.m6051Q();
                    if (z6 || objM6051Q3 == c0769up) {
                        y73Var3 = y73Var2;
                        objM6051Q3 = new s24(y73Var3, re9Var, (byte) 1);
                        k93Var2.m6083l0(objM6051Q3);
                    } else {
                        y73Var3 = y73Var2;
                    }
                    z24Var2 = z24Var;
                    qp4.m8843b((w73) objM6051Q3, ob5VarMo6714D, zM12868a, strM5641b2, null, e72.m2831y(-1189309488, new t24(z2, z3, re9Var, z24Var), k93Var2), k93Var2, 196608, 16);
                    k93 k93Var4 = k93Var2;
                    k93Var4.m6090p(true);
                    String str4 = (String) z24Var2.f42747h.get(str);
                    if (str4 == null) {
                        k93Var4.m6065c0(777210685);
                        k93Var4.m6090p(z);
                        k93Var3 = k93Var4;
                    } else {
                        k93Var4.m6065c0(777210686);
                        long j = tb1.f33637d;
                        q03 q03VarM1997D = cp4.m1997D(k93Var4);
                        long jM8959o = qu4.m8959o(12);
                        long jM8959o2 = qu4.m8959o(18);
                        ob5 ob5VarM7533T = ni0.m7533T(lb5Var, 58.0f, 0.0f, 0.0f, f, 6);
                        Object objM6051Q4 = k93Var4.m6051Q();
                        if (objM6051Q4 == c0769up) {
                            objM6051Q4 = new q24((byte) 3);
                            k93Var4.m6083l0(objM6051Q4);
                        }
                        pw8.m8565b(str4, e38.m2744b(ob5VarM7533T, z, (y73) objM6051Q4), j, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var4, 24576, 48, 259944);
                        k93Var3 = k93Var4;
                        k93Var3.m6090p(z);
                    }
                    k93Var3.m6090p(true);
                } else {
                    z24Var2 = z24Var;
                    y73Var3 = y73Var2;
                    k93Var3.m6056W();
                }
                hj7 hj7VarM6095u = k93Var3.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new C0114cz(re9Var, z24Var2, y73Var, y73Var3, i);
                }
            }

            /* JADX INFO: renamed from: n */
            public static final void m6291n(final z24 z24Var, final w73 w73Var, final w73 w73Var2, final y73 y73Var, final y73 y73Var2, final y73 y73Var3, final w73 w73Var3, final w73 w73Var4, final w73 w73Var5, final w73 w73Var6, ob5 ob5Var, k93 k93Var, final int i) {
                int i2;
                final ob5 ob5Var2;
                yi4 yi4Var;
                nk3 nk3Var;
                boolean z;
                w73 w73Var7;
                k93 k93Var2 = k93Var;
                boolean z2 = z24Var.f42759t;
                boolean z3 = z24Var.f42751l;
                w73Var.getClass();
                w73Var2.getClass();
                y73Var.getClass();
                y73Var2.getClass();
                y73Var3.getClass();
                w73Var3.getClass();
                w73Var4.getClass();
                w73Var5.getClass();
                w73Var6.getClass();
                k93Var2.m6067d0(432256772);
                if ((i & 6) == 0) {
                    i2 = ((i & 8) == 0 ? k93Var2.m6070f(z24Var) : k93Var2.m6074h(z24Var) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= k93Var2.m6074h(w73Var) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i2 |= k93Var2.m6074h(w73Var2) ? 256 : 128;
                }
                if ((i & 3072) == 0) {
                    i2 |= k93Var2.m6074h(y73Var) ? 2048 : 1024;
                }
                if ((i & 24576) == 0) {
                    i2 |= k93Var2.m6074h(y73Var2) ? 16384 : 8192;
                }
                if ((i & 196608) == 0) {
                    i2 |= k93Var2.m6074h(y73Var3) ? 131072 : 65536;
                }
                if ((i & 1572864) == 0) {
                    i2 |= k93Var2.m6074h(w73Var3) ? 1048576 : 524288;
                }
                if ((i & 12582912) == 0) {
                    i2 |= k93Var2.m6074h(w73Var4) ? 8388608 : 4194304;
                }
                if ((i & 100663296) == 0) {
                    i2 |= k93Var2.m6074h(w73Var5) ? 67108864 : 33554432;
                }
                if ((i & 805306368) == 0) {
                    i2 |= k93Var2.m6074h(w73Var6) ? 536870912 : 268435456;
                }
                if (k93Var2.m6053T(i2 & 1, (i2 & 306783379) != 306783378)) {
                    yi4 yi4VarM322a = aj4.m322a(0, 0, 3, k93Var2);
                    int i3 = i2 & 14;
                    ef5 ef5VarM4851u = i15.m4851u(z24Var, k93Var2);
                    ef5 ef5VarM4851u2 = i15.m4851u(w73Var5, k93Var2);
                    ArrayList arrayListM12869c = z24Var.m12869c();
                    boolean zM6070f = k93Var2.m6070f(ef5VarM4851u) | k93Var2.m6070f(yi4VarM322a) | k93Var2.m6070f(ef5VarM4851u2);
                    Object objM6051Q = k93Var2.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new v24(yi4VarM322a, ef5VarM4851u, ef5VarM4851u2, null, (byte) 0);
                        yi4Var = yi4VarM322a;
                        k93Var2.m6083l0(objM6051Q);
                    } else {
                        yi4Var = yi4VarM322a;
                    }
                    ni0.m7556k((m83) objM6051Q, k93Var2, yi4Var);
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                    long j = tb1.f33634a;
                    yi4 yi4Var2 = yi4Var;
                    nk3 nk3Var2 = e65.f7205r;
                    ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(j15.m5470z(j15.m5440H(C0863x8.m11969p(ob5VarM7960d, j, nk3Var2))), 24.0f, 0.0f, 2), 0.0f, 18.0f, 0.0f, 14.0f, 5);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    boolean z4 = k93Var2.f17469S;
                    int i4 = i2;
                    dc4 dc4Var = te4.f33812a0;
                    if (z4) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                    tt4.m10369D(k93Var2);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                    tb1.m10134b((i4 >> 3) & 14, w73Var, k93Var2);
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 24.0f));
                    String strM2880a = ec4.m2880a((dl8) cj8.f4486o.getValue(), new Object[0], k93Var2);
                    long j2 = bc1.f2451e;
                    q03 q03VarM1997D = cp4.m1997D(k93Var2);
                    long jM8959o = qu4.m8959o(24);
                    long jM8959o2 = qu4.m8959o(34);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (objM6051Q2 == c0769up) {
                        objM6051Q2 = new cn3((byte) 28);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    pw8.m8565b(strM2880a, e38.m2744b(lb5Var, false, (y73) objM6051Q2), j2, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259944);
                    pw8.m8565b(ec4.m2880a((dl8) bk8.f2858d0.getValue(), new Object[0], k93Var2), ni0.m7533T(lb5Var, 0.0f, 16.0f, 0.0f, 0.0f, 13), tb1.f33635b, qu4.m8959o(17), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(26), 0, false, 0, 0, null, null, k93Var, 24624, 48, 259944);
                    ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 30.0f, 0.0f, 16.0f, 5);
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
                    int iHashCode2 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l2 = k93Var.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7533T2);
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
                    tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                    tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
                    m6285h(z24Var.f42741b, y73Var2, !z24Var.f42754o && (z3 || z24Var.f42748i), new if4(1.0f, true), k93Var, (i4 >> 9) & 112);
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 8.0f));
                    boolean z5 = z3 && !z2 && z24Var.f42760u == null;
                    ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 56.0f);
                    mt7 mt7Var = ot7.f26218a;
                    qp4.m8843b(w73Var3, m6292o(C0863x8.m11969p(e72.m2814h(ob5VarM7970n, mt7Var), tb1.f33636c, nk3Var2), 0.7f, bc1.m1005c(0.1f, j2), mt7Var), z5, jd4.m5641b(mc4.f21465R6, new Object[0]), null, e72.m2831y(-1554758412, new r24(z24Var, (byte) 1), k93Var), k93Var, ((i4 >> 18) & 14) | 196608, 16);
                    k93Var.m6090p(true);
                    ob5 ob5VarM12600a = yc1.m12600a(lb5Var);
                    iw5 iw5VarM7566p = ni0.m7566p(0.0f, 0.0f, 0.0f, 12.0f, 7);
                    C0964zz c0964zz = new C0964zz(8.0f, true, new fr2((byte) 3));
                    boolean zM6074h = (i3 == 4 || ((i4 & 8) != 0 && k93Var.m6074h(z24Var))) | ((i4 & 1879048192) == 536870912) | ((i4 & 3670016) == 1048576) | ((i4 & 29360128) == 8388608) | k93Var.m6074h(arrayListM12869c) | ((i4 & 7168) == 2048) | ((458752 & i4) == 131072);
                    Object objM6051Q3 = k93Var.m6051Q();
                    if (zM6074h || objM6051Q3 == c0769up) {
                        nk3Var = nk3Var2;
                        z = true;
                        uj2 uj2Var = new uj2(z24Var, arrayListM12869c, w73Var6, w73Var3, w73Var4, y73Var, y73Var3, (byte) 1);
                        w73Var7 = w73Var4;
                        k93Var.m6083l0(uj2Var);
                        objM6051Q3 = uj2Var;
                    } else {
                        nk3Var = nk3Var2;
                        z = true;
                        w73Var7 = w73Var4;
                    }
                    nk3 nk3Var3 = nk3Var;
                    zl5.m13026e(ob5VarM12600a, yi4Var2, iw5VarM7566p, c0964zz, null, null, false, null, (y73) objM6051Q3, k93Var, 24960, 488);
                    k93Var2 = k93Var;
                    boolean z6 = z;
                    hz0.m4751J(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0461: INVOKE 
                          (wrap boolean:?: TERNARY null = ((wrap java.lang.String:0x0440: IGET (r1v0 ?? I:??[OBJECT, ARRAY]) A[WRAPPED] (LINE:1089) z24.q java.lang.String) != (null java.lang.String)) ? (r37v1 'z' boolean) : false)
                          (null ob5)
                          (null tp2)
                          (null ks2)
                          (null java.lang.String)
                          (wrap bh1:0x0452: INVOKE 
                          (-1518494766 int)
                          (wrap w3:0x044c: CONSTRUCTOR (r1v0 ?? I:??[OBJECT, ARRAY]), (r1v3 'w73Var7' w73), (13 byte) A[MD:(java.lang.Object, java.lang.Object, byte):void (m), WRAPPED] (LINE:1101) call: w3.<init>(java.lang.Object, java.lang.Object, byte):void type: CONSTRUCTOR)
                          (r6v13 'k93Var2' k93)
                         STATIC call: e72.y(int, i83, k93):bh1 A[MD:(int, i83, k93):bh1 (m), WRAPPED] (LINE:1107))
                          (r6v13 'k93Var2' k93)
                          (1572870 int)
                         STATIC call: hz0.J(boolean, ob5, tp2, ks2, java.lang.String, bh1, k93, int):void A[MD:(boolean, ob5, tp2, ks2, java.lang.String, bh1, k93, int):void (m)] (LINE:1122) in method: kg3.n(z24, w73, w73, y73, y73, y73, w73, w73, w73, w73, ob5, k93, int):void, file: classes.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v0 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 1283
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p000.kg3.m6291n(z24, w73, w73, y73, y73, y73, w73, w73, w73, w73, ob5, k93, int):void");
                }

                /* JADX INFO: renamed from: o */
                public static final ob5 m6292o(ob5 ob5Var, float f, long j, k78 k78Var) {
                    return m6293p(ob5Var, f, new te8(j), k78Var);
                }

                /* JADX INFO: renamed from: p */
                public static final ob5 m6293p(ob5 ob5Var, float f, o01 o01Var, k78 k78Var) {
                    return ob5Var.mo6714D(new vy0(f, o01Var, k78Var));
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v2, types: [iv0, pe7] */
                /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Integer] */
                /* JADX WARN: Type inference failed for: r6v1 */
                /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
                /* JADX WARN: Type inference failed for: r6v3, types: [e93] */
                /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Integer] */
                /* JADX INFO: renamed from: q */
                public static final List m6294q(jc8 jc8Var, Integer num, int i, Integer num2) {
                    int iM5566D;
                    int iM5599r;
                    pe5 pe5Var;
                    if (jc8Var.f16052w || jc8Var.m5596o() == 0) {
                        return wn2.f38991i;
                    }
                    ?? pe7Var = new pe7(jc8Var);
                    if (num2 != null) {
                        iM5566D = num2.intValue();
                    } else {
                        iM5566D = jc8Var.f16051v;
                        if (iM5566D < 0) {
                            iM5566D = jc8Var.m5566D(jc8Var.f16031b, i);
                        }
                    }
                    if (num == 0) {
                        int iM5575M = jc8Var.f16038i - jc8Var.m5575M(jc8Var.f16031b, jc8Var.m5598q(i));
                        ce5 ce5Var = jc8Var.f16048s;
                        num = Integer.valueOf(iM5575M + ((ce5Var == null || (pe5Var = (pe5) ce5Var.m7396b(i)) == null) ? 0 : pe5Var.f27194b));
                    }
                    int iM5598q = jc8Var.m5598q(i) * 5;
                    int[] iArr = jc8Var.f16031b;
                    if (iM5598q < iArr.length) {
                        iM5599r = jc8Var.m5599r(i);
                    } else {
                        int iM5566D2 = iM5566D >= 0 ? jc8Var.m5566D(iArr, iM5566D) : iM5566D;
                        iM5599r = jc8Var.m5599r(iM5566D);
                        int i2 = iM5566D;
                        iM5566D = iM5566D2;
                        i = i2;
                    }
                    while (i >= 0) {
                        pe7Var.m5303o1(iM5599r, (jc8Var.f16031b[(jc8Var.m5598q(i) * 5) + 1] & 536870912) != 0 ? jc8Var.m5600s(i) : ti1.f33974a, jc8Var.m5576N(i), num);
                        num = jc8Var.m5584b(i);
                        if (iM5566D >= 0) {
                            int iM5566D3 = jc8Var.m5566D(jc8Var.f16031b, iM5566D);
                            iM5599r = jc8Var.m5599r(iM5566D);
                            int i3 = iM5566D;
                            iM5566D = iM5566D3;
                            i = i3;
                        } else {
                            i = iM5566D;
                        }
                    }
                    return (ArrayList) pe7Var.f15247i;
                }

                /* JADX INFO: renamed from: r */
                public static final boolean m6295r(uj7 uj7Var, float f, float f2) {
                    float f3 = uj7Var.f35799a;
                    if (f > uj7Var.f35801c || f3 > f) {
                        return false;
                    }
                    return f2 <= uj7Var.f35802d && uj7Var.f35800b <= f2;
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX INFO: renamed from: s */
                public static AbstractC0375k2 m6296s(String str, Bundle bundle) throws ea3 {
                    bundle.getClass();
                    try {
                        switch (str.hashCode()) {
                            case -1678407252:
                                if (str.equals("androidx.credentials.TYPE_DIGITAL_CREDENTIAL")) {
                                    try {
                                        Object obj = bundle.get("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                                        obj.getClass();
                                        return obj instanceof byte[] ? new t82(new String((byte[]) obj, z81.f43002a), bundle, (byte) 0) : new t82((String) obj, bundle, (byte) 0);
                                    } catch (Exception unused) {
                                        throw new k33();
                                    }
                                }
                                throw new k33();
                            case -1072734346:
                                if (str.equals("androidx.credentials.TYPE_RESTORE_CREDENTIAL")) {
                                    String string = bundle.getString("androidx.credentials.BUNDLE_KEY_GET_RESTORE_CREDENTIAL_RESPONSE");
                                    if (string == null) {
                                        throw new ea3("The device does not contain a restore credential.", (byte) 4);
                                    }
                                    t82 t82Var = new t82("androidx.credentials.TYPE_RESTORE_CREDENTIAL", bundle);
                                    if (string.length() != 0) {
                                        try {
                                            new JSONObject(string);
                                            return t82Var;
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    throw new IllegalArgumentException("authenticationResponseJson must not be empty, and must be a valid JSON");
                                }
                                throw new k33();
                            case -543568185:
                                if (str.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                                    try {
                                        String string2 = bundle.getString("androidx.credentials.BUNDLE_KEY_ID");
                                        String string3 = bundle.getString("androidx.credentials.BUNDLE_KEY_PASSWORD");
                                        string2.getClass();
                                        string3.getClass();
                                        return new t82(string3, bundle, (byte) 1);
                                    } catch (Exception unused3) {
                                        throw new k33();
                                    }
                                }
                                throw new k33();
                            case -95037569:
                                if (str.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                                    try {
                                        String string4 = bundle.getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON");
                                        string4.getClass();
                                        return new t82(string4, bundle, (byte) 2);
                                    } catch (Exception unused4) {
                                        throw new k33();
                                    }
                                }
                                throw new k33();
                            default:
                                throw new k33();
                        }
                    } catch (k33 unused5) {
                        return new ju1(str, bundle);
                    }
                }

                /* JADX INFO: renamed from: t */
                public static final boolean m6297t(h38 h38Var) {
                    return !h38Var.m4372k().f3627i.m12112c(l38.f19080j);
                }

                /* JADX INFO: renamed from: u */
                public static final Integer m6298u(fc8 fc8Var, cj1 cj1Var, int i, int i2) {
                    Integer numM6298u;
                    int[] iArr = fc8Var.f9200b;
                    while (true) {
                        if (i >= i2) {
                            return null;
                        }
                        int i3 = iArr[(i * 5) + 3] + i;
                        if (fc8Var.m3395j(i) && fc8Var.m3394i(i) == 206 && z14.m12812k(fc8Var.m3401p(iArr, i), xi1.f40346e)) {
                            Object objM3393h = fc8Var.m3393h(i, 0);
                            o93 o93Var = objM3393h instanceof o93 ? (o93) objM3393h : null;
                            yl7 yl7Var = o93Var != null ? o93Var.f25019a : null;
                            h93 h93Var = yl7Var instanceof h93 ? (h93) yl7Var : null;
                            if (h93Var != null && h93Var.f12399i == cj1Var) {
                                return Integer.valueOf(i);
                            }
                        }
                        if (fc8Var.m3389d(i) && (numM6298u = m6298u(fc8Var, cj1Var, i + 1, i3)) != null) {
                            return Integer.valueOf(numM6298u.intValue());
                        }
                        i = i3;
                    }
                }

                /* JADX INFO: renamed from: v */
                public static final ob5 m6299v(ob5 ob5Var, boolean z, ee5 ee5Var) {
                    return ob5Var.mo6714D(z ? new d03(ee5Var) : lb5.f19503i);
                }

                /* JADX INFO: renamed from: w */
                public static final so1 m6300w(Executor executor) {
                    m92 m92Var = executor instanceof m92 ? (m92) executor : null;
                    return m92Var != null ? m92Var.f21061i : new yr2(executor);
                }

                /* JADX INFO: renamed from: x */
                public static final pr3 m6301x() {
                    pr3 pr3Var = f17830K;
                    if (pr3Var != null) {
                        return pr3Var;
                    }
                    or3 or3Var = new or3("Outlined.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i = hi9.f12865a;
                    te8 te8Var = new te8(bc1.f2448b);
                    vk1 vk1Var = new vk1((byte) 14);
                    vk1Var.m11052F(19.0f, 6.41f);
                    vk1Var.m11049C(17.59f, 5.0f);
                    vk1Var.m11049C(12.0f, 10.59f);
                    vk1Var.m11049C(6.41f, 5.0f);
                    vk1Var.m11049C(5.0f, 6.41f);
                    vk1Var.m11049C(10.59f, 12.0f);
                    vk1Var.m11049C(5.0f, 17.59f);
                    vk1Var.m11049C(6.41f, 19.0f);
                    vk1Var.m11049C(12.0f, 13.41f);
                    vk1Var.m11049C(17.59f, 19.0f);
                    vk1Var.m11049C(19.0f, 17.59f);
                    vk1Var.m11049C(13.41f, 12.0f);
                    vk1Var.m11049C(19.0f, 6.41f);
                    vk1Var.m11064w();
                    or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                    pr3 pr3VarM8125e = or3Var.m8125e();
                    f17830K = pr3VarM8125e;
                    return pr3VarM8125e;
                }

                /* JADX INFO: renamed from: y */
                public static final boolean m6302y(h38 h38Var) {
                    Object objM12116g = h38Var.f12124d.f3627i.m12116g(l38.f19063L);
                    if (objM12116g == null) {
                        objM12116g = null;
                    }
                    vz8 vz8Var = (vz8) objM12116g;
                    xe5 xe5Var = h38Var.f12124d.f3627i;
                    Object objM12116g2 = xe5Var.m12116g(l38.f19096z);
                    if (objM12116g2 == null) {
                        objM12116g2 = null;
                    }
                    tr7 tr7Var = (tr7) objM12116g2;
                    boolean z = vz8Var != null;
                    Object objM12116g3 = xe5Var.m12116g(l38.f19062K);
                    if (((Boolean) (objM12116g3 != null ? objM12116g3 : null)) == null || (tr7Var != null && tr7Var.f34579a == 4)) {
                        return z;
                    }
                    return true;
                }

                /* JADX INFO: renamed from: z */
                public static final String m6303z(h38 h38Var, Resources resources) {
                    int iM7752k;
                    c38 c38Var = h38Var.f12124d;
                    c38 c38Var2 = h38Var.f12124d;
                    Object objM12116g = c38Var.f3627i.m12116g(l38.f19072b);
                    String string = null;
                    if (objM12116g == null) {
                        objM12116g = null;
                    }
                    xe5 xe5Var = c38Var2.f3627i;
                    Object objM12116g2 = xe5Var.m12116g(l38.f19063L);
                    if (objM12116g2 == null) {
                        objM12116g2 = null;
                    }
                    vz8 vz8Var = (vz8) objM12116g2;
                    Object objM12116g3 = xe5Var.m12116g(l38.f19096z);
                    if (objM12116g3 == null) {
                        objM12116g3 = null;
                    }
                    tr7 tr7Var = (tr7) objM12116g3;
                    if (vz8Var != null) {
                        int iOrdinal = vz8Var.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                if (iOrdinal != 2) {
                                    fr2.m3615n();
                                    return null;
                                }
                                if (objM12116g == null) {
                                    objM12116g = resources.getString(R.string.indeterminate);
                                }
                            } else if (tr7Var != null && tr7Var.f34579a == 2 && objM12116g == null) {
                                objM12116g = resources.getString(R.string.state_off);
                            }
                        } else if (tr7Var != null && tr7Var.f34579a == 2 && objM12116g == null) {
                            objM12116g = resources.getString(R.string.state_on);
                        }
                    }
                    Object objM12116g4 = xe5Var.m12116g(l38.f19062K);
                    if (objM12116g4 == null) {
                        objM12116g4 = null;
                    }
                    Boolean bool = (Boolean) objM12116g4;
                    if (bool != null) {
                        boolean zBooleanValue = bool.booleanValue();
                        if ((tr7Var == null || tr7Var.f34579a != 4) && objM12116g == null) {
                            objM12116g = zBooleanValue ? resources.getString(R.string.selected) : resources.getString(R.string.not_selected);
                        }
                    }
                    Object objM12116g5 = xe5Var.m12116g(l38.f19073c);
                    if (objM12116g5 == null) {
                        objM12116g5 = null;
                    }
                    da7 da7Var = (da7) objM12116g5;
                    if (da7Var != null) {
                        if (da7Var != da7.f5780d) {
                            if (objM12116g == null) {
                                fb1 fb1Var = da7Var.f5782b;
                                float f = fb1Var.f9142b;
                                float f2 = fb1Var.f9141a;
                                float f3 = f - f2 == 0.0f ? 0.0f : (da7Var.f5781a - f2) / (fb1Var.f9142b - f2);
                                if (f3 < 0.0f) {
                                    f3 = 0.0f;
                                }
                                if (f3 > 1.0f) {
                                    f3 = 1.0f;
                                }
                                if (f3 == 0.0f) {
                                    iM7752k = 0;
                                } else {
                                    iM7752k = f3 == 1.0f ? 100 : nv4.m7752k(Math.round(f3 * 100.0f), 1, 99);
                                }
                                objM12116g = resources.getString(R.string.template_percent, Integer.valueOf(iM7752k));
                            }
                        } else if (objM12116g == null) {
                            objM12116g = resources.getString(R.string.in_progress);
                        }
                    }
                    n38 n38Var = l38.f19058G;
                    if (xe5Var.m12112c(n38Var)) {
                        xe5 xe5Var2 = new h38(h38Var.f12121a, true, h38Var.f12123c, c38Var2).m4372k().f3627i;
                        Object objM12116g6 = xe5Var2.m12116g(l38.f19071a);
                        if (objM12116g6 == null) {
                            objM12116g6 = null;
                        }
                        Collection collection = (Collection) objM12116g6;
                        if (collection == null || collection.isEmpty()) {
                            Object objM12116g7 = xe5Var2.m12116g(l38.f19054C);
                            if (objM12116g7 == null) {
                                objM12116g7 = null;
                            }
                            Collection collection2 = (Collection) objM12116g7;
                            if (collection2 == null || collection2.isEmpty()) {
                                Object objM12116g8 = xe5Var2.m12116g(n38Var);
                                if (objM12116g8 == null) {
                                    objM12116g8 = null;
                                }
                                CharSequence charSequence = (CharSequence) objM12116g8;
                                if (charSequence == null || charSequence.length() == 0) {
                                    string = resources.getString(R.string.state_empty);
                                }
                            }
                        }
                        objM12116g = string;
                    }
                    return (String) objM12116g;
                }

                /* JADX INFO: renamed from: H */
                public abstract int mo6304H(int i);

                /* JADX INFO: renamed from: J */
                public abstract int mo6305J(int i);

                @Override // p000.z18
                /* JADX INFO: renamed from: a */
                public final int mo545a(int i) {
                    int iMo6304H = mo6304H(i);
                    if (iMo6304H == -1 || mo6304H(iMo6304H) == -1) {
                        return -1;
                    }
                    return iMo6304H;
                }

                @Override // p000.z18
                /* JADX INFO: renamed from: b */
                public final int mo546b(int i) {
                    int iMo6305J = mo6305J(i);
                    if (iMo6305J == -1 || mo6305J(iMo6305J) == -1) {
                        return -1;
                    }
                    return iMo6305J;
                }

                @Override // p000.z18
                /* JADX INFO: renamed from: c */
                public final int mo547c(int i) {
                    return mo6305J(i);
                }

                @Override // p000.z18
                /* JADX INFO: renamed from: d */
                public final int mo548d(int i) {
                    return mo6304H(i);
                }
            }
