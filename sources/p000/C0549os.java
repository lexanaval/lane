package p000;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.util.Size;

/* JADX INFO: renamed from: os */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0549os implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f26158a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ xj7 f26159b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ sz1 f26160c;

    public /* synthetic */ C0549os(sz1 sz1Var, xj7 xj7Var, byte b) {
        this.f26158a = b;
        this.f26160c = sz1Var;
        this.f26159b = xj7Var;
    }

    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        byte b = this.f26158a;
        tu6 tu6Var = tu6.f34695i;
        xj7 xj7Var = this.f26159b;
        sz1 sz1Var = this.f26160c;
        switch (b) {
            case 0:
                Size size = imageInfo.getSize();
                int width = size.getWidth();
                int height = size.getHeight();
                yu5 yu5Var = ((C0623qs) sz1Var).f29278b;
                hb8 hb8Var = yu5Var.f42368b;
                dx7 dx7Var = yu5Var.f42369c;
                C0826w8 c0826w8 = dr3.f6559b;
                long jM4775g0 = hz0.m4775g0(width, height, hb8Var, dx7Var, (hb8) C0863x8.m11933H(yu5Var, c0826w8));
                int i = (int) (jM4775g0 >> 32);
                int i2 = (int) (jM4775g0 & 4294967295L);
                if (width > 0 && height > 0 && (width != i || height != i2)) {
                    yu5 yu5Var2 = ((C0623qs) sz1Var).f29278b;
                    double dM4776h0 = hz0.m4776h0(width, height, i, i2, yu5Var2.f42369c, (hb8) C0863x8.m11933H(yu5Var2, c0826w8));
                    boolean z = dM4776h0 < 1.0d;
                    xj7Var.f40405i = z;
                    if (z || ((C0623qs) sz1Var).f29278b.f42370d == tu6Var) {
                        imageDecoder.setTargetSize(j15.m5434B(((double) width) * dM4776h0), j15.m5434B(dM4776h0 * ((double) height)));
                    }
                }
                yu5 yu5Var3 = ((C0623qs) sz1Var).f29278b;
                imageDecoder.setAllocator(C0823w5.m11387z(er3.m3150b(yu5Var3)) ? 3 : 1);
                imageDecoder.setMemorySizePolicy(!((Boolean) C0863x8.m11933H(yu5Var3, er3.f8264g)).booleanValue() ? 1 : 0);
                C0826w8 c0826w9 = er3.f8260c;
                if (((ColorSpace) C0863x8.m11933H(yu5Var3, c0826w9)) != null) {
                    imageDecoder.setTargetColorSpace((ColorSpace) C0863x8.m11933H(yu5Var3, c0826w9));
                }
                if (C0863x8.m11933H(yu5Var3, vv6.f37676x) != null) {
                    px7.m8567c();
                } else {
                    imageDecoder.setPostProcessor(null);
                }
                break;
            default:
                Size size2 = imageInfo.getSize();
                int width2 = size2.getWidth();
                int height2 = size2.getHeight();
                yu5 yu5Var4 = ((zg8) sz1Var).f43373c;
                hb8 hb8Var2 = yu5Var4.f42368b;
                dx7 dx7Var2 = yu5Var4.f42369c;
                C0826w8 c0826w10 = dr3.f6559b;
                long jM4775g1 = hz0.m4775g0(width2, height2, hb8Var2, dx7Var2, (hb8) C0863x8.m11933H(yu5Var4, c0826w10));
                int i3 = (int) (jM4775g1 >> 32);
                int i4 = (int) (jM4775g1 & 4294967295L);
                if (width2 > 0 && height2 > 0 && (width2 != i3 || height2 != i4)) {
                    yu5 yu5Var5 = ((zg8) sz1Var).f43373c;
                    double dM4776h1 = hz0.m4776h0(width2, height2, i3, i4, yu5Var5.f42369c, (hb8) C0863x8.m11933H(yu5Var5, c0826w10));
                    boolean z2 = dM4776h1 < 1.0d;
                    xj7Var.f40405i = z2;
                    if (z2 || ((zg8) sz1Var).f43373c.f42370d == tu6Var) {
                        imageDecoder.setTargetSize(j15.m5434B(((double) width2) * dM4776h1), j15.m5434B(dM4776h1 * ((double) height2)));
                    }
                }
                imageDecoder.setOnPartialImageListener(new xg8());
                yu5 yu5Var6 = ((zg8) sz1Var).f43373c;
                imageDecoder.setAllocator(C0823w5.m11387z(er3.m3150b(yu5Var6)) ? 3 : 1);
                imageDecoder.setMemorySizePolicy(!((Boolean) C0863x8.m11933H(yu5Var6, er3.f8264g)).booleanValue() ? 1 : 0);
                C0826w8 c0826w11 = er3.f8260c;
                if (((ColorSpace) C0863x8.m11933H(yu5Var6, c0826w11)) != null) {
                    imageDecoder.setTargetColorSpace((ColorSpace) C0863x8.m11933H(yu5Var6, c0826w11));
                }
                imageDecoder.setUnpremultipliedRequired(!((Boolean) C0863x8.m11933H(yu5Var6, er3.f8261d)).booleanValue());
                break;
        }
    }
}
