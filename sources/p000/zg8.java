package p000;

import android.graphics.ImageDecoder;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zg8 implements sz1 {

    /* JADX INFO: renamed from: a */
    public final ImageDecoder.Source f43371a;

    /* JADX INFO: renamed from: b */
    public final AutoCloseable f43372b;

    /* JADX INFO: renamed from: c */
    public final yu5 f43373c;

    /* JADX INFO: renamed from: d */
    public final t38 f43374d;

    public zg8(ImageDecoder.Source source, AutoCloseable autoCloseable, yu5 yu5Var, t38 t38Var) {
        this.f43371a = source;
        this.f43372b = autoCloseable;
        this.f43373c = yu5Var;
        this.f43374d = t38Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.sz1
    /* JADX INFO: renamed from: a */
    public final Object mo8341a(nn1 nn1Var) {
        yg8 yg8Var;
        t38 t38Var;
        if (nn1Var instanceof yg8) {
            yg8Var = (yg8) nn1Var;
            int i = yg8Var.f41866o;
            if ((i & Integer.MIN_VALUE) != 0) {
                yg8Var.f41866o = i - Integer.MIN_VALUE;
            } else {
                yg8Var = new yg8(this, (pn1) nn1Var);
            }
        } else {
            yg8Var = new yg8(this, (pn1) nn1Var);
        }
        Object obj = yg8Var.f41864m;
        int i2 = yg8Var.f41866o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            t38 t38Var2 = this.f43374d;
            yg8Var.f41863l = t38Var2;
            yg8Var.f41866o = 1;
            Object objM9574a = t38Var2.m9574a(yg8Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM9574a == ap1Var) {
                return ap1Var;
            }
            t38Var = t38Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            t38Var = yg8Var.f41863l;
            yy4.m12769w(obj);
        }
        try {
            AutoCloseable autoCloseable = this.f43372b;
            try {
                xj7 xj7Var = new xj7();
                mz1 mz1Var = new mz1(new sx0(ImageDecoder.decodeBitmap(this.f43371a, new C0549os(this, xj7Var, (byte) 1))), xj7Var.f40405i);
                kf2.m6232l(autoCloseable, null);
                t38Var.m9576c();
                return mz1Var;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kf2.m6232l(autoCloseable, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            t38Var.m9576c();
            throw th3;
        }
    }
}
