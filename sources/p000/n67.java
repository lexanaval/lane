package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n67 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23366i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f23367j;

    public n67(ff6 ff6Var, List list) {
        this.f23366i = (byte) 2;
        this.f23367j = list;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f23366i;
        List list = this.f23367j;
        switch (b) {
            case 0:
                list.get(((Number) obj).intValue());
                return null;
            case 1:
                list.get(((Number) obj).intValue());
                return null;
            case 2:
                String str = (String) list.get(((Number) obj).intValue());
                str.getClass();
                return str;
            case 3:
                return "track";
            case 4:
                list.get(((Number) obj).intValue());
                return null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                list.get(((Number) obj).intValue());
                return null;
            default:
                list.get(((Number) obj).intValue());
                return null;
        }
    }

    public /* synthetic */ n67(List list, byte b) {
        this.f23366i = b;
        this.f23367j = list;
    }
}
