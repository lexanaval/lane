package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s70 implements nt2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31715i;

    public /* synthetic */ s70(byte b) {
        this.f31715i = b;
    }

    @Override // p000.nt2
    /* JADX INFO: renamed from: f */
    public final ot2 mo2287f(Object obj, yu5 yu5Var, ff7 ff7Var) {
        byte b = 0;
        byte b2 = 1;
        byte b3 = 3;
        switch (this.f31715i) {
            case 0:
                rd9 rd9Var = (rd9) obj;
                Bitmap.Config[] configArr = qh9.f28839a;
                if (z14.m12812k(rd9Var.f30338c, "file") && z14.m12812k(xb1.m12060k0(du4.m2531B(rd9Var)), "android_asset")) {
                    return new t70(rd9Var, yu5Var, (byte) 0);
                }
                return null;
            case 1:
                return new rx0((Bitmap) obj);
            case 2:
                return new q21((byte[]) obj, yu5Var, b);
            case 3:
                return new q21((ByteBuffer) obj, yu5Var, b2);
            case 4:
                rd9 rd9Var2 = (rd9) obj;
                if (z14.m12812k(rd9Var2.f30338c, "content")) {
                    return new t70(rd9Var2, yu5Var, (byte) 1);
                }
                return null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                rd9 rd9Var3 = (rd9) obj;
                if (z14.m12812k(rd9Var3.f30338c, "data")) {
                    return new t70(rd9Var3, yu5Var, (byte) 2);
                }
                return null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new q21((Drawable) obj, yu5Var, b3);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                rd9 rd9Var4 = (rd9) obj;
                String str = rd9Var4.f30338c;
                if ((str != null && !str.equals("file")) || rd9Var4.f30340e == null) {
                    return null;
                }
                Bitmap.Config[] configArr2 = qh9.f28839a;
                if (z14.m12812k(rd9Var4.f30338c, "file") && z14.m12812k(xb1.m12060k0(du4.m2531B(rd9Var4)), "android_asset")) {
                    return null;
                }
                return new t70(rd9Var4, yu5Var, (byte) 3);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                rd9 rd9Var5 = (rd9) obj;
                if (z14.m12812k(rd9Var5.f30338c, "jar:file")) {
                    return new t70(rd9Var5, yu5Var, (byte) 4);
                }
                return null;
            default:
                rd9 rd9Var6 = (rd9) obj;
                if (z14.m12812k(rd9Var6.f30338c, "android.resource")) {
                    return new t70(rd9Var6, yu5Var, (byte) 5);
                }
                return null;
        }
    }
}
