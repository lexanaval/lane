package p000;

import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hl0 {

    /* JADX INFO: renamed from: a */
    public static final xf5 f12959a = new xf5();

    /* JADX INFO: renamed from: b */
    public static final LinkedHashMap f12960b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public static final rp8 f12961c = new rp8(new u50((byte) 23));

    /* JADX INFO: renamed from: a */
    public static final void m4593a(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        int i4 = (i3 << 1) + 1;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i5 * i;
            int i7 = -i3;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            if (i7 <= i3) {
                while (true) {
                    int i11 = iArr[nv4.m7752k(i7, 0, i - 1) + i6];
                    i8 += (i11 >>> 16) & 255;
                    i9 += (i11 >>> 8) & 255;
                    i10 += i11 & 255;
                    if (i7 == i3) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            for (int i12 = 0; i12 < i; i12++) {
                iArr2[(i12 * i2) + i5] = ((i8 / i4) << 16) | (-16777216) | ((i9 / i4) << 8) | (i10 / i4);
                int i13 = i - 1;
                int i14 = iArr[nv4.m7752k(i12 + i3 + 1, 0, i13) + i6];
                int i15 = iArr[nv4.m7752k(i12 - i3, 0, i13) + i6];
                i8 += ((i14 >>> 16) & 255) - ((i15 >>> 16) & 255);
                i9 += ((i14 >>> 8) & 255) - ((i15 >>> 8) & 255);
                i10 += (i14 & 255) - (i15 & 255);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m4594b(md2 md2Var, sx0 sx0Var, float f, float f2, float f3, float f4, yx0 yx0Var) {
        long j;
        C0765ul c0765ulM11949Y = C0863x8.m11949Y(sx0Var);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * f3;
        Bitmap bitmap = c0765ulM11949Y.f35826a;
        float fMax = fIntBitsToFloat / Math.max(bitmap.getWidth(), bitmap.getHeight());
        int iM5435C = j15.m5435C(bitmap.getWidth() * fMax);
        if (iM5435C < 1) {
            iM5435C = 1;
        }
        int iM5435C2 = j15.m5435C(bitmap.getHeight() * fMax);
        long j2 = (((long) iM5435C) << 32) | (((long) (iM5435C2 >= 1 ? iM5435C2 : 1)) & 4294967295L);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) * f2)) & 4294967295L);
        oa1 oa1VarMo194y0 = md2Var.mo194y0();
        long jM7889E = oa1VarMo194y0.m7889E();
        oa1VarMo194y0.m7923v().mo9341i();
        try {
            ((ct7) oa1VarMo194y0.f25076j).m2127t(f4, jFloatToRawIntBits);
            try {
                md2.m7152n0(md2Var, c0765ulM11949Y, 0L, 0L, (((long) j15.m5435C(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) - (((int) (j2 >> 32)) / 2.0f))) << 32) | (((long) j15.m5435C(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) - (((int) (j2 & 4294967295L)) / 2.0f))) & 4294967295L), j2, 0.88f, yx0Var, 2, 326);
                ov6.m8194v(oa1VarMo194y0, jM7889E);
            } catch (Throwable th) {
                th = th;
                j = jM7889E;
                ov6.m8194v(oa1VarMo194y0, j);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            j = jM7889E;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final float m4595c(int i, int i2, int i3, int i4, float f, float f2, int i5) {
        float f3 = 1.0f - f;
        return (((((i4 >> i5) & 255) * f) + (((i3 >> i5) & 255) * f3)) * f2) + ((1.0f - f2) * ((((i2 >> i5) & 255) * f) + (((i >> i5) & 255) * f3)));
    }

    /* JADX INFO: renamed from: d */
    public static final Object m4596d(List list, List list2, zo8 zo8Var) {
        if (!list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((sx0) it.next()) != null) {
                    return e65.m2782O(p92.f26968a, new C0879xo(list, list2, null), zo8Var);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final int[] m4597e(y73 y73Var) {
        C0765ul c0765ulM13025d = zl5.m13025d(192, 108, 0, 28);
        a71 a71Var = new a71();
        h42 h42VarM6223c = kf2.m6223c();
        C0725ti c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
        z61 z61Var = a71Var.f300i;
        e42 e42Var = z61Var.f42957a;
        ce4 ce4Var = z61Var.f42958b;
        x61 x61Var = z61Var.f42959c;
        long j = z61Var.f42960d;
        z61Var.f42957a = h42VarM6223c;
        z61Var.f42958b = ce4.f4130i;
        z61Var.f42959c = c0725tiM10713a;
        z61Var.f42960d = 4845873200172105728L;
        c0725tiM10713a.mo9341i();
        md2.m7146Y(a71Var, bc1.f2448b, 0L, 0L, 0.0f, null, null, 126);
        y73Var.mo37c(a71Var);
        c0725tiM10713a.mo9349q();
        z61Var.f42957a = e42Var;
        z61Var.f42958b = ce4Var;
        z61Var.f42959c = x61Var;
        z61Var.f42960d = j;
        int[] iArr = new int[20736];
        C0765ul.m10742c(c0765ulM13025d, iArr, 126);
        return iArr;
    }
}
