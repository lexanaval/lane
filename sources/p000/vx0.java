package p000;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vx0 implements qz1 {

    /* JADX INFO: renamed from: c */
    public static final gc1 f37748c = new gc1();

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f37749a;

    /* JADX INFO: renamed from: b */
    public final Object f37750b;

    public vx0() {
        this.f37749a = (byte) 0;
        this.f37750b = new gp0((byte) 13);
    }

    @Override // p000.qz1
    /* JADX INFO: renamed from: a */
    public final sz1 mo7319a(cf8 cf8Var, yu5 yu5Var) {
        ImageDecoder.Source sourceM2063B;
        byte b = this.f37749a;
        Object obj = this.f37750b;
        switch (b) {
            case 0:
                return new wx0();
            default:
                Bitmap.Config configM3150b = er3.m3150b(yu5Var);
                if ((configM3150b == Bitmap.Config.ARGB_8888 || configM3150b == Bitmap.Config.HARDWARE) && (sourceM2063B = cr4.m2063B(cf8Var.f4206a, yu5Var, false)) != null) {
                    return new zg8(sourceM2063B, cf8Var.f4206a, yu5Var, (t38) obj);
                }
                return null;
        }
    }

    public vx0(t38 t38Var) {
        this.f37749a = (byte) 1;
        this.f37750b = t38Var;
    }
}
