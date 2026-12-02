package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jp2 extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f16579j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f16580k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f16581l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f16582m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jp2(Object obj, Object obj2, Object obj3, byte b) {
        super(1);
        this.f16579j = b;
        this.f16580k = obj;
        this.f16581l = obj2;
        this.f16582m = obj3;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f16579j;
        float f = 1.0f;
        Object obj2 = this.f16582m;
        Object obj3 = this.f16581l;
        Object obj4 = this.f16580k;
        switch (b) {
            case 0:
                int iOrdinal = ((ep2) obj).ordinal();
                if (iOrdinal == 0) {
                    zs2 zs2Var = ((tp2) obj4).f34483a.f369a;
                    if (zs2Var != null) {
                        f = zs2Var.f43855a;
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        fr2.m3615n();
                        return null;
                    }
                    zs2 zs2Var2 = ((ks2) obj3).f18531a.f369a;
                    f = zs2Var2 != null ? zs2Var2.f43855a : ((g88) obj2).f10717f;
                }
                return Float.valueOf(f);
            case 1:
                int iOrdinal2 = ((ep2) obj).ordinal();
                if (iOrdinal2 == 0) {
                    ex7 ex7Var = ((tp2) obj4).f34483a.f372d;
                    if (ex7Var != null) {
                        f = ex7Var.f8573a;
                    }
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        fr2.m3615n();
                        return null;
                    }
                    ex7 ex7Var2 = ((ks2) obj3).f18531a.f372d;
                    f = ex7Var2 != null ? ex7Var2.f8573a : ((g88) obj2).f10718g;
                }
                return Float.valueOf(f);
            default:
                return new C0882xr((de8) obj4, obj3, (C0401ks) obj2, (byte) 0);
        }
    }
}
