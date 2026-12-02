package p000;

import java.util.Comparator;

/* JADX INFO: renamed from: xn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0878xn implements Comparator {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40629i;

    public /* synthetic */ C0878xn(byte b) {
        this.f40629i = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f40629i) {
            case 0:
                return z14.m12820t(((x37) obj2).f39685a ? 1 : 0, ((x37) obj).f39685a ? 1 : 0);
            case 1:
                return ((cc1) obj2).m1664b() - ((cc1) obj).m1664b();
            case 2:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 3:
                return z14.m12820t(((n24) obj).f23142b, ((n24) obj2).f23142b);
            case 4:
                s04 s04Var = (s04) obj;
                s04 s04Var2 = (s04) obj2;
                return (s04Var.f28186j - s04Var.f28185i) - (s04Var2.f28186j - s04Var2.f28185i);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                te4 te4Var = (te4) obj;
                te4 te4Var2 = (te4) obj2;
                float f = te4Var.f33829O.f40198p.f29743N;
                float f2 = te4Var2.f33829O.f40198p.f29743N;
                return f == f2 ? z14.m12820t(te4Var.m10253v(), te4Var2.m10253v()) : Float.compare(f, f2);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return z14.m12820t(((oh4) obj).getIndex(), ((oh4) obj2).getIndex());
            default:
                return ((Number) p38.f26758b.mo5o(obj, obj2)).intValue();
        }
    }
}
