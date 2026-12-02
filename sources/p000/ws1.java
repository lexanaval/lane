package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.skiy.lane.internal.C0103N;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ws1 extends x83 implements r83 {

    /* JADX INFO: renamed from: p */
    public static final ws1 f39191p = new ws1(7, r00.class, "platformCropImage", "platformCropImage-ScegZzY([BLandroidx/compose/ui/geometry/Rect;JFJFZ)[B", 1);

    /* JADX WARN: Code duplicated, block: B:24:0x0122  */
    @Override // p000.r83
    /* JADX INFO: renamed from: l */
    public final Object mo1169l(Object obj, Object obj2, ib8 ib8Var, Float f, nq5 nq5Var, Object obj3, Object obj4) {
        t04 t04Var;
        byte[] bArr = (byte[]) obj;
        uj7 uj7Var = (uj7) obj2;
        long j = ib8Var.f14199a;
        float fFloatValue = f.floatValue();
        long j2 = nq5Var.f24231a;
        float fFloatValue2 = ((Number) obj3).floatValue();
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        bArr.getClass();
        ds1 ds1VarM9084e0 = r00.m9084e0(bArr, zBooleanValue);
        if (ds1VarM9084e0 == null) {
            return null;
        }
        float f2 = ds1VarM9084e0.f6611b;
        long j3 = ds1VarM9084e0.f6610a;
        long jM756T = b04.m756T(f2, j3);
        float f3 = uj7Var.f35802d;
        byte[] bArr2 = bArr;
        float f4 = uj7Var.f35801c;
        float f5 = uj7Var.f35800b;
        float f6 = uj7Var.f35799a;
        if (ib8.m4956e(jM756T) || ib8.m4956e(j) || uj7Var.m10736j() || Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue <= 0.0f) {
            t04Var = null;
        } else {
            long jM756T2 = b04.m756T(fFloatValue2, jM756T);
            uj7 uj7VarM778p = b04.m778p(j, b04.m785w(jM756T2, j), fFloatValue, j2);
            float f7 = uj7VarM778p.f35802d;
            float f8 = uj7VarM778p.f35801c;
            float f9 = uj7VarM778p.f35800b;
            float f10 = uj7VarM778p.f35799a;
            if (f6 < f10 - 0.02f || f5 < f9 - 0.02f || f4 > f8 + 0.02f || f3 > 0.02f + f7) {
                t04Var = null;
            } else {
                int iM5435C = j15.m5435C(Float.intBitsToFloat((int) (jM756T2 >> 32)));
                int iM5435C2 = j15.m5435C(Float.intBitsToFloat((int) (jM756T2 & 4294967295L)));
                float f11 = iM5435C / (f8 - f10);
                float f12 = iM5435C2 / (f7 - f9);
                int iM7752k = nv4.m7752k(j15.m5435C((f4 - f6) * f11), 1, iM5435C);
                int iM7752k2 = nv4.m7752k(j15.m5435C((f3 - f5) * f12), 1, iM5435C2);
                int iM7752k3 = nv4.m7752k(j15.m5435C(((Float.intBitsToFloat((int) (uj7Var.m10732f() >> 32)) - f10) * f11) - (iM7752k / 2.0f)), 0, iM5435C - iM7752k);
                int iM7752k4 = nv4.m7752k(j15.m5435C(((Float.intBitsToFloat((int) (uj7Var.m10732f() & 4294967295L)) - f9) * f12) - (iM7752k2 / 2.0f)), 0, iM5435C2 - iM7752k2);
                t04Var = new t04(iM7752k3, iM7752k4, iM7752k + iM7752k3, iM7752k2 + iM7752k4);
            }
        }
        if (t04Var == null) {
            return null;
        }
        float f13 = 1.0f;
        if (zBooleanValue) {
            byte[] bArrB28 = null;
            while (f13 > 0.3f) {
                byte[] bArr3 = bArr2;
                bArrB28 = C0103N.f4874a.b28(bArr3, t04Var.f33180a, t04Var.f33181b, t04Var.m9992d(), t04Var.m9990b(), fFloatValue2, f13);
                float f14 = fFloatValue2;
                if (bArrB28 == null) {
                    return null;
                }
                if (bArrB28.length <= 5242880) {
                    return bArrB28;
                }
                f13 *= 0.75f;
                bArr2 = bArr3;
                fFloatValue2 = f14;
            }
            return bArrB28;
        }
        Bitmap bitmapM9050B = r00.m9050B(j3, 4096, bArr2);
        if (bitmapM9050B == null) {
            return null;
        }
        try {
            Matrix matrix = new Matrix();
            if (ds1VarM9084e0.f6612c) {
                matrix.setScale(-1.0f, 1.0f);
            }
            matrix.postRotate(f2 + fFloatValue2);
            RectF rectF = new RectF(0.0f, 0.0f, bitmapM9050B.getWidth(), bitmapM9050B.getHeight());
            matrix.mapRect(rectF);
            matrix.postTranslate(-rectF.left, -rectF.top);
            long jM756T3 = b04.m756T(fFloatValue2, b04.m756T(f2, j3));
            int i = (int) (jM756T3 >> 32);
            int i2 = (int) (jM756T3 & 4294967295L);
            float fMin = Math.min(rectF.width() / Float.intBitsToFloat(i), rectF.height() / Float.intBitsToFloat(i2));
            float fMin2 = Math.min(1.0f, 4000.0f / Math.max(t04Var.m9992d(), t04Var.m9990b()));
            if (fMin > fMin2) {
                fMin = fMin2;
            }
            int iM5435C3 = j15.m5435C(t04Var.m9992d() * fMin);
            if (iM5435C3 < 1) {
                iM5435C3 = 1;
            }
            int iM5435C4 = j15.m5435C(t04Var.m9990b() * fMin);
            int i3 = iM5435C4 >= 1 ? iM5435C4 : 1;
            matrix.postScale(Float.intBitsToFloat(i) / rectF.width(), Float.intBitsToFloat(i2) / rectF.height());
            matrix.postTranslate(-t04Var.f33180a, -t04Var.f33181b);
            matrix.postScale(iM5435C3 / t04Var.m9992d(), i3 / t04Var.m9990b());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM5435C3, i3, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            try {
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapM9050B, matrix, new Paint(2));
                byte[] bArrM9093j = r00.m9093j(bitmapCreateBitmap);
                bitmapCreateBitmap.recycle();
                bitmapM9050B.recycle();
                return bArrM9093j;
            } catch (Throwable th) {
                bitmapCreateBitmap.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            bitmapM9050B.recycle();
            throw th2;
        }
    }
}
