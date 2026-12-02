package p000;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y62 {

    /* JADX INFO: renamed from: a */
    public static final xk7 f41411a = new xk7("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}");

    /* JADX INFO: renamed from: b */
    public static final xk7 f41412b = new xk7("[A-Za-z0-9_:.-]{1,128}");

    /* JADX INFO: renamed from: a */
    public static p62 m12485a(p62 p62Var) {
        p62Var.getClass();
        String str = p62Var.f26867a;
        if (f41412b.m12222d(str) && !m12488d(str) && r00.m9108q0(new String[]{"android", "ios"}).contains(p62Var.f26869c) && m12486b(40, p62Var.f26868b) && m12486b(80, p62Var.f26870d) && m12486b(80, p62Var.f26871e)) {
            return p62Var;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m12486b(int i, String str) {
        int length = str.length();
        if (1 <= length && length <= i && !m12488d(str)) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isLetterOrDigit(cCharAt) || nl8.m7642d0(" ._()+,-", cCharAt)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0238  */
    /* JADX WARN: Code duplicated, block: B:159:0x0241  */
    /* JADX WARN: Code duplicated, block: B:179:0x028c  */
    /* JADX WARN: Code duplicated, block: B:181:0x029a  */
    /* JADX WARN: Code duplicated, block: B:184:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:191:0x02be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:192:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:194:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:197:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:201:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:203:0x02da  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:207:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:211:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:213:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:215:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:216:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:218:0x0305  */
    /* JADX WARN: Code duplicated, block: B:221:0x030d  */
    /* JADX WARN: Code duplicated, block: B:224:0x0314  */
    /* JADX WARN: Code duplicated, block: B:225:0x0316  */
    /* JADX WARN: Code duplicated, block: B:227:0x031c  */
    /* JADX WARN: Code duplicated, block: B:230:0x0324  */
    /* JADX WARN: Code duplicated, block: B:233:0x032b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x032d  */
    /* JADX WARN: Code duplicated, block: B:236:0x0333  */
    /* JADX WARN: Code duplicated, block: B:239:0x033a  */
    /* JADX WARN: Code duplicated, block: B:243:0x0342  */
    /* JADX WARN: Code duplicated, block: B:245:0x0345  */
    /* JADX WARN: Code duplicated, block: B:247:0x034b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:260:0x0365  */
    /* JADX WARN: Code duplicated, block: B:263:0x036a  */
    /* JADX WARN: Code duplicated, block: B:287:0x02be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x02ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x029e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0137  */
    /* JADX INFO: renamed from: c */
    public static s62 m12487c(s62 s62Var, long j) {
        int i;
        String lowerCase;
        String lowerCase2;
        b72 b72Var;
        b72 b72Var2;
        List listM13005E;
        int i2;
        int i3;
        int iIntValue;
        int i4;
        int iIntValue2;
        int i5;
        int i6;
        int iIntValue3;
        int i7;
        int i8;
        int iIntValue4;
        int i9;
        int iIntValue5;
        int i10;
        Iterator it;
        Long l;
        long jLongValue;
        int iIntValue6;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        s62Var.getClass();
        Integer num = s62Var.f31671l;
        Integer num2 = s62Var.f31669j;
        String str = s62Var.f31666g;
        String str2 = s62Var.f31665f;
        int i17 = s62Var.f31664e;
        int i18 = s62Var.f31663d;
        int i19 = s62Var.f31662c;
        Integer num3 = s62Var.f31670k;
        String str3 = s62Var.f31660a;
        xk7 xk7Var = f41411a;
        if (!xk7Var.m12222d(str3) || 1 > i19 || i19 >= 5 || 1 > i18 || i18 >= 32 || 1 > i17 || i17 >= 5) {
            return null;
        }
        long j2 = j - 1209600000;
        long j3 = j + 300000;
        long j4 = s62Var.f31661b;
        if (j2 > j4 || j4 > j3) {
            return null;
        }
        if (str2 != null && (!xk7Var.m12222d(str2))) {
            return null;
        }
        if (str != null && (!xk7Var.m12222d(str))) {
            return null;
        }
        String str4 = s62Var.f31667h;
        if (str4 != null && (!f41412b.m12222d(str4) || m12488d(str4))) {
            return null;
        }
        String str5 = s62Var.f31668i;
        if (str5 != null) {
            int length = str5.length();
            if (1 > length || length >= 254) {
                i = 0;
                i15 = i;
                i16 = 1;
            } else {
                String lowerCase3 = str5.toLowerCase(Locale.ROOT);
                lowerCase3.getClass();
                if (!str5.equals(lowerCase3) || m12488d(str5)) {
                    i = 0;
                } else if (nl8.m7642d0(str5, ':')) {
                    String strM7662x0 = nl8.m7662x0(nl8.m7661w0(str5, "["), "]");
                    i = 0;
                    int i20 = 0;
                    for (int i21 = 0; i21 < strM7662x0.length(); i21++) {
                        if (strM7662x0.charAt(i21) == ':') {
                            i20++;
                        }
                    }
                    if (i20 >= 2) {
                        int i22 = 0;
                        while (true) {
                            if (i22 >= strM7662x0.length()) {
                                i16 = 1;
                                i15 = 1;
                            } else if (nl8.m7642d0("0123456789abcdef:", strM7662x0.charAt(i22))) {
                                i22++;
                            }
                        }
                    }
                } else {
                    i = 0;
                    List listM7664z0 = nl8.m7664z0(str5, new char[]{'.'});
                    if (!listM7664z0.isEmpty()) {
                        Iterator it2 = listM7664z0.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                String str6 = (String) it2.next();
                                int length2 = str6.length();
                                if (1 <= length2 && length2 < 64 && Character.isLetterOrDigit(nl8.m7647i0(str6)) && Character.isLetterOrDigit(nl8.m7655q0(str6))) {
                                    int i23 = 0;
                                    while (true) {
                                        if (i23 < str6.length()) {
                                            char cCharAt = str6.charAt(i23);
                                            if (('a' <= cCharAt && cCharAt < '{') || (('0' <= cCharAt && cCharAt < ':') || cCharAt == '-')) {
                                                i23++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i16 = 1;
                    i15 = 1;
                }
                i15 = i;
                i16 = 1;
            }
            if ((i15 ^ 1) == i16) {
                return null;
            }
        } else {
            i = 0;
        }
        if (num2 != null) {
            int iIntValue7 = num2.intValue();
            if (iIntValue7 < 0 || iIntValue7 >= 7) {
                i13 = i;
                i14 = 1;
            } else {
                i14 = 1;
                i13 = 1;
            }
            if ((i13 ^ 1) == i14) {
                return null;
            }
        }
        if (num != null) {
            int iIntValue8 = num.intValue();
            if (iIntValue8 < 0 || iIntValue8 >= 38) {
                i11 = i;
                i12 = 1;
            } else {
                i12 = 1;
                i11 = 1;
            }
            if ((i11 ^ 1) == i12) {
                return null;
            }
        }
        List<Long> listM13005E2 = zl5.m13005E(s62Var.f31673n, s62Var.f31674o, s62Var.f31675p, s62Var.f31676q, s62Var.f31677r);
        if (!listM13005E2.isEmpty()) {
            for (Long l2 : listM13005E2) {
                if (l2 != null) {
                    long jLongValue2 = l2.longValue();
                    if (0 > jLongValue2 || jLongValue2 >= 86400001) {
                        return null;
                    }
                }
            }
        }
        List<Long> listM13005E3 = zl5.m13005E(s62Var.f31678s, s62Var.f31679t);
        if (!listM13005E3.isEmpty()) {
            for (Long l3 : listM13005E3) {
                if (l3 != null) {
                    long jLongValue3 = l3.longValue();
                    if (0 > jLongValue3 || jLongValue3 >= 1099511627777L) {
                        return null;
                    }
                }
            }
        }
        if (num3 != null && num3.intValue() != 0 && (100 > (iIntValue6 = num3.intValue()) || iIntValue6 >= 600)) {
            return null;
        }
        Locale locale = Locale.ROOT;
        String lowerCase4 = str3.toLowerCase(locale);
        lowerCase4.getClass();
        if (str2 != null) {
            lowerCase = str2.toLowerCase(locale);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (str != null) {
            lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
        } else {
            lowerCase2 = null;
        }
        if (num3 == null || num3.intValue() == 0) {
            num3 = null;
        }
        if (num2 == null || num2.intValue() == 0) {
            num2 = null;
        }
        if (num == null) {
            num = 17;
            if (i17 != 3) {
                num = null;
            }
        } else {
            if (num.intValue() == 0) {
                num = null;
            }
            if (num == null) {
                num = 17;
                if (i17 != 3) {
                    num = null;
                }
            }
        }
        b72 b72Var3 = s62Var.f31680u;
        if (b72Var3 == null) {
            b72Var = null;
        } else {
            if (i19 != 2 || i18 != 19) {
                b72Var3 = null;
            }
            if (b72Var3 != null) {
                int i24 = b72Var3.f2200a;
                Integer num4 = b72Var3.f2210k;
                Integer num5 = b72Var3.f2209j;
                Integer num6 = b72Var3.f2208i;
                Integer num7 = b72Var3.f2207h;
                Integer num8 = b72Var3.f2203d;
                Long l4 = b72Var3.f2205f;
                Long l5 = b72Var3.f2202c;
                Integer num9 = b72Var3.f2204e;
                Long l6 = b72Var3.f2206g;
                Integer num10 = b72Var3.f2201b;
                if (i24 != 1) {
                    b72Var2 = null;
                } else if (num10 == null) {
                    listM13005E = zl5.m13005E(l5, l4, l6);
                    if (listM13005E.isEmpty()) {
                        if (num8 != null) {
                            iIntValue5 = num8.intValue();
                            if (iIntValue5 >= 0) {
                                i10 = i;
                                i2 = 1;
                            } else {
                                i10 = i;
                                i2 = 1;
                            }
                            if ((i10 ^ 1) == i2) {
                                b72Var2 = null;
                            }
                        } else {
                            i2 = 1;
                        }
                        if (num9 == null) {
                            iIntValue4 = num9.intValue();
                            if (-65535 <= iIntValue4) {
                                i9 = i;
                            } else {
                                i9 = i;
                            }
                            if ((i9 ^ 1) == i2) {
                                b72Var2 = null;
                            }
                        }
                        if (num7 != null) {
                            if (num6 != null) {
                                iIntValue3 = num6.intValue();
                                if (10 <= iIntValue3) {
                                    i7 = i;
                                    i8 = 1;
                                } else {
                                    i7 = i;
                                    i8 = 1;
                                }
                                if ((i7 ^ 1) != i8) {
                                    b72Var2 = null;
                                } else if (num5 == null) {
                                    if (num4 != null) {
                                        iIntValue = num4.intValue();
                                        if (iIntValue >= 0) {
                                            i4 = i;
                                            i3 = 1;
                                        } else {
                                            i4 = i;
                                            i3 = 1;
                                        }
                                        if ((i4 ^ 1) == i3) {
                                            b72Var2 = null;
                                        }
                                    } else {
                                        i3 = 1;
                                    }
                                    if (num10 == null) {
                                    }
                                    b72Var2 = null;
                                } else {
                                    iIntValue2 = num5.intValue();
                                    if (iIntValue2 >= 0) {
                                        i5 = i;
                                        i6 = 1;
                                    } else {
                                        i5 = i;
                                        i6 = 1;
                                    }
                                    if ((i5 ^ 1) != i6) {
                                        if (num4 != null) {
                                            iIntValue = num4.intValue();
                                            if (iIntValue >= 0) {
                                                i4 = i;
                                                i3 = 1;
                                            } else {
                                                i4 = i;
                                                i3 = 1;
                                            }
                                            if ((i4 ^ 1) == i3) {
                                                b72Var2 = null;
                                            }
                                        } else {
                                            i3 = 1;
                                        }
                                        if (num10 == null) {
                                        }
                                        b72Var2 = null;
                                    } else {
                                        b72Var2 = null;
                                    }
                                }
                            } else if (num5 == null) {
                                if (num4 != null) {
                                    iIntValue = num4.intValue();
                                    if (iIntValue >= 0) {
                                        i4 = i;
                                        i3 = 1;
                                    } else {
                                        i4 = i;
                                        i3 = 1;
                                    }
                                    if ((i4 ^ 1) == i3) {
                                        b72Var2 = null;
                                    }
                                } else {
                                    i3 = 1;
                                }
                                if (num10 == null) {
                                }
                                b72Var2 = null;
                            } else {
                                iIntValue2 = num5.intValue();
                                if (iIntValue2 >= 0) {
                                    i5 = i;
                                    i6 = 1;
                                } else {
                                    i5 = i;
                                    i6 = 1;
                                }
                                if ((i5 ^ 1) != i6) {
                                    if (num4 != null) {
                                        iIntValue = num4.intValue();
                                        if (iIntValue >= 0) {
                                            i4 = i;
                                            i3 = 1;
                                        } else {
                                            i4 = i;
                                            i3 = 1;
                                        }
                                        if ((i4 ^ 1) == i3) {
                                            b72Var2 = null;
                                        }
                                    } else {
                                        i3 = 1;
                                    }
                                    if (num10 == null) {
                                    }
                                    b72Var2 = null;
                                } else {
                                    b72Var2 = null;
                                }
                            }
                        } else if (num6 != null) {
                            iIntValue3 = num6.intValue();
                            if (10 <= iIntValue3) {
                                i7 = i;
                                i8 = 1;
                            } else {
                                i7 = i;
                                i8 = 1;
                            }
                            if ((i7 ^ 1) != i8) {
                                b72Var2 = null;
                            } else if (num5 == null) {
                                if (num4 != null) {
                                    iIntValue = num4.intValue();
                                    if (iIntValue >= 0) {
                                        i4 = i;
                                        i3 = 1;
                                    } else {
                                        i4 = i;
                                        i3 = 1;
                                    }
                                    if ((i4 ^ 1) == i3) {
                                        b72Var2 = null;
                                    }
                                } else {
                                    i3 = 1;
                                }
                                if (num10 == null) {
                                }
                                b72Var2 = null;
                            } else {
                                iIntValue2 = num5.intValue();
                                if (iIntValue2 >= 0) {
                                    i5 = i;
                                    i6 = 1;
                                } else {
                                    i5 = i;
                                    i6 = 1;
                                }
                                if ((i5 ^ 1) != i6) {
                                    if (num4 != null) {
                                        iIntValue = num4.intValue();
                                        if (iIntValue >= 0) {
                                            i4 = i;
                                            i3 = 1;
                                        } else {
                                            i4 = i;
                                            i3 = 1;
                                        }
                                        if ((i4 ^ 1) == i3) {
                                            b72Var2 = null;
                                        }
                                    } else {
                                        i3 = 1;
                                    }
                                    if (num10 == null) {
                                    }
                                    b72Var2 = null;
                                } else {
                                    b72Var2 = null;
                                }
                            }
                        } else if (num5 == null) {
                            if (num4 != null) {
                                iIntValue = num4.intValue();
                                if (iIntValue >= 0) {
                                    i4 = i;
                                    i3 = 1;
                                } else {
                                    i4 = i;
                                    i3 = 1;
                                }
                                if ((i4 ^ 1) == i3) {
                                    b72Var2 = null;
                                }
                            } else {
                                i3 = 1;
                            }
                            if (num10 == null) {
                            }
                            b72Var2 = null;
                        } else {
                            iIntValue2 = num5.intValue();
                            if (iIntValue2 >= 0) {
                                i5 = i;
                                i6 = 1;
                            } else {
                                i5 = i;
                                i6 = 1;
                            }
                            if ((i5 ^ 1) != i6) {
                                if (num4 != null) {
                                    iIntValue = num4.intValue();
                                    if (iIntValue >= 0) {
                                        i4 = i;
                                        i3 = 1;
                                    } else {
                                        i4 = i;
                                        i3 = 1;
                                    }
                                    if ((i4 ^ 1) == i3) {
                                        b72Var2 = null;
                                    }
                                } else {
                                    i3 = 1;
                                }
                                if (num10 == null) {
                                }
                                b72Var2 = null;
                            } else {
                                b72Var2 = null;
                            }
                        }
                    } else {
                        it = listM13005E.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                l = (Long) it.next();
                                if (l != null) {
                                    jLongValue = l.longValue();
                                    if (0 <= jLongValue || jLongValue >= 4294967296L) {
                                    }
                                }
                            } else {
                                if (num8 != null) {
                                    iIntValue5 = num8.intValue();
                                    if (iIntValue5 >= 0 || iIntValue5 >= 16777216) {
                                        i10 = i;
                                        i2 = 1;
                                    } else {
                                        i2 = 1;
                                        i10 = 1;
                                    }
                                    if ((i10 ^ 1) == i2) {
                                    }
                                } else {
                                    i2 = 1;
                                }
                                if (num9 == null) {
                                    iIntValue4 = num9.intValue();
                                    if (-65535 <= iIntValue4 || iIntValue4 >= i2) {
                                        i9 = i;
                                    } else {
                                        i9 = i2;
                                    }
                                    if ((i9 ^ 1) == i2) {
                                    }
                                }
                                if (num7 != null || num7.intValue() >= 0) {
                                    if (num6 != null) {
                                        iIntValue3 = num6.intValue();
                                        if (10 <= iIntValue3 || iIntValue3 >= 14) {
                                            i7 = i;
                                            i8 = 1;
                                        } else {
                                            i8 = 1;
                                            i7 = 1;
                                        }
                                        if ((i7 ^ 1) != i8) {
                                            if (num5 == null) {
                                                if (num4 != null) {
                                                    iIntValue = num4.intValue();
                                                    if (iIntValue >= 0) {
                                                        i4 = i;
                                                        i3 = 1;
                                                    } else {
                                                        i4 = i;
                                                        i3 = 1;
                                                    }
                                                    if ((i4 ^ 1) == i3) {
                                                    }
                                                } else {
                                                    i3 = 1;
                                                }
                                                if (num10 == null) {
                                                }
                                            } else {
                                                iIntValue2 = num5.intValue();
                                                if (iIntValue2 >= 0) {
                                                    i5 = i;
                                                    i6 = 1;
                                                } else {
                                                    i5 = i;
                                                    i6 = 1;
                                                }
                                                if ((i5 ^ 1) != i6) {
                                                    if (num4 != null) {
                                                        iIntValue = num4.intValue();
                                                        if (iIntValue >= 0) {
                                                            i4 = i;
                                                            i3 = 1;
                                                        } else {
                                                            i4 = i;
                                                            i3 = 1;
                                                        }
                                                        if ((i4 ^ 1) == i3) {
                                                        }
                                                    } else {
                                                        i3 = 1;
                                                    }
                                                    if (num10 == null) {
                                                    }
                                                }
                                            }
                                        }
                                    } else if (num5 == null) {
                                        if (num4 != null) {
                                            iIntValue = num4.intValue();
                                            if (iIntValue >= 0 || iIntValue >= 6) {
                                                i4 = i;
                                                i3 = 1;
                                            } else {
                                                i3 = 1;
                                                i4 = 1;
                                            }
                                            if ((i4 ^ 1) == i3) {
                                            }
                                        } else {
                                            i3 = 1;
                                        }
                                        if (((num10 == null && num10.intValue() == i3) || (num9 == null && l6 == 0)) && (num10 != null || l5 != null || num8 != null || num9 != null || l4 != null || l6 != null || num7 != null || num6 != null || num5 != null || num4 != null)) {
                                            b72Var2 = b72Var3;
                                        }
                                    } else {
                                        iIntValue2 = num5.intValue();
                                        if (iIntValue2 >= 0 || iIntValue2 >= 65536) {
                                            i5 = i;
                                            i6 = 1;
                                        } else {
                                            i6 = 1;
                                            i5 = 1;
                                        }
                                        if ((i5 ^ 1) != i6) {
                                            if (num4 != null) {
                                                iIntValue = num4.intValue();
                                                if (iIntValue >= 0) {
                                                    i4 = i;
                                                    i3 = 1;
                                                } else {
                                                    i4 = i;
                                                    i3 = 1;
                                                }
                                                if ((i4 ^ 1) == i3) {
                                                }
                                            } else {
                                                i3 = 1;
                                            }
                                            if (num10 == null) {
                                            }
                                        }
                                    }
                                }
                            }
                            b72Var2 = null;
                        }
                    }
                } else {
                    int iIntValue9 = num10.intValue();
                    if ((((iIntValue9 < 0 || iIntValue9 >= 10) ? i : 1) ^ 1) != 1) {
                        listM13005E = zl5.m13005E(l5, l4, l6);
                        if (listM13005E.isEmpty()) {
                            it = listM13005E.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    l = (Long) it.next();
                                    if (l != null) {
                                        jLongValue = l.longValue();
                                        if (0 <= jLongValue) {
                                        }
                                    }
                                } else {
                                    if (num8 != null) {
                                        iIntValue5 = num8.intValue();
                                        if (iIntValue5 >= 0) {
                                            i10 = i;
                                            i2 = 1;
                                        } else {
                                            i10 = i;
                                            i2 = 1;
                                        }
                                        if ((i10 ^ 1) == i2) {
                                        }
                                    } else {
                                        i2 = 1;
                                    }
                                    if (num9 == null) {
                                        iIntValue4 = num9.intValue();
                                        if (-65535 <= iIntValue4) {
                                            i9 = i;
                                        } else {
                                            i9 = i;
                                        }
                                        if ((i9 ^ 1) == i2) {
                                        }
                                    }
                                    if (num7 != null) {
                                        if (num6 != null) {
                                            iIntValue3 = num6.intValue();
                                            if (10 <= iIntValue3) {
                                                i7 = i;
                                                i8 = 1;
                                            } else {
                                                i7 = i;
                                                i8 = 1;
                                            }
                                            if ((i7 ^ 1) != i8) {
                                                if (num5 == null) {
                                                    if (num4 != null) {
                                                        iIntValue = num4.intValue();
                                                        if (iIntValue >= 0) {
                                                            i4 = i;
                                                            i3 = 1;
                                                        } else {
                                                            i4 = i;
                                                            i3 = 1;
                                                        }
                                                        if ((i4 ^ 1) == i3) {
                                                        }
                                                    } else {
                                                        i3 = 1;
                                                    }
                                                    if (num10 == null) {
                                                    }
                                                } else {
                                                    iIntValue2 = num5.intValue();
                                                    if (iIntValue2 >= 0) {
                                                        i5 = i;
                                                        i6 = 1;
                                                    } else {
                                                        i5 = i;
                                                        i6 = 1;
                                                    }
                                                    if ((i5 ^ 1) != i6) {
                                                        if (num4 != null) {
                                                            iIntValue = num4.intValue();
                                                            if (iIntValue >= 0) {
                                                                i4 = i;
                                                                i3 = 1;
                                                            } else {
                                                                i4 = i;
                                                                i3 = 1;
                                                            }
                                                            if ((i4 ^ 1) == i3) {
                                                            }
                                                        } else {
                                                            i3 = 1;
                                                        }
                                                        if (num10 == null) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (num5 == null) {
                                            if (num4 != null) {
                                                iIntValue = num4.intValue();
                                                if (iIntValue >= 0) {
                                                    i4 = i;
                                                    i3 = 1;
                                                } else {
                                                    i4 = i;
                                                    i3 = 1;
                                                }
                                                if ((i4 ^ 1) == i3) {
                                                }
                                            } else {
                                                i3 = 1;
                                            }
                                            if (num10 == null) {
                                            }
                                        } else {
                                            iIntValue2 = num5.intValue();
                                            if (iIntValue2 >= 0) {
                                                i5 = i;
                                                i6 = 1;
                                            } else {
                                                i5 = i;
                                                i6 = 1;
                                            }
                                            if ((i5 ^ 1) != i6) {
                                                if (num4 != null) {
                                                    iIntValue = num4.intValue();
                                                    if (iIntValue >= 0) {
                                                        i4 = i;
                                                        i3 = 1;
                                                    } else {
                                                        i4 = i;
                                                        i3 = 1;
                                                    }
                                                    if ((i4 ^ 1) == i3) {
                                                    }
                                                } else {
                                                    i3 = 1;
                                                }
                                                if (num10 == null) {
                                                }
                                            }
                                        }
                                    } else if (num6 != null) {
                                        iIntValue3 = num6.intValue();
                                        if (10 <= iIntValue3) {
                                            i7 = i;
                                            i8 = 1;
                                        } else {
                                            i7 = i;
                                            i8 = 1;
                                        }
                                        if ((i7 ^ 1) != i8) {
                                            if (num5 == null) {
                                                if (num4 != null) {
                                                    iIntValue = num4.intValue();
                                                    if (iIntValue >= 0) {
                                                        i4 = i;
                                                        i3 = 1;
                                                    } else {
                                                        i4 = i;
                                                        i3 = 1;
                                                    }
                                                    if ((i4 ^ 1) == i3) {
                                                    }
                                                } else {
                                                    i3 = 1;
                                                }
                                                if (num10 == null) {
                                                }
                                            } else {
                                                iIntValue2 = num5.intValue();
                                                if (iIntValue2 >= 0) {
                                                    i5 = i;
                                                    i6 = 1;
                                                } else {
                                                    i5 = i;
                                                    i6 = 1;
                                                }
                                                if ((i5 ^ 1) != i6) {
                                                    if (num4 != null) {
                                                        iIntValue = num4.intValue();
                                                        if (iIntValue >= 0) {
                                                            i4 = i;
                                                            i3 = 1;
                                                        } else {
                                                            i4 = i;
                                                            i3 = 1;
                                                        }
                                                        if ((i4 ^ 1) == i3) {
                                                        }
                                                    } else {
                                                        i3 = 1;
                                                    }
                                                    if (num10 == null) {
                                                    }
                                                }
                                            }
                                        }
                                    } else if (num5 == null) {
                                        if (num4 != null) {
                                            iIntValue = num4.intValue();
                                            if (iIntValue >= 0) {
                                                i4 = i;
                                                i3 = 1;
                                            } else {
                                                i4 = i;
                                                i3 = 1;
                                            }
                                            if ((i4 ^ 1) == i3) {
                                            }
                                        } else {
                                            i3 = 1;
                                        }
                                        if (num10 == null) {
                                        }
                                    } else {
                                        iIntValue2 = num5.intValue();
                                        if (iIntValue2 >= 0) {
                                            i5 = i;
                                            i6 = 1;
                                        } else {
                                            i5 = i;
                                            i6 = 1;
                                        }
                                        if ((i5 ^ 1) != i6) {
                                            if (num4 != null) {
                                                iIntValue = num4.intValue();
                                                if (iIntValue >= 0) {
                                                    i4 = i;
                                                    i3 = 1;
                                                } else {
                                                    i4 = i;
                                                    i3 = 1;
                                                }
                                                if ((i4 ^ 1) == i3) {
                                                }
                                            } else {
                                                i3 = 1;
                                            }
                                            if (num10 == null) {
                                            }
                                        }
                                    }
                                }
                                b72Var2 = null;
                            }
                        } else {
                            if (num8 != null) {
                                iIntValue5 = num8.intValue();
                                if (iIntValue5 >= 0) {
                                    i10 = i;
                                    i2 = 1;
                                } else {
                                    i10 = i;
                                    i2 = 1;
                                }
                                if ((i10 ^ 1) == i2) {
                                    b72Var2 = null;
                                }
                            } else {
                                i2 = 1;
                            }
                            if (num9 == null) {
                                iIntValue4 = num9.intValue();
                                if (-65535 <= iIntValue4) {
                                    i9 = i;
                                } else {
                                    i9 = i;
                                }
                                if ((i9 ^ 1) == i2) {
                                    b72Var2 = null;
                                }
                            }
                            if (num7 != null) {
                                if (num6 != null) {
                                    iIntValue3 = num6.intValue();
                                    if (10 <= iIntValue3) {
                                        i7 = i;
                                        i8 = 1;
                                    } else {
                                        i7 = i;
                                        i8 = 1;
                                    }
                                    if ((i7 ^ 1) != i8) {
                                        b72Var2 = null;
                                    } else if (num5 == null) {
                                        if (num4 != null) {
                                            iIntValue = num4.intValue();
                                            if (iIntValue >= 0) {
                                                i4 = i;
                                                i3 = 1;
                                            } else {
                                                i4 = i;
                                                i3 = 1;
                                            }
                                            if ((i4 ^ 1) == i3) {
                                                b72Var2 = null;
                                            }
                                        } else {
                                            i3 = 1;
                                        }
                                        if (num10 == null) {
                                        }
                                        b72Var2 = null;
                                    } else {
                                        iIntValue2 = num5.intValue();
                                        if (iIntValue2 >= 0) {
                                            i5 = i;
                                            i6 = 1;
                                        } else {
                                            i5 = i;
                                            i6 = 1;
                                        }
                                        if ((i5 ^ 1) != i6) {
                                            if (num4 != null) {
                                                iIntValue = num4.intValue();
                                                if (iIntValue >= 0) {
                                                    i4 = i;
                                                    i3 = 1;
                                                } else {
                                                    i4 = i;
                                                    i3 = 1;
                                                }
                                                if ((i4 ^ 1) == i3) {
                                                    b72Var2 = null;
                                                }
                                            } else {
                                                i3 = 1;
                                            }
                                            if (num10 == null) {
                                            }
                                            b72Var2 = null;
                                        } else {
                                            b72Var2 = null;
                                        }
                                    }
                                } else if (num5 == null) {
                                    if (num4 != null) {
                                        iIntValue = num4.intValue();
                                        if (iIntValue >= 0) {
                                            i4 = i;
                                            i3 = 1;
                                        } else {
                                            i4 = i;
                                            i3 = 1;
                                        }
                                        if ((i4 ^ 1) == i3) {
                                            b72Var2 = null;
                                        }
                                    } else {
                                        i3 = 1;
                                    }
                                    if (num10 == null) {
                                    }
                                    b72Var2 = null;
                                } else {
                                    iIntValue2 = num5.intValue();
                                    if (iIntValue2 >= 0) {
                                        i5 = i;
                                        i6 = 1;
                                    } else {
                                        i5 = i;
                                        i6 = 1;
                                    }
                                    if ((i5 ^ 1) != i6) {
                                        if (num4 != null) {
                                            iIntValue = num4.intValue();
                                            if (iIntValue >= 0) {
                                                i4 = i;
                                                i3 = 1;
                                            } else {
                                                i4 = i;
                                                i3 = 1;
                                            }
                                            if ((i4 ^ 1) == i3) {
                                                b72Var2 = null;
                                            }
                                        } else {
                                            i3 = 1;
                                        }
                                        if (num10 == null) {
                                        }
                                        b72Var2 = null;
                                    } else {
                                        b72Var2 = null;
                                    }
                                }
                            } else if (num6 != null) {
                                iIntValue3 = num6.intValue();
                                if (10 <= iIntValue3) {
                                    i7 = i;
                                    i8 = 1;
                                } else {
                                    i7 = i;
                                    i8 = 1;
                                }
                                if ((i7 ^ 1) != i8) {
                                    b72Var2 = null;
                                } else if (num5 == null) {
                                    if (num4 != null) {
                                        iIntValue = num4.intValue();
                                        if (iIntValue >= 0) {
                                            i4 = i;
                                            i3 = 1;
                                        } else {
                                            i4 = i;
                                            i3 = 1;
                                        }
                                        if ((i4 ^ 1) == i3) {
                                            b72Var2 = null;
                                        }
                                    } else {
                                        i3 = 1;
                                    }
                                    if (num10 == null) {
                                    }
                                    b72Var2 = null;
                                } else {
                                    iIntValue2 = num5.intValue();
                                    if (iIntValue2 >= 0) {
                                        i5 = i;
                                        i6 = 1;
                                    } else {
                                        i5 = i;
                                        i6 = 1;
                                    }
                                    if ((i5 ^ 1) != i6) {
                                        if (num4 != null) {
                                            iIntValue = num4.intValue();
                                            if (iIntValue >= 0) {
                                                i4 = i;
                                                i3 = 1;
                                            } else {
                                                i4 = i;
                                                i3 = 1;
                                            }
                                            if ((i4 ^ 1) == i3) {
                                                b72Var2 = null;
                                            }
                                        } else {
                                            i3 = 1;
                                        }
                                        if (num10 == null) {
                                        }
                                        b72Var2 = null;
                                    } else {
                                        b72Var2 = null;
                                    }
                                }
                            } else if (num5 == null) {
                                if (num4 != null) {
                                    iIntValue = num4.intValue();
                                    if (iIntValue >= 0) {
                                        i4 = i;
                                        i3 = 1;
                                    } else {
                                        i4 = i;
                                        i3 = 1;
                                    }
                                    if ((i4 ^ 1) == i3) {
                                        b72Var2 = null;
                                    }
                                } else {
                                    i3 = 1;
                                }
                                if (num10 == null) {
                                }
                                b72Var2 = null;
                            } else {
                                iIntValue2 = num5.intValue();
                                if (iIntValue2 >= 0) {
                                    i5 = i;
                                    i6 = 1;
                                } else {
                                    i5 = i;
                                    i6 = 1;
                                }
                                if ((i5 ^ 1) != i6) {
                                    if (num4 != null) {
                                        iIntValue = num4.intValue();
                                        if (iIntValue >= 0) {
                                            i4 = i;
                                            i3 = 1;
                                        } else {
                                            i4 = i;
                                            i3 = 1;
                                        }
                                        if ((i4 ^ 1) == i3) {
                                            b72Var2 = null;
                                        }
                                    } else {
                                        i3 = 1;
                                    }
                                    if (num10 == null) {
                                    }
                                    b72Var2 = null;
                                } else {
                                    b72Var2 = null;
                                }
                            }
                        }
                    } else {
                        b72Var2 = null;
                    }
                }
                b72Var = b72Var2;
            } else {
                b72Var = null;
            }
        }
        return s62.m9637a(s62Var, lowerCase4, lowerCase, lowerCase2, num2, num3, num, b72Var, 1044894);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m12488d(String str) {
        if (!nl8.m7641c0(str, "bearer", true) && !nl8.m7641c0(str, "://", false) && !nl8.m7642d0(str, '?') && !nl8.m7642d0(str, '&') && !nl8.m7642d0(str, '=')) {
            if (str.length() > 100) {
                int i = 0;
                for (int i2 = 0; i2 < str.length(); i2++) {
                    if (str.charAt(i2) == '.') {
                        i++;
                    }
                }
                if (i != 2) {
                }
            }
            return false;
        }
        return true;
    }
}
