package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class li4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19809i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f19810j;

    public /* synthetic */ li4(String str, byte b) {
        this.f19809i = b;
        this.f19810j = str;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws Exception {
        byte b = this.f19809i;
        Object rl4Var = null;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f19810j;
        switch (b) {
            case 0:
                ((Integer) obj).getClass();
                return str;
            case 1:
                ku7 ku7Var = (ku7) obj;
                ku7Var.getClass();
                qu7 qu7VarMo2194W = ku7Var.mo2194W("DELETE FROM library_overview WHERE owner = ?");
                try {
                    qu7VarMo2194W.mo2572x(1, str);
                    qu7VarMo2194W.mo2568U();
                    return dc9Var;
                } finally {
                    qu7VarMo2194W.close();
                }
            case 2:
                ku7 ku7Var2 = (ku7) obj;
                ku7Var2.getClass();
                qu7 qu7VarMo2194W2 = ku7Var2.mo2194W("SELECT payload FROM library_overview_item WHERE owner = ? ORDER BY position");
                try {
                    qu7VarMo2194W2.mo2572x(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (qu7VarMo2194W2.mo2568U()) {
                        arrayList.add(qu7VarMo2194W2.mo2567G(0));
                    }
                    qu7VarMo2194W2.close();
                    return arrayList;
                } catch (Throwable th) {
                    qu7VarMo2194W2.close();
                    throw th;
                }
            case 3:
                ku7 ku7Var3 = (ku7) obj;
                ku7Var3.getClass();
                qu7 qu7VarMo2194W3 = ku7Var3.mo2194W("SELECT * FROM library_overview WHERE owner = ?");
                try {
                    qu7VarMo2194W3.mo2572x(1, str);
                    int iM8856o = qp4.m8856o(qu7VarMo2194W3, "owner");
                    int iM8856o2 = qp4.m8856o(qu7VarMo2194W3, "likedTracksCount");
                    if (qu7VarMo2194W3.mo2568U()) {
                        rl4Var = new rl4(qu7VarMo2194W3.getLong(iM8856o2), qu7VarMo2194W3.mo2567G(iM8856o));
                        break;
                    }
                    return rl4Var;
                } finally {
                    qu7VarMo2194W3.close();
                }
            case 4:
                ku7 ku7Var4 = (ku7) obj;
                ku7Var4.getClass();
                qu7 qu7VarMo2194W4 = ku7Var4.mo2194W("DELETE FROM library_overview_item WHERE owner = ?");
                try {
                    qu7VarMo2194W4.mo2572x(1, str);
                    qu7VarMo2194W4.mo2568U();
                    return dc9Var;
                } finally {
                    qu7VarMo2194W4.close();
                }
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, str);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return Boolean.valueOf(z14.m12812k((String) obj, str));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ku7 ku7Var5 = (ku7) obj;
                ku7Var5.getClass();
                qu7 qu7VarMo2194W5 = ku7Var5.mo2194W("SELECT * FROM offline_track_metadata WHERE owner = ? ORDER BY platform, songId");
                try {
                    qu7VarMo2194W5.mo2572x(1, str);
                    int iM8856o3 = qp4.m8856o(qu7VarMo2194W5, "owner");
                    int iM8856o4 = qp4.m8856o(qu7VarMo2194W5, "platform");
                    int iM8856o5 = qp4.m8856o(qu7VarMo2194W5, "songId");
                    int iM8856o6 = qp4.m8856o(qu7VarMo2194W5, "payload");
                    ArrayList arrayList2 = new ArrayList();
                    while (qu7VarMo2194W5.mo2568U()) {
                        arrayList2.add(new lq5(qu7VarMo2194W5.mo2567G(iM8856o3), qu7VarMo2194W5.mo2567G(iM8856o4), qu7VarMo2194W5.mo2567G(iM8856o5), qu7VarMo2194W5.mo2567G(iM8856o6)));
                    }
                    qu7VarMo2194W5.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    qu7VarMo2194W5.close();
                    throw th2;
                }
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ku7 ku7Var6 = (ku7) obj;
                ku7Var6.getClass();
                qu7 qu7VarMo2194W6 = ku7Var6.mo2194W("SELECT payload FROM track_metadata WHERE userId = ? ORDER BY platform, songId");
                try {
                    qu7VarMo2194W6.mo2572x(1, str);
                    ArrayList arrayList3 = new ArrayList();
                    while (qu7VarMo2194W6.mo2568U()) {
                        arrayList3.add(qu7VarMo2194W6.mo2567G(0));
                    }
                    qu7VarMo2194W6.close();
                    return arrayList3;
                } catch (Throwable th3) {
                    qu7VarMo2194W6.close();
                    throw th3;
                }
            case 9:
                ku7 ku7Var7 = (ku7) obj;
                ku7Var7.getClass();
                qu7 qu7VarMo2194W7 = ku7Var7.mo2194W("SELECT * FROM playback_session WHERE ownerKey = ?");
                try {
                    qu7VarMo2194W7.mo2572x(1, str);
                    int iM8856o7 = qp4.m8856o(qu7VarMo2194W7, "ownerKey");
                    int iM8856o8 = qp4.m8856o(qu7VarMo2194W7, "queueId");
                    int iM8856o9 = qp4.m8856o(qu7VarMo2194W7, "payload");
                    int iM8856o10 = qp4.m8856o(qu7VarMo2194W7, "currentIndex");
                    int iM8856o11 = qp4.m8856o(qu7VarMo2194W7, "positionMs");
                    int iM8856o12 = qp4.m8856o(qu7VarMo2194W7, "durationMs");
                    int iM8856o13 = qp4.m8856o(qu7VarMo2194W7, "ended");
                    if (qu7VarMo2194W7.mo2568U()) {
                        rl4Var = new aa6(qu7VarMo2194W7.mo2567G(iM8856o7), qu7VarMo2194W7.mo2567G(iM8856o8), qu7VarMo2194W7.mo2567G(iM8856o9), (int) qu7VarMo2194W7.getLong(iM8856o10), qu7VarMo2194W7.getLong(iM8856o11), qu7VarMo2194W7.getLong(iM8856o12), ((int) qu7VarMo2194W7.getLong(iM8856o13)) != 0);
                    }
                    return rl4Var;
                } finally {
                    qu7VarMo2194W7.close();
                }
            case 10:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7089g(o38Var2, str);
                return dc9Var;
            case 11:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7089g(o38Var3, str);
                return dc9Var;
            case 12:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7089g(o38Var4, str);
                return dc9Var;
            case 13:
                za4 za4Var = ((fj6) obj).f9517c;
                return Boolean.valueOf(z14.m12812k(za4Var != null ? za4Var.f43073b : null, str));
            case 14:
                ku7 ku7Var8 = (ku7) obj;
                ku7Var8.getClass();
                qu7 qu7VarMo2194W8 = ku7Var8.mo2194W("SELECT * FROM playlist_download_manifest WHERE owner = ? ORDER BY collectionType, platform, playlistId");
                try {
                    qu7VarMo2194W8.mo2572x(1, str);
                    int iM8856o14 = qp4.m8856o(qu7VarMo2194W8, "owner");
                    int iM8856o15 = qp4.m8856o(qu7VarMo2194W8, "platform");
                    int iM8856o16 = qp4.m8856o(qu7VarMo2194W8, "playlistId");
                    int iM8856o17 = qp4.m8856o(qu7VarMo2194W8, "payload");
                    int iM8856o18 = qp4.m8856o(qu7VarMo2194W8, "collectionType");
                    int iM8856o19 = qp4.m8856o(qu7VarMo2194W8, "albumPayload");
                    ArrayList arrayList4 = new ArrayList();
                    while (qu7VarMo2194W8.mo2568U()) {
                        arrayList4.add(new gj6(qu7VarMo2194W8.mo2567G(iM8856o14), qu7VarMo2194W8.mo2567G(iM8856o15), qu7VarMo2194W8.mo2567G(iM8856o16), qu7VarMo2194W8.mo2567G(iM8856o17), qu7VarMo2194W8.mo2567G(iM8856o18), qu7VarMo2194W8.isNull(iM8856o19) ? null : qu7VarMo2194W8.mo2567G(iM8856o19)));
                        break;
                    }
                    return arrayList4;
                } finally {
                    qu7VarMo2194W8.close();
                }
            case 15:
                zm6 zm6Var = (zm6) obj;
                zm6Var.getClass();
                return Boolean.valueOf(z14.m12812k(zm6Var.f43596a, str));
            case 16:
                dn6 dn6Var = (dn6) obj;
                dn6Var.getClass();
                return Boolean.valueOf(z14.m12812k(dn6Var.f6406a, str));
            case 17:
                dn6 dn6Var2 = (dn6) obj;
                dn6Var2.getClass();
                return Boolean.valueOf(z14.m12812k(dn6Var2.f6406a, str));
            case 18:
                dn6 dn6Var3 = (dn6) obj;
                dn6Var3.getClass();
                return Boolean.valueOf(z14.m12812k(dn6Var3.f6406a, str));
            case 19:
                dn6 dn6Var4 = (dn6) obj;
                dn6Var4.getClass();
                return Boolean.valueOf(z14.m12812k(dn6Var4.f6406a, str));
            case 20:
                dn6 dn6Var5 = (dn6) obj;
                dn6Var5.getClass();
                return Boolean.valueOf(z14.m12812k(dn6Var5.f6406a, str));
            case 21:
                dn6 dn6Var6 = (dn6) obj;
                dn6Var6.getClass();
                return Boolean.valueOf(z14.m12812k(dn6Var6.f6406a, str));
            case 22:
                return Boolean.valueOf(z14.m12812k(((dn6) obj).f6406a, str));
            case 23:
                return Boolean.valueOf(z14.m12812k(((zm6) obj).f43596a, str));
            case 24:
                return Boolean.valueOf(z14.m12812k(((dn6) obj).f6406a, str));
            case 25:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7089g(o38Var5, str);
                return dc9Var;
            case 26:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7089g(o38Var6, str);
                return dc9Var;
            case 27:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7089g(o38Var7, str);
                return dc9Var;
            case 28:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7089g(o38Var8, str);
                return dc9Var;
            default:
                o38 o38Var9 = (o38) obj;
                o38Var9.getClass();
                m38.m7089g(o38Var9, str);
                return dc9Var;
        }
    }
}
