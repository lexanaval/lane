package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q21 implements ot2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f28252a;

    /* JADX INFO: renamed from: b */
    public final Object f28253b;

    /* JADX INFO: renamed from: c */
    public final Object f28254c;

    public /* synthetic */ q21(Object obj, Object obj2, byte b) {
        this.f28252a = b;
        this.f28254c = obj;
        this.f28253b = obj2;
    }

    @Override // p000.ot2
    /* JADX INFO: renamed from: a */
    public final Object mo367a(ro2 ro2Var) {
        bf7 bf7VarM1721b;
        byte b = this.f28252a;
        cv1 cv1Var = cv1.f5136j;
        Object obj = this.f28254c;
        Object obj2 = this.f28253b;
        switch (b) {
            case 0:
                s01 s01Var = new s01();
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                s01Var.write(bArr, 0, bArr.length);
                return new cf8(AbstractC0021ak.m338g(s01Var, ((yu5) obj2).f42372f), null, cv1Var);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                return new cf8(new df8(new ue7(new v21(byteBuffer)), ((yu5) obj2).f42372f, new w21(byteBuffer)), null, cv1Var);
            case 2:
                try {
                    cf7 cf7Var = (cf7) ((db2) obj).f5794j.getValue();
                    if (cf7Var == null || (bf7VarM1721b = cf7Var.m1721b(((rd9) obj2).f30336a)) == null) {
                        return null;
                    }
                    return new cf8(AbstractC0021ak.m337f(bf7VarM1721b.m1155f(), cf7Var.f4204b, null, bf7VarM1721b, 20), null, cv1.f5137k);
                } catch (IOException | IllegalStateException unused) {
                    return null;
                }
            default:
                yu5 yu5Var = (yu5) obj2;
                Drawable bitmapDrawable = (Drawable) obj;
                Bitmap.Config[] configArr = qh9.f28839a;
                boolean z = bitmapDrawable instanceof VectorDrawable;
                if (z) {
                    bitmapDrawable = new BitmapDrawable(yu5Var.f42367a.getResources(), C0860x5.m11862p(bitmapDrawable, er3.m3150b(yu5Var), yu5Var.f42368b, yu5Var.f42369c, (hb8) C0863x8.m11933H(yu5Var, dr3.f6559b), yu5Var.f42370d == tu6.f34696j));
                }
                return new uq3(ld0.m6759l(bitmapDrawable), z, cv1Var);
        }
    }
}
