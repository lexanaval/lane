package p000;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class er3 {

    /* JADX INFO: renamed from: a */
    public static final C0826w8 f8258a = new C0826w8(v79.f36735a);

    /* JADX INFO: renamed from: b */
    public static final C0826w8 f8259b = new C0826w8(qh9.f28840b);

    /* JADX INFO: renamed from: c */
    public static final C0826w8 f8260c = new C0826w8(null);

    /* JADX INFO: renamed from: d */
    public static final C0826w8 f8261d;

    /* JADX INFO: renamed from: e */
    public static final C0826w8 f8262e;

    /* JADX INFO: renamed from: f */
    public static final C0826w8 f8263f;

    /* JADX INFO: renamed from: g */
    public static final C0826w8 f8264g;

    static {
        Boolean bool = Boolean.TRUE;
        f8261d = new C0826w8(bool);
        f8262e = new C0826w8(null);
        f8263f = new C0826w8(bool);
        f8264g = new C0826w8(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: a */
    public static final void m3149a(yq3 yq3Var, int i) {
        yq3Var.m12709b().m11103a(f8258a, i > 0 ? new jt1(i) : v79.f36735a);
    }

    /* JADX INFO: renamed from: b */
    public static final Bitmap.Config m3150b(yu5 yu5Var) {
        return (Bitmap.Config) C0863x8.m11933H(yu5Var, f8259b);
    }

    /* JADX INFO: renamed from: c */
    public static final ColorSpace m3151c(yu5 yu5Var) {
        return (ColorSpace) C0863x8.m11933H(yu5Var, f8260c);
    }
}
