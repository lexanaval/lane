package p000;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lq4 {

    /* JADX INFO: renamed from: a */
    public static pr3 f20233a = null;

    /* JADX INFO: renamed from: b */
    public static final float f20234b = 0.38f;

    /* JADX INFO: renamed from: c */
    public static pr3 f20235c;

    /* JADX INFO: renamed from: A */
    public static final int m6937A(String str) {
        pa9 pa9VarM6938B = m6938B(16, str);
        if (pa9VarM6938B != null) {
            return pa9VarM6938B.f27050i;
        }
        ul8.m10756T(str);
        throw null;
    }

    /* JADX INFO: renamed from: B */
    public static final pa9 m6938B(int i, String str) {
        int i2;
        vv6.m11125k(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i2 = 0;
        }
        int iDivideUnsigned = 119304647;
        while (i2 < length) {
            int iDigit = Character.digit((int) str.charAt(i2), i);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i3, iDivideUnsigned) > 0) {
                if (iDivideUnsigned != 119304647) {
                    return null;
                }
                iDivideUnsigned = Integer.divideUnsigned(-1, i);
                if (Integer.compareUnsigned(i3, iDivideUnsigned) > 0) {
                    return null;
                }
            }
            int i4 = i3 * i;
            int i5 = iDigit + i4;
            if (Integer.compareUnsigned(i5, i4) < 0) {
                return null;
            }
            i2++;
            i3 = i5;
        }
        return new pa9(i3);
    }

    /* JADX INFO: renamed from: C */
    public static final ua9 m6939C(String str) {
        str.getClass();
        vv6.m11125k(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j = 0;
        long j2 = 512409557603043100L;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j, j2) > 0) {
                if (j2 != 512409557603043100L) {
                    return null;
                }
                j2 = 1844674407370955161L;
                if (Long.compareUnsigned(j, 1844674407370955161L) > 0) {
                    return null;
                }
            }
            long j3 = j * 10;
            long j4 = (((long) iDigit) & 4294967295L) + j3;
            if (Long.compareUnsigned(j4, j3) < 0) {
                return null;
            }
            i++;
            j = j4;
        }
        return new ua9(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009a, code lost:
    
        if (r15 == r6) goto L32;
     */
    /* JADX INFO: renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m6940D(p000.ep8 r12, p000.rs8 r13, p000.ft6 r14, p000.ev0 r15) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.lq4.m6940D(ep8, rs8, ft6, ev0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00bd, code lost:
    
        if (r15 == r6) goto L45;
     */
    /* JADX INFO: renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m6941E(p000.ep8 r11, p000.rs8 r12, p000.ft6 r13, int r14, p000.ev0 r15) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.lq4.m6941E(ep8, rs8, ft6, int, ev0):java.lang.Object");
    }

    /* JADX INFO: renamed from: a */
    public static final v86 m6942a(j39 j39Var, n56 n56Var, e19 e19Var) {
        String str;
        w86 w86VarM6943b = m6943b(j39Var);
        String str2 = n56Var.f23283a;
        String strM11687f = n56Var.f23287e;
        String str3 = w86VarM6943b.f38358a;
        String str4 = w86VarM6943b.f38359b;
        String str5 = w86VarM6943b.f38360c;
        String str6 = w86VarM6943b.f38361d;
        String str7 = w86VarM6943b.f38363f;
        boolean z = n56Var.f23292j;
        e19 e19Var2 = e19.f7035j;
        if (z) {
            str = "audio/flac";
        } else {
            str = (e19Var == e19Var2 && nl8.m7641c0(j39Var.f15652b, "spotify", true)) ? "audio/mp4" : null;
        }
        long j = e19Var == e19Var2 ? w86VarM6943b.f38362e : 0L;
        Double d = n56Var.f23285c;
        long j2 = j;
        Double d2 = n56Var.f23286d;
        if (n56Var.f23288f == null && e19Var != e19Var2) {
            String str8 = e19Var.f7041i;
            if (strM11687f == null) {
                strM11687f = nl8.m7634G0(n56Var.f23283a, '?');
            }
            strM11687f = wv8.m11687f("effect:", str8, ":", strM11687f);
        }
        return new v86(str2, str3, str4, str5, str6, str, j2, d, d2, strM11687f, n56Var.f23288f, str7, n56Var.f23289g, !n56Var.f23290h, null, 100352);
    }

    /* JADX INFO: renamed from: b */
    public static final w86 m6943b(j39 j39Var) {
        String str = j39Var.f15651a;
        String str2 = j39Var.f15653c;
        String str3 = j39Var.f15654d;
        String str4 = j39Var.f15655e;
        String str5 = null;
        String str6 = !nl8.m7654p0(str4) ? str4 : null;
        long jM6965z = m6965z(j39Var.f15656f);
        String str7 = j39Var.f15663m;
        if (str7 != null && !nl8.m7654p0(str7)) {
            str5 = str7;
        }
        return new w86(str, str2, str3, str6, jM6965z, str5);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[LOOP:0: B:19:0x0049->B:22:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public static final java.lang.Object m6944c(p000.ep8 r6, p000.ev0 r7) {
        /*
            boolean r0 = r7 instanceof p000.o28
            if (r0 == 0) goto L13
            r0 = r7
            o28 r0 = (p000.o28) r0
            int r1 = r0.f24743n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24743n = r1
            goto L18
        L13:
            o28 r0 = new o28
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f24742m
            int r1 = r0.f24743n
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            ep8 r6 = r0.f24741l
            p000.yy4.m12769w(r7)
            goto L40
        L27:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r6)
            r6 = 0
            return r6
        L2e:
            p000.yy4.m12769w(r7)
        L31:
            r0.f24741l = r6
            r0.f24743n = r2
            gt6 r7 = p000.gt6.f11791j
            java.lang.Object r7 = r6.m3135c(r7, r0)
            ap1 r1 = p000.ap1.f1423i
            if (r7 != r1) goto L40
            return r1
        L40:
            ft6 r7 = (p000.ft6) r7
            java.util.List r1 = r7.f9983a
            int r3 = r1.size()
            r4 = 0
        L49:
            if (r4 >= r3) goto L5a
            java.lang.Object r5 = r1.get(r4)
            nt6 r5 = (p000.nt6) r5
            boolean r5 = p000.cp4.m2036s(r5)
            if (r5 == 0) goto L31
            int r4 = r4 + 1
            goto L49
        L5a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.lq4.m6944c(ep8, ev0):java.lang.Object");
    }

    /* JADX INFO: renamed from: d */
    public static final Object m6945d(rt6 rt6Var, rc5 rc5Var, rs8 rs8Var, nn1 nn1Var) {
        fp8 fp8Var = (fp8) rt6Var;
        fp8Var.getClass();
        Object objM12816o = z14.m12816o(rt6Var, new sh4(new C0950zl(C0823w5.m11355R(fp8Var).f33823I), rc5Var, rs8Var, null, (byte) 3), nn1Var);
        return objM12816o == ap1.f1423i ? objM12816o : dc9.f5870a;
    }

    /* JADX INFO: renamed from: e */
    public static String m6946e(k41 k41Var, k41[] k41VarArr, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int iMo1486d = k41Var.mo1486d();
        int i5 = 0;
        while (i5 < iMo1486d) {
            int i6 = (i5 + iMo1486d) / 2;
            while (i6 > -1 && k41Var.mo1490i(i6) != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (k41Var.mo1490i(i2) == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte bMo1490i = k41VarArr[i10].mo1490i(i11);
                    byte[] bArr = ux9.f36267a;
                    int i13 = bMo1490i & 255;
                    z = z2;
                    i3 = i13;
                }
                byte bMo1490i2 = k41Var.mo1490i(i7 + i12);
                byte[] bArr2 = ux9.f36267a;
                i4 = i3 - (bMo1490i2 & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (k41VarArr[i10].mo1486d() != i11) {
                    z2 = z;
                } else {
                    if (i10 == k41VarArr.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i14 = i9 - i12;
                    int iMo1486d2 = k41VarArr[i10].mo1486d() - i11;
                    int length = k41VarArr.length;
                    for (int i15 = i10 + 1; i15 < length; i15++) {
                        iMo1486d2 += k41VarArr[i15].mo1486d();
                    }
                    if (iMo1486d2 >= i14) {
                        if (iMo1486d2 <= i14) {
                            return k41Var.mo1495o(i7, i9 + i7).mo1494n(z81.f43002a);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            iMo1486d = i6;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static void m6947f(long j, s01 s01Var, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        ArrayList arrayList3;
        long j2;
        int i6;
        int i7 = i;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i2 >= i3) {
            fr2.m3618q("Failed requirement.");
            return;
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((k41) arrayList4.get(i8)).mo1486d() < i7) {
                fr2.m3618q("Failed requirement.");
                return;
            }
        }
        k41 k41Var = (k41) arrayList.get(i2);
        k41 k41Var2 = (k41) arrayList4.get(i3 - 1);
        if (i7 == k41Var.mo1486d()) {
            int iIntValue = ((Number) arrayList5.get(i2)).intValue();
            int i9 = i2 + 1;
            k41 k41Var3 = (k41) arrayList4.get(i9);
            i4 = i9;
            i5 = iIntValue;
            k41Var = k41Var3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (k41Var.mo1490i(i7) == k41Var2.mo1490i(i7)) {
            int iMin = Math.min(k41Var.mo1486d(), k41Var2.mo1486d());
            int i10 = 0;
            for (int i11 = i7; i11 < iMin && k41Var.mo1490i(i11) == k41Var2.mo1490i(i11); i11++) {
                i10++;
            }
            long j3 = (s01Var.f31374j / 4) + j + 2 + ((long) i10) + 1;
            s01Var.m9469c0(-i10);
            s01Var.m9469c0(i5);
            int i12 = i7 + i10;
            while (i7 < i12) {
                s01Var.m9469c0(k41Var.mo1490i(i7) & 255);
                i7++;
            }
            if (i4 + 1 == i3) {
                if (i12 == ((k41) arrayList4.get(i4)).mo1486d()) {
                    s01Var.m9469c0(((Number) arrayList5.get(i4)).intValue());
                    return;
                } else {
                    fr2.m3619r("Check failed.");
                    return;
                }
            }
            s01 s01Var2 = new s01();
            s01Var.m9469c0(((int) ((s01Var2.f31374j / 4) + j3)) * (-1));
            m6947f(j3, s01Var2, i12, arrayList4, i4, i3, arrayList5);
            s01Var.m9465Y(s01Var2);
            return;
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (((k41) arrayList4.get(i14 - 1)).mo1490i(i7) != ((k41) arrayList4.get(i14)).mo1490i(i7)) {
                i13++;
            }
        }
        long j4 = (s01Var.f31374j / 4) + j + 2 + ((long) (i13 << 1));
        s01Var.m9469c0(i13);
        s01Var.m9469c0(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            int iMo1490i = ((k41) arrayList4.get(i15)).mo1490i(i7);
            if (i15 == i4 || iMo1490i != ((k41) arrayList4.get(i15 - 1)).mo1490i(i7)) {
                s01Var.m9469c0(iMo1490i & 255);
            }
        }
        s01 s01Var3 = new s01();
        int i16 = i4;
        while (i16 < i3) {
            byte bMo1490i = ((k41) arrayList4.get(i16)).mo1490i(i7);
            int i17 = i16 + 1;
            int i18 = i17;
            while (true) {
                if (i18 >= i3) {
                    i18 = i3;
                    break;
                } else if (bMo1490i != ((k41) arrayList4.get(i18)).mo1490i(i7)) {
                    break;
                } else {
                    i18++;
                }
            }
            if (i17 == i18 && i7 + 1 == ((k41) arrayList4.get(i16)).mo1486d()) {
                s01Var.m9469c0(((Number) arrayList5.get(i16)).intValue());
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i18;
            } else {
                s01Var.m9469c0(((int) ((s01Var3.f31374j / 4) + j4)) * (-1));
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i18;
                m6947f(j2, s01Var3, i7 + 1, arrayList, i16, i6, arrayList3);
                arrayList4 = arrayList;
            }
            j4 = j2;
            i16 = i6;
            arrayList5 = arrayList3;
        }
        s01Var.m9465Y(s01Var3);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x003c A[RETURN] */
    /* JADX INFO: renamed from: g */
    public static final int m6948g(qu7 qu7Var, String str) {
        qu7Var.getClass();
        int columnCount = qu7Var.getColumnCount();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= columnCount) {
                i2 = -1;
                break;
            }
            if (str.equals(qu7Var.getColumnName(i2))) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return i2;
        }
        String strM10166i = tc5.m10166i('`', "`", str);
        int columnCount2 = qu7Var.getColumnCount();
        while (i < columnCount2) {
            if (strM10166i.equals(qu7Var.getColumnName(i))) {
                if (i >= 0) {
                    return i;
                }
                return -1;
            }
            i++;
        }
        i = -1;
        if (i >= 0) {
            return i;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00e3 A[PHI: r6
  0x00e3: PHI (r6v32 int) = (r6v5 int), (r6v21 int), (r6v21 int), (r6v24 int), (r6v31 int), (r6v39 int), (r6v40 int) binds: [B:87:0x014e, B:60:0x00d8, B:62:0x00de, B:49:0x00b6, B:36:0x0082, B:27:0x0059, B:26:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e6 A[PHI: r6
  0x00e6: PHI (r6v35 int) = (r6v4 int), (r6v21 int), (r6v21 int), (r6v23 int), (r6v31 int), (r6v31 int), (r6v36 int), (r6v41 int) binds: [B:88:0x0153, B:56:0x00ce, B:58:0x00d4, B:50:0x00bb, B:34:0x007c, B:36:0x0082, B:28:0x0061, B:21:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: h */
    public static final String m6949h(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = i;
        if (i6 < 0 || i2 > bArr.length || i6 > i2) {
            throw new IndexOutOfBoundsException("size=" + bArr.length + " beginIndex=" + i6 + " endIndex=" + i2);
        }
        char[] cArr = new char[i2 - i6];
        int i7 = 0;
        while (i6 < i2) {
            byte b = bArr[i6];
            if (b >= 0) {
                int i8 = i7 + 1;
                cArr[i7] = (char) b;
                i6++;
                while (i6 < i2) {
                    byte b2 = bArr[i6];
                    if (b2 < 0) {
                        break;
                    }
                    i6++;
                    cArr[i8] = (char) b2;
                    i8++;
                }
                i7 = i8;
            } else {
                if ((b >> 5) == -2) {
                    int i9 = i6 + 1;
                    if (i2 <= i9) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                    } else {
                        byte b3 = bArr[i9];
                        if ((b3 & 192) == 128) {
                            int i10 = (b3 ^ 3968) ^ (b << 6);
                            if (i10 < 128) {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                            } else {
                                cArr[i7] = (char) i10;
                                i3 = i7 + 1;
                            }
                            i5 = 2;
                            i6 += i5;
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                        }
                    }
                    i5 = 1;
                    i6 += i5;
                } else if ((b >> 4) == -2) {
                    int i11 = i6 + 2;
                    if (i2 <= i11) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                        int i12 = i6 + 1;
                        if (i2 <= i12 || (bArr[i12] & 192) != 128) {
                            i5 = 1;
                        } else {
                            i5 = 2;
                        }
                    } else {
                        byte b4 = bArr[i6 + 1];
                        if ((b4 & 192) == 128) {
                            byte b5 = bArr[i11];
                            if ((b5 & 192) == 128) {
                                int i13 = ((b5 ^ (-123008)) ^ (b4 << 6)) ^ (b << 12);
                                if (i13 < 2048) {
                                    i3 = i7 + 1;
                                    cArr[i7] = 65533;
                                } else if (55296 > i13 || i13 >= 57344) {
                                    cArr[i7] = (char) i13;
                                    i3 = i7 + 1;
                                } else {
                                    i3 = i7 + 1;
                                    cArr[i7] = 65533;
                                }
                                i5 = 3;
                            } else {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                                i5 = 2;
                            }
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                            i5 = 1;
                        }
                    }
                    i6 += i5;
                } else if ((b >> 3) == -2) {
                    int i14 = i6 + 3;
                    if (i2 <= i14) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                        int i15 = i6 + 1;
                        if (i2 <= i15 || (bArr[i15] & 192) != 128) {
                            i5 = 1;
                        } else {
                            int i16 = i6 + 2;
                            if (i2 <= i16 || (bArr[i16] & 192) != 128) {
                                i5 = 2;
                            } else {
                                i5 = 3;
                            }
                        }
                    } else {
                        byte b6 = bArr[i6 + 1];
                        if ((b6 & 192) == 128) {
                            byte b7 = bArr[i6 + 2];
                            if ((b7 & 192) == 128) {
                                byte b8 = bArr[i14];
                                if ((b8 & 192) == 128) {
                                    int i17 = (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12)) ^ (b << 18);
                                    if (i17 > 1114111) {
                                        i3 = i7 + 1;
                                        cArr[i7] = 65533;
                                    } else if ((55296 > i17 || i17 >= 57344) && i17 >= 65536) {
                                        if (i17 != 65533) {
                                            cArr[i7] = (char) ((i17 >>> 10) + 55232);
                                            i4 = i7 + 2;
                                            cArr[i7 + 1] = (char) ((i17 & 1023) + 56320);
                                        } else {
                                            cArr[i7] = 65533;
                                            i4 = i7 + 1;
                                        }
                                        i3 = i4;
                                    } else {
                                        i3 = i7 + 1;
                                        cArr[i7] = 65533;
                                    }
                                    i5 = 4;
                                } else {
                                    i3 = i7 + 1;
                                    cArr[i7] = 65533;
                                    i5 = 3;
                                }
                            } else {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                                i5 = 2;
                            }
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                            i5 = 1;
                        }
                    }
                    i6 += i5;
                } else {
                    i3 = i7 + 1;
                    cArr[i7] = 65533;
                    i6++;
                }
                i7 = i3;
            }
        }
        return ul8.m10749M(cArr, 0, i7);
    }

    /* JADX INFO: renamed from: j */
    public static final s39 m6950j(j39 j39Var) {
        j39Var.getClass();
        String lowerCase = nl8.m7639L0(j39Var.f15652b).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return new s39(lowerCase, nl8.m7639L0(j39Var.f15651a).toString());
    }

    /* JADX INFO: renamed from: k */
    public static final String m6951k(uk5 uk5Var) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21272E8, new Object[0]);
        }
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            return jd4.m5641b(mc4.f21216Ac, new Object[0]);
        }
        if (!(uk5Var instanceof pk5)) {
            if ((uk5Var instanceof rk5) || (uk5Var instanceof tk5)) {
                return jd4.m5641b(mc4.f21716i3, new Object[0]);
            }
            fr2.m3615n();
            return null;
        }
        int i = ((pk5) uk5Var).f27406i;
        if (i == 400) {
            return jd4.m5641b(mc4.f21306Gc, new Object[0]);
        }
        if (i == 429) {
            return jd4.m5641b(mc4.f21681fd, new Object[0]);
        }
        if (i != 403) {
            return i != 404 ? jd4.m5641b(mc4.f21716i3, new Object[0]) : jd4.m5641b(mc4.f21788md, new Object[0]);
        }
        return jd4.m5641b(mc4.f21561Xc, new Object[0]);
    }

    /* JADX INFO: renamed from: m */
    public static final Class m6952m(g48 g48Var) {
        String strM10759W = ul8.m10759W(g48Var.mo3220a(), "?", "");
        try {
            return Class.forName(strM10759W);
        } catch (ClassNotFoundException unused) {
            if (nl8.m7641c0(strM10759W, ".", false)) {
                Pattern patternCompile = Pattern.compile("(\\.+)(?!.*\\.)");
                patternCompile.getClass();
                String strReplaceAll = patternCompile.matcher(strM10759W).replaceAll("\\$");
                strReplaceAll.getClass();
                return Class.forName(strReplaceAll);
            }
            String strConcat = "Cannot find class with name \"" + g48Var.mo3220a() + "\". Ensure that the serialName for this argument is the default fully qualified name";
            if (g48Var.mo536e() instanceof k48) {
                strConcat = strConcat.concat(".\nIf the build is minified, try annotating the Enum class with \"androidx.annotation.Keep\" to ensure the Enum is not removed.");
            }
            fr2.m3618q(strConcat);
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    public static final pr3 m6953n() {
        pr3 pr3Var = f20235c;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Filled.Verified", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(23.0f, 12.0f);
        vk1Var.m11050D(-2.44f, -2.79f);
        vk1Var.m11050D(0.34f, -3.69f);
        vk1Var.m11050D(-3.61f, -0.82f);
        vk1Var.m11049C(15.4f, 1.5f);
        vk1Var.m11049C(12.0f, 2.96f);
        vk1Var.m11049C(8.6f, 1.5f);
        vk1Var.m11049C(6.71f, 4.69f);
        vk1Var.m11049C(3.1f, 5.5f);
        vk1Var.m11049C(3.44f, 9.2f);
        vk1Var.m11049C(1.0f, 12.0f);
        vk1Var.m11050D(2.44f, 2.79f);
        vk1Var.m11050D(-0.34f, 3.7f);
        vk1Var.m11050D(3.61f, 0.82f);
        vk1Var.m11049C(8.6f, 22.5f);
        vk1Var.m11050D(3.4f, -1.47f);
        vk1Var.m11050D(3.4f, 1.46f);
        vk1Var.m11050D(1.89f, -3.19f);
        vk1Var.m11050D(3.61f, -0.82f);
        vk1Var.m11050D(-0.34f, -3.69f);
        vk1Var.m11049C(23.0f, 12.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(10.09f, 16.72f);
        vk1Var.m11050D(-3.8f, -3.81f);
        vk1Var.m11050D(1.48f, -1.48f);
        vk1Var.m11050D(2.32f, 2.33f);
        vk1Var.m11050D(5.85f, -5.87f);
        vk1Var.m11050D(1.48f, 1.48f);
        vk1Var.m11049C(10.09f, 16.72f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f20235c = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: o */
    public static void m6954o(Object[] objArr, int i, int i2) {
        int i3 = i << 1;
        int i4 = i3 + 1;
        if (i4 < i2) {
            int i5 = i3 + 2;
            if (i5 < i2) {
                if (((cc1) objArr[i5]).m1664b() - ((cc1) objArr[i4]).m1664b() >= 0) {
                    i4 = i5;
                }
            }
            if (((cc1) objArr[i]).m1664b() - ((cc1) objArr[i4]).m1664b() < 0) {
                Object obj = objArr[i];
                objArr[i] = objArr[i4];
                objArr[i4] = obj;
                m6954o(objArr, i4, i2);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m6955p(int i, Object[] objArr) {
        int i2 = i % 2 == 0 ? (i / 2) - 1 : i / 2;
        if (i2 >= 0) {
            if (((cc1) objArr[i]).m1664b() - ((cc1) objArr[i2]).m1664b() > 0) {
                Object obj = objArr[i];
                objArr[i] = objArr[i2];
                objArr[i2] = obj;
                m6955p(i2, objArr);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static final String m6956q(uk5 uk5Var, boolean z) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21294G0, new Object[0]);
        }
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            return jd4.m5641b(mc4.f21882sb, new Object[0]);
        }
        if (!(uk5Var instanceof pk5)) {
            if ((uk5Var instanceof rk5) || (uk5Var instanceof tk5)) {
                return z ? jd4.m5641b(mc4.f21874s3, new Object[0]) : jd4.m5641b(mc4.f21520V1, new Object[0]);
            }
            fr2.m3615n();
            return null;
        }
        pk5 pk5Var = (pk5) uk5Var;
        String str = pk5Var.f27409l;
        if (pk5Var.f27406i == 401) {
            return jd4.m5641b(mc4.f21882sb, new Object[0]);
        }
        if (z14.m12812k(str, "PREMIUM_REQUIRED")) {
            return jd4.m5641b(mc4.f21711hd, new Object[0]);
        }
        if (z14.m12812k(str, "TRACK_NOT_FOUND")) {
            return jd4.m5641b(mc4.f21531Vc, new Object[0]);
        }
        return z ? jd4.m5641b(mc4.f21874s3, new Object[0]) : jd4.m5641b(mc4.f21520V1, new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00f5 A[Catch: all -> 0x010b, TryCatch #0 {all -> 0x010b, blocks: (B:13:0x002d, B:50:0x00dd, B:52:0x00e5, B:54:0x00e9, B:56:0x00f5, B:58:0x0101, B:46:0x00b8), top: B:66:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0101 A[Catch: all -> 0x010b, TRY_LEAVE, TryCatch #0 {all -> 0x010b, blocks: (B:13:0x002d, B:50:0x00dd, B:52:0x00e5, B:54:0x00e9, B:56:0x00f5, B:58:0x0101, B:46:0x00b8), top: B:66:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0071, code lost:
    
        if (r13 != r2) goto L26;
     */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m6957r(p000.ep8 r9, p000.rc5 r10, p000.C0950zl r11, p000.ft6 r12, p000.ev0 r13) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.lq4.m6957r(ep8, rc5, zl, ft6, ev0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [cw8] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v17, types: [x61] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [x61] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: s */
    public static void m6958s(x61 x61Var, sw8 sw8Var) throws Throwable {
        ?? r1;
        Throwable th;
        ?? r2;
        fd5 fd5Var = sw8Var.f32983b;
        boolean zM9952e = sw8Var.m9952e();
        rw8 rw8Var = sw8Var.f32982a;
        boolean z = zM9952e && rw8Var.f31256f != 3;
        if (z) {
            long j = sw8Var.f32984c;
            uj7 uj7VarM9657d = s85.m9657d(0L, (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L));
            x61Var.mo9341i();
            x61.m11900r(x61Var, uj7VarM9657d);
        }
        ff8 ff8Var = rw8Var.f31252b.f20533a;
        ms8 ms8Var = ff8Var.f9328m;
        dw8 dw8Var = ff8Var.f9316a;
        if (ms8Var == null) {
            ms8Var = ms8.f22727b;
        }
        ms8 ms8Var2 = ms8Var;
        g78 g78Var = ff8Var.f9329n;
        if (g78Var == null) {
            g78Var = g78.f10681d;
        }
        g78 g78Var2 = g78Var;
        nd2 nd2Var = ff8Var.f9331p;
        if (nd2Var == null) {
            nd2Var = uu2.f36135a;
        }
        nd2 nd2Var2 = nd2Var;
        try {
            o01 o01VarMo2155c = dw8Var.mo2155c();
            r1 = cw8.f5219a;
            try {
                try {
                    if (o01VarMo2155c != null) {
                        e65.m2798w(fd5Var, x61Var, o01VarMo2155c, dw8Var != r1 ? dw8Var.mo2153a() : 1.0f, g78Var2, ms8Var2, nd2Var2);
                        r1 = x61Var;
                    } else {
                        long jMo2154b = dw8Var != r1 ? dw8Var.mo2154b() : bc1.f2448b;
                        x61 x61Var2 = x61Var;
                        fd5Var.m3461i(x61Var2, jMo2154b, g78Var2, ms8Var2, nd2Var2);
                        r1 = x61Var2;
                    }
                    if (z) {
                        r1.mo9349q();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    r2 = r1;
                    if (z) {
                        throw th;
                    }
                    r2.mo9349q();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                r2 = x61Var;
                if (z) {
                    throw th;
                }
                r2.mo9349q();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            r1 = x61Var;
        }
    }

    /* JADX INFO: renamed from: t */
    public static final j39 m6959t(eq4 eq4Var) {
        eq4Var.getClass();
        j39 j39Var = eq4Var.f8201d;
        if (j39Var != null) {
            String str = j39Var.f15651a;
            if (!nl8.m7654p0(str) && z14.m12812k(str, eq4Var.f8199b)) {
                return j39Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static final w73 m6960u(gs1 gs1Var, y73 y73Var, w73 w73Var, Long l, k93 k93Var, int i) {
        y73Var.getClass();
        w73Var.getClass();
        k93Var.m6061a0(392770957, k93Var.m6042H(gs1Var, l));
        ef5 ef5VarM4851u = i15.m4851u(y73Var, k93Var);
        ef5 ef5VarM4851u2 = i15.m4851u(w73Var, k93Var);
        Object objM6051Q = k93Var.m6051Q();
        C0769up c0769up = ti1.f33974a;
        if (objM6051Q == c0769up) {
            objM6051Q = new hi6();
            k93Var.m6083l0(objM6051Q);
        }
        hi6 hi6Var = (hi6) objM6051Q;
        int i2 = (i & 14) ^ 6;
        boolean z = true;
        boolean zM6074h = k93Var.m6074h(hi6Var) | ((i2 > 4 && k93Var.m6074h(gs1Var)) || (i & 6) == 4);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6074h || objM6051Q2 == c0769up) {
            objM6051Q2 = new eg6(hi6Var, gs1Var, (byte) 2);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7542b(hi6Var, (y73) objM6051Q2, k93Var);
        boolean zM6074h2 = k93Var.m6074h(hi6Var) | k93Var.m6070f(ef5VarM4851u2);
        if ((i2 <= 4 || !k93Var.m6074h(gs1Var)) && (i & 6) != 4) {
            z = false;
        }
        boolean zM6070f = zM6074h2 | z | k93Var.m6070f(ef5VarM4851u);
        Object objM6051Q3 = k93Var.m6051Q();
        if (zM6070f || objM6051Q3 == c0769up) {
            d20 d20Var = new d20(hi6Var, gs1Var, ef5VarM4851u2, ef5VarM4851u, (byte) 26);
            k93Var.m6083l0(d20Var);
            objM6051Q3 = d20Var;
        }
        w73 w73VarM2476R = ds7.m2476R((m83) objM6051Q3, k93Var);
        k93Var.m6090p(false);
        return w73VarM2476R;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: v */
    public static final f98 m6961v(o98 o98Var, k93 k93Var, int i) {
        if ((i & 2) != 0) {
            o98Var = (o98) k93Var.m6078j(p98.f26973b);
        }
        o98Var.getClass();
        float fMo859r0 = ((e42) k93Var.m6078j(oj1.f25525h)).mo859r0(o98Var.f25033d);
        boolean zM6070f = k93Var.m6070f(o98Var);
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (zM6070f || objM6051Q == obj) {
            objM6051Q = new k98(o98Var.f25030a, o98Var.f25031b, o98Var.f25032c, fMo859r0);
            k93Var.m6083l0(objM6051Q);
        }
        k98 k98Var = (k98) objM6051Q;
        boolean zM6074h = k93Var.m6074h(k98Var);
        Object objM6051Q2 = k93Var.m6051Q();
        uj7 uj7Var = null;
        if (zM6074h || objM6051Q2 == obj) {
            objM6051Q2 = new w05(k98Var, null, (byte) 23);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7556k((m83) objM6051Q2, k93Var, k98Var);
        Object obj2 = h98.f12434a;
        i98 i98Var = i98.f14116a;
        if (i98Var.equals(obj2)) {
            k93Var.m6065c0(741788154);
            k93Var.m6090p(false);
            uj7Var = uj7.f35798e;
        } else if (i98Var.equals(i98Var)) {
            k93Var.m6065c0(1520631015);
            k93Var.m6090p(false);
        } else {
            if (!i98Var.equals(j98.f15937a)) {
                throw tc5.m10163f(741786390, k93Var, false);
            }
            k93Var.m6065c0(741790476);
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
                Object uj7Var2 = new uj7(0.0f, 0.0f, displayMetrics.widthPixels, displayMetrics.heightPixels);
                k93Var.m6083l0(uj7Var2);
                objM6051Q3 = uj7Var2;
            }
            uj7Var = (uj7) objM6051Q3;
            k93Var.m6090p(false);
        }
        boolean zM6070f2 = k93Var.m6070f(o98Var) | k93Var.m6070f(k98Var);
        Object objM6051Q4 = k93Var.m6051Q();
        if (zM6070f2 || objM6051Q4 == obj) {
            objM6051Q4 = new f98(o98Var, k98Var, uj7Var);
            k93Var.m6083l0(objM6051Q4);
        }
        f98 f98Var = (f98) objM6051Q4;
        f98Var.f9052c.m7180l(uj7Var);
        return f98Var;
    }

    /* JADX INFO: renamed from: w */
    public static final long m6962w(String str, long j, long j2, long j3) {
        String property;
        int i = yp8.f42209a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lM10763a0 = ul8.m10763a0(10, property);
        if (lM10763a0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lM10763a0.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        StringBuilder sbM10177t = tc5.m10177t(j2, "System property '", str, "' should be in range ");
        tc5.m10182y(sbM10177t, "..", j3, ", but is '");
        sbM10177t.append(jLongValue);
        sbM10177t.append('\'');
        throw new IllegalStateException(sbM10177t.toString().toString());
    }

    /* JADX INFO: renamed from: x */
    public static int m6963x(int i, String str, int i2) {
        return (int) m6962w(str, i, 1L, (i2 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    /* JADX INFO: renamed from: y */
    public static final void m6964y(ft6 ft6Var, long j, y73 y73Var, boolean z) {
        MotionEvent motionEventM3663a = ft6Var.m3663a();
        if (motionEventM3663a == null) {
            fr2.m3618q("The PointerEvent receiver cannot have a null MotionEvent.");
            return;
        }
        int action = motionEventM3663a.getAction();
        if (z) {
            motionEventM3663a.setAction(3);
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        motionEventM3663a.offsetLocation(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
        y73Var.mo37c(motionEventM3663a);
        motionEventM3663a.offsetLocation(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        motionEventM3663a.setAction(action);
    }

    /* JADX INFO: renamed from: z */
    public static final long m6965z(String str) {
        int i = 0;
        List listM7664z0 = nl8.m7664z0(str, new char[]{':'});
        int size = listM7664z0.size();
        if (2 <= size && size < 4) {
            Iterator it = listM7664z0.iterator();
            long j = 0;
            while (it.hasNext()) {
                int i2 = i + 1;
                Long lM10764b0 = ul8.m10764b0((String) it.next());
                if (lM10764b0 != null) {
                    long jLongValue = lM10764b0.longValue();
                    if (jLongValue >= 0 && (i <= 0 || jLongValue <= 59)) {
                        j = (j * 60) + jLongValue;
                        if (j <= 86400) {
                            i = i2;
                        }
                    }
                }
            }
            return j * 1000;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: i */
    public boolean mo6966i(db7 db7Var) {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public Object mo6967l(db7 db7Var) {
        throw new IllegalStateException("");
    }
}
