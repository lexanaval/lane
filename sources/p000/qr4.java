package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import com.skiy.lane.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qr4 implements yj9 {

    /* JADX INFO: renamed from: a */
    public static pr3 f29259a;

    /* JADX INFO: renamed from: A */
    public static long m8885A(Parcel parcel, int i) {
        m8896L(parcel, i, 8);
        return parcel.readLong();
    }

    /* JADX INFO: renamed from: B */
    public static int m8886B(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    /* JADX INFO: renamed from: C */
    public static Executor m8887C(Executor executor, xy2 xy2Var) {
        executor.getClass();
        return executor == y82.f41511i ? executor : new cc5(executor, xy2Var);
    }

    /* JADX INFO: renamed from: D */
    public static final long m8888D(uj7 uj7Var) {
        float f = uj7Var.f35801c - uj7Var.f35799a;
        float f2 = uj7Var.f35802d - uj7Var.f35800b;
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: E */
    public static void m8889E(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + m8886B(parcel, i));
    }

    /* JADX INFO: renamed from: F */
    public static final dq7 m8890F(dq7 dq7Var) {
        dq7Var.getClass();
        cq7 cq7VarM2446f = dq7Var.m2446f();
        gq7 gq7Var = dq7Var.f6527o;
        cq7VarM2446f.f4962g = new rc9(gq7Var.mo4258g(), gq7Var.mo3606f());
        return cq7VarM2446f.m2059a();
    }

    /* JADX INFO: renamed from: G */
    public static final String m8891G(long j, CharSequence charSequence) {
        return charSequence.subSequence(dx8.m2614g(j), dx8.m2613f(j)).toString();
    }

    /* JADX INFO: renamed from: H */
    public static final int m8892H(int i, String str, int i2) {
        while (i2 > i && vv6.m11133s(str.charAt(i2 - 1))) {
            i2--;
        }
        return i2;
    }

    /* JADX INFO: renamed from: I */
    public static final int m8893I(int i, String str, int i2) {
        while (i < i2 && vv6.m11133s(str.charAt(i))) {
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: J */
    public static int m8894J(Parcel parcel) {
        int i = parcel.readInt();
        int iM8886B = m8886B(parcel, i);
        char c = (char) i;
        int iDataPosition = parcel.dataPosition();
        if (c != 20293) {
            throw new sf1("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i))), parcel);
        }
        int i2 = iM8886B + iDataPosition;
        if (i2 >= iDataPosition && i2 <= parcel.dataSize()) {
            return i2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i2).length());
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i2);
        throw new sf1(sb.toString(), parcel);
    }

    /* JADX INFO: renamed from: K */
    public static final uj7 m8895K(be4 be4Var) {
        uj7 uj7VarM11972s = C0863x8.m11972s(be4Var, true);
        long jMo644u = be4Var.mo644u(uj7VarM11972s.m10734h());
        long jMo644u2 = be4Var.mo644u(uj7VarM11972s.m10731e());
        return new uj7(Float.intBitsToFloat((int) (jMo644u >> 32)), Float.intBitsToFloat((int) (jMo644u & 4294967295L)), Float.intBitsToFloat((int) (jMo644u2 >> 32)), Float.intBitsToFloat((int) (jMo644u2 & 4294967295L)));
    }

    /* JADX INFO: renamed from: L */
    public static void m8896L(Parcel parcel, int i, int i2) {
        int iM8886B = m8886B(parcel, i);
        if (iM8886B == i2) {
            return;
        }
        String hexString = Integer.toHexString(iM8886B);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iM8886B).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(iM8886B);
        throw new sf1(tc5.m10173p(sb, " (0x", hexString, ")"), parcel);
    }

    /* JADX INFO: renamed from: M */
    public static boolean m8897M(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static final void m8898a(Object obj, String str, ob5 ob5Var, k93 k93Var, int i, int i2) {
        int i3 = i << 3;
        x11.m11783b(obj, str, ab8.m217a((Context) k93Var.m6078j(AbstractC0097ck.f4513b)), ob5Var, null, fv7.f10109n, (i2 & 64) != 0 ? tm1.f34372b : tm1.f34371a, 1.0f, null, 1, true, k93Var, (i & 126) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (234881024 & i3) | (i3 & 1879048192), (i >> 27) & 14);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x01bf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean, int] */
    /* JADX INFO: renamed from: b */
    public static final void m8899b(final List list, final long j, final ob5 ob5Var, final y80 y80Var, final boolean z, final boolean z2, final oa1 oa1Var, final String str, k93 k93Var, final int i) {
        int i2;
        final String str2;
        k93 k93Var2;
        za5 za5Var;
        Object c0314ie;
        oa1 oa1Var2;
        ef5 ef5Var;
        Object obj;
        char c;
        za5 za5Var2;
        ?? r8;
        boolean z3;
        Object obj2;
        Object obj3;
        int i3;
        Object or4Var;
        v80 v80Var;
        y80 y80Var2;
        k93 k93Var3;
        k93 k93Var4;
        k93Var.m6067d0(58023267);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(list) : k93Var.m6074h(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6068e(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6070f(y80Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6072g(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6072g(z2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= (2097152 & i) == 0 ? k93Var.m6070f(oa1Var) : k93Var.m6074h(oa1Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= k93Var.m6070f(str) ? 8388608 : 4194304;
        }
        if (k93Var.m6053T(i2 & 1, (4793491 & i2) != 4793490)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            if (bc1.m1006d(j) != 1.0f || ua9.m10669a(j, bc1.f2455i)) {
                fr2.m3618q("An opaque theme background is required");
                return;
            }
            boolean z4 = (i2 & 112) == 32;
            Object objM6051Q = k93Var.m6051Q();
            boolean z5 = z4;
            Object obj4 = ti1.f33974a;
            if (z5 || objM6051Q == obj4) {
                objM6051Q = new bc1(bc1.m1004b(j, sc1.f32081e));
                k93Var.m6083l0(objM6051Q);
            }
            long j2 = ((bc1) objM6051Q).f2457a;
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2815i(ob5Var), j, e65.f7205r);
            int i4 = (i2 & 14) | 64 | ((i2 >> 15) & 112);
            k93Var.m6065c0(-1058159621);
            if (list.isEmpty()) {
                k93Var.m6090p(false);
                oa1Var2 = oa1Var;
                j2 = j2;
                obj = obj4;
                c = 0;
                r8 = 0;
                za5Var2 = null;
            } else {
                boolean z6 = (((i4 & 14) ^ 6) > 4 && k93Var.m6070f(list)) || (i4 & 6) == 4;
                Object objM6051Q2 = k93Var.m6051Q();
                Object obj5 = objM6051Q2;
                if (z6 || objM6051Q2 == obj4) {
                    ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((u80) it.next()).f35266a);
                    }
                    k93Var.m6083l0(arrayList);
                    obj5 = arrayList;
                }
                List list2 = (List) obj5;
                int i5 = (i4 & 112) ^ 48;
                boolean z7 = (i5 > 32 && k93Var.m6070f(oa1Var)) || (i4 & 48) == 32;
                Object objM6051Q3 = k93Var.m6051Q();
                if (z7 || objM6051Q3 == obj4) {
                    oa1Var.getClass();
                    list2.getClass();
                    w80 w80Var = (w80) ((mg8) oa1Var.f25078l).getValue();
                    if (w80Var == null) {
                        za5Var = null;
                    } else {
                        if (!w80Var.f38346a.equals(list2)) {
                            w80Var = null;
                        }
                        if (w80Var != null) {
                            za5Var = w80Var.f38347b;
                        } else {
                            za5Var = null;
                        }
                    }
                    objM6051Q3 = i15.m4847q(za5Var);
                    k93Var.m6083l0(objM6051Q3);
                }
                ef5 ef5Var2 = (ef5) objM6051Q3;
                ef5 ef5VarM4851u = i15.m4851u(list, k93Var);
                ef5 ef5VarM4851u2 = i15.m4851u(list2, k93Var);
                boolean zM6070f = k93Var.m6070f(ef5VarM4851u) | ((i5 > 32 && k93Var.m6074h(oa1Var)) || (i4 & 48) == 32) | k93Var.m6070f(ef5VarM4851u2) | k93Var.m6070f(ef5Var2);
                Object objM6051Q4 = k93Var.m6051Q();
                if (zM6070f || objM6051Q4 == obj4) {
                    oa1Var2 = oa1Var;
                    ef5Var = ef5Var2;
                    obj = obj4;
                    c = 0;
                    c0314ie = new C0314ie(ef5VarM4851u, oa1Var2, ef5VarM4851u2, ef5Var, (nn1) null);
                    k93Var.m6083l0(c0314ie);
                } else {
                    oa1Var2 = oa1Var;
                    c0314ie = objM6051Q4;
                    ef5Var = ef5Var2;
                    obj = obj4;
                    c = 0;
                }
                ni0.m7556k((m83) c0314ie, k93Var, oa1Var2);
                za5Var2 = (za5) ef5Var.getValue();
                r8 = 0;
                k93Var.m6090p(false);
            }
            if (za5Var2 == null) {
                k93Var.m6065c0(1995019731);
                qz0.m9034a(ob5VarM11969p, k93Var, r8);
                k93Var.m6090p(r8);
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    final byte b = 0;
                    final oa1 oa1Var3 = oa1Var2;
                    hj7VarM6095u.f12920d = new m83() { // from class: nr4
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj6, Object obj7) {
                            byte b2 = b;
                            dc9 dc9Var = dc9.f5870a;
                            int i6 = i;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj7).getClass();
                                    int iM4828F = i15.m4828F(i6 | 1);
                                    qr4.m8899b(list, j, ob5Var, y80Var, z, z2, oa1Var3, str, (k93) obj6, iM4828F);
                                    break;
                                default:
                                    ((Integer) obj7).getClass();
                                    int iM4828F2 = i15.m4828F(i6 | 1);
                                    qr4.m8899b(list, j, ob5Var, y80Var, z, z2, oa1Var3, str, (k93) obj6, iM4828F2);
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    return;
                }
                return;
            }
            str2 = str;
            k93Var.m6065c0(1995062015);
            k93Var.m6090p(r8);
            boolean zM6070f2 = k93Var.m6070f(za5Var2) | ((29360128 & i2) == c);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q5 == obj) {
                List list3 = za5Var2.f43086a;
                LinkedHashMap linkedHashMap = za5Var2.f43087b;
                List list4 = (List) linkedHashMap.get(str2);
                if (list4 == null) {
                    z3 = true;
                    obj2 = list3;
                } else {
                    z3 = true;
                    obj2 = list3;
                    if (linkedHashMap.size() != 1) {
                        s04 s04VarM13045x = zl5.m13045x(list3);
                        ArrayList arrayList2 = new ArrayList(yb1.m12566V(s04VarM13045x, 10));
                        Iterator it2 = s04VarM13045x.iterator();
                        while (((r04) it2).f29677k) {
                            int iNextInt = ((l04) it2).nextInt();
                            arrayList2.add(za5.m12907a(za5.m12907a((na4) list3.get(iNextInt), (na4) za5Var2.f43089d.get(iNextInt), 0.1f), (na4) list4.get(iNextInt), ((Number) za5Var2.f43088c.get(iNextInt)).floatValue()));
                        }
                        obj2 = arrayList2;
                    }
                }
                k93Var.m6083l0(obj2);
                obj3 = obj2;
            } else {
                z3 = true;
                obj3 = objM6051Q5;
            }
            List list5 = (List) obj3;
            Object objM6051Q6 = k93Var.m6051Q();
            if (objM6051Q6 == obj) {
                objM6051Q6 = new v80(list5);
                k93Var.m6083l0(objM6051Q6);
            }
            v80 v80Var2 = (v80) objM6051Q6;
            boolean z8 = (!z || !z2 || y80Var.f41498a <= 0.0f || ((en4) vv6.m11127m(((mn4) k93Var.m6078j(os4.f26174a)).mo1185g(), k93Var).getValue()).compareTo(en4.f8027m) < 0) ? false : z3;
            ContentResolver contentResolver = ((Context) k93Var.m6078j(AbstractC0097ck.f4513b)).getContentResolver();
            boolean zM6070f3 = k93Var.m6070f(contentResolver);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q7 == obj) {
                objM6051Q7 = i15.m4847q(Boolean.valueOf(AbstractC0820w2.m11254n(contentResolver)));
                k93Var.m6083l0(objM6051Q7);
            }
            ef5 ef5Var3 = (ef5) objM6051Q7;
            boolean zM6070f4 = k93Var.m6070f(ef5Var3) | k93Var.m6074h(contentResolver);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q8 == obj) {
                i3 = 0;
                objM6051Q8 = new a90(contentResolver, ef5Var3, (byte) 0);
                k93Var.m6083l0(objM6051Q8);
            } else {
                i3 = 0;
            }
            ni0.m7542b(contentResolver, (y73) objM6051Q8, k93Var);
            Boolean bool = (Boolean) ef5Var3.getValue();
            boolean zBooleanValue = bool.booleanValue();
            int i6 = i3;
            int i7 = i2;
            Object obj6 = obj;
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(y80Var.f41499b, (!z8 || zBooleanValue) ? x11.m11774K() : x11.m11780Q(800, i3, null, 6), "atmosphere-speed", k93Var, 3072, 20);
            boolean z9 = y80Var.f41499b > 0.0f ? 1 : i6;
            Object[] objArr = {v80Var2, Boolean.valueOf(z8), bool, list5, Boolean.valueOf(z9), Integer.valueOf(y80Var.f41505h)};
            boolean zM6074h = k93Var.m6074h(v80Var2) | k93Var.m6074h(list5) | k93Var.m6072g(zBooleanValue) | ((((i7 & 7168) ^ 3072) > 2048 && k93Var.m6070f(y80Var)) || (i7 & 3072) == 2048) | k93Var.m6072g(z8) | k93Var.m6072g(z9) | k93Var.m6070f(jg8VarM8873b);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6074h || objM6051Q9 == obj6) {
                k93 k93Var5 = k93Var;
                v80Var = v80Var2;
                or4Var = new or4(v80Var, list5, zBooleanValue, y80Var, z8, z9, jg8VarM8873b, null);
                y80Var2 = y80Var;
                k93Var5.m6083l0(or4Var);
                k93Var3 = k93Var5;
            } else {
                k93Var3 = k93Var;
                v80Var = v80Var2;
                y80Var2 = y80Var;
                or4Var = objM6051Q9;
            }
            ni0.m7562n(objArr, (m83) or4Var, k93Var3);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l = k93Var3.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM11969p);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(te4.f33812a0);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var3, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var3, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var3);
            tt4.m10372G(fv7.f10073D, k93Var3, ob5VarM11941P);
            if (!z || y80Var2.f41498a <= 0.0f) {
                k93 k93Var6 = k93Var3;
                k93Var6.m6065c0(1595270405);
                k93Var6.m6090p(false);
                k93Var4 = k93Var6;
            } else {
                k93Var3.m6065c0(1595135865);
                y80 y80Var3 = y80Var2;
                k93 k93Var7 = k93Var3;
                AbstractC0820w2.m11242b(ob8.m7958b(ob8.m7962f(lb5.f19503i, 1.0f), y80Var2.f41504g), v80Var, y80Var3, j2, k93Var7, 64 | ((i7 >> 3) & 896));
                k93Var7.m6090p(false);
                k93Var4 = k93Var7;
            }
            k93Var4.m6090p(true);
            k93Var2 = k93Var4;
        } else {
            str2 = str;
            k93 k93Var8 = k93Var;
            k93Var8.m6056W();
            k93Var2 = k93Var8;
        }
        hj7 hj7VarM6095u2 = k93Var2.m6095u();
        if (hj7VarM6095u2 != null) {
            final byte b2 = 1;
            hj7VarM6095u2.f12920d = new m83() { // from class: nr4
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj7, Object obj8) {
                    byte b3 = b2;
                    dc9 dc9Var = dc9.f5870a;
                    int i8 = i;
                    switch (b3) {
                        case 0:
                            ((Integer) obj8).getClass();
                            int iM4828F = i15.m4828F(i8 | 1);
                            qr4.m8899b(list, j, ob5Var, y80Var, z, z2, oa1Var, str2, (k93) obj7, iM4828F);
                            break;
                        default:
                            ((Integer) obj8).getClass();
                            int iM4828F2 = i15.m4828F(i8 | 1);
                            qr4.m8899b(list, j, ob5Var, y80Var, z, z2, oa1Var, str2, (k93) obj7, iM4828F2);
                            break;
                    }
                    return dc9Var;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final long m8900c(int i, int i2) {
        if (i < 0 || i2 < 0) {
            ty3.m10581a("start and end cannot be negative. [start: " + i + ", end: " + i2 + "]");
        }
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        int i3 = dx8.f6869c;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x017c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0180  */
    /* JADX WARN: Code duplicated, block: B:112:0x0185  */
    /* JADX WARN: Code duplicated, block: B:114:0x018b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0197  */
    /* JADX WARN: Code duplicated, block: B:119:0x019a  */
    /* JADX WARN: Code duplicated, block: B:121:0x019e  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:128:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:131:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:143:0x01da  */
    /* JADX WARN: Code duplicated, block: B:144:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:146:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:148:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:155:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:157:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:159:0x0201  */
    /* JADX WARN: Code duplicated, block: B:161:0x020b  */
    /* JADX WARN: Code duplicated, block: B:165:0x0215  */
    /* JADX WARN: Code duplicated, block: B:167:0x021a  */
    /* JADX WARN: Code duplicated, block: B:169:0x021e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0226  */
    /* JADX WARN: Code duplicated, block: B:175:0x0239  */
    /* JADX WARN: Code duplicated, block: B:178:0x0245  */
    /* JADX WARN: Code duplicated, block: B:181:0x024e  */
    /* JADX WARN: Code duplicated, block: B:183:0x0252  */
    /* JADX WARN: Code duplicated, block: B:185:0x0258  */
    /* JADX WARN: Code duplicated, block: B:187:0x0267  */
    /* JADX WARN: Code duplicated, block: B:190:0x026c  */
    /* JADX WARN: Code duplicated, block: B:191:0x026f  */
    /* JADX WARN: Code duplicated, block: B:193:0x0273  */
    /* JADX WARN: Code duplicated, block: B:194:0x0276  */
    /* JADX WARN: Code duplicated, block: B:196:0x027a  */
    /* JADX WARN: Code duplicated, block: B:197:0x027d  */
    /* JADX WARN: Code duplicated, block: B:199:0x0281  */
    /* JADX WARN: Code duplicated, block: B:200:0x0284  */
    /* JADX WARN: Code duplicated, block: B:202:0x0288  */
    /* JADX WARN: Code duplicated, block: B:203:0x028a  */
    /* JADX WARN: Code duplicated, block: B:205:0x028e  */
    /* JADX WARN: Code duplicated, block: B:206:0x0290  */
    /* JADX WARN: Code duplicated, block: B:208:0x0294  */
    /* JADX WARN: Code duplicated, block: B:209:0x0297  */
    /* JADX WARN: Code duplicated, block: B:211:0x029b  */
    /* JADX WARN: Code duplicated, block: B:213:0x029e  */
    /* JADX WARN: Code duplicated, block: B:214:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:217:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:218:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:221:0x02c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:222:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:225:0x02d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:227:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:229:0x0302 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:230:0x0304  */
    /* JADX WARN: Code duplicated, block: B:233:0x0316  */
    /* JADX WARN: Code duplicated, block: B:234:0x0319  */
    /* JADX WARN: Code duplicated, block: B:236:0x031c  */
    /* JADX WARN: Code duplicated, block: B:237:0x0329  */
    /* JADX WARN: Code duplicated, block: B:239:0x033a  */
    /* JADX WARN: Code duplicated, block: B:240:0x0341  */
    /* JADX WARN: Code duplicated, block: B:242:0x0344 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:248:0x0372  */
    /* JADX WARN: Code duplicated, block: B:251:0x0397 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:252:0x0399  */
    /* JADX WARN: Code duplicated, block: B:255:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:260:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:263:0x03e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:265:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:268:0x042b  */
    /* JADX WARN: Code duplicated, block: B:273:0x0437  */
    /* JADX WARN: Code duplicated, block: B:276:0x043f  */
    /* JADX WARN: Code duplicated, block: B:281:0x044b  */
    /* JADX WARN: Code duplicated, block: B:284:0x045a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:285:0x045c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:286:0x045e  */
    /* JADX WARN: Code duplicated, block: B:287:0x0466  */
    /* JADX WARN: Code duplicated, block: B:291:0x047e  */
    /* JADX WARN: Code duplicated, block: B:293:0x048e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:294:0x0490  */
    /* JADX WARN: Code duplicated, block: B:297:0x04a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:298:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:301:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:304:0x04fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:306:0x0502  */
    /* JADX WARN: Code duplicated, block: B:309:0x0526 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:310:0x0528  */
    /* JADX WARN: Code duplicated, block: B:313:0x0542 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:314:0x0544  */
    /* JADX WARN: Code duplicated, block: B:316:0x0556  */
    /* JADX WARN: Code duplicated, block: B:318:0x0567  */
    /* JADX WARN: Code duplicated, block: B:319:0x0587  */
    /* JADX WARN: Code duplicated, block: B:322:0x05b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:323:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:326:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:327:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:329:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:330:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:332:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:333:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:335:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:337:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:340:0x0606  */
    /* JADX WARN: Code duplicated, block: B:345:0x0612  */
    /* JADX WARN: Code duplicated, block: B:348:0x061a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:350:0x061f  */
    /* JADX WARN: Code duplicated, block: B:353:0x0634  */
    /* JADX WARN: Code duplicated, block: B:381:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:384:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:385:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:387:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:388:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:390:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:391:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:393:0x0706  */
    /* JADX WARN: Code duplicated, block: B:395:0x070e  */
    /* JADX WARN: Code duplicated, block: B:397:0x0717  */
    /* JADX WARN: Code duplicated, block: B:398:0x073a  */
    /* JADX WARN: Code duplicated, block: B:401:0x077e  */
    /* JADX WARN: Code duplicated, block: B:410:0x0791  */
    /* JADX WARN: Code duplicated, block: B:412:0x0794  */
    /* JADX WARN: Code duplicated, block: B:413:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:415:0x07b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:417:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:421:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:422:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:424:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:429:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:432:0x080a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:434:0x080f  */
    /* JADX WARN: Code duplicated, block: B:437:0x0824 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:454:0x0896  */
    /* JADX WARN: Code duplicated, block: B:456:0x08ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:472:0x0900  */
    /* JADX WARN: Code duplicated, block: B:474:0x090c  */
    /* JADX WARN: Code duplicated, block: B:475:0x090f  */
    /* JADX WARN: Code duplicated, block: B:478:0x0918  */
    /* JADX WARN: Code duplicated, block: B:481:0x0921  */
    /* JADX WARN: Code duplicated, block: B:483:0x0924  */
    /* JADX WARN: Code duplicated, block: B:484:0x0931  */
    /* JADX WARN: Code duplicated, block: B:486:0x0948 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:487:0x094a  */
    /* JADX WARN: Code duplicated, block: B:490:0x095e  */
    /* JADX WARN: Code duplicated, block: B:493:0x0969  */
    /* JADX WARN: Code duplicated, block: B:495:0x096c  */
    /* JADX WARN: Code duplicated, block: B:496:0x0978  */
    /* JADX WARN: Code duplicated, block: B:498:0x098d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:499:0x098f  */
    /* JADX WARN: Code duplicated, block: B:502:0x0a05  */
    /* JADX WARN: Code duplicated, block: B:505:0x0a22  */
    /* JADX WARN: Code duplicated, block: B:507:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v65 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34, types: [by5, cl8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v73 */
    /* JADX INFO: renamed from: d */
    public static final void m8901d(final j39 j39Var, final w73 w73Var, y73 y73Var, final m83 m83Var, w73 w73Var2, y73 y73Var2, y73 y73Var3, y73 y73Var4, boolean z, w73 w73Var3, final m83 m83Var2, boolean z2, final y73 y73Var5, final y73 y73Var6, l69 l69Var, w73 w73Var4, bh1 bh1Var, k93 k93Var, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean zM6074h;
        int i13;
        int i14;
        int i15;
        boolean z3;
        final w73 w73Var5;
        final y73 y73Var7;
        final y73 y73Var8;
        final boolean z4;
        final w73 w73Var6;
        final boolean z5;
        final w73 w73Var7;
        final bh1 bh1Var2;
        final y73 y73Var9;
        final l69 l69Var2;
        final y73 y73Var10;
        hj7 hj7VarM6095u;
        C0769up c0769up;
        y73 y73Var11;
        w73 w73Var8;
        y73 y73Var12;
        y73 y73Var13;
        y73 y73Var14;
        boolean z6;
        w73 w73Var9;
        boolean z7;
        w73 w73Var10;
        bh1 bh1Var3;
        qx7 qx7VarM1626a;
        boolean zM6070f;
        Object objM6051Q;
        ig9 ig9Var;
        qx7 qx7VarM1626a2;
        boolean zM6070f2;
        Object objM6051Q2;
        ?? r3;
        id0 id0Var;
        se7 se7Var;
        ef5 ef5VarM3832u;
        t07 t07Var;
        r69 r69Var;
        boolean zM6070f3;
        Object obj;
        ef5 ef5Var;
        int i16;
        t07 t07Var2;
        boolean z8;
        boolean zM6074h2;
        Object c0879xo;
        int i17;
        String str;
        int i18;
        t07 t07Var3;
        j39 j39Var2;
        boolean z9;
        boolean z10;
        boolean zM6070f4;
        l69 l69Var3;
        Object obj2;
        ih6 ih6Var;
        String string;
        String str2;
        ?? r10;
        final s69 s69Var;
        t69 t69Var;
        ?? r6;
        qx7 qx7VarM1626a3;
        boolean zM6070f5;
        Object objM6051Q3;
        r39 r39Var;
        se7 se7Var2;
        ef5 ef5VarM3832u2;
        Map map;
        u39 u39Var;
        ef5 ef5VarM4851u;
        boolean z11;
        boolean z12;
        Object obj3;
        String str3;
        ef5 ef5Var2;
        boolean z13;
        boolean z14;
        w73 w73Var11;
        r78 r78VarM4225D;
        se7 se7Var3;
        ef5 ef5VarM3832u3;
        s78 s78Var;
        va1 va1Var;
        y73 y73VarM8835D;
        boolean z15;
        s69 s69Var2;
        boolean zM6074h3;
        Object obj4;
        boolean z16;
        w73 w73Var12;
        boolean z17;
        boolean z18;
        Object obj5;
        y73 y73Var15;
        w73 w73Var13;
        w73 w73Var14;
        y73 y73Var16;
        String str4;
        boolean zM6070f6;
        Object obj6;
        w73 w73Var15;
        y73 y73Var17;
        boolean zM6070f7;
        Object obj7;
        w73 w73Var16;
        Object obj8;
        boolean zM6074h4;
        Object obj9;
        boolean zM6074h5;
        Object objM6051Q4;
        Object objM6051Q5;
        Object obj10;
        zo1 zo1Var;
        ef5 ef5VarM4851u2;
        ef5 ef5VarM4851u3;
        boolean zM6070f8;
        boolean z19;
        Object obj11;
        boolean zM6074h6;
        Object obj12;
        boolean zM6074h7;
        Object obj13;
        Object objM6051Q6;
        Object obj14;
        int i19;
        int i20;
        boolean zM6074h8;
        l69 l69Var4 = l69Var;
        String str5 = j39Var.f15652b;
        String str6 = j39Var.f15651a;
        w73Var.getClass();
        k93Var.m6067d0(1082554133);
        if ((i & 6) == 0) {
            i4 = i | ((i & 8) == 0 ? k93Var.m6070f(j39Var) : k93Var.m6074h(j39Var) ? 4 : 2);
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        int i21 = i4;
        int i22 = i3 & 4;
        if (i22 != 0) {
            i5 = i21 | 384;
        } else {
            int i23 = i21;
            if ((i & 384) == 0) {
                i23 |= k93Var.m6074h(y73Var) ? 256 : 128;
            }
            i5 = i23;
        }
        int i24 = i5 | 27648;
        if ((i & 196608) == 0) {
            i24 |= k93Var.m6074h(m83Var) ? 131072 : 65536;
        }
        int i25 = i3 & 64;
        int i26 = i24;
        if (i25 != 0) {
            i26 |= 1572864;
        } else if ((i & 1572864) == 0) {
            i26 |= k93Var.m6074h(w73Var2) ? 1048576 : 524288;
        }
        int i27 = i3 & 128;
        if (i27 != 0) {
            i26 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i26 |= (i & 16777216) == 0 ? k93Var.m6070f(y73Var2) : k93Var.m6074h(y73Var2) ? 8388608 : 4194304;
        }
        int i28 = i3 & 256;
        if (i28 != 0) {
            i26 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i26 |= (i & 134217728) == 0 ? k93Var.m6070f(y73Var3) : k93Var.m6074h(y73Var3) ? 67108864 : 33554432;
        }
        int i29 = i3 & 512;
        int i30 = 805306368;
        if (i29 != 0) {
            i26 |= i30;
        } else if ((i & 805306368) == 0) {
            i30 = (i & 1073741824) == 0 ? k93Var.m6070f(y73Var4) : k93Var.m6074h(y73Var4) ? 536870912 : 268435456;
            i26 |= i30;
        }
        int i31 = i26;
        int i32 = i3 & 1024;
        if (i32 != 0) {
            i6 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i6 = i2 | (k93Var.m6072g(z) ? 4 : 2);
        } else {
            i6 = i2;
        }
        int i33 = i3 & 2048;
        if (i33 == 0) {
            if ((i2 & 48) == 0) {
                i6 |= k93Var.m6074h(w73Var3) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if ((i2 & 512) == 0) {
                    zM6074h8 = k93Var.m6070f(m83Var2);
                } else {
                    zM6074h8 = k93Var.m6074h(m83Var2);
                }
                i6 |= zM6074h8 ? 256 : 128;
            }
            i7 = i6;
            i8 = i3 & 8192;
            if (i8 != 0) {
                i7 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if (k93Var.m6072g(z2)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i7 |= i9;
            }
            i10 = i7;
            if ((i2 & 24576) == 0) {
                if (k93Var.m6074h(y73Var5)) {
                    i20 = 16384;
                } else {
                    i20 = 8192;
                }
                i11 = i10 | i20;
            } else {
                i11 = i10;
            }
            if ((i2 & 196608) == 0) {
                if (k93Var.m6074h(y73Var6)) {
                    i19 = 131072;
                } else {
                    i19 = 65536;
                }
                i11 |= i19;
            }
            i12 = i3 & 65536;
            if (i12 != 0) {
                i11 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if ((i2 & 2097152) == 0) {
                    zM6074h = k93Var.m6070f(l69Var4);
                } else {
                    zM6074h = k93Var.m6074h(l69Var4);
                }
                i11 |= zM6074h ? 1048576 : 524288;
            }
            i13 = i3 & 131072;
            if (i13 != 0) {
                if ((i2 & 12582912) == 0) {
                    i14 = i11 | (k93Var.m6074h(w73Var4) ? 8388608 : 4194304);
                }
                i15 = i3 & 262144;
                if (i15 != 0) {
                    i14 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    i14 |= k93Var.m6074h(bh1Var) ? 67108864 : 33554432;
                }
                int i34 = i14;
                if ((i31 & 306783379) == 306783378 || (i34 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i31 & 1, z3)) {
                    c0769up = ti1.f33974a;
                    if (i22 != 0) {
                        objM6051Q6 = k93Var.m6051Q();
                        obj14 = objM6051Q6;
                        if (objM6051Q6 == c0769up) {
                            nw8 nw8Var = new nw8((byte) 26);
                            k93Var.m6083l0(nw8Var);
                            obj14 = nw8Var;
                        }
                        y73Var11 = (y73) obj14;
                    } else {
                        y73Var11 = y73Var;
                    }
                    if (i25 != 0) {
                        w73Var8 = null;
                    } else {
                        w73Var8 = w73Var2;
                    }
                    if (i27 != 0) {
                        y73Var12 = null;
                    } else {
                        y73Var12 = y73Var2;
                    }
                    if (i28 != 0) {
                        y73Var13 = null;
                    } else {
                        y73Var13 = y73Var3;
                    }
                    if (i29 != 0) {
                        y73Var14 = null;
                    } else {
                        y73Var14 = y73Var4;
                    }
                    if (i32 != 0) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    if (i33 != 0) {
                        w73Var9 = null;
                    } else {
                        w73Var9 = w73Var3;
                    }
                    if (i8 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i12 != 0) {
                        l69Var4 = null;
                    }
                    if (i13 != 0) {
                        w73Var10 = null;
                    } else {
                        w73Var10 = w73Var4;
                    }
                    if (i15 != 0) {
                        bh1Var3 = null;
                    } else {
                        bh1Var3 = bh1Var;
                    }
                    k93Var.m6065c0(952466417);
                    qx7VarM1626a = c84.m1626a(k93Var);
                    zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = ov6.m8183k(ig9.class, qx7VarM1626a, null, null, k93Var);
                    }
                    ig9Var = (ig9) objM6051Q;
                    k93Var.m6090p(false);
                    if (ig9Var == null || y73Var6 != null) {
                        k93Var.m6065c0(952470161);
                        qx7VarM1626a2 = c84.m1626a(k93Var);
                        zM6070f2 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a2);
                        objM6051Q2 = k93Var.m6051Q();
                        if (zM6070f2 || objM6051Q2 == c0769up) {
                            objM6051Q2 = ov6.m8183k(id0.class, qx7VarM1626a2, null, null, k93Var);
                        }
                        r3 = 0;
                        k93Var.m6090p(false);
                        id0Var = (id0) objM6051Q2;
                    } else {
                        k93Var.m6065c0(-538163096);
                        k93Var.m6090p(false);
                        r3 = 0;
                        id0Var = null;
                    }
                    if (id0Var != null) {
                        se7Var = id0Var.f14322p;
                    } else {
                        se7Var = null;
                    }
                    if (se7Var == null) {
                        k93Var.m6065c0(-538104785);
                        k93Var.m6090p(r3);
                        ef5VarM3832u = null;
                    } else {
                        k93Var.m6065c0(952473106);
                        ef5VarM3832u = fy5.m3832u(se7Var, k93Var, r3);
                        k93Var.m6090p(r3);
                    }
                    if (ef5VarM3832u != null) {
                        t07Var = (t07) ef5VarM3832u.getValue();
                    } else {
                        t07Var = null;
                    }
                    if (y73Var6 == null && l69Var4 == 0) {
                        k93Var.m6065c0(952476535);
                        qx7 qx7VarM1626a4 = c84.m1626a(k93Var);
                        boolean zM6070f9 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a4);
                        Object objM6051Q7 = k93Var.m6051Q();
                        if (zM6070f9 || objM6051Q7 == c0769up) {
                            objM6051Q7 = ov6.m8183k(r69.class, qx7VarM1626a4, null, null, k93Var);
                        }
                        r69Var = (r69) objM6051Q7;
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-537959736);
                        k93Var.m6090p(false);
                        r69Var = null;
                    }
                    zM6070f3 = k93Var.m6070f(str6) | k93Var.m6070f(str5) | k93Var.m6070f(t07Var);
                    Object objM6051Q8 = k93Var.m6051Q();
                    obj = objM6051Q8;
                    if (zM6070f3 || objM6051Q8 == c0769up) {
                        ky5 ky5VarM4847q = i15.m4847q(null);
                        k93Var.m6083l0(ky5VarM4847q);
                        obj = ky5VarM4847q;
                    }
                    ef5Var = (ef5) obj;
                    boolean z20 = z6;
                    Object[] objArr = {r69Var, str6, str5, t07Var};
                    boolean zM6074h9 = k93Var.m6074h(t07Var) | k93Var.m6074h(r69Var);
                    i16 = i31 & 14;
                    t07Var2 = t07Var;
                    if (i16 != 4 || ((i31 & 8) != 0 && k93Var.m6074h(j39Var))) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zM6074h2 = zM6074h9 | z8 | k93Var.m6074h(id0Var) | k93Var.m6070f(ef5Var);
                    Object objM6051Q9 = k93Var.m6051Q();
                    if (!zM6074h2 || objM6051Q9 == c0769up) {
                        i17 = 4;
                        str = str5;
                        i18 = i16;
                        c0879xo = new C0879xo(t07Var2, r69Var, j39Var, id0Var, ef5Var, (nn1) null, (byte) 16);
                        t07Var3 = t07Var2;
                        j39Var2 = j39Var;
                        k93Var.m6083l0(c0879xo);
                    } else {
                        str = str5;
                        i18 = i16;
                        i17 = 4;
                        j39Var2 = j39Var;
                        c0879xo = objM6051Q9;
                        t07Var3 = t07Var2;
                    }
                    ni0.m7562n(objArr, (m83) c0879xo, k93Var);
                    l69 l69Var5 = (l69) ef5Var.getValue();
                    if (i18 != i17 || ((i31 & 8) != 0 && k93Var.m6070f(j39Var2))) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if ((3670016 & 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r28v5 int
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 2625
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p000.qr4.m8901d(j39, w73, y73, m83, w73, y73, y73, y73, boolean, w73, m83, boolean, y73, y73, l69, w73, bh1, k93, int, int, int):void");
                }

                /* JADX INFO: renamed from: e */
                public static final void m8902e(cf3 cf3Var, String str, int i, int i2, int i3) {
                    if (i2 == -1) {
                        int iM8893I = m8893I(i, str, i3);
                        int iM8892H = m8892H(iM8893I, str, i3);
                        if (iM8892H > iM8893I) {
                            cf3Var.mo5297j0(str.substring(iM8893I, iM8892H), wn2.f38991i);
                            return;
                        }
                        return;
                    }
                    int iM8893I2 = m8893I(i, str, i2);
                    int iM8892H2 = m8892H(iM8893I2, str, i2);
                    if (iM8892H2 > iM8893I2) {
                        String strSubstring = str.substring(iM8893I2, iM8892H2);
                        int iM8893I3 = m8893I(i2 + 1, str, i3);
                        cf3Var.m5282S0(strSubstring, str.substring(iM8893I3, m8892H(iM8893I3, str, i3)));
                    }
                }

                /* JADX INFO: renamed from: f */
                public static final long m8903f(int i, long j) {
                    int i2 = dx8.f6869c;
                    int i3 = (int) (j >> 32);
                    int i4 = i3 < 0 ? 0 : i3;
                    if (i4 > i) {
                        i4 = i;
                    }
                    int i5 = (int) (4294967295L & j);
                    int i6 = i5 >= 0 ? i5 : 0;
                    if (i6 <= i) {
                        i = i6;
                    }
                    return (i4 == i3 && i == i5) ? j : m8900c(i4, i);
                }

                /* JADX INFO: renamed from: g */
                public static final boolean m8904g(long j, uj7 uj7Var) {
                    float f = uj7Var.f35799a;
                    float f2 = uj7Var.f35801c;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                    if (f > fIntBitsToFloat || fIntBitsToFloat > f2) {
                        return false;
                    }
                    float f3 = uj7Var.f35800b;
                    float f4 = uj7Var.f35802d;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                    return f3 <= fIntBitsToFloat2 && fIntBitsToFloat2 <= f4;
                }

                /* JADX INFO: renamed from: h */
                public static StaticLayout m8905h(CharSequence charSequence, TextPaint textPaint, int i, int i2, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i3, TextUtils.TruncateAt truncateAt, int i4, int i5, boolean z, int i6, int i7, int i8, int i9) {
                    if (i2 < 0) {
                        ty3.m10581a("invalid start value");
                    }
                    int length = charSequence.length();
                    if (i2 < 0 || i2 > length) {
                        ty3.m10581a("invalid end value");
                    }
                    if (i3 < 0) {
                        ty3.m10581a("invalid maxLines value");
                    }
                    if (i < 0) {
                        ty3.m10581a("invalid width value");
                    }
                    if (i4 < 0) {
                        ty3.m10581a("invalid ellipsizedWidth value");
                    }
                    StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, i2, textPaint, i);
                    builderObtain.setTextDirection(textDirectionHeuristic);
                    builderObtain.setAlignment(alignment);
                    builderObtain.setMaxLines(i3);
                    builderObtain.setEllipsize(truncateAt);
                    builderObtain.setEllipsizedWidth(i4);
                    builderObtain.setLineSpacing(0.0f, 1.0f);
                    builderObtain.setIncludePad(z);
                    builderObtain.setBreakStrategy(i6);
                    builderObtain.setHyphenationFrequency(i9);
                    builderObtain.setIndents(null, null);
                    builderObtain.setJustificationMode(i5);
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 28) {
                        builderObtain.setUseLineSpacingFromFallbacks(true);
                    }
                    if (i10 >= 33) {
                        AbstractC0820w2.m11253m(builderObtain, i7, i8);
                    }
                    if (i10 >= 35) {
                        builderObtain.setUseBoundsForWidth(false);
                    }
                    return builderObtain.build();
                }

                /* JADX INFO: renamed from: i */
                public static Bundle m8906i(Parcel parcel, int i) {
                    int iM8886B = m8886B(parcel, i);
                    int iDataPosition = parcel.dataPosition();
                    if (iM8886B == 0) {
                        return null;
                    }
                    Bundle bundle = parcel.readBundle();
                    parcel.setDataPosition(iDataPosition + iM8886B);
                    return bundle;
                }

                /* JADX INFO: renamed from: j */
                public static byte[] m8907j(Parcel parcel, int i) {
                    int iM8886B = m8886B(parcel, i);
                    int iDataPosition = parcel.dataPosition();
                    if (iM8886B == 0) {
                        return null;
                    }
                    byte[] bArrCreateByteArray = parcel.createByteArray();
                    parcel.setDataPosition(iDataPosition + iM8886B);
                    return bArrCreateByteArray;
                }

                /* JADX INFO: renamed from: k */
                public static Parcelable m8908k(Parcel parcel, int i, Parcelable.Creator creator) {
                    int iM8886B = m8886B(parcel, i);
                    int iDataPosition = parcel.dataPosition();
                    if (iM8886B == 0) {
                        return null;
                    }
                    Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
                    parcel.setDataPosition(iDataPosition + iM8886B);
                    return parcelable;
                }

                /* JADX INFO: renamed from: l */
                public static String m8909l(Parcel parcel, int i) {
                    int iM8886B = m8886B(parcel, i);
                    int iDataPosition = parcel.dataPosition();
                    if (iM8886B == 0) {
                        return null;
                    }
                    String string = parcel.readString();
                    parcel.setDataPosition(iDataPosition + iM8886B);
                    return string;
                }

                /* JADX INFO: renamed from: m */
                public static Object[] m8910m(Parcel parcel, int i, Parcelable.Creator creator) {
                    int iM8886B = m8886B(parcel, i);
                    int iDataPosition = parcel.dataPosition();
                    if (iM8886B == 0) {
                        return null;
                    }
                    Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
                    parcel.setDataPosition(iDataPosition + iM8886B);
                    return objArrCreateTypedArray;
                }

                /* JADX INFO: renamed from: n */
                public static ArrayList m8911n(Parcel parcel, int i, Parcelable.Creator creator) {
                    int iM8886B = m8886B(parcel, i);
                    int iDataPosition = parcel.dataPosition();
                    if (iM8886B == 0) {
                        return null;
                    }
                    ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
                    parcel.setDataPosition(iDataPosition + iM8886B);
                    return arrayListCreateTypedArrayList;
                }

                /* JADX INFO: renamed from: o */
                public static final za4 m8912o(za4 za4Var) {
                    za4Var.getClass();
                    C0906ye c0906ye = za4Var.f43083l;
                    return za4.m12906a(za4Var, 0L, 0L, new C0906ye(wn2.f38991i, c0906ye.f41727b, c0906ye.f41728c, c0906ye.f41729d, c0906ye.f41730e), 10239);
                }

                /* JADX INFO: renamed from: p */
                public static void m8913p(md2 md2Var, cr4 cr4Var, o01 o01Var, float f, int i) {
                    float f2 = (i & 4) != 0 ? 1.0f : f;
                    boolean z = cr4Var instanceof iv5;
                    uu2 uu2Var = uu2.f36135a;
                    if (z) {
                        uj7 uj7Var = ((iv5) cr4Var).f15269b;
                        md2Var.mo183Y0(o01Var, (((long) Float.floatToRawIntBits(uj7Var.f35799a)) << 32) | (((long) Float.floatToRawIntBits(uj7Var.f35800b)) & 4294967295L), m8888D(uj7Var), f2, uu2Var, null, 3);
                        return;
                    }
                    if (!(cr4Var instanceof jv5)) {
                        if (cr4Var instanceof hv5) {
                            md2Var.mo176A(((hv5) cr4Var).f13378b, o01Var, f2, uu2Var, null, 3);
                            return;
                        } else {
                            fr2.m3615n();
                            return;
                        }
                    }
                    jv5 jv5Var = (jv5) cr4Var;
                    C0951zm c0951zm = jv5Var.f16825c;
                    if (c0951zm != null) {
                        md2Var.mo176A(c0951zm, o01Var, f2, uu2Var, null, 3);
                        return;
                    }
                    jt7 jt7Var = jv5Var.f16824b;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jt7Var.f16777h >> 32));
                    md2Var.mo181O0(o01Var, (((long) Float.floatToRawIntBits(jt7Var.f16770a)) << 32) | (((long) Float.floatToRawIntBits(jt7Var.f16771b)) & 4294967295L), (((long) Float.floatToRawIntBits(jt7Var.m5881b())) << 32) | (((long) Float.floatToRawIntBits(jt7Var.m5880a())) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), f2, uu2Var, null, 3);
                }

                /* JADX INFO: renamed from: q */
                public static void m8914q(md2 md2Var, cr4 cr4Var, long j, float f, int i) {
                    float f2 = (i & 4) != 0 ? 1.0f : f;
                    int i2 = (i & 32) != 0 ? 3 : 8;
                    boolean z = cr4Var instanceof iv5;
                    uu2 uu2Var = uu2.f36135a;
                    if (z) {
                        uj7 uj7Var = ((iv5) cr4Var).f15269b;
                        md2Var.mo178G0(j, (((long) Float.floatToRawIntBits(uj7Var.f35799a)) << 32) | (((long) Float.floatToRawIntBits(uj7Var.f35800b)) & 4294967295L), m8888D(uj7Var), f2, uu2Var, null, i2);
                        return;
                    }
                    if (!(cr4Var instanceof jv5)) {
                        if (cr4Var instanceof hv5) {
                            md2Var.mo190o(((hv5) cr4Var).f13378b, j, f2, uu2Var, i2);
                            return;
                        } else {
                            fr2.m3615n();
                            return;
                        }
                    }
                    jv5 jv5Var = (jv5) cr4Var;
                    C0951zm c0951zm = jv5Var.f16825c;
                    if (c0951zm != null) {
                        md2Var.mo190o(c0951zm, j, f2, uu2Var, i2);
                        return;
                    }
                    jt7 jt7Var = jv5Var.f16824b;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jt7Var.f16777h >> 32));
                    md2Var.mo189l0(j, (((long) Float.floatToRawIntBits(jt7Var.f16770a)) << 32) | (((long) Float.floatToRawIntBits(jt7Var.f16771b)) & 4294967295L), (((long) Float.floatToRawIntBits(jt7Var.m5881b())) << 32) | (((long) Float.floatToRawIntBits(jt7Var.m5880a())) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), uu2Var, f2, i2);
                }

                /* JADX INFO: renamed from: r */
                public static void m8915r(Parcel parcel, int i) {
                    if (parcel.dataPosition() == i) {
                        return;
                    }
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 26);
                    sb.append("Overread allowed size end=");
                    sb.append(i);
                    throw new sf1(sb.toString(), parcel);
                }

                /* JADX INFO: renamed from: s */
                public static final String m8916s(uk5 uk5Var, String str) {
                    if (z14.m12812k(uk5Var, qk5.f28926i)) {
                        return jd4.m5641b(mc4.f21986z8, str);
                    }
                    if (!(uk5Var instanceof pk5)) {
                        return jd4.m5641b(mc4.f21687g4, str);
                    }
                    int i = ((pk5) uk5Var).f27406i;
                    if (i == 401 || i == 403) {
                        return jd4.m5641b(mc4.f21914ub, str);
                    }
                    return i != 429 ? jd4.m5641b(mc4.f21687g4, str) : jd4.m5641b(mc4.f21636cd, new Object[0]);
                }

                /* JADX INFO: renamed from: t */
                public static final ku6 m8917t(View view) {
                    ku6 ku6Var = (ku6) view.getTag(R.id.pooling_container_listener_holder_tag);
                    if (ku6Var != null) {
                        return ku6Var;
                    }
                    ku6 ku6Var2 = new ku6();
                    view.setTag(R.id.pooling_container_listener_holder_tag, ku6Var2);
                    return ku6Var2;
                }

                /* JADX INFO: renamed from: u */
                public static final pr3 m8918u() {
                    pr3 pr3Var = f29259a;
                    if (pr3Var != null) {
                        return pr3Var;
                    }
                    or3 or3Var = new or3("Filled.Repeat", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i = hi9.f12865a;
                    te8 te8Var = new te8(bc1.f2448b);
                    vk1 vk1Var = new vk1((byte) 14);
                    vk1Var.m11052F(7.0f, 7.0f);
                    vk1Var.m11048B(10.0f);
                    vk1Var.m11061O(3.0f);
                    vk1Var.m11050D(4.0f, -4.0f);
                    vk1Var.m11050D(-4.0f, -4.0f);
                    vk1Var.m11061O(3.0f);
                    vk1Var.m11049C(5.0f, 5.0f);
                    vk1Var.m11061O(6.0f);
                    vk1Var.m11048B(2.0f);
                    vk1Var.m11049C(7.0f, 7.0f);
                    vk1Var.m11064w();
                    vk1Var.m11052F(17.0f, 17.0f);
                    vk1Var.m11049C(7.0f, 17.0f);
                    vk1Var.m11061O(-3.0f);
                    vk1Var.m11050D(-4.0f, 4.0f);
                    vk1Var.m11050D(4.0f, 4.0f);
                    vk1Var.m11061O(-3.0f);
                    vk1Var.m11048B(12.0f);
                    vk1Var.m11061O(-6.0f);
                    vk1Var.m11048B(-2.0f);
                    vk1Var.m11061O(4.0f);
                    vk1Var.m11064w();
                    or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                    pr3 pr3VarM8125e = or3Var.m8125e();
                    f29259a = pr3VarM8125e;
                    return pr3VarM8125e;
                }

                /* JADX INFO: renamed from: v */
                public static final boolean m8919v(String str) {
                    return str == null || !nl8.m7654p0(str);
                }

                /* JADX INFO: renamed from: w */
                public static final boolean m8920w(s96 s96Var) {
                    if (s96Var == null) {
                        return true;
                    }
                    if (s96Var instanceof n96) {
                        return !nl8.m7654p0(((n96) s96Var).f23454a);
                    }
                    if (s96Var instanceof k96) {
                        return !nl8.m7654p0(((k96) s96Var).f17501a);
                    }
                    if (s96Var instanceof r96) {
                        return !nl8.m7654p0(((r96) s96Var).f30179a);
                    }
                    fr2.m3615n();
                    return false;
                }

                /* JADX INFO: renamed from: x */
                public static ay5 m8921x(String str) {
                    int i;
                    str.getClass();
                    if (str.length() - 1 < 0) {
                        ay5.f1841b.getClass();
                        return zx5.f44059b;
                    }
                    zx5 zx5Var = ay5.f1841b;
                    cf3 cf3Var = new cf3((byte) 1);
                    int length = str.length() - 1;
                    int i2 = 0;
                    int i3 = -1;
                    if (length >= 0) {
                        int i4 = 0;
                        i = 0;
                        int i5 = -1;
                        while (true) {
                            if (i2 != 1000) {
                                char cCharAt = str.charAt(i4);
                                if (cCharAt == '&') {
                                    m8902e(cf3Var, str, i, i5, i4);
                                    i = i4 + 1;
                                    i2++;
                                    i5 = -1;
                                } else if (cCharAt == '=' && i5 == -1) {
                                    i5 = i4;
                                }
                                if (i4 == length) {
                                    i3 = i5;
                                    break;
                                }
                                i4++;
                            }
                            return new cy5((Map) cf3Var.f15247i, true);
                        }
                    }
                    i = 0;
                    if (i2 != 1000) {
                        m8902e(cf3Var, str, i, i3, str.length());
                    }
                    return new cy5((Map) cf3Var.f15247i, true);
                }

                /* JADX INFO: renamed from: y */
                public static boolean m8922y(Parcel parcel, int i) {
                    m8896L(parcel, i, 4);
                    return parcel.readInt() != 0;
                }

                /* JADX INFO: renamed from: z */
                public static int m8923z(Parcel parcel, int i) {
                    m8896L(parcel, i, 4);
                    return parcel.readInt();
                }
            }
