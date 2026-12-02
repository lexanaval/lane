package p000;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class we1 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f38604i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f38605j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f38606k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ jg8 f38607l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f38608m;

    public /* synthetic */ we1(float f, float f2, jg8 jg8Var, w73 w73Var) {
        this.f38605j = f;
        this.f38606k = f2;
        this.f38607l = jg8Var;
        this.f38608m = w73Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0169  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        ie8 ie8Var;
        long j;
        Object me8Var;
        byte b = this.f38604i;
        long j2 = 4294967295L;
        Object obj2 = this.f38608m;
        jg8 jg8Var = this.f38607l;
        float f = this.f38606k;
        float f2 = this.f38605j;
        switch (b) {
            case 0:
                int i = 0;
                ie8[] ie8VarArr = (ie8[]) obj2;
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                double dM5328h = ((iy5) jg8Var).m5328h() / 1.0E9d;
                double d = 0.38d * dM5328h;
                float fSin = (float) Math.sin(d);
                float fCos = (float) Math.cos(d);
                int length = ie8VarArr.length;
                while (i < length) {
                    ie8 ie8Var2 = ie8VarArr[i];
                    float f3 = ie8Var2.f14436a;
                    float f4 = ie8Var2.f14441f;
                    long j3 = j2;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((ie8Var2.f14440e * fCos) + ((ie8Var2.f14439d * fSin) + f3))) << 32) | (((long) Float.floatToRawIntBits(((float) (((((double) ie8Var2.f14438c) * dM5328h) + ((double) ie8Var2.f14437b)) % ((double) f2))) - f)) & j3);
                    if (ie8Var2.f14444i) {
                        ie8Var = ie8Var2;
                        float f5 = 2.1f * f4;
                        j = jFloatToRawIntBits;
                        md2.m7150h0(md2Var, ie8Var.f14442g, f5, j, 0.06f, null, 112);
                        md2.m7150h0(md2Var, ie8Var.f14442g, 1.45f * f4, j, 0.12f, null, 112);
                    } else {
                        ie8Var = ie8Var2;
                        j = jFloatToRawIntBits;
                    }
                    md2.m7150h0(md2Var, ie8Var.f14442g, ie8Var.f14441f, j, ie8Var.f14443h, null, 112);
                    i++;
                    length = length;
                    j2 = j3;
                }
                return dc9.f5870a;
            default:
                w73 w73Var = (w73) obj2;
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32));
                float fMo184b = u41Var.mo184b() * f2;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L));
                if (fMo184b > fIntBitsToFloat2) {
                    fMo184b = fIntBitsToFloat2;
                }
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fMo184b)) & 4294967295L);
                long jM1005c = bc1.m1005c(0.9f, jo7.m5801h(4279045389L));
                if (ib8.m4956e(jFloatToRawIntBits2)) {
                    me8Var = new me8((byte) 0);
                } else {
                    float f6 = 0.0f;
                    if (bc1.m1006d(jM1005c) != 0.0f) {
                        int i2 = (int) (4294967295L & jFloatToRawIntBits2);
                        int iCeil = (int) Math.ceil(Float.intBitsToFloat(i2));
                        float f7 = 1.0f;
                        float fM7751j = nv4.m7751j(f, 0.0f, 1.0f) * Float.intBitsToFloat(i2);
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i2) - fM7751j;
                        if (fIntBitsToFloat3 < 1.0f) {
                            fIntBitsToFloat3 = 1.0f;
                        }
                        long jM1004b = bc1.m1004b(jM1005c, sc1.f32081e);
                        byte[] bArr = new byte[iCeil << 8];
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < iCeil) {
                            float f8 = i3;
                            float f9 = fIntBitsToFloat3;
                            float fM7751j2 = nv4.m7751j(((f8 + 0.5f) - fM7751j) / f9, f6, f7);
                            float fM1006d = (f7 - ((3.0f - (fM7751j2 * 2.0f)) * (fM7751j2 * fM7751j2))) * bc1.m1006d(jM1004b) * 255.0f;
                            int i5 = 0;
                            float f10 = f7;
                            while (i5 < 64) {
                                float f11 = ((((0.00583715f * f8) + (i5 * 0.06711056f)) % f10) * 52.982918f) % f10;
                                float f12 = fM1006d;
                                bArr[i4] = (byte) ((bc1.m1010h(jM1004b) * fM1006d) + f11);
                                bArr[i4 + 1] = (byte) ((bc1.m1009g(jM1004b) * f12) + f11);
                                int i6 = i4 + 3;
                                bArr[i4 + 2] = (byte) ((bc1.m1007e(jM1004b) * f12) + f11);
                                i4 += 4;
                                bArr[i6] = (byte) (f12 + f11);
                                i5++;
                                fM1006d = f12;
                            }
                            i3++;
                            fIntBitsToFloat3 = f9;
                            f7 = f10;
                            f6 = 0.0f;
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(64, iCeil, Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap.getClass();
                        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                        C0765ul c0765ul = new C0765ul(bitmapCreateBitmap);
                        C0617qm c0617qmM13028g = zl5.m13028g();
                        c0617qmM13028g.m8763n(new BitmapShader(z14.m12813l(c0765ul), ni0.m7557k0(1), ni0.m7557k0(0)));
                        c0617qmM13028g.m8761l(0);
                        me8Var = new ne8(c0617qmM13028g, s85.m9657d(0L, jFloatToRawIntBits2), (byte) 0);
                    } else {
                        me8Var = new me8((byte) 0);
                    }
                }
                return u41Var.m10605d(new kf3(me8Var, (Object) jg8Var, (Object) w73Var, (byte) 15));
        }
    }

    public /* synthetic */ we1(iy5 iy5Var, ie8[] ie8VarArr, float f, float f2) {
        this.f38607l = iy5Var;
        this.f38608m = ie8VarArr;
        this.f38605j = f;
        this.f38606k = f2;
    }
}
