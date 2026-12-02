package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ov3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26333i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f26334j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f26335k;

    public /* synthetic */ ov3(Object obj, Object obj2, byte b) {
        this.f26333i = b;
        this.f26334j = obj;
        this.f26335k = obj2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        switch (this.f26333i) {
            case 0:
                return ((cn3) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
            case 1:
                return ((cn3) this.f26334j).mo37c(((ArrayList) this.f26335k).get(((Number) obj).intValue()));
            case 2:
                ((q24) this.f26334j).mo37c(((ArrayList) this.f26335k).get(((Number) obj).intValue()));
                return "friend";
            case 3:
                d92 d92Var = (d92) this.f26334j;
                Object obj2 = d92Var.f5694b;
                t61 t61Var = (t61) this.f26335k;
                synchronized (obj2) {
                    ((ArrayList) d92Var.f5695c).remove(t61Var);
                }
                return dc9.f5870a;
            case 4:
                return ((ui4) this.f26334j).mo37c(((cq2) this.f26335k).get(((Number) obj).intValue()));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                uj7 uj7Var = (uj7) obj;
                uj7Var.getClass();
                ((m83) this.f26334j).mo5o((um4) this.f26335k, uj7Var);
                return dc9.f5870a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((ui4) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((ui4) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((ui4) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
            case 9:
                ((ui4) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
                return "history-repeat";
            case 10:
                return ((wl5) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
            case 11:
                return ((wl5) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
            case 12:
                return ((wl5) this.f26334j).mo37c(((cq2) this.f26335k).get(((Number) obj).intValue()));
            case 13:
                return ((wl5) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
            case 14:
                ((wl5) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
                return "track";
            case 15:
                return ((wl5) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
            case 16:
                ((wl5) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
                return "collection";
            case 17:
                return ((wl5) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
            case 18:
                return ((xs5) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
            case 19:
                ((xs5) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
                return "user";
            case 20:
                int iIntValue = ((Number) obj).intValue();
                return ((ff6) this.f26334j).mo5o(Integer.valueOf(iIntValue), ((List) this.f26335k).get(iIntValue));
            case 21:
                return ((ec6) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
            case 22:
                return ((lk6) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
            case 23:
                ((lk6) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
                return "participant";
            case 24:
                return ((lk6) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
            case 25:
                ((lk6) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
                return "invitation";
            case 26:
                long j = ((x04) obj).f39501a;
                ((jq6) this.f26334j).f16691c.setValue(new gb2(((e42) this.f26335k).mo854b0((int) (j & 4294967295L))));
                return dc9.f5870a;
            case 27:
                int iIntValue2 = ((Number) obj).intValue();
                i63 i63Var = (i63) this.f26334j;
                Object obj3 = ((List) this.f26335k).get(iIntValue2);
                List list = i63Var.f13828j;
                ((j39) obj3).getClass();
                return list.get(iIntValue2);
            case 28:
                return ((yy6) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
            default:
                return ((h67) this.f26334j).mo37c(((List) this.f26335k).get(((Number) obj).intValue()));
        }
    }
}
