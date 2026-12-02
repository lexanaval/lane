package p000;

import java.util.List;

/* JADX INFO: renamed from: va */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0791va implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36801i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f36802j;

    public C0791va(List list) {
        this.f36801i = (byte) 15;
        oi3 oi3Var = oi3.f25467p;
        this.f36802j = list;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f36801i;
        List list = this.f36802j;
        switch (b) {
            case 0:
                list.get(((Number) obj).intValue());
                return null;
            case 1:
                list.get(((Number) obj).intValue());
                return null;
            case 2:
                return "track";
            case 3:
                list.get(((Number) obj).intValue());
                return null;
            case 4:
                return "track";
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return "related_artist";
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                list.get(((Number) obj).intValue());
                return null;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return "track";
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return "album";
            case 9:
                return "album";
            case 10:
                list.get(((Number) obj).intValue());
                return null;
            case 11:
                list.get(((Number) obj).intValue());
                return null;
            case 12:
                list.get(((Number) obj).intValue());
                return null;
            case 13:
                list.get(((Number) obj).intValue());
                return null;
            case 14:
                list.get(((Number) obj).intValue());
                return null;
            case 15:
                int iIntValue = ((Number) obj).intValue();
                return oi3.f25467p.mo5o(Integer.valueOf(iIntValue), list.get(iIntValue));
            case 16:
                return ((yi3) list.get(((Number) obj).intValue())).f41909a.f16241f;
            case 17:
                list.get(((Number) obj).intValue());
                return null;
            case 18:
                list.get(((Number) obj).intValue());
                return null;
            case 19:
                list.get(((Number) obj).intValue());
                return null;
            case 20:
                list.get(((Number) obj).intValue());
                return null;
            case 21:
                list.get(((Number) obj).intValue());
                return null;
            case 22:
                return Boolean.valueOf(((qf6) list.get(((Number) obj).intValue())).f28711b == null);
            case 23:
                String str = (String) list.get(((Number) obj).intValue());
                str.getClass();
                return str;
            case 24:
                return "queue_track";
            case 25:
                list.get(((Number) obj).intValue());
                return null;
            case 26:
                return "track";
            case 27:
                list.get(((Number) obj).intValue());
                return null;
            case 28:
                list.get(((Number) obj).intValue());
                return null;
            default:
                list.get(((Number) obj).intValue());
                return null;
        }
    }

    public C0791va(ff6 ff6Var, List list) {
        this.f36801i = (byte) 23;
        this.f36802j = list;
    }

    public /* synthetic */ C0791va(List list, byte b) {
        this.f36801i = b;
        this.f36802j = list;
    }
}
