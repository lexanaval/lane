package p000;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w95 implements lx7 {

    /* JADX INFO: renamed from: n */
    public static final int[] f38390n = new int[0];

    /* JADX INFO: renamed from: o */
    public static final Unsafe f38391o;

    /* JADX INFO: renamed from: a */
    public final int[] f38392a;

    /* JADX INFO: renamed from: b */
    public final Object[] f38393b;

    /* JADX INFO: renamed from: c */
    public final int f38394c;

    /* JADX INFO: renamed from: d */
    public final int f38395d;

    /* JADX INFO: renamed from: e */
    public final t93 f38396e;

    /* JADX INFO: renamed from: f */
    public final boolean f38397f;

    /* JADX INFO: renamed from: g */
    public final int[] f38398g;

    /* JADX INFO: renamed from: h */
    public final int f38399h;

    /* JADX INFO: renamed from: i */
    public final int f38400i;

    /* JADX INFO: renamed from: j */
    public final hl5 f38401j;

    /* JADX INFO: renamed from: k */
    public final ep4 f38402k;

    /* JADX INFO: renamed from: l */
    public final hc9 f38403l;

    /* JADX INFO: renamed from: m */
    public final o05 f38404m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new C0670s0((byte) 1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        f38391o = unsafe;
    }

    public w95(int[] iArr, Object[] objArr, int i, int i2, t93 t93Var, int[] iArr2, int i3, int i4, hl5 hl5Var, ep4 ep4Var, hc9 hc9Var, qs2 qs2Var, o05 o05Var) {
        this.f38392a = iArr;
        this.f38393b = objArr;
        this.f38394c = i;
        this.f38395d = i2;
        this.f38397f = Objects.nonNull(t93Var);
        this.f38398g = iArr2;
        this.f38399h = i3;
        this.f38400i = i4;
        this.f38401j = hl5Var;
        this.f38402k = ep4Var;
        this.f38403l = hc9Var;
        this.f38396e = t93Var;
        this.f38404m = o05Var;
    }

    /* JADX INFO: renamed from: F */
    public static Field m11401F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbM8188p = ov6.m8188p("Field ", str, " for ");
            sbM8188p.append(cls.getName());
            sbM8188p.append(" not found. Known fields are ");
            sbM8188p.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbM8188p.toString());
        }
    }

    /* JADX INFO: renamed from: I */
    public static int m11402I(int i) {
        return (i & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m11403p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof t93) {
            return ((t93) obj).m10122g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0269  */
    /* JADX WARN: Code duplicated, block: B:126:0x0270  */
    /* JADX WARN: Code duplicated, block: B:129:0x0286  */
    /* JADX WARN: Code duplicated, block: B:130:0x0289  */
    /* JADX WARN: Code duplicated, block: B:164:0x032f  */
    /* JADX WARN: Code duplicated, block: B:180:0x037c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0386  */
    /* JADX WARN: Code duplicated, block: B:187:0x0394  */
    /* JADX INFO: renamed from: w */
    public static w95 m11404w(he7 he7Var, hl5 hl5Var, ep4 ep4Var, hc9 hc9Var, qs2 qs2Var, o05 o05Var) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int i20;
        int i21;
        int i22;
        int iObjectFieldOffset2;
        Field fieldM11401F;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field fieldM11401F2;
        int i27;
        Object obj2;
        Field fieldM11401F3;
        int i28;
        char cCharAt10;
        int i29;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        if (!(he7Var instanceof he7)) {
            px7.m8567c();
            return null;
        }
        String str = he7Var.f12628b;
        int length = str.length();
        char c = 55296;
        if (str.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (str.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i35 = iCharAt2 & 8191;
            int i36 = 13;
            while (true) {
                i32 = i34 + 1;
                cCharAt13 = str.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i32;
            }
            iCharAt2 = i35 | (cCharAt13 << i36);
            i34 = i32;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = f38390n;
            i4 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt3 = str.charAt(i34);
            if (iCharAt3 >= 55296) {
                int i38 = iCharAt3 & 8191;
                int i39 = 13;
                while (true) {
                    i15 = i37 + 1;
                    cCharAt8 = str.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i15;
                }
                iCharAt3 = i38 | (cCharAt8 << i39);
                i37 = i15;
            }
            int i40 = i37 + 1;
            int iCharAt4 = str.charAt(i37);
            if (iCharAt4 >= 55296) {
                int i41 = iCharAt4 & 8191;
                int i42 = 13;
                while (true) {
                    i14 = i40 + 1;
                    cCharAt7 = str.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i14;
                }
                iCharAt4 = i41 | (cCharAt7 << i42);
                i40 = i14;
            }
            int i43 = i40 + 1;
            int iCharAt5 = str.charAt(i40);
            if (iCharAt5 >= 55296) {
                int i44 = iCharAt5 & 8191;
                int i45 = 13;
                while (true) {
                    i13 = i43 + 1;
                    cCharAt6 = str.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i13;
                }
                iCharAt5 = i44 | (cCharAt6 << i45);
                i43 = i13;
            }
            int i46 = i43 + 1;
            int iCharAt6 = str.charAt(i43);
            if (iCharAt6 >= 55296) {
                int i47 = iCharAt6 & 8191;
                int i48 = 13;
                while (true) {
                    i12 = i46 + 1;
                    cCharAt5 = str.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i12;
                }
                iCharAt6 = i47 | (cCharAt5 << i48);
                i46 = i12;
            }
            int i49 = i46 + 1;
            iCharAt = str.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & 8191;
                int i51 = 13;
                while (true) {
                    i11 = i49 + 1;
                    cCharAt4 = str.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i11;
                }
                iCharAt = i50 | (cCharAt4 << i51);
                i49 = i11;
            }
            int i52 = i49 + 1;
            int iCharAt7 = str.charAt(i49);
            if (iCharAt7 >= 55296) {
                int i53 = iCharAt7 & 8191;
                int i54 = 13;
                while (true) {
                    i10 = i52 + 1;
                    cCharAt3 = str.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i10;
                }
                iCharAt7 = i53 | (cCharAt3 << i54);
                i52 = i10;
            }
            int i55 = i52 + 1;
            int iCharAt8 = str.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i9 = i55 + 1;
                    cCharAt2 = str.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i9;
                }
                iCharAt8 = i56 | (cCharAt2 << i57);
                i55 = i9;
            }
            int i58 = i55 + 1;
            int iCharAt9 = str.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & 8191;
                int i60 = 13;
                while (true) {
                    i8 = i58 + 1;
                    cCharAt = str.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i8;
                }
                iCharAt9 = i59 | (cCharAt << i60);
                i58 = i8;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i61 = (iCharAt3 << 1) + iCharAt4;
            int i62 = iCharAt7;
            i2 = iCharAt5;
            i3 = i62;
            i4 = iCharAt3;
            i34 = i58;
            iArr = iArr2;
            i5 = iCharAt6;
            i6 = i61;
            i7 = iCharAt9;
        }
        Object[] objArr = he7Var.f12629c;
        Class<?> cls = he7Var.f12627a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt << 1];
        int i63 = i7 + i3;
        int i64 = i63;
        int i65 = i7;
        int i66 = 0;
        int i67 = 0;
        while (i34 < length) {
            int i68 = i34 + 1;
            int iCharAt10 = str.charAt(i34);
            if (iCharAt10 >= c) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i31 = i70 + 1;
                    cCharAt12 = str.charAt(i70);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i31;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i16 = i31;
            } else {
                i16 = i68;
            }
            int i72 = i16 + 1;
            int iCharAt11 = str.charAt(i16);
            if (iCharAt11 >= c) {
                int i73 = iCharAt11 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i30 = i74 + 1;
                    cCharAt11 = str.charAt(i74);
                    i17 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i75;
                    i75 += 13;
                    i74 = i30;
                    length = i17;
                }
                iCharAt11 = i73 | (cCharAt11 << i75);
                i18 = i30;
            } else {
                i17 = length;
                i18 = i72;
            }
            int i76 = iCharAt11 & 255;
            int i77 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i78 = i4;
            Unsafe unsafe = f38391o;
            if (i76 >= 51) {
                int i79 = i18 + 1;
                int iCharAt12 = str.charAt(i18);
                if (iCharAt12 >= 55296) {
                    int i80 = iCharAt12 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i28 = i81 + 1;
                        cCharAt10 = str.charAt(i81);
                        i29 = i80;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i80 = i29 | ((cCharAt10 & 8191) << i82);
                        i82 += 13;
                        i81 = i28;
                    }
                    iCharAt12 = i29 | (cCharAt10 << i82);
                    i24 = i28;
                } else {
                    i24 = i79;
                }
                int i83 = iCharAt12;
                int i84 = i76 - 51;
                int i85 = i24;
                if (i84 == 9 || i84 == 17) {
                    i25 = i6 + 1;
                    objArr2[((i67 / 3) << 1) + 1] = objArr[i6];
                } else {
                    if (i84 == 12 && (ov6.m8173a(he7Var.m4491a(), 1) || (iCharAt11 & 2048) != 0)) {
                        i25 = i6 + 1;
                        objArr2[((i67 / 3) << 1) + 1] = objArr[i6];
                    }
                    i26 = i83 << 1;
                    obj = objArr[i26];
                    if (obj instanceof Field) {
                        fieldM11401F2 = (Field) obj;
                    } else {
                        fieldM11401F2 = m11401F(cls, (String) obj);
                        objArr[i26] = fieldM11401F2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM11401F2);
                    i27 = i26 + 1;
                    obj2 = objArr[i27];
                    if (obj2 instanceof Field) {
                        fieldM11401F3 = (Field) obj2;
                    } else {
                        fieldM11401F3 = m11401F(cls, (String) obj2);
                        objArr[i27] = fieldM11401F3;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11401F3);
                    i20 = i85;
                    i22 = 0;
                }
                i6 = i25;
                i26 = i83 << 1;
                obj = objArr[i26];
                if (obj instanceof Field) {
                    fieldM11401F2 = (Field) obj;
                } else {
                    fieldM11401F2 = m11401F(cls, (String) obj);
                    objArr[i26] = fieldM11401F2;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM11401F2);
                i27 = i26 + 1;
                obj2 = objArr[i27];
                if (obj2 instanceof Field) {
                    fieldM11401F3 = (Field) obj2;
                } else {
                    fieldM11401F3 = m11401F(cls, (String) obj2);
                    objArr[i27] = fieldM11401F3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11401F3);
                i20 = i85;
                i22 = 0;
            } else {
                int i86 = i6 + 1;
                Field fieldM11401F4 = m11401F(cls, (String) objArr[i6]);
                if (i76 == 9 || i76 == 17) {
                    i19 = i86;
                    objArr2[((i67 / 3) << 1) + 1] = fieldM11401F4.getType();
                } else {
                    if (i76 == 27 || i76 == 49) {
                        i23 = i6 + 2;
                        objArr2[((i67 / 3) << 1) + 1] = objArr[i86];
                    } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                        i19 = i86;
                        if (he7Var.m4491a() == 1 || (iCharAt11 & 2048) != 0) {
                            i23 = i6 + 2;
                            objArr2[((i67 / 3) << 1) + 1] = objArr[i19];
                        }
                        int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM11401F4);
                        if ((iCharAt11 & 4096) != 0 || i76 > 17) {
                            iObjectFieldOffset = 1048575;
                            i20 = i18;
                            i21 = 0;
                        } else {
                            int i87 = i18 + 1;
                            int iCharAt13 = str.charAt(i18);
                            if (iCharAt13 >= 55296) {
                                int i88 = iCharAt13 & 8191;
                                int i89 = 13;
                                while (true) {
                                    i20 = i87 + 1;
                                    cCharAt9 = str.charAt(i87);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i88 |= (cCharAt9 & 8191) << i89;
                                    i89 += 13;
                                    i87 = i20;
                                }
                                iCharAt13 = i88 | (cCharAt9 << i89);
                            } else {
                                i20 = i87;
                            }
                            int i90 = (iCharAt13 / 32) + (i78 << 1);
                            Object obj3 = objArr[i90];
                            if (obj3 instanceof Field) {
                                fieldM11401F = (Field) obj3;
                            } else {
                                fieldM11401F = m11401F(cls, (String) obj3);
                                objArr[i90] = fieldM11401F;
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11401F);
                            i21 = iCharAt13 % 32;
                        }
                        if (i76 < 18 && i76 <= 49) {
                            iArr[i64] = iObjectFieldOffset3;
                            i64++;
                        }
                        i22 = i21;
                        iObjectFieldOffset2 = iObjectFieldOffset3;
                    } else if (i76 == 50) {
                        int i91 = i65 + 1;
                        iArr[i65] = i67;
                        int i92 = (i67 / 3) << 1;
                        i19 = i6 + 2;
                        objArr2[i92] = objArr[i86];
                        if ((iCharAt11 & 2048) != 0) {
                            i6 += 3;
                            objArr2[i92 + 1] = objArr[i19];
                            i65 = i91;
                        } else {
                            i65 = i91;
                        }
                        int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM11401F4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset = 1048575;
                            i20 = i18;
                            i21 = 0;
                        } else {
                            iObjectFieldOffset = 1048575;
                            i20 = i18;
                            i21 = 0;
                        }
                        if (i76 < 18) {
                        }
                        i22 = i21;
                        iObjectFieldOffset2 = iObjectFieldOffset4;
                    } else {
                        i19 = i86;
                    }
                    i6 = i23;
                    int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldM11401F4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset = 1048575;
                        i20 = i18;
                        i21 = 0;
                    } else {
                        iObjectFieldOffset = 1048575;
                        i20 = i18;
                        i21 = 0;
                    }
                    if (i76 < 18) {
                    }
                    i22 = i21;
                    iObjectFieldOffset2 = iObjectFieldOffset5;
                }
                i6 = i19;
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldM11401F4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset = 1048575;
                    i20 = i18;
                    i21 = 0;
                } else {
                    iObjectFieldOffset = 1048575;
                    i20 = i18;
                    i21 = 0;
                }
                if (i76 < 18) {
                }
                i22 = i21;
                iObjectFieldOffset2 = iObjectFieldOffset6;
            }
            int i93 = i67 + 1;
            iArr3[i67] = i77;
            int i94 = i67 + 2;
            String str2 = str;
            iArr3[i93] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i76 << 20) | iObjectFieldOffset2;
            i67 += 3;
            iArr3[i94] = (i22 << 20) | iObjectFieldOffset;
            str = str2;
            i34 = i20;
            length = i17;
            i4 = i78;
            iArr3 = iArr3;
            i63 = i63;
            c = 55296;
        }
        return new w95(iArr3, objArr2, i2, i5, he7Var.f12627a, iArr, i7, i63, hl5Var, ep4Var, hc9Var, qs2Var, o05Var);
    }

    /* JADX INFO: renamed from: x */
    public static long m11405x(int i) {
        return i & 1048575;
    }

    /* JADX INFO: renamed from: y */
    public static int m11406y(long j, Object obj) {
        return ((Integer) uc9.m10680h(j, obj)).intValue();
    }

    /* JADX INFO: renamed from: z */
    public static long m11407z(long j, Object obj) {
        return ((Long) uc9.m10680h(j, obj)).longValue();
    }

    /* JADX INFO: renamed from: A */
    public final int m11408A(int i) {
        if (i < this.f38394c || i > this.f38395d) {
            return -1;
        }
        int[] iArr = this.f38392a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: B */
    public final void m11409B(Object obj, long j, ob1 ob1Var, lx7 lx7Var, ps2 ps2Var) throws j24 {
        int iMo6713z;
        this.f38402k.getClass();
        h14 h14VarM3134a = ep4.m3134a(j, obj);
        nb1 nb1Var = (nb1) ob1Var.f25134e;
        int i = ob1Var.f25131b;
        if ((i & 7) != 3) {
            throw k24.m5976b();
        }
        do {
            t93 t93VarMo7010i = lx7Var.mo7010i();
            ob1Var.m7935e(t93VarMo7010i, lx7Var, ps2Var);
            lx7Var.mo7004c(t93VarMo7010i);
            ((ya7) h14VarM3134a).add(t93VarMo7010i);
            if (nb1Var.mo6695c() || ob1Var.f25133d != 0) {
                return;
            } else {
                iMo6713z = nb1Var.mo6713z();
            }
        } while (iMo6713z == i);
        ob1Var.f25133d = iMo6713z;
    }

    /* JADX INFO: renamed from: C */
    public final void m11410C(Object obj, int i, ob1 ob1Var, lx7 lx7Var, ps2 ps2Var) throws k24 {
        int iMo6713z;
        this.f38402k.getClass();
        h14 h14VarM3134a = ep4.m3134a(i & 1048575, obj);
        nb1 nb1Var = (nb1) ob1Var.f25134e;
        int i2 = ob1Var.f25131b;
        if ((i2 & 7) != 2) {
            throw k24.m5976b();
        }
        do {
            t93 t93VarMo7010i = lx7Var.mo7010i();
            ob1Var.m7936f(t93VarMo7010i, lx7Var, ps2Var);
            lx7Var.mo7004c(t93VarMo7010i);
            ((ya7) h14VarM3134a).add(t93VarMo7010i);
            if (nb1Var.mo6695c() || ob1Var.f25133d != 0) {
                return;
            } else {
                iMo6713z = nb1Var.mo6713z();
            }
        } while (iMo6713z == i2);
        ob1Var.f25133d = iMo6713z;
    }

    /* JADX INFO: renamed from: D */
    public final void m11411D(int i, ob1 ob1Var, Object obj) throws j24 {
        if ((536870912 & i) != 0) {
            ob1Var.m7956z(2);
            uc9.m10687o(i & 1048575, obj, ((nb1) ob1Var.f25134e).mo6712y());
            return;
        }
        int i2 = i & 1048575;
        if (!this.f38397f) {
            uc9.m10687o(i2, obj, ob1Var.m7938h());
        } else {
            ob1Var.m7956z(2);
            uc9.m10687o(i2, obj, ((nb1) ob1Var.f25134e).mo6711x());
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m11412E(int i, ob1 ob1Var, Object obj) throws j24 {
        boolean z = (536870912 & i) != 0;
        ep4 ep4Var = this.f38402k;
        int i2 = i & 1048575;
        if (z) {
            ep4Var.getClass();
            ob1Var.m7952v(ep4.m3134a(i2, obj), true);
        } else {
            ep4Var.getClass();
            ob1Var.m7952v(ep4.m3134a(i2, obj), false);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m11413G(int i, Object obj) {
        int i2 = this.f38392a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        uc9.m10685m(uc9.m10678f(j, obj) | (1 << (i2 >>> 20)), j, obj);
    }

    /* JADX INFO: renamed from: H */
    public final void m11414H(int i, int i2, Object obj) {
        uc9.m10685m(i, this.f38392a[i2 + 2] & 1048575, obj);
    }

    /* JADX INFO: renamed from: J */
    public final int m11415J(int i) {
        return this.f38392a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // p000.lx7
    /* JADX INFO: renamed from: a */
    public final void mo7002a(Object obj, Object obj2) {
        Object obj3;
        if (!m11403p(obj)) {
            bf2.m1140k(obj, "Mutating immutable message: ");
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f38392a;
            if (i >= iArr.length) {
                ox7.m8219k(this.f38403l, obj, obj2);
                return;
            }
            int iM11415J = m11415J(i);
            long j = 1048575 & iM11415J;
            int i2 = iArr[i];
            switch (m11402I(iM11415J)) {
                case 0:
                    if (!m11420n(i, obj2)) {
                        obj3 = obj;
                    } else {
                        iv0 iv0Var = uc9.f35431c;
                        obj3 = obj;
                        iv0Var.mo5306r1(obj3, j, iv0Var.mo5296i1(j, obj2));
                        m11413G(i, obj3);
                    }
                    break;
                case 1:
                    if (m11420n(i, obj2)) {
                        iv0 iv0Var2 = uc9.f35431c;
                        iv0Var2.mo5307s1(obj, j, iv0Var2.mo5298j1(j, obj2));
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m11420n(i, obj2)) {
                        uc9.m10686n(j, obj, uc9.m10679g(j, obj2));
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m11420n(i, obj2)) {
                        uc9.m10686n(j, obj, uc9.m10679g(j, obj2));
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m11420n(i, obj2)) {
                        uc9.m10685m(uc9.m10678f(j, obj2), j, obj);
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    if (m11420n(i, obj2)) {
                        uc9.m10686n(j, obj, uc9.m10679g(j, obj2));
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (m11420n(i, obj2)) {
                        uc9.m10685m(uc9.m10678f(j, obj2), j, obj);
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (m11420n(i, obj2)) {
                        iv0 iv0Var3 = uc9.f35431c;
                        iv0Var3.mo5304p1(obj, j, iv0Var3.mo5294f1(j, obj2));
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    if (m11420n(i, obj2)) {
                        uc9.m10687o(j, obj, uc9.m10680h(j, obj2));
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m11424s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m11420n(i, obj2)) {
                        uc9.m10687o(j, obj, uc9.m10680h(j, obj2));
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m11420n(i, obj2)) {
                        uc9.m10685m(uc9.m10678f(j, obj2), j, obj);
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m11420n(i, obj2)) {
                        uc9.m10685m(uc9.m10678f(j, obj2), j, obj);
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m11420n(i, obj2)) {
                        uc9.m10685m(uc9.m10678f(j, obj2), j, obj);
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m11420n(i, obj2)) {
                        uc9.m10686n(j, obj, uc9.m10679g(j, obj2));
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m11420n(i, obj2)) {
                        uc9.m10685m(uc9.m10678f(j, obj2), j, obj);
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m11420n(i, obj2)) {
                        uc9.m10686n(j, obj, uc9.m10679g(j, obj2));
                        m11413G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m11424s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f38402k.getClass();
                    h14 h14VarM12564c = (h14) uc9.m10680h(j, obj);
                    h14 h14Var = (h14) uc9.m10680h(j, obj2);
                    int i3 = ((ya7) h14VarM12564c).f41617k;
                    int i4 = ((ya7) h14Var).f41617k;
                    if (i3 > 0 && i4 > 0) {
                        if (!((ya7) h14VarM12564c).f41615i) {
                            h14VarM12564c = ((ya7) h14VarM12564c).m12564c(i4 + i3);
                        }
                        ((ya7) h14VarM12564c).addAll(h14Var);
                    }
                    if (i3 > 0) {
                        h14Var = h14VarM12564c;
                    }
                    uc9.m10687o(j, obj, h14Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = ox7.f26469a;
                    Object objM10680h = uc9.m10680h(j, obj);
                    Object objM10680h2 = uc9.m10680h(j, obj2);
                    this.f38404m.getClass();
                    uc9.m10687o(j, obj, o05.m7788a(objM10680h, objM10680h2));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (m11422q(i2, i, obj2)) {
                        uc9.m10687o(j, obj, uc9.m10680h(j, obj2));
                        m11414H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    m11425t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m11422q(i2, i, obj2)) {
                        uc9.m10687o(j, obj, uc9.m10680h(j, obj2));
                        m11414H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m11425t(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lx7
    /* JADX INFO: renamed from: b */
    public final void mo7003b(Object obj, rg2 rg2Var) throws IOException {
        int i;
        int i2;
        w95 w95Var = this;
        rg2Var.getClass();
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int[] iArr = w95Var.f38392a;
        int length = iArr.length;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iM11415J = w95Var.m11415J(i5);
            int i7 = iArr[i5];
            int iM11402I = m11402I(iM11415J);
            Unsafe unsafe = f38391o;
            if (iM11402I <= 17) {
                int i8 = iArr[i5 + 2];
                i = 1;
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i = 1;
                i2 = 0;
            }
            long j = iM11415J & i3;
            switch (iM11402I) {
                case 0:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        pb1Var.m8369s(i7, Double.doubleToRawLongBits(uc9.f35431c.mo5296i1(j, obj)));
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 1:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        pb1Var.m8367q(i7, Float.floatToRawIntBits(uc9.f35431c.mo5298j1(j, obj)));
                    }
                    break;
                case 2:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        pb1Var.m8353D(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        pb1Var.m8353D(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        pb1Var.m8371u(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        pb1Var.m8369s(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        pb1Var.m8367q(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        pb1Var.m8364n(i7, uc9.f35431c.mo5294f1(j, obj));
                    }
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            pb1Var.m8375y(i7, (String) object);
                        } else {
                            pb1Var.m8365o(i7, (i41) object);
                        }
                    }
                    break;
                case 9:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        pb1Var.m8374x(i7, (AbstractC0190f1) unsafe.getObject(obj, j), w95Var.m11419m(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 10:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        pb1Var.m8365o(i7, (i41) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        pb1Var.m8351B(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        pb1Var.m8371u(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 13:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        pb1Var.m8367q(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        pb1Var.m8369s(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        int i10 = unsafe.getInt(obj, j);
                        pb1Var.m8351B(i7, (i10 << 1) ^ (i10 >> 31));
                    }
                    break;
                case 16:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        pb1Var.m8353D(i7, (j2 << 1) ^ (j2 >> 63));
                    }
                    break;
                case 17:
                    if (w95Var.m11421o(obj, i5, i4, i6, i2)) {
                        rg2Var.m9283z(i7, unsafe.getObject(obj, j), w95Var.m11419m(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 18:
                    ox7.m8222n(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 19:
                    ox7.m8226r(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 20:
                    ox7.m8228t(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 21:
                    ox7.m8234z(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 22:
                    ox7.m8227s(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 23:
                    ox7.m8225q(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 24:
                    ox7.m8224p(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 25:
                    ox7.m8221m(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 26:
                    int i11 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = ox7.f26469a;
                    if (list == null) {
                        continue;
                    } else if (!list.isEmpty()) {
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            pb1Var.m8375y(i11, (String) list.get(i12));
                        }
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 27:
                    int i13 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    lx7 lx7VarM11419m = w95Var.m11419m(i5);
                    Class cls2 = ox7.f26469a;
                    if (list2 == null) {
                        continue;
                    } else if (!list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            pb1Var.m8374x(i13, (AbstractC0190f1) list2.get(i14), lx7VarM11419m);
                        }
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 28:
                    int i15 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = ox7.f26469a;
                    if (list3 == null) {
                        continue;
                    } else if (!list3.isEmpty()) {
                        for (int i16 = 0; i16 < list3.size(); i16++) {
                            pb1Var.m8365o(i15, (i41) list3.get(i16));
                        }
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 29:
                    ox7.m8233y(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 30:
                    ox7.m8223o(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 31:
                    ox7.m8229u(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 32:
                    ox7.m8230v(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 33:
                    ox7.m8231w(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 34:
                    ox7.m8232x(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 35:
                    ox7.m8222n(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, i);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 36:
                    ox7.m8226r(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, i);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 37:
                    ox7.m8228t(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, i);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 38:
                    ox7.m8234z(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, i);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 39:
                    ox7.m8227s(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, i);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 40:
                    ox7.m8225q(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, i);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 41:
                    ox7.m8224p(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, i);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 42:
                    ox7.m8221m(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, i);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 43:
                    ox7.m8233y(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, i);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 44:
                    ox7.m8223o(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, i);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 45:
                    ox7.m8229u(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, i);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 46:
                    ox7.m8230v(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, i);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 47:
                    ox7.m8231w(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, i);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 48:
                    ox7.m8232x(iArr[i5], (List) unsafe.getObject(obj, j), rg2Var, true);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 49:
                    int i17 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    lx7 lx7VarM11419m2 = w95Var.m11419m(i5);
                    Class cls4 = ox7.f26469a;
                    if (list4 == null) {
                        continue;
                    } else if (!list4.isEmpty()) {
                        for (int i18 = 0; i18 < list4.size(); i18++) {
                            rg2Var.m9283z(i17, list4.get(i18), lx7VarM11419m2);
                        }
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object obj2 = w95Var.f38393b[(i5 / 3) << 1];
                        w95Var.f38404m.getClass();
                        j05 j05Var = ((k05) obj2).f17112a;
                        for (Map.Entry entry : ((n05) object2).entrySet()) {
                            pb1Var.m8350A(i7, 2);
                            pb1Var.m8352C(k05.m5939a(j05Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            rt2.m9418b(pb1Var, (pp9) j05Var.f15462j, i, key);
                            rt2.m9418b(pb1Var, (rp9) j05Var.f15463k, 2, value);
                            i = 1;
                        }
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 51:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        pb1Var.m8369s(i7, Double.doubleToRawLongBits(((Double) uc9.m10680h(j, obj)).doubleValue()));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 52:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        pb1Var.m8367q(i7, Float.floatToRawIntBits(((Float) uc9.m10680h(j, obj)).floatValue()));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 53:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        pb1Var.m8353D(i7, m11407z(j, obj));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 54:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        pb1Var.m8353D(i7, m11407z(j, obj));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 55:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        pb1Var.m8371u(i7, m11406y(j, obj));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 56:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        pb1Var.m8369s(i7, m11407z(j, obj));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 57:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        pb1Var.m8367q(i7, m11406y(j, obj));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 58:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        pb1Var.m8364n(i7, ((Boolean) uc9.m10680h(j, obj)).booleanValue());
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 59:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            pb1Var.m8375y(i7, (String) object3);
                        } else {
                            pb1Var.m8365o(i7, (i41) object3);
                        }
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 60:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        pb1Var.m8374x(i7, (AbstractC0190f1) unsafe.getObject(obj, j), w95Var.m11419m(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 61:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        pb1Var.m8365o(i7, (i41) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 62:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        pb1Var.m8351B(i7, m11406y(j, obj));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 63:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        pb1Var.m8371u(i7, m11406y(j, obj));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 64:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        pb1Var.m8367q(i7, m11406y(j, obj));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 65:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        pb1Var.m8369s(i7, m11407z(j, obj));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 66:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        int iM11406y = m11406y(j, obj);
                        pb1Var.m8351B(i7, (iM11406y << 1) ^ (iM11406y >> 31));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 67:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        long jM11407z = m11407z(j, obj);
                        pb1Var.m8353D(i7, (jM11407z << i) ^ (jM11407z >> 63));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 68:
                    if (w95Var.m11422q(i7, i5, obj)) {
                        rg2Var.m9283z(i7, unsafe.getObject(obj, j), w95Var.m11419m(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                default:
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
            }
            w95Var = this;
            i5 += 3;
            i3 = 1048575;
        }
        w95Var.f38403l.getClass();
        ((t93) obj).unknownFields.m4021d(rg2Var);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b A[SYNTHETIC] */
    @Override // p000.lx7
    /* JADX INFO: renamed from: c */
    public final void mo7004c(Object obj) {
        if (m11403p(obj)) {
            if (obj instanceof t93) {
                t93 t93Var = (t93) obj;
                t93Var.m10125k(Integer.MAX_VALUE);
                t93Var.memoizedHashCode = 0;
                t93Var.m10123h();
            }
            int[] iArr = this.f38392a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iM11415J = m11415J(i);
                long j = 1048575 & iM11415J;
                int iM11402I = m11402I(iM11415J);
                Unsafe unsafe = f38391o;
                if (iM11402I != 9) {
                    if (iM11402I != 60 && iM11402I != 68) {
                        switch (iM11402I) {
                            case 17:
                                if (m11420n(i, obj)) {
                                    m11419m(i).mo7004c(unsafe.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f38402k.getClass();
                                ya7 ya7Var = (ya7) ((h14) uc9.m10680h(j, obj));
                                if (ya7Var.f41615i) {
                                    ya7Var.f41615i = false;
                                }
                                break;
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.f38404m.getClass();
                                    ((n05) object).f23087i = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (m11422q(iArr[i], i, obj)) {
                        m11419m(i).mo7004c(unsafe.getObject(obj, j));
                    }
                } else if (m11420n(i, obj)) {
                    m11419m(i).mo7004c(unsafe.getObject(obj, j));
                }
            }
            this.f38403l.getClass();
            gc9 gc9Var = ((t93) obj).unknownFields;
            if (gc9Var.f10878e) {
                gc9Var.f10878e = false;
            }
        }
    }

    @Override // p000.lx7
    /* JADX INFO: renamed from: d */
    public final boolean mo7005d(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.f38399h) {
            int i6 = this.f38398g[i5];
            int[] iArr = this.f38392a;
            int i7 = iArr[i6];
            int iM11415J = m11415J(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = f38391o.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                int i11 = i4;
                i = i3;
                i2 = i11;
            }
            if ((268435456 & iM11415J) == 0 || m11421o(obj, i6, i, i2, i10)) {
                int iM11402I = m11402I(iM11415J);
                if (iM11402I != 9 && iM11402I != 17) {
                    if (iM11402I != 27) {
                        if (iM11402I == 60 || iM11402I == 68) {
                            if (!m11422q(i7, i6, obj) || m11419m(i6).mo7005d(uc9.m10680h(iM11415J & 1048575, obj))) {
                                i5++;
                                i3 = i;
                                i4 = i2;
                            }
                        } else if (iM11402I != 49) {
                            if (iM11402I == 50) {
                                Object objM10680h = uc9.m10680h(iM11415J & 1048575, obj);
                                this.f38404m.getClass();
                                n05 n05Var = (n05) objM10680h;
                                if (n05Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((rp9) ((k05) this.f38393b[(i6 / 3) << 1]).f17112a.f15463k).f34515i == up9.f35993q) {
                                        lx7 lx7VarM12010a = null;
                                        for (Object obj2 : n05Var.values()) {
                                            if (lx7VarM12010a == null) {
                                                lx7VarM12010a = xa7.f40023c.m12010a(obj2.getClass());
                                            }
                                            if (!lx7VarM12010a.mo7005d(obj2)) {
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            } else {
                                continue;
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) uc9.m10680h(iM11415J & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        lx7 lx7VarM11419m = m11419m(i6);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (lx7VarM11419m.mo7005d(list.get(i12))) {
                            }
                        }
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                } else if (!m11421o(obj, i6, i, i2, i10) || m11419m(i6).mo7005d(uc9.m10680h(iM11415J & 1048575, obj))) {
                    i5++;
                    i3 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01c7  */
    @Override // p000.lx7
    /* JADX INFO: renamed from: e */
    public final boolean mo7006e(t93 t93Var, t93 t93Var2) {
        int[] iArr = this.f38392a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zM8220l = true;
            if (i < length) {
                int iM11415J = m11415J(i);
                long j = iM11415J & 1048575;
                switch (m11402I(iM11415J)) {
                    case 0:
                        if (!m11416j(t93Var, t93Var2, i)) {
                            zM8220l = false;
                        } else {
                            iv0 iv0Var = uc9.f35431c;
                            if (Double.doubleToLongBits(iv0Var.mo5296i1(j, t93Var)) != Double.doubleToLongBits(iv0Var.mo5296i1(j, t93Var2))) {
                                zM8220l = false;
                            }
                        }
                        break;
                    case 1:
                        if (!m11416j(t93Var, t93Var2, i)) {
                            zM8220l = false;
                        } else {
                            iv0 iv0Var2 = uc9.f35431c;
                            if (Float.floatToIntBits(iv0Var2.mo5298j1(j, t93Var)) != Float.floatToIntBits(iv0Var2.mo5298j1(j, t93Var2))) {
                                zM8220l = false;
                            }
                        }
                        break;
                    case 2:
                        if (!m11416j(t93Var, t93Var2, i) || uc9.m10679g(j, t93Var) != uc9.m10679g(j, t93Var2)) {
                            zM8220l = false;
                        }
                        break;
                    case 3:
                        if (!m11416j(t93Var, t93Var2, i) || uc9.m10679g(j, t93Var) != uc9.m10679g(j, t93Var2)) {
                            zM8220l = false;
                        }
                        break;
                    case 4:
                        if (!m11416j(t93Var, t93Var2, i) || uc9.m10678f(j, t93Var) != uc9.m10678f(j, t93Var2)) {
                            zM8220l = false;
                        }
                        break;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        if (!m11416j(t93Var, t93Var2, i) || uc9.m10679g(j, t93Var) != uc9.m10679g(j, t93Var2)) {
                            zM8220l = false;
                        }
                        break;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (!m11416j(t93Var, t93Var2, i) || uc9.m10678f(j, t93Var) != uc9.m10678f(j, t93Var2)) {
                            zM8220l = false;
                        }
                        break;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (!m11416j(t93Var, t93Var2, i)) {
                            zM8220l = false;
                        } else {
                            iv0 iv0Var3 = uc9.f35431c;
                            if (iv0Var3.mo5294f1(j, t93Var) != iv0Var3.mo5294f1(j, t93Var2)) {
                                zM8220l = false;
                            }
                        }
                        break;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (!m11416j(t93Var, t93Var2, i) || !ox7.m8220l(uc9.m10680h(j, t93Var), uc9.m10680h(j, t93Var2))) {
                            zM8220l = false;
                        }
                        break;
                    case 9:
                        if (!m11416j(t93Var, t93Var2, i) || !ox7.m8220l(uc9.m10680h(j, t93Var), uc9.m10680h(j, t93Var2))) {
                            zM8220l = false;
                        }
                        break;
                    case 10:
                        if (!m11416j(t93Var, t93Var2, i) || !ox7.m8220l(uc9.m10680h(j, t93Var), uc9.m10680h(j, t93Var2))) {
                            zM8220l = false;
                        }
                        break;
                    case 11:
                        if (!m11416j(t93Var, t93Var2, i) || uc9.m10678f(j, t93Var) != uc9.m10678f(j, t93Var2)) {
                            zM8220l = false;
                        }
                        break;
                    case 12:
                        if (!m11416j(t93Var, t93Var2, i) || uc9.m10678f(j, t93Var) != uc9.m10678f(j, t93Var2)) {
                            zM8220l = false;
                        }
                        break;
                    case 13:
                        if (!m11416j(t93Var, t93Var2, i) || uc9.m10678f(j, t93Var) != uc9.m10678f(j, t93Var2)) {
                            zM8220l = false;
                        }
                        break;
                    case 14:
                        if (!m11416j(t93Var, t93Var2, i) || uc9.m10679g(j, t93Var) != uc9.m10679g(j, t93Var2)) {
                            zM8220l = false;
                        }
                        break;
                    case 15:
                        if (!m11416j(t93Var, t93Var2, i) || uc9.m10678f(j, t93Var) != uc9.m10678f(j, t93Var2)) {
                            zM8220l = false;
                        }
                        break;
                    case 16:
                        if (!m11416j(t93Var, t93Var2, i) || uc9.m10679g(j, t93Var) != uc9.m10679g(j, t93Var2)) {
                            zM8220l = false;
                        }
                        break;
                    case 17:
                        if (!m11416j(t93Var, t93Var2, i) || !ox7.m8220l(uc9.m10680h(j, t93Var), uc9.m10680h(j, t93Var2))) {
                            zM8220l = false;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zM8220l = ox7.m8220l(uc9.m10680h(j, t93Var), uc9.m10680h(j, t93Var2));
                        break;
                    case 50:
                        zM8220l = ox7.m8220l(uc9.m10680h(j, t93Var), uc9.m10680h(j, t93Var2));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j2 = iArr[i + 2] & 1048575;
                        if (uc9.m10678f(j2, t93Var) != uc9.m10678f(j2, t93Var2) || !ox7.m8220l(uc9.m10680h(j, t93Var), uc9.m10680h(j, t93Var2))) {
                            zM8220l = false;
                        }
                        break;
                }
                if (zM8220l) {
                    i += 3;
                }
            } else {
                this.f38403l.getClass();
                if (t93Var.unknownFields.equals(t93Var2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x082c A[Catch: all -> 0x0852, TryCatch #8 {all -> 0x0852, blocks: (B:154:0x0827, B:156:0x082c, B:157:0x0831, B:111:0x04f9, B:112:0x04fe, B:113:0x0516, B:114:0x052e, B:115:0x0546, B:116:0x055e, B:117:0x0576, B:118:0x058e, B:119:0x05a6, B:120:0x05be, B:121:0x05e6, B:122:0x0606, B:123:0x0626, B:124:0x0647, B:125:0x0668, B:126:0x068b, B:127:0x06ab, B:128:0x06c4, B:129:0x06ec, B:130:0x06fd, B:131:0x071f, B:132:0x0740, B:133:0x0761, B:134:0x0781, B:135:0x07a1, B:136:0x07c1, B:137:0x07e4, B:143:0x0806), top: B:189:0x0827 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x083b A[LOOP:2: B:160:0x0839->B:161:0x083b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:171:0x085a A[LOOP:3: B:170:0x0858->B:171:0x085a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x0864  */
    /* JADX WARN: Code duplicated, block: B:208:0x0837 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:? A[RETURN, SYNTHETIC] */
    @Override // p000.lx7
    /* JADX INFO: renamed from: f */
    public final void mo7007f(Object obj, ob1 ob1Var, ps2 ps2Var) throws Throwable {
        int[] iArr;
        int i;
        int i2;
        ob1 ob1Var2;
        ps2 ps2Var2;
        int i3;
        w95 w95Var = this;
        Object obj2 = obj;
        ob1 ob1Var3 = ob1Var;
        ps2 ps2Var3 = ps2Var;
        ps2Var3.getClass();
        if (!m11403p(obj2)) {
            bf2.m1140k(obj2, "Mutating immutable message: ");
            return;
        }
        hc9 hc9Var = w95Var.f38403l;
        int[] iArr2 = w95Var.f38398g;
        int i4 = w95Var.f38400i;
        int i5 = w95Var.f38399h;
        gc9 gc9VarM4471a = null;
        while (true) {
            try {
                int iM7932b = ob1Var3.m7932b();
                int iM11408A = w95Var.m11408A(iM7932b);
                if (iM11408A >= 0) {
                    int iM11415J = w95Var.m11415J(iM11408A);
                    try {
                        try {
                            int iM11402I = m11402I(iM11415J);
                            Unsafe unsafe = f38391o;
                            ep4 ep4Var = w95Var.f38402k;
                            switch (iM11402I) {
                                case 0:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x = m11405x(iM11415J);
                                    ob1Var2.m7956z(1);
                                    try {
                                        try {
                                            uc9.f35431c.mo5306r1(obj, jM11405x, ((nb1) ob1Var2.f25134e).mo6700m());
                                            obj2 = obj;
                                            w95Var.m11413G(iM11408A, obj2);
                                        } catch (j24 unused) {
                                            obj2 = obj;
                                            try {
                                                hc9Var.getClass();
                                                if (gc9VarM4471a == null) {
                                                    gc9VarM4471a = hc9.m4471a(obj2);
                                                }
                                                if (!hc9.m4472b(0, ob1Var2, gc9VarM4471a)) {
                                                    i3 = i2;
                                                    while (i5 < i3) {
                                                        w95Var.m11417k(iArr[i5], obj2, gc9VarM4471a);
                                                        i5++;
                                                    }
                                                    if (gc9VarM4471a == null) {
                                                        return;
                                                    }
                                                    ((t93) obj2).unknownFields = gc9VarM4471a;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                i = i2;
                                                while (i5 < i) {
                                                    w95Var.m11417k(iArr[i5], obj2, gc9VarM4471a);
                                                    i5++;
                                                }
                                                if (gc9VarM4471a != null) {
                                                    hc9Var.getClass();
                                                    ((t93) obj2).unknownFields = gc9VarM4471a;
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            obj2 = obj;
                                            i = i2;
                                            while (i5 < i) {
                                                w95Var.m11417k(iArr[i5], obj2, gc9VarM4471a);
                                                i5++;
                                            }
                                            if (gc9VarM4471a != null) {
                                                hc9Var.getClass();
                                                ((t93) obj2).unknownFields = gc9VarM4471a;
                                            }
                                            throw th;
                                        }
                                    } catch (j24 unused2) {
                                        obj2 = obj;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj2 = obj;
                                    }
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 1:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x2 = m11405x(iM11415J);
                                    ob1Var2.m7956z(5);
                                    uc9.f35431c.mo5307s1(obj2, jM11405x2, ((nb1) ob1Var2.f25134e).mo6704q());
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 2:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x3 = m11405x(iM11415J);
                                    ob1Var2.m7956z(0);
                                    uc9.m10686n(jM11405x3, obj2, ((nb1) ob1Var2.f25134e).mo6706s());
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 3:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x4 = m11405x(iM11415J);
                                    ob1Var2.m7956z(0);
                                    uc9.m10686n(jM11405x4, obj2, ((nb1) ob1Var2.f25134e).mo6684B());
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 4:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x5 = m11405x(iM11415J);
                                    ob1Var2.m7956z(0);
                                    uc9.m10685m(((nb1) ob1Var2.f25134e).mo6705r(), jM11405x5, obj2);
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case pv6.STRING_FIELD_NUMBER /* 5 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x6 = m11405x(iM11415J);
                                    ob1Var2.m7956z(1);
                                    uc9.m10686n(jM11405x6, obj2, ((nb1) ob1Var2.f25134e).mo6703p());
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x7 = m11405x(iM11415J);
                                    ob1Var2.m7956z(5);
                                    uc9.m10685m(((nb1) ob1Var2.f25134e).mo6702o(), jM11405x7, obj2);
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x8 = m11405x(iM11415J);
                                    ob1Var2.m7956z(0);
                                    uc9.f35431c.mo5304p1(obj2, jM11405x8, ((nb1) ob1Var2.f25134e).mo6698k());
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    w95Var.m11411D(iM11415J, ob1Var2, obj2);
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 9:
                                    w95Var = w95Var;
                                    iArr = iArr2;
                                    i2 = i4;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    AbstractC0190f1 abstractC0190f1 = (AbstractC0190f1) w95Var.m11426u(iM11408A, obj2);
                                    lx7 lx7VarM11419m = w95Var.m11419m(iM11408A);
                                    ob1Var2.m7956z(2);
                                    ob1Var2.m7936f(abstractC0190f1, lx7VarM11419m, ps2Var2);
                                    unsafe.putObject(obj2, w95Var.m11415J(iM11408A) & 1048575, abstractC0190f1);
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 10:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    uc9.m10687o(m11405x(iM11415J), obj2, ob1Var2.m7938h());
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 11:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x9 = m11405x(iM11415J);
                                    ob1Var2.m7956z(0);
                                    uc9.m10685m(((nb1) ob1Var2.f25134e).mo6683A(), jM11405x9, obj2);
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 12:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var2.m7956z(0);
                                    int iMo6701n = ((nb1) ob1Var2.f25134e).mo6701n();
                                    w95Var.m11418l(iM11408A);
                                    uc9.m10685m(iMo6701n, m11405x(iM11415J), obj2);
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 13:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x10 = m11405x(iM11415J);
                                    ob1Var2.m7956z(5);
                                    uc9.m10685m(((nb1) ob1Var2.f25134e).mo6707t(), jM11405x10, obj2);
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 14:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x11 = m11405x(iM11415J);
                                    ob1Var2.m7956z(1);
                                    uc9.m10686n(jM11405x11, obj2, ((nb1) ob1Var2.f25134e).mo6708u());
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 15:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x12 = m11405x(iM11415J);
                                    ob1Var2.m7956z(0);
                                    uc9.m10685m(((nb1) ob1Var2.f25134e).mo6709v(), jM11405x12, obj2);
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 16:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x13 = m11405x(iM11415J);
                                    ob1Var2.m7956z(0);
                                    uc9.m10686n(jM11405x13, obj2, ((nb1) ob1Var2.f25134e).mo6710w());
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 17:
                                    w95Var = w95Var;
                                    iArr = iArr2;
                                    i2 = i4;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    AbstractC0190f1 abstractC0190f2 = (AbstractC0190f1) w95Var.m11426u(iM11408A, obj2);
                                    lx7 lx7VarM11419m2 = w95Var.m11419m(iM11408A);
                                    ob1Var2.m7956z(3);
                                    ob1Var2.m7935e(abstractC0190f2, lx7VarM11419m2, ps2Var2);
                                    unsafe.putObject(obj2, w95Var.m11415J(iM11408A) & 1048575, abstractC0190f2);
                                    w95Var.m11413G(iM11408A, obj2);
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 18:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x14 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var2.m7940j(ep4.m3134a(jM11405x14, obj2));
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 19:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x15 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var2.m7945o(ep4.m3134a(jM11405x15, obj2));
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 20:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x16 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var2.m7947q(ep4.m3134a(jM11405x16, obj2));
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 21:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x17 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var2.m7954x(ep4.m3134a(jM11405x17, obj2));
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 22:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x18 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var2.m7946p(ep4.m3134a(jM11405x18, obj2));
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 23:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x19 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var2.m7944n(ep4.m3134a(jM11405x19, obj2));
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 24:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x20 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var2.m7943m(ep4.m3134a(jM11405x20, obj2));
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 25:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    long jM11405x21 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var2.m7937g(ep4.m3134a(jM11405x21, obj2));
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 26:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    try {
                                        w95Var.m11412E(iM11415J, ob1Var2, obj2);
                                    } catch (j24 unused3) {
                                        hc9Var.getClass();
                                        if (gc9VarM4471a == null) {
                                            gc9VarM4471a = hc9.m4471a(obj2);
                                        }
                                        if (!hc9.m4472b(0, ob1Var2, gc9VarM4471a)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                w95Var.m11417k(iArr[i5], obj2, gc9VarM4471a);
                                                i5++;
                                            }
                                            if (gc9VarM4471a == null) {
                                                return;
                                            }
                                            ((t93) obj2).unknownFields = gc9VarM4471a;
                                        }
                                    }
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 27:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        w95Var.m11410C(obj2, iM11415J, ob1Var3, w95Var.m11419m(iM11408A), ps2Var);
                                        ob1Var2 = ob1Var3;
                                        ps2Var2 = ps2Var;
                                        w95Var = w95Var;
                                    } catch (j24 unused4) {
                                        ob1Var2 = ob1Var3;
                                        ps2Var2 = ps2Var;
                                        w95Var = w95Var;
                                        hc9Var.getClass();
                                        if (gc9VarM4471a == null) {
                                            gc9VarM4471a = hc9.m4471a(obj2);
                                        }
                                        if (!hc9.m4472b(0, ob1Var2, gc9VarM4471a)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                w95Var.m11417k(iArr[i5], obj2, gc9VarM4471a);
                                                i5++;
                                            }
                                            if (gc9VarM4471a == null) {
                                                return;
                                            }
                                            ((t93) obj2).unknownFields = gc9VarM4471a;
                                        }
                                    }
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 28:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x22 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7939i(ep4.m3134a(jM11405x22, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 29:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x23 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7953w(ep4.m3134a(jM11405x23, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 30:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x24 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    h14 h14VarM3134a = ep4.m3134a(jM11405x24, obj2);
                                    ob1Var3.m7941k(h14VarM3134a);
                                    w95Var.m11418l(iM11408A);
                                    ox7.m8218j(obj2, iM7932b, h14VarM3134a, gc9VarM4471a, hc9Var);
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 31:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x25 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7948r(ep4.m3134a(jM11405x25, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 32:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x26 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7949s(ep4.m3134a(jM11405x26, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 33:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x27 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7950t(ep4.m3134a(jM11405x27, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 34:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x28 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7951u(ep4.m3134a(jM11405x28, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 35:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x29 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7940j(ep4.m3134a(jM11405x29, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 36:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x30 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7945o(ep4.m3134a(jM11405x30, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 37:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x31 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7947q(ep4.m3134a(jM11405x31, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 38:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x32 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7954x(ep4.m3134a(jM11405x32, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 39:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x33 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7946p(ep4.m3134a(jM11405x33, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 40:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x34 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7944n(ep4.m3134a(jM11405x34, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 41:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x35 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7943m(ep4.m3134a(jM11405x35, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 42:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x36 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7937g(ep4.m3134a(jM11405x36, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 43:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x37 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7953w(ep4.m3134a(jM11405x37, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 44:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x38 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    h14 h14VarM3134a2 = ep4.m3134a(jM11405x38, obj2);
                                    ob1Var3.m7941k(h14VarM3134a2);
                                    w95Var.m11418l(iM11408A);
                                    ox7.m8218j(obj2, iM7932b, h14VarM3134a2, gc9VarM4471a, hc9Var);
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 45:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x39 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7948r(ep4.m3134a(jM11405x39, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 46:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x40 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7949s(ep4.m3134a(jM11405x40, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 47:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x41 = m11405x(iM11415J);
                                    ep4Var.getClass();
                                    ob1Var3.m7950t(ep4.m3134a(jM11405x41, obj2));
                                    ps2Var2 = ps2Var;
                                    w95Var = w95Var;
                                    ob1Var2 = ob1Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 48:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        long jM11405x42 = m11405x(iM11415J);
                                        ep4Var.getClass();
                                        ob1Var3.m7951u(ep4.m3134a(jM11405x42, obj2));
                                        ps2Var2 = ps2Var;
                                        w95Var = w95Var;
                                        ob1Var2 = ob1Var3;
                                    } catch (j24 unused5) {
                                        ps2Var2 = ps2Var;
                                        w95Var = w95Var;
                                        ob1Var2 = ob1Var3;
                                        hc9Var.getClass();
                                        if (gc9VarM4471a == null) {
                                            gc9VarM4471a = hc9.m4471a(obj2);
                                        }
                                        if (!hc9.m4472b(0, ob1Var2, gc9VarM4471a)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                w95Var.m11417k(iArr[i5], obj2, gc9VarM4471a);
                                                i5++;
                                            }
                                            if (gc9VarM4471a == null) {
                                                return;
                                            }
                                            ((t93) obj2).unknownFields = gc9VarM4471a;
                                        }
                                    }
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 49:
                                    iArr = iArr2;
                                    i2 = i4;
                                    obj2 = obj;
                                    try {
                                        w95Var.m11409B(obj2, m11405x(iM11415J), ob1Var, w95Var.m11419m(iM11408A), ps2Var);
                                        ob1Var3 = ob1Var;
                                        ps2Var2 = ps2Var;
                                        w95Var = w95Var;
                                        ob1Var2 = ob1Var3;
                                    } catch (j24 unused6) {
                                        ps2Var2 = ps2Var;
                                        w95Var = w95Var;
                                        ob1Var2 = ob1Var;
                                        hc9Var.getClass();
                                        if (gc9VarM4471a == null) {
                                            gc9VarM4471a = hc9.m4471a(obj2);
                                        }
                                        if (!hc9.m4472b(0, ob1Var2, gc9VarM4471a)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                w95Var.m11417k(iArr[i5], obj2, gc9VarM4471a);
                                                i5++;
                                            }
                                            if (gc9VarM4471a == null) {
                                                return;
                                            }
                                            ((t93) obj2).unknownFields = gc9VarM4471a;
                                        }
                                    }
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 50:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        w95Var.m11423r(obj2, iM11408A, w95Var.f38393b[(iM11408A / 3) << 1], ps2Var3, ob1Var3);
                                        obj2 = obj;
                                        ob1Var2 = ob1Var;
                                        ps2Var2 = ps2Var;
                                        w95Var = w95Var;
                                    } catch (j24 unused7) {
                                        obj2 = obj;
                                        ob1Var2 = ob1Var;
                                        ps2Var2 = ps2Var;
                                        w95Var = w95Var;
                                        hc9Var.getClass();
                                        if (gc9VarM4471a == null) {
                                            gc9VarM4471a = hc9.m4471a(obj2);
                                        }
                                        if (!hc9.m4472b(0, ob1Var2, gc9VarM4471a)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                w95Var.m11417k(iArr[i5], obj2, gc9VarM4471a);
                                                i5++;
                                            }
                                            if (gc9VarM4471a == null) {
                                                return;
                                            }
                                            ((t93) obj2).unknownFields = gc9VarM4471a;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        obj2 = obj;
                                        w95Var = w95Var;
                                        i = i2;
                                        while (i5 < i) {
                                            w95Var.m11417k(iArr[i5], obj2, gc9VarM4471a);
                                            i5++;
                                        }
                                        if (gc9VarM4471a != null) {
                                            hc9Var.getClass();
                                            ((t93) obj2).unknownFields = gc9VarM4471a;
                                        }
                                        throw th;
                                    }
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 51:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x43 = m11405x(iM11415J);
                                    ob1Var3.m7956z(1);
                                    uc9.m10687o(jM11405x43, obj2, Double.valueOf(((nb1) ob1Var3.f25134e).mo6700m()));
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 52:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x44 = m11405x(iM11415J);
                                    ob1Var3.m7956z(5);
                                    uc9.m10687o(jM11405x44, obj2, Float.valueOf(((nb1) ob1Var3.f25134e).mo6704q()));
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 53:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x45 = m11405x(iM11415J);
                                    ob1Var3.m7956z(0);
                                    uc9.m10687o(jM11405x45, obj2, Long.valueOf(((nb1) ob1Var3.f25134e).mo6706s()));
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 54:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x46 = m11405x(iM11415J);
                                    ob1Var3.m7956z(0);
                                    uc9.m10687o(jM11405x46, obj2, Long.valueOf(((nb1) ob1Var3.f25134e).mo6684B()));
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 55:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x47 = m11405x(iM11415J);
                                    ob1Var3.m7956z(0);
                                    uc9.m10687o(jM11405x47, obj2, Integer.valueOf(((nb1) ob1Var3.f25134e).mo6705r()));
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 56:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x48 = m11405x(iM11415J);
                                    ob1Var3.m7956z(1);
                                    uc9.m10687o(jM11405x48, obj2, Long.valueOf(((nb1) ob1Var3.f25134e).mo6703p()));
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 57:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x49 = m11405x(iM11415J);
                                    ob1Var3.m7956z(5);
                                    uc9.m10687o(jM11405x49, obj2, Integer.valueOf(((nb1) ob1Var3.f25134e).mo6702o()));
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 58:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x50 = m11405x(iM11415J);
                                    ob1Var3.m7956z(0);
                                    uc9.m10687o(jM11405x50, obj2, Boolean.valueOf(((nb1) ob1Var3.f25134e).mo6698k()));
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 59:
                                    iArr = iArr2;
                                    i2 = i4;
                                    w95Var.m11411D(iM11415J, ob1Var3, obj2);
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 60:
                                    iArr = iArr2;
                                    i2 = i4;
                                    AbstractC0190f1 abstractC0190f3 = (AbstractC0190f1) w95Var.m11427v(iM7932b, iM11408A, obj2);
                                    lx7 lx7VarM11419m3 = w95Var.m11419m(iM11408A);
                                    ob1Var3.m7956z(2);
                                    ob1Var3.m7936f(abstractC0190f3, lx7VarM11419m3, ps2Var3);
                                    unsafe.putObject(obj2, w95Var.m11415J(iM11408A) & 1048575, abstractC0190f3);
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 61:
                                    iArr = iArr2;
                                    i2 = i4;
                                    uc9.m10687o(m11405x(iM11415J), obj2, ob1Var3.m7938h());
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 62:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x51 = m11405x(iM11415J);
                                    ob1Var3.m7956z(0);
                                    uc9.m10687o(jM11405x51, obj2, Integer.valueOf(((nb1) ob1Var3.f25134e).mo6683A()));
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 63:
                                    iArr = iArr2;
                                    i2 = i4;
                                    ob1Var3.m7956z(0);
                                    int iMo6701n2 = ((nb1) ob1Var3.f25134e).mo6701n();
                                    w95Var.m11418l(iM11408A);
                                    uc9.m10687o(m11405x(iM11415J), obj2, Integer.valueOf(iMo6701n2));
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 64:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x52 = m11405x(iM11415J);
                                    ob1Var3.m7956z(5);
                                    uc9.m10687o(jM11405x52, obj2, Integer.valueOf(((nb1) ob1Var3.f25134e).mo6707t()));
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 65:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x53 = m11405x(iM11415J);
                                    ob1Var3.m7956z(1);
                                    uc9.m10687o(jM11405x53, obj2, Long.valueOf(((nb1) ob1Var3.f25134e).mo6708u()));
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 66:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x54 = m11405x(iM11415J);
                                    ob1Var3.m7956z(0);
                                    uc9.m10687o(jM11405x54, obj2, Integer.valueOf(((nb1) ob1Var3.f25134e).mo6709v()));
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 67:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jM11405x55 = m11405x(iM11415J);
                                    ob1Var3.m7956z(0);
                                    uc9.m10687o(jM11405x55, obj2, Long.valueOf(((nb1) ob1Var3.f25134e).mo6710w()));
                                    w95Var.m11414H(iM7932b, iM11408A, obj2);
                                    ob1Var2 = ob1Var3;
                                    ps2Var2 = ps2Var3;
                                    ob1Var3 = ob1Var2;
                                    ps2Var3 = ps2Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    w95Var = w95Var;
                                    break;
                                case 68:
                                    try {
                                        AbstractC0190f1 abstractC0190f4 = (AbstractC0190f1) w95Var.m11427v(iM7932b, iM11408A, obj2);
                                        lx7 lx7VarM11419m4 = w95Var.m11419m(iM11408A);
                                        ob1Var3.m7956z(3);
                                        ob1Var3.m7935e(abstractC0190f4, lx7VarM11419m4, ps2Var3);
                                        iArr = iArr2;
                                        i2 = i4;
                                        try {
                                            try {
                                                unsafe.putObject(obj2, w95Var.m11415J(iM11408A) & 1048575, abstractC0190f4);
                                                w95Var.m11414H(iM7932b, iM11408A, obj2);
                                                ob1Var2 = ob1Var3;
                                                ps2Var2 = ps2Var3;
                                            } catch (j24 unused8) {
                                                ob1Var2 = ob1Var3;
                                                ps2Var2 = ps2Var3;
                                                hc9Var.getClass();
                                                if (gc9VarM4471a == null) {
                                                    gc9VarM4471a = hc9.m4471a(obj2);
                                                }
                                                if (!hc9.m4472b(0, ob1Var2, gc9VarM4471a)) {
                                                    i3 = i2;
                                                    while (i5 < i3) {
                                                        w95Var.m11417k(iArr[i5], obj2, gc9VarM4471a);
                                                        i5++;
                                                    }
                                                    if (gc9VarM4471a == null) {
                                                        return;
                                                    }
                                                    ((t93) obj2).unknownFields = gc9VarM4471a;
                                                }
                                            }
                                            ob1Var3 = ob1Var2;
                                            ps2Var3 = ps2Var2;
                                            iArr2 = iArr;
                                            i4 = i2;
                                            w95Var = w95Var;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            w95Var = w95Var;
                                            i = i2;
                                            while (i5 < i) {
                                                w95Var.m11417k(iArr[i5], obj2, gc9VarM4471a);
                                                i5++;
                                            }
                                            if (gc9VarM4471a != null) {
                                                hc9Var.getClass();
                                                ((t93) obj2).unknownFields = gc9VarM4471a;
                                            }
                                            throw th;
                                        }
                                    } catch (j24 unused9) {
                                        iArr = iArr2;
                                        i2 = i4;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        iArr = iArr2;
                                        i2 = i4;
                                    }
                                    break;
                                default:
                                    if (gc9VarM4471a == null) {
                                        hc9Var.getClass();
                                        gc9VarM4471a = hc9.m4471a(obj2);
                                    }
                                    hc9Var.getClass();
                                    if (hc9.m4472b(0, ob1Var3, gc9VarM4471a)) {
                                        iArr = iArr2;
                                        i2 = i4;
                                        ob1Var2 = ob1Var3;
                                        ps2Var2 = ps2Var3;
                                        ob1Var3 = ob1Var2;
                                        ps2Var3 = ps2Var2;
                                        iArr2 = iArr;
                                        i4 = i2;
                                        w95Var = w95Var;
                                    } else {
                                        while (i5 < i4) {
                                            w95Var.m11417k(iArr2[i5], obj2, gc9VarM4471a);
                                            i5++;
                                        }
                                        if (gc9VarM4471a == null) {
                                            return;
                                        }
                                    }
                                    break;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            w95Var = w95Var;
                            iArr = iArr2;
                            i2 = i4;
                        }
                    } catch (j24 unused10) {
                        iArr = iArr2;
                        i2 = i4;
                    }
                } else if (iM7932b == Integer.MAX_VALUE) {
                    while (i5 < i4) {
                        w95Var.m11417k(iArr2[i5], obj2, gc9VarM4471a);
                        i5++;
                    }
                    if (gc9VarM4471a == null) {
                        return;
                    } else {
                        hc9Var.getClass();
                    }
                } else {
                    hc9Var.getClass();
                    if (gc9VarM4471a == null) {
                        gc9VarM4471a = hc9.m4471a(obj2);
                    }
                    if (!hc9.m4472b(0, ob1Var3, gc9VarM4471a)) {
                        while (i5 < i4) {
                            w95Var.m11417k(iArr2[i5], obj2, gc9VarM4471a);
                            i5++;
                        }
                        if (gc9VarM4471a == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                w95Var = w95Var;
                iArr = iArr2;
                i = i4;
            }
        }
        ((t93) obj2).unknownFields = gc9VarM4471a;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x01ef A[PHI: r3
  0x01ef: PHI (r3v30 int) = (r3v10 int), (r3v33 int) binds: [B:82:0x01ed, B:41:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.lx7
    /* JADX INFO: renamed from: g */
    public final int mo7008g(t93 t93Var) {
        int i;
        int iM4822b;
        int i2;
        int[] iArr = this.f38392a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iM11415J = m11415J(i4);
            int i5 = iArr[i4];
            long j = 1048575 & iM11415J;
            int i6 = 1237;
            int iHashCode = 37;
            switch (m11402I(iM11415J)) {
                case 0:
                    i = i3 * 53;
                    iM4822b = i14.m4822b(Double.doubleToLongBits(uc9.f35431c.mo5296i1(j, t93Var)));
                    i3 = iM4822b + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iM4822b = Float.floatToIntBits(uc9.f35431c.mo5298j1(j, t93Var));
                    i3 = iM4822b + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iM4822b = i14.m4822b(uc9.m10679g(j, t93Var));
                    i3 = iM4822b + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iM4822b = i14.m4822b(uc9.m10679g(j, t93Var));
                    i3 = iM4822b + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iM4822b = uc9.m10678f(j, t93Var);
                    i3 = iM4822b + i;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    i = i3 * 53;
                    iM4822b = i14.m4822b(uc9.m10679g(j, t93Var));
                    i3 = iM4822b + i;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    i = i3 * 53;
                    iM4822b = uc9.m10678f(j, t93Var);
                    i3 = iM4822b + i;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    i2 = i3 * 53;
                    boolean zMo5294f1 = uc9.f35431c.mo5294f1(j, t93Var);
                    Charset charset = i14.f13605a;
                    if (zMo5294f1) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    i = i3 * 53;
                    iM4822b = ((String) uc9.m10680h(j, t93Var)).hashCode();
                    i3 = iM4822b + i;
                    break;
                case 9:
                    Object objM10680h = uc9.m10680h(j, t93Var);
                    if (objM10680h != null) {
                        iHashCode = objM10680h.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iM4822b = uc9.m10680h(j, t93Var).hashCode();
                    i3 = iM4822b + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iM4822b = uc9.m10678f(j, t93Var);
                    i3 = iM4822b + i;
                    break;
                case 12:
                    i = i3 * 53;
                    iM4822b = uc9.m10678f(j, t93Var);
                    i3 = iM4822b + i;
                    break;
                case 13:
                    i = i3 * 53;
                    iM4822b = uc9.m10678f(j, t93Var);
                    i3 = iM4822b + i;
                    break;
                case 14:
                    i = i3 * 53;
                    iM4822b = i14.m4822b(uc9.m10679g(j, t93Var));
                    i3 = iM4822b + i;
                    break;
                case 15:
                    i = i3 * 53;
                    iM4822b = uc9.m10678f(j, t93Var);
                    i3 = iM4822b + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iM4822b = i14.m4822b(uc9.m10679g(j, t93Var));
                    i3 = iM4822b + i;
                    break;
                case 17:
                    Object objM10680h2 = uc9.m10680h(j, t93Var);
                    if (objM10680h2 != null) {
                        iHashCode = objM10680h2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i3 * 53;
                    iM4822b = uc9.m10680h(j, t93Var).hashCode();
                    i3 = iM4822b + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iM4822b = uc9.m10680h(j, t93Var).hashCode();
                    i3 = iM4822b + i;
                    break;
                case 51:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = i14.m4822b(Double.doubleToLongBits(((Double) uc9.m10680h(j, t93Var)).doubleValue()));
                        i3 = iM4822b + i;
                    }
                    break;
                case 52:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = Float.floatToIntBits(((Float) uc9.m10680h(j, t93Var)).floatValue());
                        i3 = iM4822b + i;
                    }
                    break;
                case 53:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = i14.m4822b(m11407z(j, t93Var));
                        i3 = iM4822b + i;
                    }
                    break;
                case 54:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = i14.m4822b(m11407z(j, t93Var));
                        i3 = iM4822b + i;
                    }
                    break;
                case 55:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = m11406y(j, t93Var);
                        i3 = iM4822b + i;
                    }
                    break;
                case 56:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = i14.m4822b(m11407z(j, t93Var));
                        i3 = iM4822b + i;
                    }
                    break;
                case 57:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = m11406y(j, t93Var);
                        i3 = iM4822b + i;
                    }
                    break;
                case 58:
                    if (m11422q(i5, i4, t93Var)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) uc9.m10680h(j, t93Var)).booleanValue();
                        Charset charset2 = i14.f13605a;
                        if (zBooleanValue) {
                            i6 = 1231;
                        }
                        i3 = i6 + i2;
                    }
                    break;
                case 59:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = ((String) uc9.m10680h(j, t93Var)).hashCode();
                        i3 = iM4822b + i;
                    }
                    break;
                case 60:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = uc9.m10680h(j, t93Var).hashCode();
                        i3 = iM4822b + i;
                    }
                    break;
                case 61:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = uc9.m10680h(j, t93Var).hashCode();
                        i3 = iM4822b + i;
                    }
                    break;
                case 62:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = m11406y(j, t93Var);
                        i3 = iM4822b + i;
                    }
                    break;
                case 63:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = m11406y(j, t93Var);
                        i3 = iM4822b + i;
                    }
                    break;
                case 64:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = m11406y(j, t93Var);
                        i3 = iM4822b + i;
                    }
                    break;
                case 65:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = i14.m4822b(m11407z(j, t93Var));
                        i3 = iM4822b + i;
                    }
                    break;
                case 66:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = m11406y(j, t93Var);
                        i3 = iM4822b + i;
                    }
                    break;
                case 67:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = i14.m4822b(m11407z(j, t93Var));
                        i3 = iM4822b + i;
                    }
                    break;
                case 68:
                    if (m11422q(i5, i4, t93Var)) {
                        i = i3 * 53;
                        iM4822b = uc9.m10680h(j, t93Var).hashCode();
                        i3 = iM4822b + i;
                    }
                    break;
            }
        }
        this.f38403l.getClass();
        return t93Var.unknownFields.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:193:0x04ca  */
    @Override // p000.lx7
    /* JADX INFO: renamed from: h */
    public final int mo7009h(t93 t93Var) {
        int i;
        int iM8347g;
        int iM8347g2;
        int iM8347g3;
        int iM8349i;
        int iM8347g4;
        int iM8349i2;
        int iM8347g5;
        int iM8347g6;
        int iM8346f;
        int iM8347g7;
        int iMo3231a;
        int iM8347g8;
        int iMo3231a2;
        int iM8211c;
        int iM8347g9;
        int size;
        int iM8217i;
        int iM8347g10;
        int iM8347g11;
        int size2;
        int iM8347g12;
        int iMo3231a3;
        int iM8347g13;
        int iM8347g14;
        int iM8349i3;
        int iM8347g15;
        int iM8349i4;
        int iM8346f2;
        w95 w95Var = this;
        t93 t93Var2 = t93Var;
        int i2 = 0;
        int i3 = 0;
        int iM7214b = 0;
        int i4 = 1048575;
        while (true) {
            int[] iArr = w95Var.f38392a;
            if (i2 >= iArr.length) {
                w95Var.f38403l.getClass();
                return t93Var2.unknownFields.m4019b() + iM7214b;
            }
            int iM11415J = w95Var.m11415J(i2);
            int iM11402I = m11402I(iM11415J);
            int i5 = iArr[i2];
            int i6 = iArr[i2 + 2];
            int i7 = i6 & 1048575;
            Unsafe unsafe = f38391o;
            if (iM11402I <= 17) {
                if (i7 != i4) {
                    i3 = i7 == 1048575 ? 0 : unsafe.getInt(t93Var2, i7);
                    i4 = i7;
                }
                i = 1 << (i6 >>> 20);
            } else {
                i = 0;
            }
            long j = iM11415J & 1048575;
            if (iM11402I >= st2.f32838j.f32842i) {
                byte b = st2.f32839k.f32842i;
            }
            switch (iM11402I) {
                case 0:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        iM8347g = pb1.m8347g(i5);
                        iM8211c = iM8347g + 8;
                        iM7214b += iM8211c;
                    }
                    break;
                case 1:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        iM8347g2 = pb1.m8347g(i5);
                        iM8347g6 = iM8347g2 + 4;
                        iM7214b += iM8347g6;
                    }
                    w95Var = this;
                    t93Var2 = t93Var;
                    break;
                case 2:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        long j2 = unsafe.getLong(t93Var2, j);
                        iM8347g3 = pb1.m8347g(i5);
                        iM8349i = pb1.m8349i(j2);
                        iM7214b += iM8349i + iM8347g3;
                    }
                    w95Var = this;
                    break;
                case 3:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        long j3 = unsafe.getLong(t93Var2, j);
                        iM8347g3 = pb1.m8347g(i5);
                        iM8349i = pb1.m8349i(j3);
                        iM7214b += iM8349i + iM8347g3;
                    }
                    w95Var = this;
                    break;
                case 4:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        int i8 = unsafe.getInt(t93Var2, j);
                        iM8347g4 = pb1.m8347g(i5);
                        iM8349i2 = pb1.m8349i(i8);
                        iM7214b += iM8349i2 + iM8347g4;
                    }
                    w95Var = this;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        iM8347g5 = pb1.m8347g(i5);
                        iM8347g6 = iM8347g5 + 8;
                        iM7214b += iM8347g6;
                    }
                    w95Var = this;
                    t93Var2 = t93Var;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        iM8347g2 = pb1.m8347g(i5);
                        iM8347g6 = iM8347g2 + 4;
                        iM7214b += iM8347g6;
                    }
                    w95Var = this;
                    t93Var2 = t93Var;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        iM8347g6 = pb1.m8347g(i5) + 1;
                        iM7214b += iM8347g6;
                    }
                    w95Var = this;
                    t93Var2 = t93Var;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        Object object = unsafe.getObject(t93Var2, j);
                        if (object instanceof i41) {
                            int iM8347g16 = pb1.m8347g(i5);
                            int size3 = ((i41) object).size();
                            iM8346f = ml1.m7214b(size3, size3, iM8347g16, iM7214b);
                        } else {
                            iM8346f = pb1.m8346f((String) object) + pb1.m8347g(i5) + iM7214b;
                        }
                        iM7214b = iM8346f;
                    }
                    w95Var = this;
                    break;
                case 9:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        Object object2 = unsafe.getObject(t93Var2, j);
                        lx7 lx7VarM11419m = w95Var.m11419m(i2);
                        Class cls = ox7.f26469a;
                        iM8347g7 = pb1.m8347g(i5);
                        iMo3231a = ((AbstractC0190f1) object2).mo3231a(lx7VarM11419m);
                        iM7214b = ml1.m7214b(iMo3231a, iMo3231a, iM8347g7, iM7214b);
                    }
                    break;
                case 10:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        i41 i41Var = (i41) unsafe.getObject(t93Var2, j);
                        int iM8347g17 = pb1.m8347g(i5);
                        int size4 = i41Var.size();
                        iM7214b = ml1.m7214b(size4, size4, iM8347g17, iM7214b);
                    }
                    w95Var = this;
                    break;
                case 11:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        int i9 = unsafe.getInt(t93Var2, j);
                        iM8347g4 = pb1.m8347g(i5);
                        iM8349i2 = pb1.m8348h(i9);
                        iM7214b += iM8349i2 + iM8347g4;
                    }
                    w95Var = this;
                    break;
                case 12:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        int i10 = unsafe.getInt(t93Var2, j);
                        iM8347g4 = pb1.m8347g(i5);
                        iM8349i2 = pb1.m8349i(i10);
                        iM7214b += iM8349i2 + iM8347g4;
                    }
                    w95Var = this;
                    break;
                case 13:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        iM8347g2 = pb1.m8347g(i5);
                        iM8347g6 = iM8347g2 + 4;
                        iM7214b += iM8347g6;
                    }
                    w95Var = this;
                    t93Var2 = t93Var;
                    break;
                case 14:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        iM8347g5 = pb1.m8347g(i5);
                        iM8347g6 = iM8347g5 + 8;
                        iM7214b += iM8347g6;
                    }
                    w95Var = this;
                    t93Var2 = t93Var;
                    break;
                case 15:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        int i11 = unsafe.getInt(t93Var2, j);
                        iM8347g4 = pb1.m8347g(i5);
                        iM8349i2 = pb1.m8348h((i11 << 1) ^ (i11 >> 31));
                        iM7214b += iM8349i2 + iM8347g4;
                    }
                    w95Var = this;
                    break;
                case 16:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        long j4 = unsafe.getLong(t93Var2, j);
                        iM8347g3 = pb1.m8347g(i5);
                        iM8349i = pb1.m8349i((j4 << 1) ^ (j4 >> 63));
                        iM7214b += iM8349i + iM8347g3;
                    }
                    w95Var = this;
                    break;
                case 17:
                    if (w95Var.m11421o(t93Var2, i2, i4, i3, i)) {
                        AbstractC0190f1 abstractC0190f1 = (AbstractC0190f1) unsafe.getObject(t93Var2, j);
                        lx7 lx7VarM11419m2 = w95Var.m11419m(i2);
                        iM8347g8 = pb1.m8347g(i5) << 1;
                        iMo3231a2 = abstractC0190f1.mo3231a(lx7VarM11419m2);
                        iM8211c = iMo3231a2 + iM8347g8;
                        iM7214b += iM8211c;
                    }
                    break;
                case 18:
                    iM8211c = ox7.m8211c(i5, (List) unsafe.getObject(t93Var2, j));
                    iM7214b += iM8211c;
                    break;
                case 19:
                    iM8211c = ox7.m8210b(i5, (List) unsafe.getObject(t93Var2, j));
                    iM7214b += iM8211c;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(t93Var2, j);
                    Class cls2 = ox7.f26469a;
                    if (list.size() == 0) {
                        iM8347g9 = 0;
                    } else {
                        iM8347g9 = (pb1.m8347g(i5) * list.size()) + ox7.m8213e(list);
                    }
                    iM7214b += iM8347g9;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(t93Var2, j);
                    Class cls3 = ox7.f26469a;
                    size = list2.size();
                    if (size != 0) {
                        iM8217i = ox7.m8217i(list2);
                        iM8347g10 = pb1.m8347g(i5);
                        iM8347g9 = (iM8347g10 * size) + iM8217i;
                    } else {
                        iM8347g9 = 0;
                    }
                    iM7214b += iM8347g9;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(t93Var2, j);
                    Class cls4 = ox7.f26469a;
                    size = list3.size();
                    if (size != 0) {
                        iM8217i = ox7.m8212d(list3);
                        iM8347g10 = pb1.m8347g(i5);
                        iM8347g9 = (iM8347g10 * size) + iM8217i;
                    } else {
                        iM8347g9 = 0;
                    }
                    iM7214b += iM8347g9;
                    break;
                case 23:
                    iM8211c = ox7.m8211c(i5, (List) unsafe.getObject(t93Var2, j));
                    iM7214b += iM8211c;
                    break;
                case 24:
                    iM8211c = ox7.m8210b(i5, (List) unsafe.getObject(t93Var2, j));
                    iM7214b += iM8211c;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(t93Var2, j);
                    Class cls5 = ox7.f26469a;
                    int size5 = list4.size();
                    iM7214b += size5 == 0 ? 0 : (pb1.m8347g(i5) + 1) * size5;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(t93Var2, j);
                    Class cls6 = ox7.f26469a;
                    int size6 = list5.size();
                    if (size6 != 0) {
                        iM8347g9 = pb1.m8347g(i5) * size6;
                        for (int i12 = 0; i12 < size6; i12++) {
                            Object obj = list5.get(i12);
                            if (obj instanceof i41) {
                                int size7 = ((i41) obj).size();
                                iM8347g9 = pb1.m8348h(size7) + size7 + iM8347g9;
                            } else {
                                iM8347g9 = pb1.m8346f((String) obj) + iM8347g9;
                            }
                        }
                    } else {
                        iM8347g9 = 0;
                    }
                    iM7214b += iM8347g9;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(t93Var2, j);
                    lx7 lx7VarM11419m3 = w95Var.m11419m(i2);
                    Class cls7 = ox7.f26469a;
                    int size8 = list6.size();
                    if (size8 == 0) {
                        iM8347g11 = 0;
                    } else {
                        iM8347g11 = pb1.m8347g(i5) * size8;
                        for (int i13 = 0; i13 < size8; i13++) {
                            int iMo3231a4 = ((AbstractC0190f1) list6.get(i13)).mo3231a(lx7VarM11419m3);
                            iM8347g11 += pb1.m8348h(iMo3231a4) + iMo3231a4;
                        }
                    }
                    iM7214b += iM8347g11;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(t93Var2, j);
                    Class cls8 = ox7.f26469a;
                    int size9 = list7.size();
                    if (size9 != 0) {
                        iM8347g9 = pb1.m8347g(i5) * size9;
                        for (int i14 = 0; i14 < list7.size(); i14++) {
                            int size10 = ((i41) list7.get(i14)).size();
                            iM8347g9 += pb1.m8348h(size10) + size10;
                        }
                    } else {
                        iM8347g9 = 0;
                    }
                    iM7214b += iM8347g9;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(t93Var2, j);
                    Class cls9 = ox7.f26469a;
                    size = list8.size();
                    if (size != 0) {
                        iM8217i = ox7.m8216h(list8);
                        iM8347g10 = pb1.m8347g(i5);
                        iM8347g9 = (iM8347g10 * size) + iM8217i;
                    } else {
                        iM8347g9 = 0;
                    }
                    iM7214b += iM8347g9;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(t93Var2, j);
                    Class cls10 = ox7.f26469a;
                    size = list9.size();
                    if (size != 0) {
                        iM8217i = ox7.m8209a(list9);
                        iM8347g10 = pb1.m8347g(i5);
                        iM8347g9 = (iM8347g10 * size) + iM8217i;
                    } else {
                        iM8347g9 = 0;
                    }
                    iM7214b += iM8347g9;
                    break;
                case 31:
                    iM8211c = ox7.m8210b(i5, (List) unsafe.getObject(t93Var2, j));
                    iM7214b += iM8211c;
                    break;
                case 32:
                    iM8211c = ox7.m8211c(i5, (List) unsafe.getObject(t93Var2, j));
                    iM7214b += iM8211c;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(t93Var2, j);
                    Class cls11 = ox7.f26469a;
                    size = list10.size();
                    if (size != 0) {
                        iM8217i = ox7.m8214f(list10);
                        iM8347g10 = pb1.m8347g(i5);
                        iM8347g9 = (iM8347g10 * size) + iM8217i;
                    } else {
                        iM8347g9 = 0;
                    }
                    iM7214b += iM8347g9;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(t93Var2, j);
                    Class cls12 = ox7.f26469a;
                    size = list11.size();
                    if (size != 0) {
                        iM8217i = ox7.m8215g(list11);
                        iM8347g10 = pb1.m8347g(i5);
                        iM8347g9 = (iM8347g10 * size) + iM8217i;
                    } else {
                        iM8347g9 = 0;
                    }
                    iM7214b += iM8347g9;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(t93Var2, j);
                    Class cls13 = ox7.f26469a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        iM8347g12 = pb1.m8347g(i5);
                        iM7214b = ml1.m7214b(size2, iM8347g12, size2, iM7214b);
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(t93Var2, j);
                    Class cls14 = ox7.f26469a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        iM8347g12 = pb1.m8347g(i5);
                        iM7214b = ml1.m7214b(size2, iM8347g12, size2, iM7214b);
                    }
                    break;
                case 37:
                    size2 = ox7.m8213e((List) unsafe.getObject(t93Var2, j));
                    if (size2 > 0) {
                        iM8347g12 = pb1.m8347g(i5);
                        iM7214b = ml1.m7214b(size2, iM8347g12, size2, iM7214b);
                    }
                    break;
                case 38:
                    size2 = ox7.m8217i((List) unsafe.getObject(t93Var2, j));
                    if (size2 > 0) {
                        iM8347g12 = pb1.m8347g(i5);
                        iM7214b = ml1.m7214b(size2, iM8347g12, size2, iM7214b);
                    }
                    break;
                case 39:
                    size2 = ox7.m8212d((List) unsafe.getObject(t93Var2, j));
                    if (size2 > 0) {
                        iM8347g12 = pb1.m8347g(i5);
                        iM7214b = ml1.m7214b(size2, iM8347g12, size2, iM7214b);
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(t93Var2, j);
                    Class cls15 = ox7.f26469a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        iM8347g12 = pb1.m8347g(i5);
                        iM7214b = ml1.m7214b(size2, iM8347g12, size2, iM7214b);
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(t93Var2, j);
                    Class cls16 = ox7.f26469a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        iM8347g12 = pb1.m8347g(i5);
                        iM7214b = ml1.m7214b(size2, iM8347g12, size2, iM7214b);
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(t93Var2, j);
                    Class cls17 = ox7.f26469a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iM8347g12 = pb1.m8347g(i5);
                        iM7214b = ml1.m7214b(size2, iM8347g12, size2, iM7214b);
                    }
                    break;
                case 43:
                    size2 = ox7.m8216h((List) unsafe.getObject(t93Var2, j));
                    if (size2 > 0) {
                        iM8347g12 = pb1.m8347g(i5);
                        iM7214b = ml1.m7214b(size2, iM8347g12, size2, iM7214b);
                    }
                    break;
                case 44:
                    size2 = ox7.m8209a((List) unsafe.getObject(t93Var2, j));
                    if (size2 > 0) {
                        iM8347g12 = pb1.m8347g(i5);
                        iM7214b = ml1.m7214b(size2, iM8347g12, size2, iM7214b);
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(t93Var2, j);
                    Class cls18 = ox7.f26469a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        iM8347g12 = pb1.m8347g(i5);
                        iM7214b = ml1.m7214b(size2, iM8347g12, size2, iM7214b);
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(t93Var2, j);
                    Class cls19 = ox7.f26469a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        iM8347g12 = pb1.m8347g(i5);
                        iM7214b = ml1.m7214b(size2, iM8347g12, size2, iM7214b);
                    }
                    break;
                case 47:
                    size2 = ox7.m8214f((List) unsafe.getObject(t93Var2, j));
                    if (size2 > 0) {
                        iM8347g12 = pb1.m8347g(i5);
                        iM7214b = ml1.m7214b(size2, iM8347g12, size2, iM7214b);
                    }
                    break;
                case 48:
                    size2 = ox7.m8215g((List) unsafe.getObject(t93Var2, j));
                    if (size2 > 0) {
                        iM8347g12 = pb1.m8347g(i5);
                        iM7214b = ml1.m7214b(size2, iM8347g12, size2, iM7214b);
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(t93Var2, j);
                    lx7 lx7VarM11419m4 = w95Var.m11419m(i2);
                    Class cls20 = ox7.f26469a;
                    int size11 = list19.size();
                    if (size11 == 0) {
                        iMo3231a3 = 0;
                    } else {
                        iMo3231a3 = 0;
                        for (int i15 = 0; i15 < size11; i15++) {
                            iMo3231a3 += ((AbstractC0190f1) list19.get(i15)).mo3231a(lx7VarM11419m4) + (pb1.m8347g(i5) << 1);
                        }
                    }
                    iM7214b += iMo3231a3;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(t93Var2, j);
                    Object obj2 = w95Var.f38393b[(i2 / 3) << 1];
                    w95Var.f38404m.getClass();
                    n05 n05Var = (n05) object3;
                    k05 k05Var = (k05) obj2;
                    if (n05Var.isEmpty()) {
                        iM8347g9 = 0;
                    } else {
                        iM8347g9 = 0;
                        for (Map.Entry entry : n05Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            k05Var.getClass();
                            int iM8347g18 = pb1.m8347g(i5);
                            int iM5939a = k05.m5939a(k05Var.f17112a, key, value);
                            iM8347g9 = ml1.m7214b(iM5939a, iM5939a, iM8347g18, iM8347g9);
                        }
                    }
                    iM7214b += iM8347g9;
                    break;
                case 51:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        iM8347g = pb1.m8347g(i5);
                        iM8211c = iM8347g + 8;
                        iM7214b += iM8211c;
                    }
                    break;
                case 52:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        iM8347g13 = pb1.m8347g(i5);
                        iM8211c = iM8347g13 + 4;
                        iM7214b += iM8211c;
                    }
                    break;
                case 53:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        long jM11407z = m11407z(j, t93Var2);
                        iM8347g14 = pb1.m8347g(i5);
                        iM8349i3 = pb1.m8349i(jM11407z);
                        iM7214b += iM8349i3 + iM8347g14;
                    }
                    break;
                case 54:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        long jM11407z2 = m11407z(j, t93Var2);
                        iM8347g14 = pb1.m8347g(i5);
                        iM8349i3 = pb1.m8349i(jM11407z2);
                        iM7214b += iM8349i3 + iM8347g14;
                    }
                    break;
                case 55:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        int iM11406y = m11406y(j, t93Var2);
                        iM8347g15 = pb1.m8347g(i5);
                        iM8349i4 = pb1.m8349i(iM11406y);
                        iM8211c = iM8349i4 + iM8347g15;
                        iM7214b += iM8211c;
                    }
                    break;
                case 56:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        iM8347g = pb1.m8347g(i5);
                        iM8211c = iM8347g + 8;
                        iM7214b += iM8211c;
                    }
                    break;
                case 57:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        iM8347g13 = pb1.m8347g(i5);
                        iM8211c = iM8347g13 + 4;
                        iM7214b += iM8211c;
                    }
                    break;
                case 58:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        iM8211c = pb1.m8347g(i5) + 1;
                        iM7214b += iM8211c;
                    }
                    break;
                case 59:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        Object object4 = unsafe.getObject(t93Var2, j);
                        if (object4 instanceof i41) {
                            int iM8347g19 = pb1.m8347g(i5);
                            int size12 = ((i41) object4).size();
                            iM8346f2 = ml1.m7214b(size12, size12, iM8347g19, iM7214b);
                        } else {
                            iM8346f2 = pb1.m8346f((String) object4) + pb1.m8347g(i5) + iM7214b;
                        }
                        iM7214b = iM8346f2;
                    }
                    break;
                case 60:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        Object object5 = unsafe.getObject(t93Var2, j);
                        lx7 lx7VarM11419m5 = w95Var.m11419m(i2);
                        Class cls21 = ox7.f26469a;
                        iM8347g7 = pb1.m8347g(i5);
                        iMo3231a = ((AbstractC0190f1) object5).mo3231a(lx7VarM11419m5);
                        iM7214b = ml1.m7214b(iMo3231a, iMo3231a, iM8347g7, iM7214b);
                    }
                    break;
                case 61:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        i41 i41Var2 = (i41) unsafe.getObject(t93Var2, j);
                        int iM8347g20 = pb1.m8347g(i5);
                        int size13 = i41Var2.size();
                        iM7214b = ml1.m7214b(size13, size13, iM8347g20, iM7214b);
                    }
                    break;
                case 62:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        int iM11406y2 = m11406y(j, t93Var2);
                        iM8347g15 = pb1.m8347g(i5);
                        iM8349i4 = pb1.m8348h(iM11406y2);
                        iM8211c = iM8349i4 + iM8347g15;
                        iM7214b += iM8211c;
                    }
                    break;
                case 63:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        int iM11406y3 = m11406y(j, t93Var2);
                        iM8347g15 = pb1.m8347g(i5);
                        iM8349i4 = pb1.m8349i(iM11406y3);
                        iM8211c = iM8349i4 + iM8347g15;
                        iM7214b += iM8211c;
                    }
                    break;
                case 64:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        iM8347g13 = pb1.m8347g(i5);
                        iM8211c = iM8347g13 + 4;
                        iM7214b += iM8211c;
                    }
                    break;
                case 65:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        iM8347g = pb1.m8347g(i5);
                        iM8211c = iM8347g + 8;
                        iM7214b += iM8211c;
                    }
                    break;
                case 66:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        int iM11406y4 = m11406y(j, t93Var2);
                        iM8347g15 = pb1.m8347g(i5);
                        iM8349i4 = pb1.m8348h((iM11406y4 << 1) ^ (iM11406y4 >> 31));
                        iM8211c = iM8349i4 + iM8347g15;
                        iM7214b += iM8211c;
                    }
                    break;
                case 67:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        long jM11407z3 = m11407z(j, t93Var2);
                        iM8347g14 = pb1.m8347g(i5);
                        iM8349i3 = pb1.m8349i((jM11407z3 << 1) ^ (jM11407z3 >> 63));
                        iM7214b += iM8349i3 + iM8347g14;
                    }
                    break;
                case 68:
                    if (w95Var.m11422q(i5, i2, t93Var2)) {
                        AbstractC0190f1 abstractC0190f2 = (AbstractC0190f1) unsafe.getObject(t93Var2, j);
                        lx7 lx7VarM11419m6 = w95Var.m11419m(i2);
                        iM8347g8 = pb1.m8347g(i5) << 1;
                        iMo3231a2 = abstractC0190f2.mo3231a(lx7VarM11419m6);
                        iM8211c = iMo3231a2 + iM8347g8;
                        iM7214b += iM8211c;
                    }
                    break;
            }
            i2 += 3;
        }
    }

    @Override // p000.lx7
    /* JADX INFO: renamed from: i */
    public final t93 mo7010i() {
        this.f38401j.getClass();
        return this.f38396e.m10124i();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m11416j(t93 t93Var, t93 t93Var2, int i) {
        return m11420n(i, t93Var) == m11420n(i, t93Var2);
    }

    /* JADX INFO: renamed from: k */
    public final void m11417k(int i, Object obj, Object obj2) {
        int i2 = this.f38392a[i];
        if (uc9.m10680h(m11415J(i) & 1048575, obj) == null) {
            return;
        }
        m11418l(i);
    }

    /* JADX INFO: renamed from: l */
    public final void m11418l(int i) {
        if (this.f38393b[((i / 3) << 1) + 1] == null) {
            return;
        }
        px7.m8567c();
    }

    /* JADX INFO: renamed from: m */
    public final lx7 m11419m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.f38393b;
        lx7 lx7Var = (lx7) objArr[i2];
        if (lx7Var != null) {
            return lx7Var;
        }
        lx7 lx7VarM12010a = xa7.f40023c.m12010a((Class) objArr[i2 + 1]);
        objArr[i2] = lx7VarM12010a;
        return lx7VarM12010a;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f0 A[RETURN] */
    /* JADX INFO: renamed from: n */
    public final boolean m11420n(int i, Object obj) {
        int i2 = this.f38392a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if ((uc9.m10678f(j, obj) & (1 << (i2 >>> 20))) != 0) {
                return true;
            }
            return false;
        }
        int iM11415J = m11415J(i);
        long j2 = 1048575 & iM11415J;
        switch (m11402I(iM11415J)) {
            case 0:
                if (Double.doubleToRawLongBits(uc9.f35431c.mo5296i1(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(uc9.f35431c.mo5298j1(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (uc9.m10679g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (uc9.m10679g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (uc9.m10678f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                if (uc9.m10679g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                if (uc9.m10678f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return uc9.f35431c.mo5294f1(j2, obj);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                Object objM10680h = uc9.m10680h(j2, obj);
                if (objM10680h instanceof String) {
                    return !((String) objM10680h).isEmpty();
                }
                if (objM10680h instanceof i41) {
                    return !i41.f13703k.equals(objM10680h);
                }
                px7.m8572i();
                return false;
            case 9:
                if (uc9.m10680h(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                return !i41.f13703k.equals(uc9.m10680h(j2, obj));
            case 11:
                if (uc9.m10678f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (uc9.m10678f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (uc9.m10678f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (uc9.m10679g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (uc9.m10678f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (uc9.m10679g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (uc9.m10680h(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                px7.m8572i();
                return false;
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m11421o(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return m11420n(i, obj);
        }
        return (i3 & i4) != 0;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m11422q(int i, int i2, Object obj) {
        return uc9.m10678f((long) (this.f38392a[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX INFO: renamed from: r */
    public final void m11423r(Object obj, int i, Object obj2, ps2 ps2Var, ob1 ob1Var) throws j24 {
        long jM11415J = m11415J(i) & 1048575;
        Object objM10680h = uc9.m10680h(jM11415J, obj);
        o05 o05Var = this.f38404m;
        if (objM10680h == null) {
            o05Var.getClass();
            objM10680h = n05.f23086j.m7398c();
            uc9.m10687o(jM11415J, obj, objM10680h);
        } else {
            o05Var.getClass();
            if (!((n05) objM10680h).f23087i) {
                Object objM7398c = n05.f23086j.m7398c();
                o05.m7788a(objM7398c, objM10680h);
                uc9.m10687o(jM11415J, obj, objM7398c);
                objM10680h = objM7398c;
            }
        }
        o05Var.getClass();
        n05 n05Var = (n05) objM10680h;
        j05 j05Var = ((k05) obj2).f17112a;
        ob1Var.m7956z(2);
        nb1 nb1Var = (nb1) ob1Var.f25134e;
        int iMo6697j = nb1Var.mo6697j(nb1Var.mo6683A());
        pv6 pv6Var = (pv6) j05Var.f15464l;
        Object objM7942l = "";
        Object objM7942l2 = pv6Var;
        while (true) {
            try {
                int iM7932b = ob1Var.m7932b();
                if (iM7932b == Integer.MAX_VALUE || nb1Var.mo6695c()) {
                    break;
                }
                if (iM7932b == 1) {
                    objM7942l = ob1Var.m7942l((pp9) j05Var.f15462j, null, null);
                } else if (iM7932b != 2) {
                    try {
                        if (!ob1Var.m7930A()) {
                            throw new k24("Unable to parse map entry.");
                        }
                        continue;
                    } catch (j24 unused) {
                        if (!ob1Var.m7930A()) {
                            throw new k24("Unable to parse map entry.");
                        }
                    }
                } else {
                    objM7942l2 = ob1Var.m7942l((rp9) j05Var.f15463k, pv6Var.getClass(), ps2Var);
                }
            } catch (Throwable th) {
                nb1Var.mo6696h(iMo6697j);
                throw th;
            }
        }
        n05Var.put(objM7942l, objM7942l2);
        nb1Var.mo6696h(iMo6697j);
    }

    /* JADX INFO: renamed from: s */
    public final void m11424s(int i, Object obj, Object obj2) {
        if (m11420n(i, obj2)) {
            long jM11415J = m11415J(i) & 1048575;
            Unsafe unsafe = f38391o;
            Object object = unsafe.getObject(obj2, jM11415J);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f38392a[i] + " is present but null: " + obj2);
            }
            lx7 lx7VarM11419m = m11419m(i);
            if (!m11420n(i, obj)) {
                if (m11403p(object)) {
                    t93 t93VarMo7010i = lx7VarM11419m.mo7010i();
                    lx7VarM11419m.mo7002a(t93VarMo7010i, object);
                    unsafe.putObject(obj, jM11415J, t93VarMo7010i);
                } else {
                    unsafe.putObject(obj, jM11415J, object);
                }
                m11413G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM11415J);
            if (!m11403p(object2)) {
                t93 t93VarMo7010i2 = lx7VarM11419m.mo7010i();
                lx7VarM11419m.mo7002a(t93VarMo7010i2, object2);
                unsafe.putObject(obj, jM11415J, t93VarMo7010i2);
                object2 = t93VarMo7010i2;
            }
            lx7VarM11419m.mo7002a(object2, object);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m11425t(int i, Object obj, Object obj2) {
        int[] iArr = this.f38392a;
        int i2 = iArr[i];
        if (m11422q(i2, i, obj2)) {
            long jM11415J = m11415J(i) & 1048575;
            Unsafe unsafe = f38391o;
            Object object = unsafe.getObject(obj2, jM11415J);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            lx7 lx7VarM11419m = m11419m(i);
            if (!m11422q(i2, i, obj)) {
                if (m11403p(object)) {
                    t93 t93VarMo7010i = lx7VarM11419m.mo7010i();
                    lx7VarM11419m.mo7002a(t93VarMo7010i, object);
                    unsafe.putObject(obj, jM11415J, t93VarMo7010i);
                } else {
                    unsafe.putObject(obj, jM11415J, object);
                }
                m11414H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM11415J);
            if (!m11403p(object2)) {
                t93 t93VarMo7010i2 = lx7VarM11419m.mo7010i();
                lx7VarM11419m.mo7002a(t93VarMo7010i2, object2);
                unsafe.putObject(obj, jM11415J, t93VarMo7010i2);
                object2 = t93VarMo7010i2;
            }
            lx7VarM11419m.mo7002a(object2, object);
        }
    }

    /* JADX INFO: renamed from: u */
    public final Object m11426u(int i, Object obj) {
        lx7 lx7VarM11419m = m11419m(i);
        long jM11415J = m11415J(i) & 1048575;
        if (!m11420n(i, obj)) {
            return lx7VarM11419m.mo7010i();
        }
        Object object = f38391o.getObject(obj, jM11415J);
        if (m11403p(object)) {
            return object;
        }
        t93 t93VarMo7010i = lx7VarM11419m.mo7010i();
        if (object != null) {
            lx7VarM11419m.mo7002a(t93VarMo7010i, object);
        }
        return t93VarMo7010i;
    }

    /* JADX INFO: renamed from: v */
    public final Object m11427v(int i, int i2, Object obj) {
        lx7 lx7VarM11419m = m11419m(i2);
        if (!m11422q(i, i2, obj)) {
            return lx7VarM11419m.mo7010i();
        }
        Object object = f38391o.getObject(obj, m11415J(i2) & 1048575);
        if (m11403p(object)) {
            return object;
        }
        t93 t93VarMo7010i = lx7VarM11419m.mo7010i();
        if (object != null) {
            lx7VarM11419m.mo7002a(t93VarMo7010i, object);
        }
        return t93VarMo7010i;
    }
}
